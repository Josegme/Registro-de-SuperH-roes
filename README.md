# Registro de Superhéroes - Proyecto Final de Programación Android

Este es un proyecto de aplicación para Android desarrollado como parte de la evaluación final de la materia Programación Android. La aplicación permite a los usuarios registrar y gestionar una lista de superhéroes, interactuando con una base de datos local para la persistencia de los datos.

## Funcionalidades Principales

*   **Login de Usuario:** Pantalla de inicio de sesión que valida las credenciales del usuario contra una base de datos local SQLite.
*   **Lista de Superhéroes:** Una vez autenticado, el usuario ve una lista de todos los superhéroes registrados. La lista se actualiza automáticamente al añadir o eliminar un héroe.
*   **Añadir Superhéroe:** Mediante un botón flotante, el usuario puede acceder a un formulario para registrar un nuevo superhéroe, incluyendo:
    *   Nombre
    *   Alter ego
    *   Biografía
    *   Nivel de poder (usando un `RatingBar`)
    *   **Captura de foto:** Permite usar la cámara del dispositivo para tomar una foto del superhéroe.
*   **Ver Detalles:** Al hacer clic en un superhéroe de la lista, se navega a una pantalla de detalles que muestra toda su información, incluyendo la foto.
*   **Eliminar Superhéroe:** Al realizar una pulsación larga sobre un elemento de la lista, un diálogo de confirmación permite eliminar el superhéroe de la base de datos.

## Detalles Técnicos

*   **Lenguaje:** Java
*   **Arquitectura:** Múltiples Activities para gestionar las diferentes pantallas (Login, Lista Principal, Añadir, Detalles).
*   **Base de Datos:** Persistencia de datos local utilizando **SQLite** a través de la clase `SQLiteOpenHelper`.
*   **Componentes Clave de Android:**
    *   `RecyclerView` con `ViewHolder` y `Adapter` para mostrar la lista de superhéroes de forma eficiente.
    *   `ViewBinding` y `DataBinding` para una interacción segura y moderna con las vistas.
    *   `Intents` para la navegación entre Activities.
    *   `Parcelable` para la transferencia eficiente de objetos `Superhero` entre Activities.
    *   `ActivityResultLauncher` para manejar el resultado de la cámara de forma moderna.

## Cómo Probar la Aplicación

1.  Clonar el repositorio.
2.  Abrir el proyecto en Android Studio.
3.  Construir y ejecutar la aplicación en un emulador o dispositivo físico.
4.  Usar las siguientes credenciales para iniciar sesión:
    *   **Email:** `test@test.com`
    *   **Contraseña:** `1234`
