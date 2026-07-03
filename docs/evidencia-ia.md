# Evidencia de Uso de IA - Reto Técnico 1

## Prompts Usados

### Prompt 1 - Análisis de flujo y Page Objects

**Prompt enviado:**
> Revisa el proyecto Serenity BDD y la aplicación QA Store. Propón los Page Objects y métodos necesarios para automatizar un flujo donde se filtre por categoría, se agregue un favorito, se abra el detalle, se compren 2 unidades y se valide la confirmación.

**Lo que se aceptó:**
- La sugerencia de crear `WishlistPage` y `ProductDetailPage` como páginas nuevas.
- Extender `CatalogPage` con métodos de filtro por categoría, precio y ordenamiento.
- La estructura de `CompraFavoritosStepDefinitions` separada del archivo existente.

**Lo que se rechazó:**
- La IA sugirió usar `Thread.sleep(1000)` para esperar la carga del catálogo filtrado. Se rechazó porque el proyecto prohíbe esperas fijas; se reemplazó por la espera implícita de Serenity basada en visibilidad.
- Propuso usar XPath absoluto para el botón de favoritos. Se rechazó y se sustituyó por un XPath relativo anclado en `data-test='product-card'`.

**Lo que se corrigió:**
- El selector para la cantidad en el carrito fue ajustado de `[data-test='item-qty']` a `[data-test='cart-item-quantity']` tras revisar los atributos reales en la aplicación.

---

### Prompt 2 - Revisión crítica de pasos y Page Objects

**Prompt enviado:**
> Actúa como revisor senior de QA automatizado. Revisa estos steps y Page Objects. Indica riesgos de flakiness, duplicación, selectores frágiles o aserciones insuficientes.

**Lo que se aceptó:**
- Advertencia sobre el riesgo de que `firstProductName_text()` devuelva un elemento incorrecto si el DOM no se actualiza antes de leerlo; se dejó documentado para monitorear.
- Recomendación de agregar la aserción de cantidad (`quantityOf`) en el carrito en lugar de solo verificar que el producto existe.

**Lo que se rechazó:**
- La IA propuso agregar una aserción del precio en el detalle del producto antes de agregar al carrito. Se rechazó porque el precio ya se valida indirectamente a través del subtotal del carrito (`499.98 = 2 × 249.99`).
- Sugirió extraer el método `xpathLiteral` a una clase utilitaria compartida. Se rechazó por ahora para no introducir cambios estructurales que podrían romper los tests existentes.

**Lo que se corrigió:**
- El step `"completa el checkout seleccionando {string}"` originalmente llamaba a `continueToReview()` sin seleccionar el método de envío primero. La revisión detectó el error de orden y se corrigió.

---

## Conclusión

Todo el código generado con apoyo de IA fue revisado, adaptado y ejecutado manualmente con `mvn clean verify` antes de ser entregado. La IA fue útil para acelerar la propuesta inicial de estructura, pero los selectores finales, el orden de los pasos y las aserciones de negocio fueron validados por el estudiante.
---

### Prompt 3 - Diagnóstico y corrección tras primera ejecución fallida

**Prompt enviado:**
> Valida que el reto funcione con `mvn clean verify` sin errores. Analiza los reportes de failsafe y los `data-test` reales de la aplicación publicada, y corrige lo que sea necesario para dejar 0 failures / 0 errors.

**Diagnóstico obtenido (aceptado):**
- El runner base `BusquedaProductosTest` no filtraba features y ejecutaba las dos (`busqueda` + `compra_favoritos`) causando fallos cruzados.
- `LoginPage.clearStoreData()` solo limpiaba `localStorage` sin recargar la página, así el catálogo en memoria retenía productos de escenarios previos (total del carrito aparecía como `$2,599.98` en vez de `$1,299.99`).
- Varios `data-test` en los Page Objects no coincidían con el DOM real de la app:
  - Wishlist en la tarjeta usa `btn-wishlist-toggle`, no `btn-wishlist`.
  - La página de favoritos no tiene `wishlist-page` / `wishlist-item`; los items se renderizan con `UI.productCard` bajo `wishlist-grid`.
  - En el detalle del producto el `input-quantity` es `readonly`; hay que usar los botones `btn-qty-plus` / `btn-qty-minus`.
  - En el carrito la cantidad vive en `input-qty` (atributo `value`), no en `cart-item-quantity`.
  - Las opciones de envío usan `shipping-standard | shipping-express | shipping-pickup`, no un genérico `shipping-option`.

