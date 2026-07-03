# Evidencia de uso responsable de IA - Reto Técnico 1

## Contexto

Se utilizó asistencia de IA para analizar el documento del reto, revisar la arquitectura base del proyecto Serenity BDD y proponer una extensión mantenible para el flujo obligatorio de QA Store: catálogo, filtros, favoritos, detalle de producto, cantidad, carrito, checkout y confirmación.

La implementación fue revisada contra la estructura existente `Feature -> Step Definitions -> Page Objects -> Serenity Report`, manteniendo los escenarios base y priorizando selectores `data-test`.

## Prompt 1 - Análisis del flujo

```text
Revisa el proyecto Serenity BDD y la aplicación QA Store. Propón los Page Objects y métodos necesarios para automatizar un flujo donde se filtre por categoría, se agregue un favorito, se abra el detalle, se compren 2 unidades y se valide la confirmación.
```

### Resultado aplicado

Se aceptó crear/extender los Page Objects `CatalogPage`, `WishlistPage`, `ProductDetailPage`, `CartPage`, `CheckoutPage` y `ConfirmationPage`, ya que el flujo obligatorio toca módulos diferentes de la aplicación. También se aceptó mantener las aserciones en los Step Definitions para conservar Page Objects enfocados en interacción y lectura de estado.

### Resultado rechazado

Se rechazó el uso de XPath absolutos, esperas fijas con `Thread.sleep()` y validaciones débiles basadas únicamente en navegación. También se descartó agregar dependencias nuevas porque el stack base ya cubre Serenity BDD, Cucumber, JUnit Platform, Maven y AssertJ.

### Correcciones realizadas

Se ajustaron los selectores para usar `data-test` cuando existe un atributo estable. Para relaciones entre tarjeta-producto-botón se usó XPath relativo y contextual, evitando dependencia de posición visual. El filtro de categoría convierte el texto de negocio a slug para reutilizar el selector `checkbox-cat-auriculares`.

## Prompt 2 - Diseño de Gherkin

```text
Con base en CLAUDE.md, revisa este escenario Gherkin y sugiéreme mejoras para que sea claro, mantenible y orientado a negocio sin volverlo demasiado técnico.
```

### Resultado aplicado

Se conservó el escenario obligatorio con lenguaje de negocio, manteniendo la intención funcional indicada por el reto: filtrar auriculares, limitar rango de precio, ordenar por precio descendente, agregar favorito, comprar dos unidades y validar confirmación.

### Resultado rechazado

Se rechazaron pasos demasiado técnicos como “hago clic en el checkbox”, “selecciono el combo” o “presiono el botón de checkout”, porque no aportan valor de negocio y hacen que el feature sea más frágil ante cambios menores de UI.

### Correcciones realizadas

Se agregaron Step Definitions compatibles con tildes y sin tildes para no romper los escenarios base del repositorio. También se mantuvieron los dos escenarios existentes de búsqueda y compra para evitar regresión.

## Prompt 3 - Revisión crítica

```text
Actúa como revisor senior de QA automatizado. Revisa estos steps y Page Objects. Indica riesgos de flakiness, duplicación, selectores frágiles o aserciones insuficientes.
```

### Resultado aplicado

Se reforzaron validaciones de negocio: cantidad de productos filtrados, primer resultado esperado, producto en favoritos, cantidad en carrito, subtotal, método/costo de envío en revisión y costo de envío en confirmación.

### Resultado rechazado

Se rechazó validar únicamente que la página cargue, porque el reto pide comprobar datos reales de negocio. También se evitó depender de localhost, manteniendo la URL pública por defecto de QA Store.

### Correcciones realizadas

Se encapsularon nuevas acciones en Page Objects y se dejaron las aserciones en los Step Definitions. El flujo de checkout selecciona explícitamente `Recoger en Tienda` y valida `Gratis` antes y después de confirmar el pedido.
