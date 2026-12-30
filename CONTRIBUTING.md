# Contribuir a Override Sense

¡Gracias por tu interés en Override Sense! Este proyecto está **finalizado (v1.0)** y no tiene nuevas características planificadas, pero los reportes de errores, las correcciones críticas y las mejoras de documentación son bienvenidos.

## Código de Conducta

Al participar en este proyecto, aceptas cumplir con nuestro [Código de Conducta](CODE_OF_CONDUCT.md).

## ¿Cómo reportar un error?

1. Revisa primero los [issues existentes](https://github.com/OverrideLLC/Override-Sense/issues) para evitar duplicados.
2. Abre un nuevo issue usando la plantilla de **Reporte de error**.
3. Incluye:
   - Versión de Android y modelo del dispositivo.
   - Versión de la app (v1.0).
   - Pasos para reproducir el problema.
   - Comportamiento esperado y comportamiento real.
   - Logs o capturas de pantalla si están disponibles.

## ¿Cómo proponer una mejora?

1. Abre un issue con la plantilla de **Solicitud de mejora** antes de enviar un cambio grande.
2. Ten en cuenta que el proyecto está en su versión final; las propuestas se revisarán como referencia y solo se aceptarán cambios de mantenimiento, seguridad o documentación.

## Flujo para pull requests

1. Haz un fork del repositorio.
2. Crea una rama descriptiva:
   ```bash
   git checkout -b fix/descripcion-corta
   ```
3. Realiza tus cambios siguiendo el estilo del código existente (Kotlin idiomático, Compose y Clean Architecture).
4. Ejecuta las verificaciones localmente:
   ```bash
   ./gradlew assembleDebug testDebugUnitTest
   ```
5. Abre un pull request describiendo el problema y la solución, y enlaza el issue relacionado.

## Requisitos de desarrollo

- Android Studio reciente con soporte para AGP 9.x.
- JDK 17 o superior.
- Android SDK con `compileSdk` 37.2 (la app compila con API 37.2 y soporta Android 10 / API 29 o superior).
- No incluyas archivos de firma (`*.jks`, `*.keystore`, `keystore.properties`) ni credenciales en tus commits. Usa `keystore.properties.example` como plantilla local.

## Seguridad

Si encuentras una vulnerabilidad, **no abras un issue público**. Sigue las instrucciones de [SECURITY.md](SECURITY.md).
