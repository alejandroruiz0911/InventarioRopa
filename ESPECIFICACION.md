# Especificación: Stock Ropa

Autor: Alejandro · Versión: 1.0 · Fecha: 10/12/2026

| Versión | Fecha      | Cambios          |
|---------|------------|------------------|
| 1.0     | 10/12/2026 | Primera versión  |

## 1. Descripción

Stock Ropa sirve para llevar el inventario de una tienda de ropa de segunda mano. Cada prenda se registra con su tipo, marca, talla, precio de compra y precio de venta, y se marca como vendida cuando sale. La app muestra un ranking con los tipos de prenda que más se venden, para saber qué compensa comprar. Está pensada para una persona que gestiona sola una tienda pequeña de reventa desde el móvil.

## 2. Alcance

- Imprescindible: RF-01 a RF-08.
- Opcional: RF-09 (ranking por marca), RF-10 (resumen de beneficios).
- Fuera del alcance: fotos de las prendas, varias tiendas o usuarios, editar los datos de una prenda ya guardada (salvo marcarla como vendida), unidades o cantidades (cada prenda es única), sincronización o conexión a Internet.

## 3. Requisitos funcionales

| ID    | Requisito | Prioridad |
|-------|-----------|-----------|
| RF-01 | Añadir una prenda con nombre, tipo, marca, talla, precio de compra y precio de venta. Se guarda como no vendida. | Imprescindible |
| RF-02 | Mostrar la lista de prendas con nombre, marca, talla, precio de venta y si está vendida. | Imprescindible |
| RF-03 | Marcar y desmarcar una prenda como vendida con la casilla de su fila. | Imprescindible |
| RF-04 | Borrar una prenda, previa confirmación (D-01). | Imprescindible |
| RF-05 | Ordenar la lista por nombre (A-Z), por precio de venta (de mayor a menor) o por más recientes (id de mayor a menor); el orden elegido se recuerda al reabrir. Por defecto, más recientes. | Imprescindible |
| RF-06 | Exportar las prendas no vendidas a un fichero CSV. | Imprescindible |
| RF-07 [A MANO] | Mostrar el ranking de ventas por tipo: total de prendas vendidas y cuántas se han vendido de cada tipo, de más a menos (en caso de empate, por orden alfabético del tipo). Solo aparecen los tipos con al menos una venta. Se actualiza al marcar, desmarcar o borrar. | Imprescindible |
| RF-08 | Mostrar un mensaje cuando el ranking no tiene datos (ninguna prenda vendida). | Imprescindible |
| RF-09 | Cambiar el ranking para agrupar por marca en lugar de por tipo. | Opcional |
| RF-10 | Mostrar sobre la lista el total invertido, el total vendido y el beneficio. | Opcional |

## 4. Modelo de datos

### Entidad Prenda (tabla prendas)

| Campo        | Tipo    | Restricciones |
|--------------|---------|---------------|
| id           | Long    | Clave primaria, autogenerada |
| nombre       | String  | Obligatorio, de 1 a 40 caracteres |
| tipo         | String  | Obligatorio. Lista cerrada: Camiseta, Camisa, Sudadera, Jersey, Pantalón, Chaqueta, Otro |
| marca        | String  | Obligatorio, de 1 a 30 caracteres |
| talla        | String  | Obligatorio. Lista cerrada: XS, S, M, L, XL, XXL, Única |
| precioCompra | Double  | De 0.01 a 9999.99 |
| precioVenta  | Double  | De 0.01 a 9999.99 |
| vendida      | Boolean | Por defecto false |

### Datos calculados (no se guardan)

- Ranking por tipo (RF-07): número de prendas con vendida = true agrupadas por tipo, ordenadas de mayor a menor y, en empate, alfabéticamente.
- Total de prendas vendidas (RF-07).
- Ranking por marca (RF-09, opcional).
- Total invertido, total vendido y beneficio (RF-10, opcional).

## 5. Persistencia

| Dato | Dónde | Por qué |
|------|-------|---------|
| Prendas | Room | Muchos registros con la misma estructura que se insertan, leen, modifican y borran |
| Orden de la lista | DataStore | Preferencia del usuario, un solo valor (NOMBRE, PRECIO o RECIENTES) |
| Inventario exportado | Fichero interno CSV | Sale de la app y se puede abrir en una hoja de cálculo |
| Ranking y totales | En ningún sitio | Se calculan a partir de las prendas |

### Ficheros

- `inventario.csv` en filesDir (escritura; se sobrescribe en cada exportación). Separador `;`. La primera línea es la cabecera `nombre;tipo;marca;talla;precioCompra;precioVenta`; después, una línea por prenda no vendida, por ejemplo `Sudadera Nike;Sudadera;Nike;M;8.0;20.0`. Se escribe con Dispatchers.IO.

## 6. Pantallas y navegación

### P-01 Lista (pantalla inicial)

- Muestra: lista de prendas en el orden guardado (RF-02, RF-05).
- Acciones: casilla de vendida en cada fila (RF-03); papelera en cada fila (D-01); botón + (P-02).
- Menú de la barra superior: Ordenar por… (D-02), Ranking (P-03), Exportar (RF-06).
- Si no hay prendas: texto "Todavía no hay prendas".

### P-02 Nueva prenda

