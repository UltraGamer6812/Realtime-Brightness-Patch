# ☀️ Real-Time Brightness Patch

**LSPosed · Android 10 · Open source · MIT**

[English](#english) | [Português do Brasil](#português-do-brasil)

## English

### Overview
Restore brightness control on  devices whose replacement displays do not respond to hardware brightness adjustments. This patch integrates with the native Android brightness slider instead of using a screen overlay or a continuous monitoring script.

### How it works
LSPosed hooks brightness changes in the Android system framework. Version 1.1 targets `DisplayPowerState.setScreenBrightness(int)` and sends an RGB color transformation to SurfaceFlinger (transaction 1015). The software intensity ranges from approximately 15% to 100%; at maximum brightness the custom transformation is removed. Repeated values are ignored. This changes rendered colors, not the physical backlight, and may interfere with other system color transformations.

### Features
- Real-time brightness adjustment using the native slider.
- Retains the selected brightness after releasing the slider.
- Event-driven operation: no polling, monitoring loops or periodic `dumpsys` calls.
- No separate screen overlay or dedicated monitoring process.
- Experimental support for inactivity dimming and brightness restoration in v1.1.
- Free and open-source software, without ads.

### Compatibility and status
- Designed for Android 10 devices. Initially tested on LineageOS 17.1. Compatibility with other devices and ROMs may vary.
- Magisk, Zygisk and LSPosed required.
- Manual brightness control was validated in v1.0. The v1.1 inactivity-dimming patch still needs runtime validation. Other devices and ROMs are untested.
- No measured battery savings or performance benchmarks are available.

### Installation
1. Download the APK from [Releases](https://github.com/UltraGamer6812/J7-Realtime-Brightness-Patch/releases).
2. Install it and enable the module in LSPosed.
3. Select only System Framework (`android`).
4. Disable any previous software brightness module and reboot.
5. Test manual brightness, inactivity dimming and restoration on wake.

Keep a recovery option available: this module hooks system_server. If problems occur, disable the module and reboot. Updates signed with the same key can be installed over the previous version.

### Build from source
With the complete project, a compatible JDK and Android SDK installed, run `gradlew.bat :app:assembleDebug` on Windows or `./gradlew :app:assembleDebug` on Linux. The APK is generated in `app/build/outputs/apk/debug/`.

### Credits and license
- **Arthur (UltraGamer6812):** original idea, testing and validation.
- **ChatGPT (OpenAI):** programming assistance.
- [MIT License](LICENSE).

---

## Português do Brasil

### Sobre o projeto
Recupere o controle de brilho quando a tela não responde aos ajustes físicos de luminosidade. O patch integra-se à barra de brilho original do Android, sem depender de sobreposições de tela ou scripts de monitoramento contínuo.

### Como funciona
O LSPosed intercepta alterações de brilho diretamente no framework do Android. A versão 1.1 utiliza o método `DisplayPowerState.setScreenBrightness(int)` e envia uma matriz de transformação RGB ao SurfaceFlinger (transação 1015). A intensidade por software varia de aproximadamente 15% a 100%; no brilho máximo, a transformação personalizada é removida. Valores repetidos são ignorados. Isso altera as cores renderizadas, não a iluminação física da tela, e pode interferir em outras transformações de cor do sistema.

### Recursos
- Ajuste de brilho em tempo real pela barra original do Android.
- Mantém o brilho selecionado ao soltar a barra.
- Funcionamento por eventos: sem polling, loops de monitoramento ou consultas periódicas ao `dumpsys`.
- Sem sobreposição de tela ou processo dedicado de monitoramento.
- Suporte experimental ao escurecimento por inatividade e à restauração do brilho na v1.1.
- Gratuito, de código aberto e sem anúncios.

### Compatibilidade e estado do projeto
- Desenvolvido para dispositivos com Android 10. Testado inicialmente no LineageOS 17.1. A compatibilidade com outros            aparelhos e ROMs pode variar.
- Requer Magisk, Zygisk e LSPosed.
- O controle manual foi validado na v1.0. O patch de escurecimento por inatividade da v1.1 ainda precisa de validação em execução. Outros aparelhos e ROMs não foram testados.
- Ainda não há medições de economia de bateria ou desempenho.

### Instalação
1. Baixe o APK na seção [Releases](https://github.com/UltraGamer6812/J7-Realtime-Brightness-Patch/releases).
2. Instale o APK e ative o módulo no LSPosed.
3. Selecione somente o Framework do sistema (`android`).
4. Desative qualquer módulo anterior de brilho por software e reinicie.
5. Teste o brilho manual, o escurecimento por inatividade e a restauração ao despertar a tela.

Mantenha uma opção de recuperação disponível: o módulo intercepta o processo system_server. Em caso de problemas, desative o módulo e reinicie. Atualizações assinadas com a mesma chave podem ser instaladas por cima da versão anterior.

### Compilação do código-fonte
Com o projeto completo, um JDK compatível e o Android SDK instalados, execute `gradlew.bat :app:assembleDebug` no Windows ou `./gradlew :app:assembleDebug` no Linux. O APK será gerado em `app/build/outputs/apk/debug/`.

### Créditos e licença
- **Arthur (UltraGamer6812):** idealização, testes e validação.
- **ChatGPT (OpenAI):** programação e assistência técnica.
- [Licença MIT](LICENSE).
