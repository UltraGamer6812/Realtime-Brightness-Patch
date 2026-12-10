package com.j7.realtimebrightness;

import android.os.IBinder;
import android.os.Parcel;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public class BrightnessHook implements IXposedHookLoadPackage {

    private int last = -1;

    private synchronized void applyBrightness(int brightness) {
        if (brightness < 0 || brightness > 255 || brightness == last) return;

        float factor = 0.15f + brightness * 0.85f / 255f;

        Parcel data = Parcel.obtain();
        Parcel reply = Parcel.obtain();

        try {
            IBinder sf = (IBinder) XposedHelpers.callStaticMethod(
                XposedHelpers.findClass("android.os.ServiceManager", null),
                "getService", "SurfaceFlinger");

            if (sf == null) return;

            data.writeInterfaceToken("android.ui.ISurfaceComposer");

            if (brightness == 255) {
                data.writeInt(0);
            } else {
                data.writeInt(1);

                for (int i = 0; i < 16; i++) {
                    data.writeFloat(
                        i == 15 ? 1f :
                        (i == 0 || i == 5 || i == 10) ? factor : 0f
                    );
                }
            }

            if (sf.transact(1015, data, reply, 0)) {
                last = brightness;
            }
        } catch (Throwable e) {
            XposedBridge.log(e);
        } finally {
            data.recycle();
            reply.recycle();
        }
    }

    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!"android".equals(lpparam.packageName)) return;

        try {
            XposedHelpers.findAndHookMethod("com.android.server.display.DisplayPowerState", lpparam.classLoader, "setScreenBrightness", int.class, new XC_MethodHook() { @Override protected void afterHookedMethod(MethodHookParam param) { int brightness = (Integer) param.args[0]; if (brightness > 0 && brightness <= 255) applyBrightness(brightness); } });
            XposedBridge.log("J7 RealTime Brightness: loaded");

        } catch (Throwable e) {
            XposedBridge.log(e);
        }
    }
}

