# Automatización de Pruebas Web - Swag Labs

Este proyecto contiene la automatización de pruebas web para la tienda de pruebas **Swag Labs**, desarrollada con Java 17, Maven, Selenium WebDriver, Serenity BDD (patrón Screenplay) y Cucumber.

Sitio bajo prueba: [Swag Labs](https://www.saucedemo.com/)

## Configuración Base

| Parámetro | Valor |
| --- | --- |
| URL | `https://www.saucedemo.com/` |
| Java | 17 |
| Framework | Serenity BDD 4.0.3 + Cucumber + Selenium WebDriver + JUnit 4 |
| Navegador | Google Chrome |

## Estructura del Proyecto

```text
Ejercicio-Automatizacion-Web/
├── pom.xml
├── images/
└── src/
    ├── main/java/org/example/
    │   ├── Pages/
    │   │   ├── CartPage.java
    │   │   ├── CheckoutPage.java
    │   │   ├── InventoryPage.java
    │   │   └── LoginPage.java
    │   ├── Questions/
    │   │   ├── CartBadgeCount.java
    │   │   ├── CartHasProduct.java
    │   │   ├── CheckoutCompleteMessage.java
    │   │   └── LoginErrorMessage.java
    │   ├── Tasks/
    │   │   ├── AddProductToCart.java
    │   │   ├── CompleteCheckout.java
    │   │   ├── Login.java
    │   │   ├── NavigateToLogin.java
    │   │   ├── OpenCart.java
    │   │   ├── RemoveProductFromCart.java
    │   │   └── SortProducts.java
    │   └── Utils/
    │       ├── Parameters.java
    │       ├── PreAndProsCondition.java
    │       └── ScreenShot.java
    └── test/
        ├── java/org/example/
        │   ├── RunnerTest.java
        │   └── StepDefinitions/
        │       ├── ParameterDefinition.java
        │       └── TiendaSwagLabsStepDefinition.java
        └── resources/
            ├── serenity.conf
            └── features/
                └── tienda_swaglabs.feature
```

## Ejecución de Pruebas

Las pruebas se pueden ejecutar desde IntelliJ IDEA mediante `RunnerTest` (`src/test/java/org/example/RunnerTest.java`). Para generar el reporte de Serenity:

```bash
mvn serenity:aggregate
```

El reporte HTML se genera en: `target/site/serenity/index.html` y las capturas por paso en la carpeta `evidencias/`.

## Reporte Serenity

### Resumen General

![Reporte Serenity 100%](./images/resultados_automatizacion_web.png)

### Resultados de Pruebas

![Lista de resultados de pruebas](./images/resultados%20del%20test.png)

### Cobertura del Feature (`tienda_swaglabs.feature`)

![Cobertura del feature](./images/feature_grestion_de_tienda_y_compras.png)

## Detalle de Escenarios

### CP01 - Validar mensajes de error en el inicio de sesión con credenciales inválidas (Negativo - Scenario Outline)

| Campo | Valor |
| --- | --- |
| Tags | `@SwagLabs @LoginInvalido @NegativePath` |
| Ejemplos probados | `locked_out_user`, `usuario_invalido` y campo de usuario vacío |
| Validaciones | Se muestra el mensaje de error correspondiente para cada caso en `[data-test='error']` |

![Escenario 1 - Login inválido](./images/evidencias%20scenario%201.png)

### CP02 - Ordenar productos por precio y gestionar el carrito de compras (Positivo)

| Campo | Valor |
| --- | --- |
| Tags | `@SwagLabs @CatalogoCarrito @HappyPath` |
| Flujo | Login con `standard_user`, ordenar por `Price (low to high)`, agregar `Sauce Labs Onesie` y `Sauce Labs Bike Light`, eliminar `Sauce Labs Bike Light` en el carrito |
| Validaciones | El contador del carrito muestra `1` y `Sauce Labs Onesie` permanece visible en el carrito |

![Escenario 2 - Ordenamiento y carrito](./images/evidencias%20scenario%202.png)

### CP03 - Completar una compra exitosa en Swag Labs (Positivo)

| Campo | Valor |
| --- | --- |
| Tags | `@SwagLabs @CheckoutCompleto @HappyPath` |
| Flujo | Login con `standard_user`, agregar `Sauce Labs Backpack`, abrir carrito y completar checkout (`Josue`, `Perez`, `15001`) |
| Validaciones | Se muestra el mensaje de confirmación `Thank you for your order!` |

![Escenario 3 - Checkout completo](./images/evidencias%20scenario%203.png)
