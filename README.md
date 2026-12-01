# Proyecto de Automatización Móvil - Credibanco

## 1. Descripción del proyecto

Framework de automatización de pruebas móviles desarrollado como solución al reto técnico de Credibanco.

El proyecto permite validar funcionalidades de la aplicación Android Sauce Labs My Demo App, mediante pruebas automatizadas utilizando Appium, Java, Selenium WebDriver y TestNG.

Se implementa el patrón de diseño Page Object Model (POM), con el objetivo de mantener una estructura organizada, reutilizable y fácil de mantener.

## 2. Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| Java 21 | Lenguaje de programación |
| Appium 2 | Automatización móvil |
| UiAutomator2 | Driver de Android |
| Selenium WebDriver | Interacción con elementos |
| Maven | Gestión de dependencias y ejecución |
| TestNG | Organización y ejecución de pruebas |
| IntelliJ IDEA | Entorno de desarrollo |
| Android Emulator | Dispositivo de pruebas |

## 3. Requisitos previos

Para ejecutar el proyecto se requiere:

- Java JDK 21.
- Maven 3.9 o superior.
- Node.js y npm.
- Appium 2.
- Driver UiAutomator2.
- Android Studio.
- Android SDK y Android Emulator.
- Variables de entorno Android SDK configuradas.
- Git.

## 4. Descargar la aplicación APK

La aplicación utilizada para las pruebas es Sauce Labs My Demo App, versión 2.3.0.

Descargar desde el repositorio oficial:

https://github.com/saucelabs/my-demo-app-android/releases/tag/2.3.0

Descargar el archivo `mda-2.3.0-27.apk`.

Una vez descargado, abrir una terminal en la ubicación del archivo y ejecutar:

```bash
adb install mda-2.3.0-27.apk
```

Verificar que la aplicación esté instalada:

```bash
adb shell pm list packages | grep saucelabs
```

**Nota:** El APK no se incluye en este repositorio. Cada usuario debe descargarlo desde el enlace oficial.

## 5. Instalación y configuración de Appium

Instalar Appium:

```bash
npm install -g appium
```

Instalar el driver UiAutomator2:

```bash
appium driver install uiautomator2
```

Verificar la instalación:

```bash
appium --version
appium driver list --installed
```

## 6. Configuración del emulador Android

1. Abrir Android Studio.
2. Ingresar a Device Manager.
3. Crear o iniciar un emulador Android.
4. Esperar a que el dispositivo termine de iniciar.
5. Verificar la conexión:

```bash
adb devices
```

El dispositivo debe aparecer como conectado, por ejemplo:

```text
emulator-5554    device
```

## 7. Levantar el servidor Appium

Abrir una terminal y ejecutar:

```bash
appium
```

El servidor quedará disponible en:

```text
http://127.0.0.1:4723
```

Mantener esta terminal abierta durante la ejecución de las pruebas.

## 8. Descargar el proyecto

Clonar el repositorio:

```bash
git clone URL_DEL_REPOSITORIO
```

Ingresar a la carpeta:

```bash
cd Credibanco-Appium
```

Descargar las dependencias:

```bash
mvn clean install
```

## 9. Ejecutar los casos de prueba

Para ejecutar la suite:

```bash
mvn test
```

Para ejecutar un caso específico:

```bash
mvn test -Dtest=ProductsTest#shouldDisplayProductsCatalog
```

Los resultados de ejecución se generan en:

```text
target/surefire-reports
```

## 10. Casos de prueba automatizados

| ID | Escenario | Validación |
|---|---|---|
| CP01 | Visualización del catálogo | Verifica que el catálogo de productos se muestre correctamente. |
| CP02 | Detalle del producto | Verifica que se visualice el detalle del producto seleccionado. |
| CP03 | Carrito de compras | Verifica que se agregue un producto con cantidad de dos unidades. |
| CP04 | Formulario de envío | Verifica la navegación al formulario de información de envío. |
| CP05 | Proceso de compra | Verifica el diligenciamiento de envío y pago, revisión, confirmación y regreso al catálogo. |

## 11. Estructura del proyecto

```text
Credibanco-Appium/
│
├── src/
│   └── test/
│       └── java/
│           └── com/
│               └── credibanco/
│                   ├── config/
│                   │   └── DriverManager.java
│                   │
│                   ├── pages/
│                   │   ├── ProductsPage.java
│                   │   ├── ProductDetailsPage.java
│                   │   ├── CartPage.java
│                   │   ├── CheckoutPage.java
│                   │   └── PaymentPage.java
│                   │
│                   └── tests/
│                       └── ProductsTest.java
│
├── pom.xml
├── README.md
└── .gitignore
```

## 12. Evidencias de ejecución

Las evidencias del proyecto incluyen:

- Resultados de ejecución de Maven y TestNG.
- Reportes de pruebas.
- Capturas de los escenarios automatizados.
- Video demostrativo de la ejecución en el emulador Android.

Los archivos de evidencia se organizarán en una carpeta del repositorio.

## 13. Decisiones y mejoras

### Decisiones técnicas

- Se utilizó Java y Appium para automatizar la aplicación Android.
- Se implementó Page Object Model para separar las pantallas de la lógica de pruebas.
- Se utilizó TestNG para organizar los escenarios.
- Se utilizaron localizadores por identificador de recurso.
- Se implementaron esperas explícitas para mejorar la sincronización.

### Supuestos

- Se utiliza Sauce Labs My Demo App versión 2.3.0.
- La ejecución se realiza sobre un emulador Android compatible con UiAutomator2.
- Los datos del proceso de compra son datos ficticios de prueba.
- Appium debe estar activo antes de ejecutar la suite.

### Problemas encontrados y soluciones

- Elementos fuera del área visible: se implementó desplazamiento mediante UiScrollable.
- Teclado virtual activo: se incorporó el cierre del teclado después de ingresar información.
- Dificultad para localizar elementos: se inspeccionó la jerarquía XML de Android.
- Sincronización entre pantallas: se utilizaron WebDriverWait y ExpectedConditions.
- Selección del checkbox: se validó su estado antes de interactuar.

### Mejoras futuras

- Incorporar ejecución paralela en múltiples emuladores.
- Generar reportes HTML con evidencias gráficas.
- Implementar capturas automáticas cuando una prueba falle.
- Integrar el proyecto con un pipeline CI/CD.
- Externalizar los datos de prueba.
- Ampliar la cobertura con escenarios negativos.

## 14. Autor David Steven Bernal Gama

Proyecto desarrollado como solución al reto técnico de automatización móvil para Credibanco.