📚 Punto de Venta (POS) - Librería Universitaria
Este es el proyecto del Módulo de Ventas para nuestra librería. El código fue refactorizado para hacerlo más limpio, ordenado y seguro, aplicando buenas prácticas de programación y pruebas automáticas.

Tecnologías usadas:

Java 17

Spring Boot (Para el backend)

Maven (Para manejar las dependencias)

Base de datos H2 en memoria (Para pruebas rápidas)

🛠️ ¿Qué se necesita para ejecutarlo?
Solo necesitas tener instalado:

Java 17 (o superior).

Visual Studio Code (con las extensiones de Java y Spring Boot instaladas).

🚀 ¿Cómo arrancar el programa? 
Abrir Visual Studio Code.

Dirigete a Archivo > Abrir Carpeta y seleccione la carpeta principal del proyecto (ADA6CS).

Abre la terminal integrada de VS Code (puedes usar el comando Ctrl + ñ o ir al menú superior Terminal > Nueva Terminal).

Asegúrate de estar en la carpeta correcta y escribe este comando para arrancar:

bash
mvn spring-boot:run
¡Listo! Aparecera un montón de texto en la terminal. La parte importante será cuando aparezca un mensaje que dice Started PuntoVentaApplication y Tomcat started on port 8080, significa que el programa ya está corriendo.

(Nota: Actualmente el proyecto está configurado para usar una base de datos en memoria, así que no se necesita configurar contraseñas ni internet para que arranque y funcione).

🧪 ¿Cómo probar que el código funciona? (Pruebas Unitarias)
Para comprobar que no fallo nada al refactorizar y que las reglas del negocio (como no vender si no hay stock) funcionan perfectamente:

En la misma terminal, presiona Ctrl + C para detener el servidor (si lo tenías ejecutando).

Escribe este comando:

bash
mvn test
Verás que las pruebas estarán en verde, confirmando que todo está correcto.

📂 ¿Cómo está organizado el código?
Todo el código está dentro de src/main/java/libreria/puntoventa/:

📁 dominio/: Aquí están las clases principales (Producto, Venta, etc.). Tienen la lógica para calcular totales y descontar stock.

📁 excepciones/: Los errores personalizados (ej. cuando no hay stock).

📁 repositorio/: Los archivos que conectan con la base de datos.

📁 servicio/: El "cerebro" del programa. Aquí se procesan las ventas y se asegura de que todo se guarde correctamente.

📄 PuntoVentaApplication.java: El archivo principal que enciende todo el sistema.

(Las pruebas automáticas están en src/test/java/libreria/puntoventa/servicio/).

Desarrollado por:

Darío Emmanuel Millan Pavon

Henry Javier Llama Dzib

Juan Pablo Cime Chim