- Muestra: campos nombre, marca, precio de compra y precio de venta; desplegables tipo y talla; botón Guardar.
- Al guardar: inserta la prenda, muestra M-01 y vuelve a P-01. Atrás: vuelve a P-01 sin guardar.

### P-03 Ranking de ventas

- Muestra: "Total vendidas: N" y una fila por tipo con su número de vendidas, de más a menos (RF-07).
- Si no hay prendas vendidas: texto "Aún no hay ventas" (RF-08).
- Atrás: vuelve a P-01.

### Diálogos

- D-01 Borrar prenda: "¿Borrar Sudadera Nike?" · Cancelar / Borrar.
- D-02 Ordenar por: opciones Nombre, Precio de venta, Más recientes (selección única) · Cancelar / Aceptar.

### Mensajes (Snackbar)

- M-01 Al guardar: "Prenda guardada".
- M-02 Al exportar: "Inventario exportado".
- M-03 Si falla la exportación: "No se ha podido exportar".

## 7. Validaciones

| Campo | Regla | Si no se cumple |
|-------|-------|-----------------|
| nombre | No vacío ni solo espacios; de 1 a 40 caracteres | Mensaje bajo el campo; Guardar desactivado |
| marca | No vacío ni solo espacios; de 1 a 30 caracteres | Mensaje bajo el campo; Guardar desactivado |
| tipo | Elegir una opción de la lista | Guardar desactivado |
| talla | Elegir una opción de la lista | Guardar desactivado |
| precioCompra | Número de 0.01 a 9999.99; se acepta coma o punto | Mensaje bajo el campo; Guardar desactivado |
| precioVenta | Número de 0.01 a 9999.99; se acepta coma o punto | Mensaje bajo el campo; Guardar desactivado |
| nombre, marca | No pueden contener `;` (rompería las columnas del CSV) | Mensaje bajo el campo; Guardar desactivado |

## 8. Arquitectura

- Datos: Prenda, PrendaDao, InventarioDatabase, PrendasRepositorio, PreferenciasRepositorio, FicherosRepositorio
- Contenedor: AppContainer, InventarioApplication (android:name en el manifest)
- ViewModel: ListaViewModel + ListaUiState, NuevaPrendaViewModel + NuevaPrendaUiState, RankingViewModel + RankingUiState
- Interfaz: PantallaLista, PantallaNuevaPrenda, PantallaRanking, DialogoBorrar, DialogoOrden, navegación

## 9. Requisitos no funcionales

- Kotlin, Jetpack Compose y Material 3. Room con KSP, DataStore Preferences.
- Versiones de un proyecto nuevo del Android Studio del aula.
- Lecturas de Room como Flow; escrituras como funciones suspend.
- Todos los textos en strings.xml.
- Se ve bien en modo claro y modo oscuro (colores de MaterialTheme.colorScheme).
- Botones de solo icono con descripción (accesibilidad).
- Código comentado en español. Sin dependencias que no se usen.

## 10. Pruebas de aceptación

| ID | RF | Qué haces | Qué debe pasar |
|----|----|-----------|----------------|
| PA-01 | RF-01 | Añadir «Sudadera Nike», Sudadera, Nike, M, 8, 20 | Sale M-01 y la prenda aparece en P-01 sin marcar como vendida |
| PA-02 | RF-01 | Intentar guardar con el nombre vacío | Mensaje de error; Guardar desactivado |
| PA-03 | RF-01 | Escribir 0 o «abc» en precio de venta | Mensaje de error; Guardar desactivado |
| PA-04 | RF-01 | Escribir «12,50» en precio de compra | Se acepta y se guarda como 12.5 |
| PA-05 | RF-02 | Abrir la app sin prendas | Se ve «Todavía no hay prendas» |
| PA-06 | RF-03 | Marcar «Sudadera Nike» como vendida, cerrar y reabrir | Sigue marcada |
| PA-07 | RF-04 | Papelera en «Sudadera Nike» y pulsar Cancelar | La prenda sigue en la lista |
| PA-08 | RF-04 | Papelera en «Sudadera Nike» y pulsar Borrar | La prenda desaparece de la lista |
| PA-09 | RF-05 | Ordenar por precio de venta, cerrar y reabrir | La lista sale ordenada por precio |
| PA-10 | RF-06 | Exportar con 2 prendas no vendidas y 1 vendida | Sale M-02; el CSV tiene la cabecera y 2 líneas de prendas |
| PA-11 | RF-07 | Marcar como vendidas 2 camisetas y 1 pantalón y abrir P-03 | «Total vendidas: 3»; Camiseta 2 primero, Pantalón 1 después |
| PA-12 | RF-07 | Desmarcar una camiseta y volver a P-03 | «Total vendidas: 2»; Camiseta 1 primero y Pantalón 1 después (empate: orden alfabético) |
| PA-13 | RF-08 | Abrir P-03 sin ninguna prenda vendida | Se ve «Aún no hay ventas» |
| PA-14 | RF-01 | Girar el móvil con el formulario a medio rellenar | No se pierde nada |
| PA-15 | RF-01 | Escribir «Camiseta;Zara» en el nombre | Mensaje de error; Guardar desactivado |
| PA-16 | RF-04 | Borrar una prenda vendida y abrir P-03 | El ranking ya no la cuenta |