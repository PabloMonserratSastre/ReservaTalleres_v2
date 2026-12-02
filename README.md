# ReservaTalleres

ReservaTalleres es una aplicación Android que simula la reserva de plazas en talleres de una academia. La desarrollamos en Java y XML para la Práctica 3 de Desarrollo de Aplicaciones Android del Grado en Ingeniería Informática de UNIE.

La aplicación guía al usuario desde la introducción de sus datos personales hasta la confirmación de la reserva. Antes de enviarla, puede consultar todos los datos en un resumen y volver atrás para modificarlos.

## Cómo funciona

### 1. Datos personales

En la primera pantalla se introducen el nombre completo, el correo electrónico y el teléfono. También se puede elegir si se desean recibir notificaciones de la academia e información sobre próximos talleres.

Al pulsar **Continuar**, la aplicación comprueba que los campos obligatorios estén completos y que el correo tenga un formato válido.

### 2. Configuración de la reserva

El usuario puede elegir uno de los cuatro talleres disponibles: **Programación Android**, **Diseño gráfico**, **Fotografía** o **Robótica**. Después selecciona la modalidad presencial u online, el número de plazas, la fecha y la hora. También puede solicitar material y certificado.

Para pasar al resumen con **Revisar reserva**, es necesario seleccionar un taller y una modalidad, indicar entre **1 y 10 plazas** y aceptar las condiciones de inscripción.

### 3. Resumen y envío

La última pantalla muestra los datos personales y los de la reserva en dos bloques. El botón **Volver** permite revisar o cambiar la configuración. Al pulsar **Enviar reserva**, aparece el aviso **«Reserva enviada correctamente»**. El envío se simula dentro de la aplicación.

## Guardado de los datos

La aplicación utiliza `SharedPreferences` para guardar los datos en el dispositivo. Las pantallas leen esos valores al abrirse, lo que permite recuperar la información guardada al volver a entrar en el formulario o al cerrar y abrir la app.

Las tres pantallas se organizan con `LinearLayout` y utilizan `ScrollView` para que se pueda recorrer el formulario cuando el contenido ocupa más espacio que la pantalla.

## Estructura del proyecto

| Pantalla | Código Java | Diseño XML |
| --- | --- | --- |
| Datos personales | `MainActivity.java` | `activity_main.xml` |
| Configuración de la reserva | `MainActivity2.java` | `activity_main2.xml` |
| Resumen y envío | `MainActivity3.java` | `activity_main3.xml` |

## Cómo ejecutar el proyecto

1. Clona el repositorio o descárgalo desde **Code → Download ZIP** y extrae el contenido.
2. En Android Studio, pulsa **Open** y selecciona la carpeta que contiene `settings.gradle.kts`.
3. Espera a que termine la sincronización de Gradle.
4. Selecciona un emulador o conecta un dispositivo Android y pulsa **Run**.

## Integrantes

- Pablo Monserrat
- Daniel Relloso
- Daniel Willson
