# App-layout

Esta es una aplicación Android desarrollada en Kotlin que permite el envío de información entre layouts (Activities).

## Funcionalidad

- **MainActivity**: Pantalla principal donde el usuario puede ingresar texto en un EditText y presionar un botón para enviarlo.
- **SecondActivity**: Pantalla secundaria que recibe el texto enviado y lo muestra en un TextView.

El envío de información se realiza utilizando Intents de Android.

## Cómo ejecutar

1. Abre el proyecto en Android Studio.
2. Asegúrate de tener el SDK de Android instalado (mínimo API 24).
3. Sincroniza el proyecto con Gradle.
4. Ejecuta la aplicación en un emulador o dispositivo físico.

## Estructura del proyecto

- `app/src/main/java/com/example/applayout/`: Código fuente en Kotlin.
- `app/src/main/res/layout/`: Archivos de layout XML.
- `app/src/main/res/values/`: Recursos de strings.
- `app/src/main/AndroidManifest.xml`: Manifiesto de la aplicación.
- `build.gradle`: Configuración de Gradle.