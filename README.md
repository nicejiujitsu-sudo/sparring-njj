# Sparring NJJ — application Android du minuteur de sparring de Nice Jiu Jitsu

## Changements

- Appui long : le clic suivant un appui maintenu est ignoré pour éviter la reprise immédiate après une pause.
- Changement de partenaire : annonce à mi-repos, y compris pour les 15 secondes du positionnel.
- Signature : aucune clé ni aucun mot de passe dans ces sources. Le workflow utilise les secrets GitHub. La publication devient une action manuelle.
- Les 33 fichiers audio proviennent de l'APK fourni.

## Signature et première installation

La clé précédemment publiée (version v1.2) est considérée comme compromise et n'est plus utilisée. Une nouvelle clé (alias `njj`, RSA 3072, PKCS12) a été créée hors du dépôt ; sa sauvegarde privée est conservée par le président du club. Le fichier et les mots de passe ne doivent pas être ajoutés à Git. Dans les secrets Actions du dépôt, définir NJJ_KEYSTORE_B64 (contenu du fichier encodé en base64), NJJ_STORE_PASSWORD et NJJ_KEY_PASSWORD. Base64 ne chiffre pas la clé. Stocker ces valeurs uniquement dans les secrets ou un gestionnaire adapté.

La nouvelle clé ne permettra généralement pas une mise à jour par-dessus l'ancienne installation signée avec la clé compromise. Désinstaller l'ancienne version avant d'installer la nouvelle si Android refuse la mise à jour. La désinstallation peut effacer les réglages et l'historique locaux.

Si la clé précédente a été publiée, retirer les anciennes versions de la distribution, supprimer les secrets du dépôt et traiter l'historique Git. Cela ne retire pas les copies déjà obtenues. Ne jamais réutiliser cette clé.

## Construction

Avec Java 17, Android SDK 34 et Gradle 8.9, définir NJJ_KEYSTORE_PATH, NJJ_STORE_PASSWORD et NJJ_KEY_PASSWORD dans l'environnement avant de lancer `gradle :app:assembleRelease`.

Sur GitHub Actions, une compilation crée un artefact téléchargeable. Pour publier, lancer manuellement le workflow avec l'option publish. Le workflow exige les trois secrets. Avant publication, tester l'APK sur le Poco.

## Tests sur téléphone

Vérifier la pause par appui long, la reprise, le changement de partenaire au milieu du repos, les annonces et les bips sur Bluetooth, puis les commandes YouTube Music. Le fonctionnement en arrière-plan reste à vérifier.

## Source web

La page Android se trouve dans app/src/main/assets/index.html, et les voix dans app/src/main/assets/audio. Pour un hébergement web, copier le contenu du dossier assets vers le serveur en conservant les chemins relatifs.
