# LABORATORIO 2 
## Programación Orientada a Objetos
### Integrantes: Luca Maccioni, Valentino Rimada y Angelo Zoppetti

#### _Aqui se encuentran las instrucciones para compilar el respositorio con todas sus dependencias_: 

1. Deben tener instalado Maven Apache. Para instalarlo correr el siguiente comando: 
    - Para MacOS: 
        ```bash
        brew install maven
        ```
    - Para Linux: 
        ```bash
        sudo apt install maven
        ```

2. Una vez instalado Maven; parado en el directorio principal del repositorio, compilar el archivo con el siguiente comando : 
    
    ```bash
    mvn compile
    ```    
    
3. Luego debemos crear el archivo .jar ejecutable y para eso corremos el siguiente comando:
    
    ```bash
    mvn clean package
    ```

4. Por ultimo, ejecutamos el archivo Main con todas las dependencias ya instaladas que requiere el proyecto con el siguiente comando : 
    - Caso sin NamedEntities:
        ```bash
        java -jar target/feedreader-1.0-SNAPSHOT-jar-with-dependencies.jar
        ```

    - Caso para que imprima las NamedEntities: 
        ```bash
        java -jar target/feedreader-1.0-SNAPSHOT-jar-with-dependencies.jar -ne
        ```
