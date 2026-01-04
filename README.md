NOMBRE DEL PROYECTO

Task Manager Application



BREVE DESCRIPCIÓN

Task Manager Application es una aplicación móvil desarrollada por El estudiante de la universidad autonoma de sinaloa de cuarto año-primer semestrede la carrera de informatica "JÓSEF ALEJANDRO LEYVA AMADOR" Para la materia de "COMPUTO MOVIL" (Impartida por MC. ALEXIS MOISES MONTAÑO ARAUJO) en Android Studio utilizando el lenguaje de programación Java. Su objetivo principal es permitir la gestión de tareas personales mediante un sistema CRUD (Crear, Leer, Actualizar y Eliminar).

La aplicación almacena la información de forma local utilizando una base de datos SQLite, gestionada a través de la librería Room, lo que garantiza la persistencia de los datos. El usuario puede agregar, visualizar, editar y eliminar tareas, además de contar con validaciones básicas para asegurar que los campos obligatorios sean completados correctamente.

El proyecto está estructurado siguiendo la arquitectura MVC (Model–View–Controller), lo que permite una clara separación entre la lógica de negocio, la interfaz gráfica y el control de la interacción con el usuario.






INSTRUCCIONES DE INSTALACIÓN Y EJECUCIÓN


1. Instalar Android Studio en el equipo.

2. Abrir Android Studio y seleccionar la opción “Open an existing project”.

3. Cargar la carpeta del proyecto Task Manager Application.

4. Esperar a que Gradle realice la sincronización de dependencias.

5. Conectar un dispositivo Android físico o iniciar un emulador.

6. Ejecutar la aplicación presionando el botón Run (▶).

Una vez iniciada la aplicación, el usuario podrá gestionar sus tareas desde la pantalla principal.





ESTRUCTURA DE LA BASE DE DATOS

La aplicación utiliza una base de datos local SQLite administrada mediante Room. La base de datos contiene una tabla principal llamada “tasks”.


Tabla: tasks


id
Tipo: Integer (Clave primaria, autogenerada)
Descripción: Identificador único de la tarea.

task_title
Tipo: Text
Descripción: Título de la tarea.

task_description
Tipo: Text
Descripción: Descripción detallada de la tarea.

created_at
Tipo: Text
Descripción: Fecha de creación de la tarea.

is_completed
Tipo: Boolean
Descripción: Indica si la tarea ha sido completada o no.

Esta estructura es gestionada mediante la entidad Task, el DAO TaskDao y la clase TaskDatabase.







CAPTURAS DE PANTALLA DE LAS INTERFACES DE USUARIO


Las principales interfaces de la aplicación son las siguientes:

Pantalla principal (Listado de tareas):
Muestra todas las tareas registradas en una lista mediante un RecyclerView y cuenta con un botón para agregar nuevas tareas.
Imagen 1: Captura de pantalla/Pantalla_principal

Pantalla de registro de tarea:
Contiene un formulario que permite ingresar el título, la descripción y la fecha de creación de una tarea.
Imagen 2: Captura de pantalla/Pantalla_registro

Pantalla de edición de tarea:
Permite modificar la información de una tarea previamente registrada.
Imagen 3: Captura de pantalla/Pantalla_edición


Confirmación de eliminación:
Muestra un cuadro de diálogo solicitando confirmación antes de eliminar una tarea.
Imagen 4: Captura de pantalla/Pantalla_eliminar


CONCLUSIÓN

Task Manager Application es una aplicación funcional que cumple con los requisitos establecidos para la gestión de tareas, aplicando buenas prácticas de desarrollo en Android, el uso de Room para persistencia de datos y una arquitectura MVC clara y organizada.


Gracias por Leer y que tenga un excelente experiencia :)