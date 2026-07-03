# QA Store - Serenity BDD Challenge Base

Repositorio base para el reto tecnico del curso de Serenity BDD.

Este proyecto contiene una suite funcional construida hasta la sesion 6 del curso:

- Serenity BDD 5.3.3
- Cucumber BDD
- JUnit Platform
- Maven
- Page Objects
- AssertJ
- Reporte Serenity con evidencias

## Aplicacion Bajo Prueba

La automatizacion apunta por defecto a la version publicada de QA Store:

```text
https://bdg-tech.github.io/qa-store/
```

No necesitas levantar un servidor local para ejecutar el reto.

Si necesitas apuntar a otra URL, puedes sobreescribirla con:

```powershell
mvn clean verify -Dqa.store.url=https://otra-url/
```

## Credenciales

```text
Usuario: comprador
Clave: compra123
```

## Ejecutar Pruebas

```powershell
mvn clean verify
```

Resultado esperado en la base:

```text
2 tests
2 passed
0 failures
0 errors
```

## Reporte Serenity

Despues de ejecutar:

```text
target/site/serenity/index.html
```

En Windows puedes abrirlo con:

```powershell
start target\site\serenity\index.html
```

## Flujo Automatizado Existente

```text
busqueda_productos.feature
        -> BusquedaProductosStepDefinitions
        -> LoginPage / CatalogPage / CartPage / CheckoutPage / ConfirmationPage
        -> Serenity report
```

Escenarios incluidos:

- Comprador encuentra un producto existente.
- Comprador compra un producto existente.

## Trabajo Para Estudiantes

Cada estudiante debe crear una rama propia desde `main`:

```powershell
git checkout -b reto/nombre-apellido
```

El reto tecnico especifico sera entregado por el instructor. La entrega se revisara mediante Pull Request.



---

## Reto Técnico 1 Implementado

Se agregó el feature obligatorio:

```text
src/test/resources/features/compra_catalogo_favoritos.feature
```

El escenario automatiza el flujo completo solicitado:

```text
login -> catálogo -> filtro por categoría -> rango de precio -> ordenamiento -> favoritos -> detalle -> cantidad -> carrito -> checkout -> confirmación
```

Validaciones principales:

- Categoría `Auriculares`.
- Rango de precio entre `100` y `300`.
- `3` productos disponibles después de aplicar filtros.
- Primer resultado al ordenar por precio descendente: `StudioPods Ultra`.
- Producto agregado y visible en favoritos.
- Detalle de producto abierto correctamente.
- Cantidad seleccionada: `2` unidades.
- Subtotal esperado en carrito: `499.98`.
- Método de envío: `Recoger en Tienda`.
- Envío confirmado: `Gratis`.

## Estructura Agregada o Extendida

```text
src/test/java/com/curso/store/pages/WishlistPage.java
src/test/java/com/curso/store/pages/ProductDetailPage.java
src/test/java/com/curso/store/pages/CatalogPage.java
src/test/java/com/curso/store/pages/CartPage.java
src/test/java/com/curso/store/pages/CheckoutPage.java
src/test/java/com/curso/store/pages/ConfirmationPage.java
src/test/java/com/curso/store/steps/BusquedaProductosStepDefinitions.java
src/test/resources/features/compra_catalogo_favoritos.feature
docs/uso-ia.md
```

## Ejecución Recomendada Del Reto

```powershell
mvn clean verify
```

Para ejecutar en modo headless:

```powershell
mvn clean verify -Dheadless.mode=true
```

Reporte esperado:

```text
target/site/serenity/index.html
```

Para versionar el reporte si `target/` está ignorado:

```powershell
git add -f target/site/serenity
```
