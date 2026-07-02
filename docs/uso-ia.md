# Evidencia de uso de IA

## Prompt 1 - Analisis de flujo

Actua como QA Senior/QA Lead y revisa el reto tecnico de QA Store con Serenity BDD. Propon el diseno de Page Objects, steps y aserciones necesarias para automatizar un flujo donde se filtre por categoria, se agregue un favorito, se abra el detalle, se compren 2 unidades y se valide la confirmacion del pedido.

Resultado aplicado: se mantuvo la estructura existente del proyecto y se agregaron responsabilidades puntuales a `CatalogPage`, `CartPage`, `CheckoutPage` y `ConfirmationPage`. Tambien se crearon `WishlistPage` y `ProductDetailPage` para no concentrar todo el flujo en un solo Page Object.

Resultado rechazado o corregido: se evito usar selectores por texto visible cuando existian atributos `data-test`, y se descartaron esperas fijas. Las validaciones se orientaron a datos de negocio: cantidad, subtotal, producto, metodo de envio y confirmacion.

## Prompt 2 - Revision critica

Actua como revisor senior de automatizacion QA. Revisa los steps y Page Objects del flujo obligatorio. Indica riesgos de flakiness, duplicacion, selectores fragiles o aserciones insuficientes antes de ejecutar `mvn clean verify`.

Resultado aplicado: se reforzaron aserciones intermedias antes de avanzar entre paginas, especialmente al abrir detalle, favoritos, carrito y checkout. Se valido el precio esperado de `StudioPods Ultra`, el subtotal `499.98` y el envio `Gratis`.

Resultado rechazado o corregido: no se agrego un escenario bonus para mantener el alcance controlado y asegurar que los dos escenarios base siguieran pasando junto con el escenario obligatorio.
