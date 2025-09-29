# 📱 Lab 6 – Pokémon App (Kotlin + Compose)

## Descripción
Aplicación Android desarrollada en **Kotlin** utilizando **Jetpack Compose**, **Retrofit** y la **PokeAPI**.  
La app muestra una **lista de los primeros 100 Pokémon** y permite ver el **detalle de cada Pokémon** con sus 4 sprites (Front, Back, Front Shiny, Back Shiny).

## 🚀 Tecnologías
- [Kotlin](https://kotlinlang.org/)  
- [Jetpack Compose](https://developer.android.com/jetpack/compose)  
- [Retrofit2 + Gson](https://square.github.io/retrofit/)  
- [Coil](https://coil-kt.github.io/coil/compose/)  
- [Navigation Compose](https://developer.android.com/jetpack/compose/navigation)  
- Arquitectura con **ViewModel + Repository**

## 📂 Estructura principal
```
com/uvg/lab6pokemon/
├── data/
│   ├── PokemonRepository.kt
│   └── remote/
│       ├── Models.kt
│       ├── PokeApi.kt
│       └── RetrofitClient.kt
├── ui/
│   ├── MainViewModel.kt
│   ├── DetailViewModel.kt
│   ├── VMFactories.kt
│   ├── NavGraph.kt
│   └── screens/
│       ├── PokemonListScreen.kt
│       └── DetailScreen.kt
└── MainActivity.kt
```

## ⚙️ Configuración
1. Clonar el repositorio:
   ```bash
   git clone https://github.com/tuusuario/lab6pokemon.git
   cd lab6pokemon
   ```

2. Abrir en **Android Studio**.

3. Verificar dependencias en `libs.versions.toml`:
   ```toml
   [versions]
   okhttp = "4.12.0"
   coroutines = "1.8.1"
   lifecycle = "2.8.4"

   [libraries]
   okhttp.logging = { module = "com.squareup.okhttp3:logging-interceptor", version.ref = "okhttp" }
   coroutines.android = { module = "org.jetbrains.kotlinx:kotlinx-coroutines-android", version.ref = "coroutines" }
   lifecycle.viewmodel.ktx = { module = "androidx.lifecycle:lifecycle-viewmodel-ktx", version.ref = "lifecycle" }
   ```

4. Agregar permisos a `AndroidManifest.xml`:
   ```xml
   <uses-permission android:name="android.permission.INTERNET"/>
   ```

5. Ejecutar en emulador/dispositivo.

## 🖼️ Capturas de pantalla
### Lista de Pokémon
![Lista](screenshots/list.png)

### Detalle de Pokémon
![Detalle](screenshots/detail.png)

*(Agrega tus propias capturas desde el emulador en la carpeta `screenshots/` y ajusta los nombres en el README)*

## ✅ Funcionalidades cumplidas
- [x] Lista con 100 Pokémon (endpoint `/pokemon?limit=100`)  
- [x] Navegación al detalle  
- [x] Visualización de 4 sprites (Front, Back, Front Shiny, Back Shiny)  
- [x] UI con Jetpack Compose  
