Proyecto Integrador - Programación Orientada a Objetos

Sistema de Gestión de Biblioteca:

Esta es una aplicación de escritorio la cual permite llevar el sistema de una biblioteca, en donde se puede:

- Registrar usuarios, tanto usuarios normales como bibliotecarios.
- Registrar recursos (libros y revistas).
- Buscar recursos por código, título, autor y ver si está disponible.
- Prestar un recurso y limitar la cantidad de recursos que presta cada usuario (3 si es usuario normal y 5 si es bibliotecario).
- Registrar devoluciones y consultar préstamos activos.
- Guardar los datos.
- Limitar el tiempo de préstamo según el tipo de recurso (15 días si es un libro y 7 si es revista).

Hay 5 paquetes en el sistema:

1. Main: En la clase Biblioteca se encuentra el método main que es el que abre la ventana principal y ejecuta el programa.

2. GUI: En la clase Marco se encuentra la parte de la interfaz gráfica (hecha con Java Swing) la cual permite la interacción del usuario.

3. Lógica: En la clase GestorBiblioteca se encuentra la parte encargada de la parte interna, encargándose de registrar, buscar, prestar y devolver, y además de revisar que no hayan datos vacíos y que se guarden y carguen correctamente los datos.

4. Modelos: Se encuentran todas las clases que representan los datos.

5. Persistencia: Hay una clase Archivo que guarda y lee los datos del archivo.

Para guardar los datos de los usuarios, se hizo uso de una lista enlazada con el fin de poder consultar, insertar y eliminar información de manera sencilla para poder mostrarla.

Para que estos datos no se pierdan al cerrar el programa, se usó una técnica llamada "serialización de objetos", la cual consiste en convertir un objeto en bytes para guardarlo como un archivo y poder leerlo después, de la siguiente manera:

- Las clases que guardan los datos implementan la interfaz Serializable que permite hacer la técnica anteriormente mencionada.
- La clase Archivo recibe un archivo File el cual tiene 2 métodos: guardar(objeto), el cual crea el archivo si no existe y escribe el objeto con ObjectOutputStream; y recuperar() el cual lee el objeto con ObjectInputStream, el cual permite la deserialización del objeto creado, y en caso que este solicitado no exista, devuelve null para evitar errores.
- En GestorBiblioteca, guardar(file), guarda el gestor completo y cargar(file) recupera este gestor guardado, y si todavía no hay ningún archivo, crea un gestor nuevo (y vacío).
- En Marco, al abrir la ventana, se cargan los datos que fueron guardados, que se encuentran en biblioteca.dat y se llena la tabla del historial, y se guardan los datos cada vez que se registra un usuario, recurso, préstamo o devolución (y al cerrar la ventana).

Modelos:

Prestable (interfaz): dice qué debe poder hacer todo lo que se presta: prestar, devolver y estaDisponible.
Persona: representa a un usuario normal, y puede tener hasta 3 préstamos activos.
Bibliotecario: hereda de Persona y agrega el carnet. Puede tener hasta 5 préstamos activos.
Recurso (clase abstracta): guarda lo que tienen en común todos los recursos.
Libro: hereda de Recurso y agrega la edición. Se presta por 15 días.
Revista: hereda de Recurso y agrega el volumen. Se presta por 7 días.
Prestamo: une a un usuario (Persona) con un recurso (Recurso) y guarda las fechas y si el préstamo sigue activo.
