@virtual-cards
Feature: Tarjetas virtuales

  Background:
    Given el usuario inició sesión
    And el usuario navega a "Tarjeta Virtual"

  Scenario: Sin tarjetas se muestra el estado vacío
    Then no hay tarjetas virtuales

  @smoke
  Scenario: Generar una tarjeta virtual
    When el usuario genera una tarjeta virtual para "Caja de Ahorro"
    Then se muestra el mensaje "Tarjeta virtual generada exitosamente"
    And se muestra una tarjeta vinculada a "5678"

  Scenario: Eliminar una tarjeta virtual
    When el usuario genera una tarjeta virtual para "Cuenta Corriente"
    And el usuario elimina la primera tarjeta
    Then se muestra el modal "Baja de Tarjeta Virtual"
    When el usuario confirma la operación
    Then se muestra el mensaje "Tarjeta virtual eliminada exitosamente"
    And no hay tarjetas virtuales

  Scenario: Con todas las cuentas vinculadas no se pueden generar más tarjetas
    When el usuario genera una tarjeta virtual para "Cuenta Corriente"
    And el usuario genera una tarjeta virtual para "Caja de Ahorro"
    Then se listan 2 tarjetas virtuales
    And no se permite generar otra tarjeta
