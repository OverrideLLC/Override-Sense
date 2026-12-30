# Override Sense 🦻

[![License: MIT](https://img.shields.io/badge/Licencia-MIT-yellow.svg)](LICENSE)
[![Estado: Finalizado](https://img.shields.io/badge/Estado-Finalizado-blue.svg)](#-estado-del-proyecto)
[![Android 10+](https://img.shields.io/badge/Android-10%2B-3DDC84?logo=android&logoColor=white)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.5.0-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org)

**Empowering sound awareness through AI.**

**Override Sense** es una aplicación de accesibilidad para Android diseñada para ayudar a personas con discapacidad auditiva. Utilizando inteligencia artificial en el dispositivo (On-Device AI), la app detecta, clasifica y visualiza sonidos ambientales como alarmas de incendio, sirenas, timbres, ladridos o el llanto de un bebé, transformando el audio en alertas visuales y hápticas.

## 📌 Estado del Proyecto

> **Proyecto finalizado (v1.0).**
>
> Esta es la **versión final** de Override Sense. **No habrá nuevas actualizaciones, características ni versiones planificadas.** El proyecto se publica como código abierto bajo licencia MIT para que la comunidad pueda consultarlo, aprender de él o adaptarlo.
>
> El APK final está disponible en [GitHub Releases](https://github.com/OverrideLLC/Override-Sense/releases/tag/v1.0).

## 📲 Descargar la App

<p align="center">
  <a href="https://github.com/OverrideLLC/Override-Sense/releases/download/v1.0/Override-Sense-v1.0.apk">
    <img src="https://img.shields.io/badge/Descargar_APK-v1.0-brightgreen?style=for-the-badge&logo=android&logoColor=white" alt="Descargar APK">
  </a>
</p>

**Requisitos:** Android 10 (API 29) o superior

---

## ✨ Características Principales

### 🧠 Detección Inteligente
Utiliza el modelo **YAMNet** de TensorFlow Lite para identificar **497 tipos de sonidos** en tiempo real, categorizados por prioridad:
- 🔴 **Crítico:** alarmas de incendio, detectores de humo, sirenas, explosiones, disparos, cristal roto, vehículos de emergencia, entre otros.
- 🟡 **Advertencia:** timbres, golpes en la puerta, zumbadores, teléfono, despertador, ladridos, bocinas, herramientas, tormentas, entre otros.
- 🔵 **Información:** llanto de bebé, risas, habla, música, animales, naturaleza, vehículos, sonidos del hogar y objetos cotidianos.

### 👁️ Feedback Visual y Sensorial
- **Animación de Pulso:** Visualización reactiva que cambia de color e intensidad según el tipo de sonido.
- **Notificaciones de Alto Impacto:** Alertas heads-up que funcionan incluso con la pantalla bloqueada.
- **Patrones de Vibración:** 7 patrones personalizados (Doble, Triple, Latido, etc.) con intensidad ajustable.
- **Alertas LED:** Uso del flash de la cámara para alertas críticas en entornos oscuros.

### 🎨 Personalización Total
- **Temas Dinámicos:** Soporte para Material You y temas Oscuro/Claro.
- **Ajuste de Sensibilidad:** Control preciso de la ganancia del micrófono y umbrales de detección.
- **Optimización de Batería:** Modos de ahorro de energía y ejecución solo en carga.

### 🔒 Privacidad Primero
Todo el procesamiento de audio ocurre **100% en el dispositivo**. Ningún audio es grabado, almacenado ni enviado a la nube.

---

## 🛠️ Stack Tecnológico

El proyecto está construido con tecnologías modernas de desarrollo Android:

- **Lenguaje:** [Kotlin](https://kotlinlang.org/) 2.5.0
- **UI Toolkit:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material3)
- **Arquitectura:** MVVM + Clean Architecture (Capas de Dominio, Datos y Presentación)
- **Inyección de Dependencias:** [Koin](https://insert-koin.io/)
- **Asincronía:** Coroutines & Kotlin Flow
- **AI/ML:** [TensorFlow Lite](https://www.tensorflow.org/lite) (YAMNet Audio Classification)
- **Background Work:** WorkManager (Foreground Services)
- **Persistencia:** DataStore Preferences
- **Build System:** Gradle 9.9.4 (Kotlin DSL) + Android Gradle Plugin 9.5.3

## 📱 Estructura del Proyecto

```
org.override.sense
├── core                # Componentes comunes (UI, Notificaciones, Logger)
├── feature
│   ├── monitor         # Lógica principal de detección (Worker, TFLite, UI)
│   ├── settings        # Gestión de preferencias y configuración
│   ├── home            # Pantalla principal y navegación
│   └── onboarding      # Flujo de bienvenida
├── di                  # Módulos de Koin
└── app                 # Clase Application y MainActivity
```

## 🚀 Instalación y Uso

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/OverrideLLC/Override-Sense.git
   ```

2. **Abrir en Android Studio:**
   Se recomienda usar una versión reciente de Android Studio con soporte para Android Gradle Plugin 9.x y JDK 17 o superior.

3. **Compilar y Ejecutar:**
   Conecta un dispositivo físico (el emulador no siempre simula el micrófono correctamente) y ejecuta la app.

4. **Permisos:**
   Asegúrate de conceder los permisos de **Micrófono** y **Notificaciones** para que la detección funcione correctamente.

## 🤝 Contribuir

Este proyecto está finalizado y no recibe nuevas características, pero los reportes de errores y las mejoras de documentación son bienvenidos.

- Lee la [guía de contribución](CONTRIBUTING.md).
- Respeta el [Código de Conducta](CODE_OF_CONDUCT.md).
- Para vulnerabilidades, sigue la [Política de Seguridad](SECURITY.md).
- Consulta los cambios en el [CHANGELOG](CHANGELOG.md).

## 🧪 Estado del Código

Para ver el análisis histórico de salud del código y las refactorizaciones evaluadas durante el desarrollo, consulta [docs/REFAC.md](docs/REFAC.md). Este documento se conserva como referencia y no está en mantenimiento activo.

## 📄 Licencia

Este proyecto está bajo la Licencia MIT - ver el archivo [LICENSE](LICENSE) para más detalles.

---
*Desarrollado con ❤️ para mejorar la accesibilidad.*
