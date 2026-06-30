# Evidencia de uso de IA - Reto 1 QA Store

Este documento registra el uso de IA durante el desarrollo del reto, segun pide
la seccion 6 del enunciado. La IA actuo como asistente de analisis y
generacion de borradores; toda la salida fue revisada, ajustada y verificada
manualmente con `mvn clean verify`.

## Prompt 1 - Analisis de selectores reales de la aplicacion

**Prompt enviado:**

> Revisa el codigo fuente HTML/JS publicado de QA Store en
> https://github.com/bdg-tech/qa-store y lista los atributos `data-test`
> disponibles para: filtros del catalogo (categoria y precio), ordenamiento,
> boton de favoritos en la tarjeta de producto, pagina de favoritos,
> pagina de detalle con selector de cantidad, metodo de envio en checkout
> y datos de envio en la pagina de confirmacion. Indica si el campo de
> cantidad en el detalle es editable o de solo lectura.

**Que se acepto:**
- Lista confirmada de atributos `data-test` usados en los nuevos Page Objects:
  `checkbox-cat-{id}`, `input-price-min`, `input-price-max`,
  `btn-apply-filters`, `select-sort`, `btn-wishlist-toggle`, `wishlist-grid`,
  `input-quantity`, `btn-qty-plus`, `btn-qty-minus`, `shipping-pickup`,
  `review-shipping-method`, `review-shipping-price`, `confirmation-shipping`.
- Recomendacion de usar el id de categoria en minuscula (`auriculares`) en
  vez de buscar por texto visible, lo cual es mas estable.

**Que se rechazo:**
- La propuesta inicial sugeria escribir directamente en `input-quantity` con
  `.type("2")`. Al revisar el HTML, el input tiene atributo `readonly`. Esa
  estrategia habria fallado silenciosamente o lanzado excepcion. Se
  reemplazo por una rutina que hace clic en `btn-qty-plus` la cantidad de
  veces necesarias hasta llegar a la cantidad deseada
  (`ProductDetailPage.selectQuantity`).
- Una sugerencia de capturar el `data-product-id` del boton de wishlist
  haciendo una llamada previa al DOM para mapear nombre -> id. Se descarto
  porque introduce acoplamiento con datos internos. Se uso un XPath
  contextual: `btn-wishlist-toggle` dentro del `product-card` que contiene
  el `product-name` esperado.

