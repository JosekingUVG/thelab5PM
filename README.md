# 📸 PhotoGridApp

## 📖 Descripción

**PhotoGridApp** es una aplicación Android construida con **Jetpack Compose** que permite:

* Mostrar una cuadrícula (grid) de fotos con 2 columnas.
* Usar el **Photo Picker** del sistema para seleccionar imágenes desde el dispositivo.
* Guardar las fotos en memoria mientras la app está activa (no hay persistencia en base de datos).
* Mostrar el **nombre real del archivo** debajo de cada imagen.
* Eliminar fotos de la cuadrícula con un botón.
* Funciona en **modo claro y oscuro** automáticamente según el tema del sistema.

---

## 🛠️ Tecnologías utilizadas

* **Kotlin**
* **Jetpack Compose**
* **Material 3** (para diseño moderno)
* **ActivityResultContracts.PickVisualMedia** (Photo Picker de Android)
* **Coil** (para cargar imágenes con `AsyncImage`)

---

## 🚀 Ejecución en un dispositivo físico

### 1. Requisitos previos

* Android Studio instalado (versión recomendada: **Giraffe** o superior).
* Un dispositivo Android físico con **Android 13 (API 33)** o superior *(el Photo Picker nativo está soportado desde Android 13, en Android 11/12 funciona pero necesita librerías de compatibilidad)*.
* Cable USB o conexión inalámbrica ADB para depuración.

### 2. Configuración del dispositivo

1. En tu teléfono, activa el **Modo Desarrollador**:

   * Ajustes > Acerca del teléfono > pulsa 7 veces sobre **Número de compilación**.
2. Activa **Depuración por USB** en las opciones de desarrollador.

### 3. Conectar y ejecutar

1. Conecta el dispositivo físico al PC.
2. En Android Studio:

   * Haz clic en la flecha verde ▶️ (Run).
   * Selecciona tu dispositivo físico en la lista de dispositivos disponibles.
3. La aplicación se instalará y ejecutará automáticamente.

---

## 📲 Cómo usar la aplicación

1. Al abrir la app, verás la pantalla principal con el título **“Gallery”** y el logo UVG.
2. Toca el botón flotante **“+”** en la esquina inferior derecha.
3. Se abrirá el **Photo Picker** del sistema. Selecciona una imagen.
4. La foto aparecerá en la cuadrícula junto con su **nombre real**.
5. Si deseas, puedes eliminar fotos pulsando el botón ❌ al lado del nombre.

---

## 📂 Estructura del proyecto (simplificada)

```
PhotoGridApp/
 ├── MainActivity.kt       # Punto de entrada
 ├── PhotoGridApp()        # Pantalla principal con Scaffold y LazyVerticalGrid
 ├── data class Photo      # Modelo de datos para fotos
 ├── addPhoto()            # Función auxiliar para agregar fotos
 ├── getFileName()         # Obtiene el nombre real de la foto desde el Uri
 └── theme/                # Estilos y soporte para dark mode
```

---

## ✨ Funcionalidades futuras (ideas)

* Guardar las fotos seleccionadas en memoria persistente (Room o SharedPreferences).
* Soporte para seleccionar múltiples imágenes a la vez.
* Compartir fotos desde la app.

---

⚡ **Autor**: José Rivera (24376)

---

