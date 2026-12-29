@loans
Feature: Préstamos personales

  Background:
    Given el usuario inició sesión
    And el usuario navega a "Préstamos"

  @smoke
  Scenario: Solicitar un préstamo
    When el usuario solicita un préstamo de "12345" en "12" cuotas acreditado en "Cuenta Corriente"
    Then se muestra el modal "Confirmar Préstamo"
    When el usuario confirma la operación
    Then se muestra el mensaje "Préstamo acreditado exitosamente"
    And se lista un préstamo activo de "12.345,00"

  Scenario Outline: Gestionar un préstamo activo - <accion>
    When el usuario solicita un préstamo de "12345" en "12" cuotas acreditado en "Cuenta Corriente"
    And el usuario confirma la operación
    And el usuario elige "<accion>" en el préstamo de "12.345,00"
    Then se muestra el modal "<modal>"
    When el usuario confirma la operación
    Then se muestra el mensaje "<mensaje>"
    And ya no se lista el préstamo de "12.345,00"

    Examples:
      | accion      | modal                 | mensaje                                 |
      | Desistir    | Desistir del Préstamo | Has desistido del préstamo exitosamente |
      | Pagar Total | Cancelar Préstamo     | Préstamo cancelado exitosamente         |

  Scenario Outline: Monto fuera de rango es rechazado por el formulario (<monto>)
    When el usuario solicita un préstamo de "<monto>" en "6" cuotas acreditado en "Caja de Ahorro"
    Then el monto del préstamo es inválido

    Examples:
      | monto  |
      | 999    |
      | 600000 |
