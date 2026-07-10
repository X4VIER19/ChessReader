\# Chess Reader — Semantics Analyzer \& Match Replay Engine



!\[Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge\&logo=openjdk\&logoColor=white)

!\[Maven](https://img.shields.io/badge/Apache\_Maven-C71A36?style=for-the-badge\&logo=apache-maven\&logoColor=white)

!\[FlatLaf](https://img.shields.io/badge/UI-FlatLaf\_Dark-0052CC?style=for-the-badge)



\*\*Chess Reader\*\* es un motor de reproducción de partidas de ajedrez e intérprete de archivos de texto estructurados bajo la \*\*Notación Algebraica Estándar (SAN)\*\*. Desarrollado originalmente como un proyecto de análisis avanzado para la asignatura de \*Lenguajes y Autómatas II\*, el software procesa cadenas complejas y las transforma en variaciones de estado sobre una interfaz de usuario asíncrona.



\---



\## ⚙️ Arquitectura Teórica y Funcionalidad



El núcleo del software se comporta como un compilador/intérprete simplificado dividido en fases estrictas:



1\. \*\*Analizador Sintáctico y Tokenizador (`AnalizarPartida`):\*\* Implementa un motor basado en \*\*Expresiones Regulares (Regex)\*\* (`(\[NBRQK]?\[a-h]?\[1-8]?x?\[a-h]\[1-8]\[+#]?|O-O-O|O-O)`) para realizar el filtrado semántico y la tokenización de movimientos válidos de ajedrez, aislando capturas (`x`), jaques (`+`), jaques mate (`#`) y enroques dinámicos.

2\. \*\*Máquina de Estados de Memoria (`EstadoTablero`):\*\* Diseñado bajo un enfoque de instantáneas (\*Deep Copying\*), el sistema captura y almacena colecciones indexadas de matrices multidimensionales ($8 \\times 8$). Esto permite una navegación bidireccional no destructiva en caliente (\*Undo/Redo\* y saltos temporales a estados de inicio/final).

3\. \*\*Controlador Gráfico Desacoplado (`tablero`):\*\* Utiliza un renderizador personalizado de celdas (`DefaultTableCellRenderer`) sobre un componente `JTable` para mapear los tokens lógicos extraídos a caracteres Unicode nativos (`♜`, `♘`, `♙`), gestionando ciclos de refresco automáticos mediante un temporizador asíncrono (`javax.swing.Timer`).



\---



\## 📁 Estructura del Repositorio



```text

Ajedrez/

│

├── pom.xml                 # Definición de dependencias (FlatLaf Core) y ciclo de Maven

│

└── src/

&#x20;   └── main/

&#x20;       ├── java/com/mycompany/ajedrez/

&#x20;       │   ├── Ajedrez.java         # Punto de entrada principal y carga de Look\&Feel

&#x20;       │   ├── AnalizarPartida.java # Motor de Regex y lógica de conversión SAN a coordenadas

&#x20;       │   ├── EstadoTablero.java   # Gestor de persistencia y clonación profunda de estados

&#x20;       │   └── tablero.java         # UI Principal, Event Listeners y renderizador de matriz

&#x20;       │

&#x20;       └── resources/imagenes/      # Assets y recursos gráficos indexados
```

👥 Autores



&#x09;Sergio Xavier Fernandez (X4VIER19) - Desarrollador Principal

