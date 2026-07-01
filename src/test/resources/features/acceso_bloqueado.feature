Feature: Ordenamiento del catalogo filtrado

  Como comprador de QA Store
  Quiero ordenar los resultados de busqueda por precio
  Para encontrar primero los productos mas accesibles o los mas exclusivos

  Scenario: Comprador verifica el primer resultado al ordenar por precio ascendente
    Given Carlos ha iniciado sesion en QA Store
    When filtra la categoria "Auriculares"
    And define el rango de precio entre "100" y "300"
    And ordena los resultados por precio de menor a mayor
    Then debe ver 3 productos disponibles
    And el primer resultado debe ser "SportBuds Extreme"
