# 📱 PreferenceScreen

## 🧩 Descripción del proyecto
Esta aplicación Android implementa una pantalla de preferencias combinada con una interfaz principal que permite al usuario escribir texto, previsualizarlo y modificar su apariencia mediante ajustes. Incluye un Navigation Drawer, una Top App Bar personalizada y un sistema de preferencias persistentes usando PreferenceScreen.

## 🎯 Objetivos del proyecto
- Implementar un DrawerLayout con menú lateral.
- Añadir una Top App Bar con botón hamburguesa.
- Crear una pantalla de ajustes (Settings) con PreferenceScreen.
- Aplicar las preferencias al texto (tamaño, color, fondo, estilo).
- Personalizar el header del Navigation Drawer.
- Mantener una estructura clara y funcional.

## 🧱 Estructura principal
### Actividades
- MainActivity: pantalla principal con edición y vista previa del texto.
- SettingsActivity: pantalla de preferencias.

### Componentes clave
- DrawerLayout
- MaterialToolbar
- NavigationView
- PreferenceFragmentCompat

## 🧭 Navegación
El menú lateral permite navegar entre Main y Settings mediante un botón hamburguesa situado en la Top App Bar.

## 🎨 Personalización de la interfaz
- Top App Bar color violeta
- Icono hamburguesa personalizado
- Eliminación del menú de tres puntos
- Vista previa centrada
- Botón cerrar anclado en la parte inferior

## ⚙️ Sistema de preferencias
- Tamaño del texto
- Color del texto
- Color de fondo
- Negrita y cursiva
- Transparencia
- Rotación


## ❗ Errores encontrados y soluciones
### Error parseDebugLocalResources
Causado por un XML mal formado en nav_header.xml. Se resolvió recreando el archivo y asegurando que la línea XML fuese la primera del documento.

### Icono no visible
Se solucionó configurando correctamente el MaterialToolbar y asignando el navigationIcon.

### Problemas de layout
Resueltos ajustando constraints y verticalBias en ConstraintLayout.

