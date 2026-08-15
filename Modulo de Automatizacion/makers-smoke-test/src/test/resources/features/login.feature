Feature: Inicio de sesión en SauceDemo
  Como usuario de SauceDemo
  Quiero poder iniciar sesión en la aplicación
  Para poder acceder a los productos disponibles

  Scenario: Login exitoso con credenciales válidas
    Given el usuario entra en la página de login de SauceDemo
    When ingresa el usuario "standard_user" y la contraseña "secret_sauce"
    And da clic en el botón de iniciar sesión
    Then el usuario debería ver la página de productos

  Scenario: Login fallido con contraseña incorrecta
    Given el usuario entra en la página de login de SauceDemo
    When ingresa el usuario "standard_user" y la contraseña "clave_falsa"
    And da clic en el botón de iniciar sesión
    Then debería ver un mensaje de error indicando que las credenciales son incorrectas

  Scenario: Validación de campos obligatorios vacíos
    Given el usuario entra en la página de login de SauceDemo
    When da clic en el botón de iniciar sesión sin ingresar usuario ni contraseña
    Then debería ver un mensaje de error indicando que el usuario es obligatorio