@dashboard
Feature: Panel principal

  Background:
    Given el usuario inició sesión

  @smoke
  Scenario: El panel muestra saldos y movimientos recientes
    Then el saldo de "Cuenta Corriente" es "125.450,75"
    And el saldo de "Caja de Ahorro" es "89.320,50"
    And se listan 10 movimientos recientes

  Scenario: Ocultar el saldo de una cuenta
    When el usuario oculta el saldo de "Cuenta Corriente"
    Then el saldo de "Cuenta Corriente" está oculto

  Scenario: Restablecer saldos del simulador
    When el usuario restablece los saldos
    Then se muestra el modal "Restablecer Simulador"
    When el usuario confirma la operación
    Then se muestra el mensaje "Simulador restablecido: Fondos recargados"
    And el saldo de "Cuenta Corriente" es "500.000,00"
