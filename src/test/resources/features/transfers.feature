@transfers
Feature: Transferencias

  Background:
    Given el usuario inició sesión
    And el usuario navega a "Transferencias"

  @smoke
  Scenario: Transferencia exitosa entre cuentas propias
    When el usuario completa una transferencia "Entre mis cuentas" desde "Cuenta Corriente" hacia "Caja de Ahorro" por "1500"
    Then se muestra el modal "Confirmar Transferencia"
    And el resumen de confirmación incluye "Caja de Ahorro **** **** **** 5678"
    When el usuario confirma la operación
    Then se muestra el mensaje "Transferencia realizada exitosamente"

  Scenario: Transferencia exitosa a terceros
    When el usuario completa una transferencia "A terceros" desde "Caja de Ahorro" hacia "0170009999888877776666" por "2500"
    And el usuario confirma la operación
    Then se muestra el mensaje "Transferencia realizada exitosamente"

  Scenario: No se permite transferir a la misma cuenta
    When el usuario completa una transferencia "Entre mis cuentas" desde "Cuenta Corriente" hacia "Cuenta Corriente" por "100"
    Then se muestra el error de transferencia "La cuenta origen y destino no pueden ser la misma"

  Scenario Outline: Transferencia rechazada - <caso>
    When el usuario completa una transferencia "A terceros" desde "Cuenta Corriente" hacia "<destino>" por "<monto>"
    And el usuario confirma la operación
    Then se muestra el error de transferencia "<mensaje>"

    Examples:
      | caso                | destino                | monto | mensaje                                                       |
      | CBU inválido        | 12345                  | 100   | CBU o Alias de destino no válido                              |
      | cuenta inexistente  | 0000000000000000000000 | 100   | La cuenta destino no existe o no puede recibir transferencias |
      | supera monto máximo | 0170009999888877776666 | 60000 | El monto máximo por transferencia es $50.000                  |

  Scenario: Cancelar la transferencia en la confirmación
    When el usuario completa una transferencia "Entre mis cuentas" desde "Cuenta Corriente" hacia "Caja de Ahorro" por "1500"
    And el usuario cancela la operación
    Then el modal de confirmación se cierra
