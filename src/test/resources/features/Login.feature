Feature: Login de Usuario en SauceDemo
  Como usuario de la aplicación SauceDemo
  Quiero poder iniciar sesión
  Para acceder a la tienda online

  Scenario: Login exitoso con credenciales válidas
    Given el usuario está en la página de login de SauceDemo
    When ingresa usuario "standard_user" y contraseña "secret_sauce"
    Then se muestra la página de productos
    And aparece el título "Products"

  Scenario: Login fallido con credenciales inválidas
    Given el usuario está en la página de login de SauceDemo
    When ingresa usuario "usuario_invalido" y contraseña "password_incorrecto"
    Then se muestra un mensaje de error
    And el usuario permanece en la página de login
