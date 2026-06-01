# Lab22 - Android JNI & C++ Integration ⚡
>### Auteur : AIT OURAJLI MOHAMED

Bienvenue dans le dépôt du **Lab22** ! Ce projet Android est une démonstration complète de la communication entre le monde Java et le monde natif C++ en utilisant **JNI (Java Native Interface)**, le **NDK**, et **CMake**.

## 📸 Aperçu de l'Interface JNI Dashboard

![Screenshot Lab22 JNI](screenshot.png)

## 🛠️ Pourquoi ce projet ?

L'intégration de code C/C++ dans une application Android est essentielle pour plusieurs cas d'usage industriels :
1. **Performance Extreme** : Algorithmes mathématiques lourds, traitement d'image (OpenCV), moteurs 3D (OpenGL/Vulkan), ou encodage vidéo.
2. **Réutilisation de code** : Intégration de bibliothèques historiques écrites en C/C++.
3. **Sécurité accrue** : Rendre le code (légèrement) plus difficile à décompiler et analyser (Reverse Engineering) qu'un simple fichier `.apk` Java/Kotlin.

## 🚀 Fonctionnalités Implémentées

Ce laboratoire est découpé en plusieurs opérations natives qui augmentent en complexité :

1. **Hello World Natif** (`helloFromJNI`) : L'appel le plus basique. Le code C++ génère une chaîne de caractères et la renvoie au Java.
2. **Calcul Factoriel avec Gestion d'Erreur** (`factorial`) : Démontre l'envoi d'un paramètre entier (`jint`). Le C++ calcule le factoriel, intercepte les potentiels dépassements de mémoire (`INT_MAX`), et renvoie le résultat ou un code d'erreur (`-1`, `-2`).
3. **Inversion de Chaîne de Caractères** (`reverseString`) : Démontre la complexité de passer une chaîne `String` Java à du C++. Le C++ utilise `GetStringUTFChars` pour la lire, la retourne avec `std::reverse`, puis utilise impérativement `ReleaseStringUTFChars` pour éviter toute fuite de mémoire (Memory Leak).
4. **Somme d'un Tableau** (`sumArray`) : Envoi d'un `int[]` Java vers un pointeur `jint*` C++, itération native, et libération de la mémoire.
5. **🔥 BONUS : Benchmark Java VS C++** (`benchmarkNative`) : Une fonction qui exécute 10 millions d'itérations mathématiques complexes simultanément en Java et en C++ pour prouver, chrono en main (`System.nanoTime()`), la supériorité de la vitesse d'exécution native !

## ⚙️ Structure C++ (CMake)

- Le fichier de configuration principal est `app/src/main/cpp/CMakeLists.txt`.
- Il compile le fichier source `maito-native-lib.cpp` en une librairie partagée dynamique (`.so`) qui est liée à la librairie de logs d'Android (`log-lib`).
- Côté Java, cette librairie est chargée de force au démarrage de l'application via :
  ```java
  static {
      System.loadLibrary("maito-native-lib");
  }
  ```

---
*Projet réalisé pour la validation du module Android NDK & JNI.*
