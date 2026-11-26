Feature: Gestion de tienda y compras en Swag Labs

  @SwagLabs @LoginInvalido @NegativePath
  Scenario Outline: Validar mensajes de error en el inicio de sesion con credenciales invalidas
    Given el usuario esta en la pagina de inicio de sesion
    When inicia sesion con usuario "<username>" y contrasenia "<password>"
    Then visualiza el mensaje de error "<mensaje_error>"

    Examples:
      | username         | password         | mensaje_error                                                             |
      | locked_out_user  | secret_sauce     | Epic sadface: Sorry, this user has been locked out.                       |
      | usuario_invalido | clave_incorrecta | Epic sadface: Username and password do not match any user in this service |
      |                  | secret_sauce     | Epic sadface: Username is required                                        |

  @SwagLabs @CatalogoCarrito @HappyPath
  Scenario: Ordenar productos por precio y gestionar el carrito de compras
    Given el usuario esta en la pagina de inicio de sesion
    And inicia sesion con usuario "standard_user" y contrasenia "secret_sauce"
    When ordena los productos por "Price (low to high)"
    And agrega los productos "Sauce Labs Onesie" y "Sauce Labs Bike Light" al carrito
    And accede al carrito y elimina el producto "Sauce Labs Bike Light"
    Then el contador del carrito muestra "1"
    And el producto "Sauce Labs Onesie" permanece en el carrito

  @SwagLabs @CheckoutCompleto @HappyPath
  Scenario: Completar una compra exitosa en Swag Labs
    Given el usuario esta en la pagina de inicio de sesion
    And inicia sesion con usuario "standard_user" y contrasenia "secret_sauce"
    And agrega el producto "Sauce Labs Backpack" al carrito
    And accede al carrito de compras
    When completa el checkout con nombre "Josue", apellido "Perez" y codigo postal "15001"
    Then visualiza el mensaje de confirmacion "Thank you for your order!"
