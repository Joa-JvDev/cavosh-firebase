# RecetaFácil 🍽

App Android de recetas de cocina con autenticación Firebase (Google + Facebook)
y lista de recetas con imágenes cargadas desde Firestore usando Picasso.

## Estructura del proyecto

```
app/src/main/
├── AndroidManifest.xml
├── java/com/recetafacil/
│   ├── activities/
│   │   ├── LoginActivity.java      ← Google + Facebook login
│   │   └── MainActivity.java       ← RecyclerView con recetas
│   ├── adapters/
│   │   └── RecetaAdapter.java      ← Adapter con Picasso
│   └── models/
│       └── Receta.java             ← Modelo de datos
└── res/
    ├── layout/
    │   ├── activity_login.xml
    │   ├── activity_main.xml
    │   └── item_card.xml
    └── values/
        ├── strings.xml   ← ⚠ Pon tus credenciales aquí
        ├── colors.xml
        └── themes.xml
```

---

## ⚙️ Configuración antes de correr

### 1. Firebase
- Crea un proyecto en https://console.firebase.google.com
- Agrega una app Android con package: `com.recetafacil`
- Descarga `google-services.json` y colócalo en `app/`
- Activa **Authentication** → Google y Facebook
- El `default_web_client_id` se genera automáticamente en `google-services.json`

### 2. strings.xml
Reemplaza los valores en `res/values/strings.xml`:
```xml
<string name="default_web_client_id">TU_WEB_CLIENT_ID_AQUI</string>
<string name="facebook_app_id">TU_FACEBOOK_APP_ID</string>
<string name="facebook_client_token">TU_FACEBOOK_CLIENT_TOKEN</string>
<string name="fb_login_protocol_scheme">fbTU_FACEBOOK_APP_ID</string>
```

### 3. Firestore — colección "recetas"
Crea documentos en la colección `recetas` con esta estructura:
```
recetas/
  {docId}/
    nombre:      "Tacos de pollo"
    descripcion: "Receta fácil y rápida con pollo a la plancha y especias"
    imageUrl:    "https://url-publica-de-la-imagen.com/foto.jpg"
    tiempo:      "30 min"
    dificultad:  "Fácil"
```

---

## ✅ Requisitos que cumple

| Requisito                              | ✅ |
|----------------------------------------|----|
| RecyclerView con Android Studio        | ✅ |
| Firebase (Auth + Firestore)            | ✅ |
| Picasso para imágenes                  | ✅ |
| URL de imagen guardada en Firestore    | ✅ |
| Autenticación con Google               | ✅ |
| Autenticación con Facebook             | ✅ |
