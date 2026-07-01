# Evidencia de Uso Responsable de IA

**Estudiante:** Aylinne Recinos  
**Reto:** QA Store — Serenity BDD Challenge  
**Fecha:** 2026-07-01

---

## Prompt 1 — Análisis de flujo y Page Objects

**Prompt enviado:**
> Revisa el proyecto Serenity BDD y la aplicación QA Store en https://bdg-tech.github.io/qa-store/.
> Propón los Page Objects y métodos necesarios para automatizar un flujo donde se filtre
> por categoría Auriculares con precio entre 100 y 300, se ordene por precio descendente,
> se agregue StudioPods Ultra a favoritos, se abra el detalle, se seleccionen 2 unidades,
> se compre con método Recoger en Tienda y se valide la confirmación.

**Respuesta recibida:**
La IA propuso los Page Objects `WishlistPage`, `ProductDetailPage` y métodos adicionales en
`CatalogPage`, `CartPage`, `CheckoutPage` y `ConfirmationPage`. Para los selectores sugirió
usar atributos `data-test` obtenidos leyendo el HTML fuente de la aplicación en GitHub.

**Lo que se aceptó:**
- La estructura general de Page Objects separados por responsabilidad.
- Los atributos `data-test` identificados al consultar el repositorio `bdg-tech/qa-store` directamente.
- El patrón `findAll(PRODUCT_CARDS).get(0).findElement(...)` para obtener el primer resultado.
- El uso de `switch` expression de Java 17 en `selectShipping()` para mapear método → selector.

**Lo que se rechazó o ajustó:**
- La IA inicialmente sugirió usar XPath posicional `(//div[@data-test='product-card'])[1]`
  para obtener el primer producto; se reemplazó por `findAll().get(0)` para no depender
  de índices XPath explícitos según las reglas del CLAUDE.md.
- Se descartó un helper `waitForResultsToUpdate()` con `Thread.sleep` propuesto como
  fallback; en cambio se confía en los mecanismos de espera de Serenity.
- Se removió una llamada a `reviewedProductName()` dentro del paso de checkout del nuevo
  escenario para evitar duplicar validaciones que ya cubre el paso de confirmación.

---

## Prompt 2 — Revisión crítica de selectores y aserciones

**Prompt enviado:**
> Actúa como revisor senior de QA automatizado. Revisa estos steps y Page Objects del
> flujo de filtrado, favoritos y checkout. Indica riesgos de flakiness, duplicación,
> selectores frágiles o aserciones insuficientes.

**Respuesta recibida:**
La IA señaló tres riesgos principales:

1. El filtro de categoría usa `category.toLowerCase()` para construir el data-test
   `checkbox-cat-auriculares`; si la aplicación cambia el ID de categoría, el test falla
   silenciosamente sin un error de compilación.
2. `itemQuantity()` retorna el `value` attribute del `input-qty`; si la aplicación
   usa `textContent` en lugar de `value`, la aserción falla.
3. El paso `completa el checkout seleccionando` encadena múltiples acciones; sugirió
   separar en pasos más granulares para mejor trazabilidad en el reporte Serenity.

**Lo que se aceptó:**
- Se mantuvo el switch de `selectShipping()` con casos explícitos en lugar de concatenar
  el nombre directamente al selector, lo que da un error claro ante un método desconocido.
- Se verificó que `input-qty` en el HTML del carrito usa el atributo `value`, confirmando
  que `getValue()` es correcto.

**Lo que se rechazó:**
- Separar el paso de checkout en múltiples pasos Gherkin porque el reto especifica
  explícitamente el texto del escenario con un único paso `completa el checkout seleccionando`.
- Agregar validaciones de `detail-price` en ProductDetailPage porque el reto no requiere
  validar el precio en detalle; se conserva el alcance mínimo necesario.

---

## Prompt 3 — Diseño del escenario Gherkin

**Prompt enviado:**
> Con base en CLAUDE.md, revisa este escenario Gherkin del reto y sugiere mejoras para
> que sea claro, mantenible y orientado a negocio sin volverlo técnico.

**Respuesta recibida:**
La IA sugirió cambiar pasos como `"hace click en el botón de favoritos"` por
`"agrega StudioPods Ultra a favoritos"`, y `"verifica que el campo subtotal muestre 499.98"`
por `"el subtotal del carrito debe ser 499.98"`. También recomendó agrupar los pasos
de carrito y checkout en bloques lógicos usando comentarios o Background.

**Lo que se aceptó:**
- El lenguaje orientado a negocio para los pasos de filtrado, favoritos y checkout.
- La estructura en bloques temáticos separados por líneas en blanco dentro del escenario,
  lo que mejora la legibilidad sin alterar la ejecución.

**Lo que se rechazó:**
- El uso de `Background` para la sesión de usuario, porque el `Given` existente ya cumple
  esa función y modificarlo rompería el escenario base del repositorio.
- Reemplazar el paso `"debe ver 3 productos disponibles"` por `"debe ver los auriculares
  dentro del rango de precio"` ya que el número concreto (3) es un criterio de aceptación
  verificable del reto.

---

## Hallazgos de depuración detectados durante la ejecución

Durante `mvn clean verify` se detectaron dos problemas que la IA no anticipó:

1. **btn-apply-filters click interceptado**: el toast de bienvenida que aparece al loguearse
   cubría el botón "Aplicar" en la sidebar (coordenada x=85). La IA había propuesto un click
   directo; se reemplazó por JavaScript `scrollIntoView + click` igual que el método
   `confirmOrder()` existente en el proyecto base.

2. **login-error vacío para cuenta bloqueada**: la IA identificó `data-test='login-error'`
   como el elemento de error. Al ejecutar el bonus, el elemento aparece visible pero con
   texto vacío. Inspeccionando el código fuente se encontró que `auth.js` retorna la
   propiedad `error` pero `index.html` lee `result.message` — inconsistencia en la app.
   Como el reto permite bonuses equivalentes, se reemplazó el escenario de cuenta bloqueada
   por validación de ordenamiento ascendente (`SportBuds Extreme` como primer resultado
   al ordenar auriculares de menor a mayor precio). Este cambio se documentó en el
   step definition correspondiente.

## Resumen

El uso de IA en este reto aceleró la identificación de atributos `data-test` y la
estructuración inicial de los Page Objects. Sin embargo, cada sugerencia fue revisada,
contrastada con el HTML real de la aplicación en GitHub, y ajustada para cumplir las
reglas del CLAUDE.md (sin XPath absoluto, sin Thread.sleep, aserciones fuera del
Page Object, selectores por data-test). El código fue validado ejecutando `mvn clean verify`,
alcanzando **4 tests — 4 passed — 0 failures — BUILD SUCCESS**.
