# CinéStream – application Android de catalogue de films (Kotlin + Jetpack Compose)

Application originale inspirée des interfaces de streaming : bannière vedette,
rangées d'affiches, recherche, fiche film, bande-annonce, « Ma liste ».
Les données viennent de l'API gratuite TMDB.

## Lancer le projet
1. Créez un compte gratuit sur https://www.themoviedb.org et générez une clé API (v3).
2. Copiez `local.properties.example` en `local.properties` et remplacez la clé.
3. Ouvrez le dossier dans Android Studio (Koala ou plus récent, JDK 17), laissez Gradle synchroniser.
4. Lancez sur un émulateur ou un téléphone.
5. Pour obtenir un APK : Build > Build Bundle(s) / APK(s) > Build APK(s).

## Notes
- « Ma liste » est gardée en mémoire (perdue à la fermeture) ; Room ou DataStore permettrait de la conserver.
- Les bandes-annonces s'ouvrent dans YouTube ; l'application ne diffuse pas de films complets.
- Données et images : TMDB (mention « This product uses the TMDB API but is not endorsed or certified by TMDB » à conserver).

## Obtenir l'APK sans Android Studio (GitHub Actions)
1. Créez un dépôt GitHub et poussez ce dossier (branche `main`).
2. Dépôt > Settings > Secrets and variables > Actions > New repository secret :
   nom `TMDB_API_KEY`, valeur = votre clé TMDB.
3. Onglet Actions > « Build APK » > Run workflow.
4. Une fois terminé, téléchargez l'artefact `CineStream-apk` (contient `app-debug.apk`).
5. Sur le téléphone, autorisez l'installation depuis des sources inconnues et installez l'APK.
