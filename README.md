# GRUPO 2 MIGUEL, ERIK Y VICTOR

## CASOS DE PRUEBA
Pruebas de la aplicación

Caso de prueba 1: Inicio de la aplicación

- Instalar la aplicación en el dispositivo.

- Abrir Biblioteca de Juegos.

- Esperar a que se cargue la pantalla principal.

Resultado esperado: La aplicación se inicia correctamente y muestra la pantalla principal con la lista de juegos, el botón para añadir y la barra superior con el menú.

Resultado obtenido: La aplicación se ha iniciado correctamente y muestra la pantalla principal con la lista de juegos, el boton añadir y la barra superior con el menu.


Caso de prueba 2: Añadir un juego correctamente

- Pulsar el botón de añadir.

- Introducir todos los datos del juego.

- Pulsar el botón de guardar.

Resultado esperado: El juego se guarda correctamente y aparece en la lista de la pantalla principal.

Resultado obtenido: El juego se guarda y aparece en la lista de la pantalla principal.


Caso de prueba 3: Intentar guardar con todos los campos vacíos

- Abrir el formulario para añadir un juego.

- No introducir ningún dato.

- Pulsar el botón de guardar.

Resultado esperado: La aplicación debe detectar que faltan datos obligatorios e impedir que se guarde un juego vacío, mostrando los avisos correspondientes.

Resultado obtenido: La aplicación da un aviso de error cuando faltan los datos e impide que se guarde el juego.


Caso de prueba 4: Intentar guardar con algunos campos vacíos


- Abrir el formulario para añadir un juego.

- Rellenar solamente algunos de los campos.

- Dejar vacíos los demás campos obligatorios.

- Pulsar guardar.

Resultado esperado: La aplicación debe detectar los campos obligatorios que faltan y evitar guardar el juego.

Resultado obtenido: También sale el mensaje de error cuando falta algún dato e impide guardar el juego.


Caso de prueba 5: Cancelar el formulario utilizando Atrás

- Abrir el formulario para añadir un juego.

- Introducir algunos datos.

- Pulsar el botón Atrás del dispositivo.

- Volver a la pantalla principal.

Resultado esperado: La aplicación vuelve a la pantalla principal sin guardar el juego que se estaba introduciendo.

Resultado obtenido: Vuelve a la pantalla principal y no guarda el juego que se estaba introduciendo.


Caso de prueba 6: Consultar los detalles de un juego

- Abrir la aplicación.

- Seleccionar un juego de la lista.

- Esperar a que se abra la pantalla de detalles.

Resultado esperado: Se abre la pantalla de detalles y se muestra correctamente la información correspondiente al juego seleccionado.

Resultado obtenido: Cuando se le selecciona, se muestra toda la información del juego seleccionado.


Caso de prueba 7: Volver desde los detalles a la pantalla principal

- Seleccionar un juego de la lista.

- Acceder a su pantalla de detalles.

- Pulsar Atrás.

Resultado esperado: La aplicación vuelve a la pantalla principal y muestra nuevamente la lista de juegos.

Resultado obtenido: Vuelve a la pantalla principal y se muestran la lista de juegos sin cambios raros.


Caso de prueba 8: Acceder a la opción «Acerca de»

- Abrir la aplicación.

- Pulsar el menú de la barra superior.

- Seleccionar «Acerca de».

Resultado esperado: Se muestra un cuadro de diálogo con la información de la aplicación y un botón para cerrarlo.

Resultado obtenido: Se abre una ventana explicando de que va la aplicación con un boton para cerrarla.


Caso de prueba 9: Cancelar el borrado de todos los juegos

- Tener varios juegos guardados.

- Abrir el menú principal.

- Seleccionar «Borrar todos».

- Cuando aparezca la confirmación, pulsar «Cancelar».

Resultado esperado: El cuadro de confirmación se cierra y todos los juegos permanecen en la lista.

Resultado obtenido: Se cierra la ventana y todos los juegos siguen ahi.


Caso de prueba 10: Confirmar el borrado de todos los juegos

- Tener varios juegos guardados.

- Abrir el menú principal.

- Seleccionar «Borrar todos».

- Confirmar la operación pulsando «Borrar».

Resultado esperado: Se eliminan todos los juegos y la pantalla principal muestra el mensaje o indicación de lista vacía.

Resultado obtenido: Se borran todos los juegos y la pantalla principal muestra el mensaje.


## CAPTURAS

![Vista principal.jpg](imagenes_README/Vista%20principal.jpg)

![Vista formulario.jpg](imagenes_README/Vista%20formulario.jpg)

![Error de guardar con campo obligatorio 1.jpg](imagenes_README/Error%20de%20guardar%20con%20campo%20obligatorio%201.jpg)

![Pantalla jirada sin perdida de datos.jpg](imagenes_README/Pantalla%20jirada%20sin%20perdida%20de%20datos.jpg)

![Vista nuevo juego creado con mensaje de creación.jpg](imagenes_README/Vista%20nuevo%20juego%20creado%20con%20mensaje%20de%20creaci%C3%B3n.jpg)

![Vsita detalle juego creado.jpg](imagenes_README/Vsita%20detalle%20juego%20creado.jpg)

![Cambio de color de la app.jpg](imagenes_README/Cambio%20de%20color%20de%20la%20app.jpg)

![Menú desplegable.jpg](imagenes_README/Men%C3%BA%20desplegable.jpg)

![vista de Sovre la app del menu.jpg](imagenes_README/vista%20de%20Sovre%20la%20app%20del%20menu.jpg)

![Aviso de eliminación de juego.jpg](imagenes_README/Aviso%20de%20eliminaci%C3%B3n%20de%20juego.jpg)

![Aviso de eliminación de todos los juegos.jpg](imagenes_README/Aviso%20de%20eliminaci%C3%B3n%20de%20todos%20los%20juegos.jpg)

![Vsita principal vacia con mensaje.jpg](imagenes_README/Vsita%20principal%20vacia%20con%20mensaje.jpg)


## ¿Que hace la app?
Biblioteca de Juegos es una aplicación para Android que permite al usuario crear y gestionar una colección personal de videojuegos.

La idea principal es que el usuario pueda guardar los juegos que tiene o que le interesan, consultar su información y administrar su biblioteca desde el móvil.

## Requisitos
- minSdk = 24
- targetSdk = 37

## Como compilarla e instalarla
- Ve a Ajustes > sobre el teléfono
- Toca "version del sistema operativo" varias veces seguida hasta que veas el aviso de que ya eres desarrollador.
- Ajustes y en el buscador pones "Opciones de desarrollador".
- Activar depuración USB e instalar via USB
- Conectar el móvil y autorizar el PC
- Si el móvil pregunta por el modo USB, selecciona Transferencia de archivos o Android Auto
- Mira la pantalla del móvil y acepta el aviso ¿Permitir depuración USB?
- Ejecuta la app en Android Studio

## Clases
- Clase juego
- Clase DetalleActivity
- Clase FormularioActivity
- Clase JuegoAdapter
- Clase MainActivity

## Creditos
Todos los iconos e imagenes han salido del propio Android Studio.

## Grupo
grupo 2

Miguel Cruz
Erik Calina
Victor Martinez