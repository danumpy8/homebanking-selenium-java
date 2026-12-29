@services
Feature: Pago de servicios

  Background:
    Given el usuario inició sesión
    And el usuario navega a "Pago de Servicios"

  Scenario Outline: Al elegir un servicio se sugiere el monto - <servicio>
    When el usuario selecciona el servicio "<servicio>"
    Then se muestra el detalle del servicio "<servicio>" de "<empresa>" con monto sugerido "<monto>"

    Examples:
      | servicio     | empresa  | monto |
      | Electricidad | Edenor   | 8500  |
      | Gas Natural  | MetroGAS | 4200  |
      | Internet     | Fibertel | 12000 |

  @smoke
  Scenario: Pagar un servicio y descargar el comprobante
    When el usuario paga el servicio "Electricidad" desde "Cuenta Corriente"
    Then se muestra el mensaje "¡Pago Finalizado!"
    And se muestra la confirmación del pago
    And el usuario puede descargar el comprobante "Comprobante_Pago_Electricidad"

  Scenario: Pago rechazado por saldo insuficiente
    When el usuario paga el servicio "Agua" desde "Caja de Ahorro" por "999999"
    Then se muestra el error de pago "Saldo insuficiente"
