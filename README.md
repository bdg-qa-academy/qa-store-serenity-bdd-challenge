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
- Comprador filtra auriculares, guarda StudioPods Ultra en favoritos y compra dos unidades con recogida en tienda.

## Reto Tecnico 1

La solucion agrega el flujo completo solicitado:

- Filtro por categoria y rango de precio.
- Ordenamiento por precio descendente.
- Gestion de favoritos.
- Apertura del detalle y seleccion de cantidad.
- Validacion del producto, cantidad y subtotal en carrito.
- Checkout con `Recoger en Tienda`.
- Confirmacion del producto, cantidad y envio gratis.

La evidencia del uso responsable de IA se encuentra en:

```text
docs/evidencia-ia.md
```

## Trabajo Para Estudiantes

Cada estudiante debe crear una rama propia desde `main`:

```powershell
git checkout -b reto/nombre-apellido
```

El reto tecnico especifico sera entregado por el instructor. La entrega se revisara mediante Pull Request.

