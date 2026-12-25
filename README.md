# CubaFutsal — Android starter

Proyecto inicial nativo Android con Kotlin y Jetpack Compose.

## Estado actual
Esta es una base visual navegable. Incluye inicio, buscador local de torneos de demostración, secciones de En vivo y Cuenta, y tema oscuro con acentos deportivos.

Todavía no es una aplicación de producción: no incluye cuentas reales, servidor, pagos, membresías ni sincronización de torneos.

## Generar APK desde la nube (sin Android Studio)
1. Sube esta carpeta a un repositorio de GitHub llamado `CubaFutsal`.
2. Abre la pestaña **Actions** del repositorio.
3. Selecciona **Build CubaFutsal APK** y pulsa **Run workflow** (o espera a que termine la compilación automática al subir el código).
4. Cuando termine correctamente, abre la ejecución y descarga el artefacto **CubaFutsal-debug-apk**.
5. Extrae el ZIP descargado y abre `app-debug.apk` en tu Android para instalarlo. Puede ser necesario permitir la instalación desde esa fuente.

El flujo usa Java 17, Gradle 8.9 y Android SDK 35. La compilación debe completarse correctamente antes de que exista un APK descargable.

Paquete: `com.cubafutsal.app`  
Versión inicial: `1.0.0`
