<div align="center">

# 🖩 Calculadora JAVA

**Calculadora de escritorio con interfaz gráfica (Swing) hecha en Java.**

![Java](https://img.shields.io/badge/Java-21%2B-orange)
![Maven](https://img.shields.io/badge/build-Maven-C71A36)
![UI](https://img.shields.io/badge/UI-Swing-blue)
![Licencia](https://img.shields.io/badge/licencia-MIT-green)

</div>

---

## 📸 Captura de la aplicación compilada

<p align="center">
  <img width="300" height="430" alt="image" src="https://github.com/user-attachments/assets/fc0f68fd-bcd2-4dfa-a775-475fd37bb264" />
</p>

> Captura real tomada compilando el proyecto con `javac` y ejecutando la clase `TestCalculadora` — así luce la interfaz al abrirla.

## 📑 Tabla de contenido

- [Descripción](#-descripción)
- [Características](#-características)
- [Tecnologías](#-tecnologías)
- [Requisitos previos](#-requisitos-previos)
- [Instalación y compilación](#-instalación-y-compilación)
- [Uso](#-uso)
- [Estructura del proyecto](#-estructura-del-proyecto)
- [Cómo funciona](#-cómo-funciona)
- [Roadmap](#-roadmap)
- [Contribuir](#-contribuir)
- [Licencia](#-licencia)
- [Autor](#-autor)

## 📖 Descripción

**Calculadora JAVA** es una calculadora de escritorio con interfaz gráfica construida con **Java Swing**, inspirada visualmente en la calculadora de iOS (tema morado con botones de operación en naranja). Permite realizar operaciones aritméticas básicas (suma, resta, multiplicación, división, porcentaje y cambio de signo) evaluando la expresión ingresada mediante un pequeño parser propio, sin dependencias externas.

## ✨ Características

- 🧮 Operaciones básicas: suma, resta, multiplicación, división
- ➕➖ Botón de cambio de signo (`+/-`) y porcentaje (`%`)
- 🧠 **Parser de expresiones propio** (sin librerías externas) que respeta la precedencia de operadores y paréntesis
- 🎨 Interfaz gráfica con **Java Swing**, tema de color personalizado (morado/naranja)
- 🧱 Proyecto gestionado con **Maven**, listo para compilar y ejecutar con un solo comando
- ⚠️ Manejo de errores de expresión (muestra `Error` en pantalla si la operación no es válida)

## 🛠️ Tecnologías

| Categoría | Herramienta |
|---|---|
| Lenguaje | Java 21+ (configurado en el `pom.xml` para Java 24) |
| Interfaz gráfica | Java Swing / AWT (incluidas en el JDK) |
| Gestión de proyecto | Maven (`maven-compiler-plugin`, `exec-maven-plugin`) |

## 📋 Requisitos previos

- [JDK 21 o superior](https://adoptium.net/) (el `pom.xml` apunta a Java 24; ajusta la versión si usas un JDK distinto)
- [Apache Maven](https://maven.apache.org/) 3.8+
- Entorno con soporte gráfico (Windows, macOS o Linux con entorno de escritorio) para visualizar la ventana de Swing

## 🚀 Instalación y compilación

```bash
# 1. Clonar el repositorio
git clone https://github.com/Aldair-Desarrollador-de-Software/Calculadora-JAVA.git
cd Calculadora-JAVA/TestCalculadora

# 2. Compilar el proyecto con Maven
mvn clean compile
```

**Compilación manual sin Maven** (alternativa rápida):

```bash
cd TestCalculadora/src/main/java
javac com/mycompany/testcalculadora/TestCalculadora.java
```

Ambas compilaciones terminan sin advertencias ni errores, generando los archivos `.class` correspondientes dentro de `target/classes` (con Maven) o junto al `.java` (compilación manual).

## ▶️ Uso

**Con Maven (recomendado):**

```bash
mvn exec:java
```

**Compilación manual:**

```bash
java -cp . com.mycompany.testcalculadora.TestCalculadora
```

Al ejecutarse, se abre la ventana de la calculadora (300x430 px) mostrando la pantalla y el teclado numérico, tal como se ve en la captura de arriba. Las operaciones se arman pulsando los botones y se evalúan al presionar `=`.

## 📂 Estructura del proyecto

```text
Calculadora-JAVA/
└── TestCalculadora/
    ├── pom.xml                                  # Configuración de Maven
    └── src/
        └── main/
            └── java/
                └── com/mycompany/testcalculadora/
                    └── TestCalculadora.java      # Interfaz gráfica + lógica de la calculadora
```

## ⚙️ Cómo funciona

| Componente | Descripción |
|---|---|
| `TestCalculadora()` | Construye la ventana, la pantalla (`JTextField`) y la grilla de 20 botones (`GridLayout` 5x4) |
| `actionPerformed()` | Escucha los clics de los botones: acumula la expresión, limpia (`C`), cambia el signo (`+/-`) o evalúa (`=`) |
| `evaluaExpresion()` | Parser recursivo descendente (sin dependencias) que interpreta `+`, `-`, `*`, `/` y paréntesis respetando la precedencia |
| `main()` | Lanza la interfaz en el hilo de eventos de Swing (`SwingUtilities.invokeLater`) |

## 🗺️ Roadmap

- [ ] Botón de retroceso (borrar el último carácter)
- [ ] Historial de operaciones
- [ ] Atajos de teclado para los botones
- [ ] Modo oscuro / claro configurable
- [ ] Empaquetado como `.jar` ejecutable independiente

## 🤝 Contribuir

1. Haz un *fork* del proyecto
2. Crea una rama: `git checkout -b feature/nueva-funcionalidad`
3. Realiza tus cambios y *commit*: `git commit -m "feat: agrega nueva funcionalidad"`
4. Sube la rama: `git push origin feature/nueva-funcionalidad`
5. Abre un *Pull Request*

## 📄 Licencia

Distribuido bajo la licencia **MIT**. Consulta el archivo [LICENSE](LICENSE) para más información.

## 👨‍💻 Autor

**Aldair** – Desarrollador de Software

- GitHub: [@Aldair-Desarrollador-de-Software](https://github.com/Aldair-Desarrollador-de-Software)

---

<div align="center">⭐ Si este proyecto te fue útil, dale una estrella al repositorio ⭐</div>
