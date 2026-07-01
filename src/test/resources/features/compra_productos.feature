Feature: Compra desde catálogo filtrado y favoritos
 
  Como comprador de QA Store
  Quiero filtrar productos, guardar favoritos y comprar unidades especificas
  Para validar una experiencia completa de descubrimiento y compra
 
  Scenario: Comprador filtra auriculares, guarda un favorito y compra dos unidades
    Given Carlos ha iniciado sesion en QA Store
    When filtra por categoría "Auriculares"
    And define el rango de precio entre "100" y "300"
    And ordena los resultados por "Precio: Mayor a Menor"
    Then debe ver 3 productos disponibles
    And el primer resultado debe ser "StudioPods Ultra"
    When agrega "StudioPods Ultra" a favoritos
    And abre su lista de favoritos
    Then debe ver "StudioPods Ultra" en favoritos
    When abre el detalle de "StudioPods Ultra"
    And selecciona la cantidad "2" unidades del producto
    And agrega el producto al carrito
    Then debe ver "StudioPods Ultra" con cantidad "2" en el carrito
    And el subtotal del carrito debe ser "499.98"
    When completa el checkout seleccionado "Recoger en Tienda"
    Then debe ver la confirmación del pedido
    And la confirmacion debe incluir "StudioPods Ultra" con cantidad "2"
    And el envío confirmado debe ser "Gratis"
 
 