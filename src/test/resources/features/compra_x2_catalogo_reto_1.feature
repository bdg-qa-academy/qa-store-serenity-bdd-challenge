Feature: Compra desde catálogo filtrado y favoritos 
 
  Como comprador de QA Store 
  Quiero filtrar productos, guardar favoritos y comprar unidades específicas 
  Para validar una experiencia completa de descubrimiento y compra 
 
  Scenario: Comprador filtra auriculares, guarda un favorito y compra dos unidades 
    Given Carlos ha iniciado sesión en QA Store 
    When filtra la categoría "Auriculares" 
    And define el rango de precio entre "100" y "300" 
    And ordena los resultados por precio de mayor a menor 

    Then debe ver 3 productos disponibles 
    And el primer resultado debe ser "StudioPods Ultra" 
    When agrega "StudioPods Ultra" a favoritos 
    And abre su lista de favoritos 

    Then debe ver "StudioPods Ultra" en favoritos 
    When abre el detalle de "StudioPods Ultra" 
    And selecciona 2 unidades del producto 
    And agrega el producto al carrito 

    Then debe ver "StudioPods Ultra" con cantidad 2 en el carrito 
    And el subtotal del carrito debe ser "499.98" 
    When completa el checkout seleccionando "Recoger en Tienda"
     
    Then debe ver la confirmación del pedido 
    And la confirmación debe incluir "StudioPods Ultra" 
    And el envío confirmado debe ser "Gratis" 
