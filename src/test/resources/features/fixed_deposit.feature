@fixed-deposit
Feature: Plazos fijos

  Background:
    Given el usuario inició sesión
    And el usuario navega a "Plazos Fijos"

  Scenario Outline: Simulación de intereses a <dias> días
    When el usuario simula un plazo fijo de "<monto>" a "<dias>" días
    Then el interés estimado es "<interes>" y el total al vencimiento "<total>"

    Examples:
      | monto  | dias | interes   | total      |
      | 10000  | 30   | 287,67    | 10.287,67  |
      | 100000 | 360  | 49.315,07 | 149.315,07 |

  @smoke
  Scenario: Constituir un plazo fijo
    When el usuario constituye un plazo fijo desde "Cuenta Corriente" por "5432" a "90" días
    Then se muestra el modal "Confirmar Plazo Fijo"
    When el usuario confirma la operación
    Then se muestra el mensaje "Plazo fijo creado exitosamente"
    And se lista un plazo fijo activo de "5.432,00"

  Scenario: Cancelar un plazo fijo activo
    When el usuario constituye un plazo fijo desde "Cuenta Corriente" por "5432" a "30" días
    And el usuario confirma la operación
    And el usuario cancela el plazo fijo de "5.432,00"
    And el usuario confirma la operación
    Then se muestra el mensaje "Plazo fijo cancelado exitosamente"
    And ya no se lista el plazo fijo de "5.432,00"

  Scenario: Saldo insuficiente
    When el usuario constituye un plazo fijo desde "Caja de Ahorro" por "1000000" a "30" días
    And el usuario confirma la operación
    Then se muestra el error de plazo fijo "Saldo insuficiente en la cuenta origen"

  Scenario: Monto menor al mínimo es rechazado por el formulario
    When el usuario constituye un plazo fijo desde "Cuenta Corriente" por "500" a "30" días
    Then el monto del plazo fijo es inválido
