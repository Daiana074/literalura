# 📚 LiterAlura

Proyecto desarrollado como parte del programa **Oracle Next Education (ONE)** en colaboración con **Alura Latam**.

LiterAlura es una aplicación de consola desarrollada con **Java y Spring Boot** que permite consultar información sobre libros utilizando la API **Gutendex**, almacenar los datos en una base de datos **PostgreSQL** y realizar diferentes consultas sobre libros y autores.

---

# 🚀 Funcionalidades

La aplicación cuenta con un menú interactivo que permite acceder a las siguientes funcionalidades:

1. **Buscar libro por título**
   Consulta la API Gutendex y guarda el libro en la base de datos.

2. **Listar libros registrados**
   Muestra todos los libros almacenados en la base de datos.

3. **Listar autores registrados**
   Permite visualizar todos los autores guardados.

4. **Listar autores vivos en un determinado año**
   Permite ingresar un año y mostrar los autores que estaban vivos en ese período.

5. **Listar libros por idioma**
   Muestra la cantidad de libros registrados según su idioma.

6. **Top 10 libros más descargados**
   Muestra los diez libros con mayor número de descargas.

---

# 🛠️ Tecnologías utilizadas

* **Java 17**
* **Spring Boot**
* **Spring Data JPA**
* **PostgreSQL**
* **Jackson**
* **Streams y Lambdas**
* **API Gutendex**

---

# 🌐 API utilizada

Este proyecto utiliza la API pública:

https://gutendex.com/

La API proporciona información sobre libros del **Proyecto Gutenberg**, incluyendo título, autor, idioma y número de descargas.

---

# ⚙️ Cómo ejecutar el proyecto

1. Clonar el repositorio:

```
git clone https://github.com/Daiana074/literalura.git
```

2. Abrir el proyecto en **IntelliJ IDEA** o cualquier IDE compatible con Java.

3. Configurar la conexión a la base de datos en el archivo:

```
src/main/resources/application.properties
```

Ejemplo de configuración:

```
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=postgres
spring.datasource.password=tu_password
spring.jpa.hibernate.ddl-auto=update
```

4. Ejecutar la clase principal:

```
DemoApplication.java
```

5. Utilizar el menú interactivo en la consola para acceder a las funcionalidades.

---

# 📌 Ejemplo del menú de la aplicación

```
===== MENÚ =====

1 - Buscar libro por título
2 - Listar libros buscados
3 - Listar autores registrados
4 - Listar autores vivos en determinado año
5 - Listar libros por idioma
6 - Top 10 libros más descargados
0 - Salir
```

---

# 👩‍💻 Autora

Proyecto desarrollado por **Daiana Camacho**
Durante el programa **Oracle Next Education - Alura Latam**

GitHub:
https://github.com/Daiana074
