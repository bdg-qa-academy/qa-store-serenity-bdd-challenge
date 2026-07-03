Feature: Compra desde catalogo filtrado y favoritos

  Como comprador de QA Store
  Quiero filtrar productos, guardar favoritos y comprar unidades especificas
  Para validar una experiencia completa de descubrimiento y compra

  Scenario: Comprador filtra auriculares, guarda un favorito y compra dos unidades
    Given Carlos ha iniciado sesion en QA Store
    When filtra la categoria "Auriculares"
    And define el rango de precio entre "100" y "300"
    And ordena los resultados por precio de mayor a menor
    Then debe ver 3 productos disponibles
    And el primer resultado debe ser "StudioPods Ultra"

    When agrega "StudioPods Ultra" a favoritos
    And abre su lista de favoritos
    Then debe ver "StudioPods Ultra" en favoritos

    When abre el detalle de "StudioPods Ultra"
    And selecciona 2 unidades del producto
    And agrega el producto al carrito desde el detalle
    And va al carrito
    Then debe ver "StudioPods Ultra" con cantidad 2 en el carrito
    And el subtotal del carrito debe ser "499.98"

    When completa el checkout seleccionando "Recoger en Tienda"
    Then debe ver la confirmacion del pedido
    And la confirmacion debe incluir el producto "StudioPods Ultra"
    And el envio confirmado debe ser "Gratis"

  @bonus
  Scenario: Comprador elimina un producto del carrito antes de pagar
    Given Carlos ha iniciado sesion en QA Store
    When abre el detalle de "StudioPods Ultra"
    And agrega el producto al carrito desde el detalle
    And va al carrito
    Then debe ver "StudioPods Ultra" con cantidad 1 en el carrito

    When elimina "StudioPods Ultra" del carrito
    Then el carrito no debe contener "StudioPods Ultra"
    And el carrito debe quedar vacio
