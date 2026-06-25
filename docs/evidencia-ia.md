# Evidencia de uso responsable de IA

## Objetivo

Se utilizo IA como apoyo para analizar la aplicacion QA Store, proponer una estructura mantenible y revisar riesgos de flakiness. Todo selector y comportamiento incorporado fue contrastado contra la aplicacion publica y se valido mediante la suite Maven.

## Prompt 1 - Analisis del flujo

> Revisa el proyecto Serenity BDD y la aplicacion QA Store. Propone los Page Objects y metodos necesarios para automatizar un flujo donde se filtre por categoria, se agregue un favorito, se abra el detalle, se compren 2 unidades y se valide la confirmacion.

### Revision realizada

- Se acepto separar las responsabilidades nuevas en `WishlistPage` y `ProductDetailPage`.
- Se reutilizaron y extendieron `CatalogPage`, `CartPage`, `CheckoutPage` y `ConfirmationPage`.
- Se corrigio la propuesta inicial para usar los atributos `data-test` reales observados en la aplicacion.
- Se rechazo usar Selenium directamente en los Step Definitions.

## Prompt 2 - Revision critica de automatizacion

> Actua como revisor senior de QA automatizado. Revisa los steps y Page Objects. Indica riesgos de flakiness, duplicacion, selectores fragiles o aserciones insuficientes.

### Revision realizada

- Se acepto validar datos de negocio: cantidad de resultados, primer producto, cantidad comprada, subtotal, metodo de envio, costo de envio y producto confirmado.
- Se reemplazaron selectores dependientes de posicion por relaciones contextuales entre la tarjeta y el nombre del producto.
- Se rechazo introducir `Thread.sleep()` o XPath absolutos.
- Se mantuvieron las aserciones fuera de los Page Objects.

## Prompt 3 - Diseno del escenario BDD

> Revisa el escenario de compra y ajustalo para que describa intencion de negocio sin exponer detalles tecnicos de la interfaz.

### Revision realizada

- Se mantuvo el escenario como una historia completa de descubrimiento y compra.
- Se evito describir clics, IDs o selectores en Gherkin.
- Se agrego la validacion explicita de las dos unidades en la confirmacion para fortalecer la trazabilidad del pedido.

## Verificacion humana

La propuesta fue adaptada al codigo base, revisada contra `CLAUDE.md` y ejecutada con:

```powershell
mvn clean verify
```

El reporte Serenity generado queda disponible en `target/site/serenity/index.html`.