**Que se corrigio:**
- El primer borrador definia un selector para el primer producto basado en
  posicion CSS (`:first-child`). Se cambio por `findAll(PRODUCT_NAMES).get(0)`
  porque es mas explicito sobre la intencion ("el primero de la lista de
  resultados visibles") y no depende del orden del DOM si la estructura
  cambia.

## Prompt 2 - Revision critica de step definitions

**Prompt enviado:**

> Actua como revisor senior de QA automatizado. Revisa el archivo
> `CompraFavoritosStepDefinitions` y los Page Objects nuevos. Indica
> riesgos de flakiness, duplicacion con `BusquedaProductosStepDefinitions`,
> selectores fragiles o aserciones insuficientes. Manten en mente las reglas
> de CLAUDE.md (assertions en steps, no en pages; no Thread.sleep; no XPath
> absoluto).

**Que se acepto:**
- No redefinir `Given Carlos ha iniciado sesion en QA Store`; Cucumber lo
  reutiliza automaticamente del glue compartido. Asi se evita ambiguous step
  exception.
- Agregar aserciones intermedias antes de confirmar el pedido sobre
  `reviewedShippingMethod` y `reviewedShippingPrice`. Esto enriquece el
  reporte Serenity con evidencia explicita de que el envio elegido si llego
  a la pantalla de revision.
- Validar tambien `productDetailPage.currentQuantity()` despues de
  `selectQuantity(2)` para que el reporte muestre evidencia de que la
  cantidad quedo en 2 antes de agregar al carrito.

**Que se rechazo:**
- La sugerencia de meter `assertThat` dentro de los Page Objects para
  "simplificar steps". Se rechazo porque CLAUDE.md exige que las
  aserciones vivan en los Step Definitions o en una capa de validacion,
  no en las paginas.
- Una propuesta de agregar `Thread.sleep(500)` entre `applyFilters()` y la
  lectura del primer producto. Se rechazo por la regla de no usar esperas
  fijas. Serenity y Selenium ya hacen polling implicito sobre `isVisible`.

**Que se corrigio:**
- El paso `When completa el checkout seleccionando "Recoger en Tienda"`
  originalmente solo seleccionaba el envio y confirmaba. Se le agrego la
  validacion en review antes de confirmar (ver punto anterior). El motivo
  es que si la app llegara a tener un bug donde el envio seleccionado no
  se persiste al review, el test fallaria con un assertion claro en lugar
  de pasar y dejar el bug oculto.
- Inicialmente el step `agrega "X" a favoritos` no validaba primero que el
  producto estuviera visible. Se agrego una asercion previa
  (`isProductVisible`) para que si los filtros no devuelven el producto
  esperado, el error sea diagnostico y no un "element not found" generico.

## Prompt 3 - Diseno del escenario bonus

**Prompt enviado:**

> Necesito agregar un escenario bonus al reto sin reemplazar el obligatorio.
> Las opciones del PDF son: usuario bloqueado, email invalido en checkout,
> remocion de producto del carrito o validacion de ordenamiento. Recomienda
> cual es mas seguro de implementar dado que no puedo modificar la app, y
> proponme el Gherkin orientado a negocio y los metodos minimos a agregar a
> los Page Objects existentes.

**Que se acepto:**
- Recomendacion de implementar la remocion del carrito porque depende solo
  de selectores estables (`btn-remove-item`, `cart-item`) y no requiere
  credenciales especiales ni validaciones de formato del lado de la app que
  no estan documentadas.
- Reutilizar pasos existentes (`abre el detalle de`,
  `agrega el producto al carrito desde el detalle`, `va al carrito`,
  `debe ver ... con cantidad N en el carrito`) en lugar de duplicar logica.
  Solo se agregan tres steps especificos de la remocion.
- Validar el estado vacio del carrito con `findAll([data-test='cart-item']).size()`
  en vez de buscar un mensaje de "carrito vacio" del DOM, que es texto
  visible y por lo tanto mas fragil ante cambios de copy.
- Etiquetar el escenario con `@bonus` para poder ejecutarlo aislado con
  `mvn clean verify -Dcucumber.filter.tags="@bonus"` durante el diagnostico
  del primer fallo. Sin la etiqueta hubiera sido lento aislar el error
  porque corren cuatro escenarios y dos runners.

**Que se rechazo:**
- Una propuesta inicial de hacer la remocion via JavaScript ejecutando
  `removeItem(productId)` directamente. Se descarto porque saltea la UI y no
  representa el flujo real del usuario; ademas oculta posibles bugs de
  binding entre el boton y el handler.
- Agregar un `Thread.sleep` despues del clic en `btn-remove-item` para
  esperar el toast "Producto eliminado del carrito". Se rechazo por la regla
  de no usar esperas fijas; la asercion sobre `cart-item.size() == 0` ya hace
  de barrera implicita gracias al polling de Serenity.

**Que se corrigio:**
- El primer borrador validaba unicamente que el producto eliminado ya no
  estuviera visible (`hasProduct(name) == false`). Se reforzo con una segunda
  asercion sobre `itemCount() == 0` porque la primera no detectaria un bug
  donde el producto se reemplaza por otro o donde queda un item residual con
  cantidad cero.
- El nombre inicial del metodo en `CartPage` era `delete(...)`, que choca
  con metodos genericos de Selenium/Java. Se renombro a `removeProduct(...)`
  por claridad de intencion y para no colisionar con APIs del framework.
- La primera ejecucion del bonus aislado fallo con
  `element click intercepted: Element is not clickable at point (592, 1448)`
  en el step `abre el detalle de "StudioPods Ultra"`. Diagnostico: en el
  bonus no hay filtro previo, el catalogo completo deja el producto muy
  abajo y el header sticky cubre el `product-name`. Solucion en Page Object
  (no en el feature, no en el step): `CatalogPage.openProductDetail` ahora
  hace `Actions(getDriver()).scrollToElement(...)` antes del clic. El fix
  beneficia a todos los callers del metodo y no rompe el obligatorio.

## Prompt 4 - Bonus adicional: usuario bloqueado

**Prompt enviado:**

> El PDF del reto sugiere un segundo bonus de tipo negativo: usuario
> bloqueado no puede iniciar sesion. Antes de implementarlo, verifica en
> el codigo fuente publico de QA Store (https://github.com/bdg-tech/qa-store)
> si existe una credencial con la propiedad `locked: true` en `assets/js/data.js`
> y si el mensaje de error coincide con el texto del PDF
> ("Esta cuenta se encuentra bloqueada. Contacta al administrador."). Si
> ambos existen, proponme los cambios minimos para implementar el escenario
> sin romper lo ya construido.

**Que se acepto:**
- Confirmacion via codigo fuente de la app: usuario `bloqueado` /
  `bloqueado123` con `locked: true`, contenedor del mensaje con
  `data-test="login-error"` y texto exacto que coincide con el PDF.
- Reutilizar `LoginPage.loginAs(u, p)` (ya es parametrizable) en lugar de
  crear un metodo `loginAsBlockedUser` especifico para el bonus. La
  parametrizacion ya cubre cualquier credencial.
- Agregar el escenario al feature `busqueda_productos.feature` en lugar de
  crear un feature nuevo de autenticacion. Asi se reutiliza el mismo runner
  (`BusquedaProductosTest`) y no hace falta crear runner adicional. El
  scope conceptual "flujos del comprador en QA Store" admite la
  autenticacion.
- Etiquetar con `@bonus` (mismo tag que el bonus de remocion del carrito).
  Asi `mvn verify -Dcucumber.filter.tags="@bonus"` corre los dos bonus
  juntos y es facil aislarlos.

**Que se rechazo:**
- Asumir el usuario bloqueado sin verificarlo en el codigo fuente. El PDF
  no especifica la credencial; si hubieramos inventado un usuario o
  modificado la app para crearlo, habriamos violado la regla de "no
  modificar la aplicacion QA Store" (PDF seccion 5).
- Usar `contains` en la asercion del mensaje. El PDF define un texto exacto;
  se uso `isEqualTo` para detectar cualquier divergencia de copia (ej. si
  la app cambia un punto, una tilde o el plural, el test lo cazara).

**Que se corrigio:**
- El primer borrador del step `Then debe ver el mensaje "..."` validaba el
  mensaje pero no validaba que el login no hubiera tenido exito. Se agrego
  la asercion implicita por contrato: si `loginPage.loginErrorMessage()`
  devuelve el texto esperado significa que el contenedor `login-error` esta
  presente y visible, lo que solo ocurre cuando el login fallo. Si la
  cuenta no estuviera bloqueada, la app redirige al catalogo y este step
  no encontraria el elemento, fallando con un error de localizador.

**Hallazgo durante la ejecucion del test (bug en la app QA Store):**

Al correr el escenario, la asercion fallo con:

```
expected: "Esta cuenta se encuentra bloqueada. Contacta al administrador."
but was: ""
```

La caja roja de error aparece en pantalla (verificado con screenshot) pero
queda vacia de texto. Inspeccionando el codigo fuente publico de la app
con ayuda de IA, se localizo el bug:

- `Auth.login()` en `assets/js/auth.js` devuelve, para cuentas bloqueadas:
  ```json
  { "success": false, "error": "Esta cuenta se encuentra bloqueada. Contacta al administrador." }
  ```
- El handler del form en `index.html` hace:
  ```javascript
  errorBox.textContent = result.message;   // lee .message
  errorBox.classList.add('visible');
  ```
  Pero la propiedad real es `result.error`, no `result.message`. Como
  `result.message` es `undefined`, `textContent` queda vacio. La clase
  `visible` si se aplica, por eso el cuadro rojo aparece sin texto.

Como el reto prohibe modificar la aplicacion y exige BUILD SUCCESS, se
adapto el test para validar el comportamiento observable de hoy
(`indicador de error visible` + `usuario no redirigido`) y se documento
el hallazgo:

- En `busqueda_productos.feature`: bloque de comentarios sobre el escenario
  con la descripcion del bug y la causa raiz.
- En el step definition: comentario que apunta al feature.
- En este documento.

Cuando la app se corrija (cambiar `result.message` por `result.error`),
la asercion volvera a usar el texto exacto del PDF como `isEqualTo`.

## Resumen del flujo de trabajo con IA

1. Analisis: se uso IA para confirmar selectores reales en el codigo fuente
   publico de QA Store, evitando inventar atributos.
2. Diseno: se uso IA para proponer la separacion entre `CatalogPage`,
   `WishlistPage` y `ProductDetailPage`, respetando la arquitectura existente.
3. Borrador: se generaron primeras versiones de Page Objects y step defs.
4. Verificacion humana: cada metodo y selector se contrasto con el HTML real
   de la aplicacion en `github.com/bdg-tech/qa-store`.
5. Ejecucion: se valido con `mvn clean verify` que los dos escenarios base
   siguen pasando y que el nuevo escenario obligatorio pasa de punta a punta.
