Feature: Busqueda de productos en catalogo

  Como comprador de QA Store
  Quiero buscar productos por nombre
  Para encontrar rapidamente el producto que deseo comprar

  @busqueda
  Scenario: Comprador encuentra un producto existente
    Given Carlos ha iniciado sesion en QA Store
    When busca el producto "UltraBook Pro X1"
    Then debe ver un unico resultado para "UltraBook Pro X1"
    And debe visualizar el precio "1,299.99"

  @busqueda
  Scenario: Comprador compra un producto existente
    Given Carlos ha iniciado sesion en QA Store
    When busca el producto "UltraBook Pro X1"
    And agrega el producto "UltraBook Pro X1" al carrito
    Then debe ver el producto "UltraBook Pro X1" en el carrito
    When completa la compra con datos de envio validos
    Then debe ver la confirmacion del pedido
    And la confirmacion debe incluir el producto "UltraBook Pro X1"
