# Proyecto-AM

Aplicacion Android para gestionar el inventario de una bodega. Permite registrar,
consultar, actualizar y eliminar productos mediante SQLite.

## Requisitos

- Windows 10/11
- Android Studio Narwhal o una version compatible
- Android SDK API 34
- JDK 21
- Un dispositivo Android con API 30 o superior, o un emulador configurado

No se requieren claves, contraseñas ni servicios externos.

## Instalacion limpia

1. Instala Android Studio, el JDK 21 y el Android SDK Platform 34.
2. Abre Android Studio y selecciona **Open** sobre esta carpeta.
3. Confirma que Android Studio sincronice Gradle.
4. Si no existe `local.properties`, configura `sdk.dir` con la ruta local del SDK,
   por ejemplo:

```properties
sdk.dir=C:\\Users\\TU_USUARIO\\AppData\\Local\\Android\\Sdk
```

5. Conecta un dispositivo y habilita **Depuracion USB**, o crea un emulador
   con API 30 como minimo.
6. Selecciona el modulo `app` y ejecuta **Run**.

Desde una terminal de Windows, el proyecto tambien puede compilarse con:

```bat
gradlew.bat testDebugUnitTest assembleDebug
```

El APK de prueba se genera en `app/build/outputs/apk/debug/app-debug.apk`.

## Uso

- **Ver productos**: muestra el inventario, el resumen y el detalle al pulsar un producto.
- **Registrar producto**: crea un producto con nombre, categoria, precio y cantidad.
- **Editar**: modifica los datos desde el detalle.
- **Eliminar**: pide confirmacion antes de borrar el producto.

Nombre y categoria son obligatorios; el precio debe ser mayor que cero y la
cantidad debe estar entre 0 y 100000.

## Base de datos

La aplicacion usa SQLite local en el dispositivo. La tabla se crea automaticamente
al abrir la aplicacion por primera vez.

Los scripts disponibles son:

- `base_de_datos/estructura.sql`
- `base_de_datos/datos_ejemplo.sql`

Los datos de ejemplo son ficticios y no contienen credenciales.

## Arquitectura

- Modelo: `app/src/main/java/udh/edu/pe/proyecto_am/model/`
- Logica de negocio: `app/src/main/java/udh/edu/pe/proyecto_am/business/`
- Persistencia: `app/src/main/java/udh/edu/pe/proyecto_am/data/`
- Controladores de pantalla: `app/src/main/java/udh/edu/pe/proyecto_am/ui/activities/`
- Adaptador de vista: `app/src/main/java/udh/edu/pe/proyecto_am/ui/adapters/`
- Interfaces XML: `app/src/main/res/layout/`

## Pruebas

Pruebas locales:

```bat
gradlew.bat testDebugUnitTest
```

Pruebas instrumentadas (requieren dispositivo o emulador):

```bat
gradlew.bat connectedDebugAndroidTest
```
