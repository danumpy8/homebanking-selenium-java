@client-data
Feature: Datos del cliente

  @smoke
  Scenario: Se muestran los datos personales y productos del cliente
    Given el usuario inició sesión
    When el usuario navega a "Mis Datos"
    Then se muestran los datos personales:
      | Nombre    | Juan Pérez                           |
      | DNI       | 12.345.678                           |
      | Email     | juan.perez@email.com                 |
      | Teléfono  | +54 11 1234-5678                     |
      | Dirección | Av. Corrientes 1234, CABA, Argentina |
    And se listan 3 cuentas y 3 tarjetas
