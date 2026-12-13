# DSHI-314 · Tarea 16 — Navigation Component

Proyecto de apoyo para la migración del menú del Taller 15 al componente Navigation de Android.

## Recursos incluidos
- `res/navigation/nav_graph.xml`: gráfico de navegación con Clientes, Proveedores, Productos y Detalle.
- `res/menu/menu_inferior.xml`: menú inferior; sus IDs coinciden con los destinos principales.
- `res/layout/fragment_detalle.xml`: layout de la pantalla de detalle.
- `res/values/strings_tarea16.xml`: cadenas sugeridas para agregar al archivo strings.xml.

## Integración
1. Copia cada XML a la ruta indicada en tu proyecto Android Studio.
2. Ajusta los nombres completos de las clases Fragment al paquete de tu proyecto.
3. Añade las dependencias Navigation Fragment KTX y Navigation UI KTX en el Gradle del módulo.
4. En MenuActivity, obtén el NavController del NavHostFragment y conecta BottomNavigationView con `setupWithNavController(navController)`.
5. Para Detalle, navega usando la acción declarada y envía el nombre del producto en el argumento `producto`.
6. Para la plantilla Navigation Drawer, incorpora Proveedores como destino, ítem del drawer y dentro de AppBarConfiguration.

## Nota
Los XML son archivos de recursos para integrar en la plantilla de Android Studio, no un proyecto APK autónomo. Verifica compilación y funcionamiento en tu entorno antes de entregar.