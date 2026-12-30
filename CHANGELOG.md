# Changelog

Todos los cambios notables de este proyecto se documentan en este archivo.

El formato está basado en [Keep a Changelog](https://keepachangelog.com/es-ES/1.1.0/) y este proyecto sigue [Versionado Semántico](https://semver.org/lang/es/).

## [1.0] - 2026-12-30

### Añadido
- Versión final de Override Sense.
- Reconocimiento ampliado a **497 sonidos** de YAMNet, con etiquetas en español y clasificación por prioridad (crítico, advertencia e información).
- Mapa de sonidos externalizado en `app/src/main/assets/sound_classes.csv`.
- Supresión de detecciones repetidas durante 5 segundos para reducir notificaciones duplicadas.
- Iconos temáticos para sonidos críticos, alarmas, teléfono, puerta y sonidos de bebé.
- Documentación de proyecto de código abierto: guía de contribución, código de conducta, política de seguridad, changelog, plantillas de issues y pull requests, y flujo de trabajo de CI.
- Plantilla `keystore.properties.example` y configuración de firma segura sin incluir credenciales en el repositorio.

### Cambiado
- Dependencias actualizadas a sus últimas versiones estables: AGP 9.5.3, Kotlin 2.5.0, Gradle 9.9.4, Compose BOM 2026.12.00, entre otras.
- `compileSdk` actualizado a 37.2 (manteniendo `targetSdk` 36 y `minSdk` 29).
- Sensibilidad de detección aplicada correctamente al umbral configurado por el usuario.
- README actualizado con estado finalizado del proyecto y enlaces a la release de GitHub.

### Corregido
- Etiqueta del índice 382 de YAMNet, ahora mostrada como **Alarma** en lugar de “Sonido Detectado (382)”.

[1.0]: https://github.com/OverrideLLC/Override-Sense/releases/tag/v1.0
