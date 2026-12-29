@login
Feature: Inicio de sesión
  Como cliente del banco
  Quiero ingresar a mi home banking
  Para operar con mis cuentas

  Background:
    Given el usuario está en la página de login

  @smoke
  Scenario: Login exitoso con credenciales válidas
    When el usuario ingresa con las credenciales válidas
    Then el usuario accede al home banking como "Juan Pérez"

  Scenario Outline: Login fallido - <caso>
    When el usuario ingresa con usuario "<usuario>" y contraseña "<clave>"
    Then se muestra el error de login "<mensaje>"

    Examples:
      | caso                 | usuario   | clave  | mensaje                                                          |
      | contraseña inválida  | wrong     | wrong  | Usuario o contraseña incorrectos. Intentos restantes: 2          |
      | usuario inexistente  | noexiste  | 123456 | Usuario o contraseña incorrectos                                 |
      | cuenta bloqueada     | locked    | locked | Tu cuenta ha sido bloqueada temporalmente. Contacta con soporte. |

  Scenario: La cuenta se bloquea tras 3 intentos fallidos
    When el usuario ingresa 3 veces con usuario "wrong" y contraseña "wrong"
    Then se muestra el error de login "Demasiados intentos fallidos. Tu cuenta ha sido bloqueada."

  Scenario: "Recordarme" mantiene la sesión al recargar la página
    When el usuario ingresa con las credenciales válidas recordando la sesión
    And el usuario recarga la página
    Then el usuario accede al home banking como "Juan Pérez"

  Scenario: Sin "Recordarme" la sesión no se mantiene al recargar
    When el usuario ingresa con las credenciales válidas
    And el usuario accede al home banking como "Juan Pérez"
    And el usuario recarga la página
    Then se muestra la página de login

  @smoke
  Scenario: Cerrar sesión
    When el usuario ingresa con las credenciales válidas
    And el usuario cierra sesión
    Then se muestra el mensaje "Sesión cerrada correctamente"
    And se muestra la página de login