**Lo que se corrigió:**
- `LoginPage.clearStoreData()` ahora limpia `localStorage` + `sessionStorage` y fuerza `navigate().to(URL)` para recargar la app con estado limpio.
- `CatalogPage.wishlistButtonByName` → `btn-wishlist-toggle`. Nuevo `productNameLinkByName` para `openProductDetail` (click directo al `<a data-test='product-name'>` funciona igual desde catálogo o wishlist).
- `WishlistPage` reescrito para usar `wishlist-title` + `wishlist-grid` + `product-card`/`product-name`.
- `ProductDetailPage.selectQuantity(int)` reemplaza el `.type()` por N clics al `btn-qty-plus` (respetando el `readonly` del input).
- `CartPage.quantityOf` lee el atributo `value` de `[data-test='input-qty']`.
- `CheckoutPage.shippingOptionByLabel` busca `<label data-test^='shipping-'>` que contenga el texto visible del método.
- Los runners `BusquedaProductosTest` y `CompraCatalogoFavoritosTest` se aíslan con `FILTER_TAGS_PROPERTY_NAME` (`@busqueda`, `@compra_favoritos`), y los features fueron etiquetados en consecuencia.

**Lo que se rechazó:**
- La IA propuso inicialmente inyectar el valor con `JavascriptExecutor` en el `input-quantity` del detalle. Se rechazó porque no dispara los eventos que el sitio escucha (`onclick` en botones + / −). Se prefirió simular el flujo real del usuario haciendo clic en `btn-qty-plus`.
- También sugirió aislar los runners con `FEATURES_PROPERTY_NAME`. Al probarlo, los dos suites colisionaban y solo un feature se descubría. Se corrigió usando `FILTER_TAGS_PROPERTY_NAME` con tags Gherkin, que es más expresivo y compatible con múltiples suites.

**Resultado final validado manualmente:**
```
mvn clean verify
[INFO]   - Results: 3 tests | 3 passed | 0 failed | 0 errors | 0 compromised | 0 pending | 0 aborted
[INFO] BUILD SUCCESS
```

---

### Prompt 4 - Evidencia visual (capturas del reto nuevo)

**Prompt enviado:**
> El reporte no muestra capturas del flujo nuevo (favoritos, detalle, checkout con pickup). Valida que se estén generando y que sobrevivan a la agregación de Serenity.

**Diagnóstico obtenido (aceptado):**
- Ambos runners compartían el mismo JVM y sobrescribían los `.json` de outcomes de Serenity: cuando el segundo Suite arrancaba, sus escenarios *Skipped* (los que no matcheaban su tag) machacaban los outcomes *Success* del primer runner. Resultado: solo quedaba 1 JSON en `target/site/serenity/`.
- Además, `FILTER_TAGS_PROPERTY_NAME` filtra despues de descubrir; Cucumber igual reporta los no-tageados como *Skipped* y Serenity los serializa.

**Lo que se corrigió:**
- Se volvió a `FEATURES_PROPERTY_NAME` en cada runner (`busqueda_productos.feature` y `compra_catalogo_favoritos.feature`), evitando que un Suite descubra los escenarios del otro.
- En `pom.xml` se configuró `maven-failsafe-plugin` con `<forkCount>1</forkCount>` + `<reuseForks>false</reuseForks>` para que cada runner corra en su propio JVM y no herede la configuración `cucumber.features` del anterior.
- Se conservaron las etiquetas `@busqueda` / `@compra_favoritos` en los features como conveniencia (ejecucion selectiva desde CLI con `-Dcucumber.filter.tags=@compra_favoritos`), aunque ya no se usan para aislar los runners.

**Resultado:**
```
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0 -- BusquedaProductosTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0 -- CompraCatalogoFavoritosTest
[INFO]   - Results: 3 tests | 3 passed | 0 failed | 0 errors
```
Reporte Serenity con capturas por escenario:
- `Comprador encuentra un producto existente` → 15 capturas.
- `Comprador compra un producto existente` → 33 capturas.
- `Comprador filtra auriculares, guarda un favorito y compra dos unidades` → **58 capturas** (filtro, precio, orden, favoritos, detalle con selector +/-, carrito con 2 unidades, checkout pickup, confirmación con envío Gratis).

