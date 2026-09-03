# Java Utils
El objetivo de este proyecto es aprender a gestionar archivos y directorios, leer y escribir datos, y configurar el código de manera flexible.

## Tecnologías

- Java 21
- IntelliJ IDEA
- GitHub

## Estructura del proyecto

![Project structure](src/main/Resources/images/javaUtilsFolderStructures.png)

## Nivel 1

### Ejercicio 1 - ListDirectory

Recibe un directorio por parámetro y muestra su contenido ordenado alfabéticamente.

### Ejercicio 2 - DirectoryTree

Muestra recursivamente el contenido de un directorio y sus subdirectorios, indicando si cada elemento es un archivo (`F`) o un directorio (`D`), junto con su fecha de modificación.

### Ejercicio 3 - SaveFile

Guarda en un archivo ```.txt``` el árbol de directorios obtenido en el ejercicio anterior.

### Ejercicio 4 - ReadFile

Recibe un archivo ```.txt``` por parámetro y muestra su contenido por consola.

### Ejercicio 5 - SerializeObject

Serializa un objeto en un archivo ```.ser``` y lo deserializa.

## Nivel 2

### Ejercicio 1 - FileProperties

Modifica el ejercicio 3 para obtener la configuración desde un archivo `ConfigProperties`.

El archivo indica:

- El directorio que se debe leer.
- El nombre del archivo ```.txt``` resultante.

## Compilación y ejecución

Los ejercicios se pueden compilar y ejecutar desde la línea de comandos.

1. Clonar el repositorio
2. Situarse en la carpeta:

```text
src/main/java
```

### Compilar

Ejemplo con el ejercicio 1:

```
javac -d out Level_1/Ex1_ListDirectory/ListDirectory.java
```

### Ejecutar

```
java -cp out Level_1.Ex1_ListDirectory.ListDirectory <ruta_del_directorio>
```

El ejercicio 5, debe compilarse con ```*```, ya que utiliza dos clases:
```
javac -d out Level_1/Ex5_SerializeObject/*.java
```