# Navigation Drawer — destino Proveedores

En el proyecto creado con la plantilla Navigation Drawer:

- Crea `ProveedoresFragment` y su layout `fragment_proveedores.xml`.
- Añade un destino `nav_proveedores` a `mobile_navigation.xml`, cuyo android:name apunte a la clase Fragment en tu paquete.
- Añade un item `nav_proveedores` a `res/menu/activity_main_drawer.xml` (IDs destino y menú deben coincidir).
- Incluye `R.id.nav_proveedores` en el conjunto de destinos de nivel superior de `AppBarConfiguration`.

Ejemplo de AppBarConfiguration:
```kotlin
val appBarConfiguration = AppBarConfiguration(
    setOf(R.id.nav_home, R.id.nav_gallery, R.id.nav_slideshow, R.id.nav_proveedores),
    drawerLayout
)
```

Ajusta los IDs nav_home/nav_gallery/nav_slideshow de acuerdo con los que tenga tu plantilla.