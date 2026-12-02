# ReservaTalleres

ReservaTalleres es una aplicación Android que simula la reserva de plazas en talleres de una academia. La desarrollamos en Java y XML para la Práctica 3 de Desarrollo de Aplicaciones Android de UNIE.

## Cómo funciona

1. **Datos personales.** El usuario introduce su nombre, correo y teléfono y elige sus preferencias de comunicación.
2. **Configuración de la reserva.** Selecciona un taller, la modalidad, el número de plazas, la fecha y la hora. También puede solicitar material y certificado.
3. **Resumen.** Revisa los datos, vuelve atrás si quiere modificarlos o pulsa **Enviar reserva** para ver el aviso de confirmación.

La aplicación guarda los datos en el dispositivo con `SharedPreferences`. El envío es una simulación.

## Cómo ejecutar el proyecto

Abre en Android Studio la carpeta que contiene `settings.gradle.kts`, espera a que se sincronice Gradle y pulsa **Run** con un emulador o un dispositivo Android conectado.
