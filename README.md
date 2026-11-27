# TP6 : Service Banque en CORBA

## Étape 2 : Développement du serveur

### 2.1 Interface IDL

Le fichier `Banque.idl` déclare le module, la structure `Compte`, le type `tabComptes` et l'interface distante `IBanqueRemote`.

<img width="506" height="397" alt="Capture d&#39;écran 2026-11-27 214458" src="https://github.com/user-attachments/assets/df3445cf-7cbb-4017-9fae-fe61b3ec0c59" />


### 2.2 Compilation de l'IDL

Commande utilisée : `idlj -fall -v Banque.idl`. Elle génère le Stub, le Skeleton (POA), les Helpers et les Holders.

<img width="907" height="113" alt="Capture d&#39;écran 2026-11-27 220448" src="https://github.com/user-attachments/assets/d727032d-293b-4d51-9558-afe7936e4f1d" />


### 2.3 Implémentation du servant `BanqueImpl`

La classe hérite de `IBanqueRemotePOA`. Les comptes sont stockés dans une `HashMap` et les méthodes sont `synchronized` pour gérer les accès concurrents.

<img width="757" height="349" alt="Capture d&#39;écran 2026-11-27 221644" src="https://github.com/user-attachments/assets/4cd7f27c-1775-4454-b218-e573d46fc722" />
<img width="792" height="329" alt="Capture d&#39;écran 2026-11-27 221651" src="https://github.com/user-attachments/assets/d917fdce-e09e-4526-8d26-5a74c1f0dc82" />
<img width="739" height="418" alt="Capture d&#39;écran 2026-11-27 221657" src="https://github.com/user-attachments/assets/4fcc3d04-01e5-4b1f-a46d-bfc4808acea6" />


### 2.4 Configuration JNDI

Le fichier `jndi.properties` indique l'adresse du service de noms (port 900).

<img width="635" height="32" alt="Capture d&#39;écran 2026-11-27 221705" src="https://github.com/user-attachments/assets/b20ef9e6-5f1a-470c-9ef4-332a9e938e07" />


### 2.5 Classe `BanqueServer`

Elle initialise l'ORB, récupère le RootPOA et active le POAManager, configure JNDI, crée le servant, l'enregistre sous le nom `BK`, puis met l'ORB en attente des requêtes.

<img width="752" height="552" alt="Capture d&#39;écran 2026-11-27 221720" src="https://github.com/user-attachments/assets/8a14fc59-cb08-45bd-8bed-77424f72fd0f" />


---

## Étape 3 : Développement du client

Le projet client contient les copies de `Banque.idl` et `jndi.properties`, recompilés avec `idlj`. La classe `BanqueClient` récupère la référence via JNDI, la convertit avec `IBanqueRemoteHelper.narrow()` pour obtenir le Stub, puis teste chaque méthode.

---

## Étape 4 : Exécution

L'ordre de lancement est : **annuaire → serveur → client**.

### 4.1 Lancement du Naming Service (`tnameserv`)

<img width="752" height="552" alt="Capture d&#39;écran 2026-11-27 221720" src="https://github.com/user-attachments/assets/d7b182da-f6fa-42f4-882e-b2f1b6d6f1fd" />

### 4.2 Lancement du serveur

<img width="820" height="176" alt="Capture d&#39;écran 2026-11-27 224359" src="https://github.com/user-attachments/assets/df19f1cc-784d-47db-8319-eb470d2accca" />


### 4.3 Lancement du client

<img width="708" height="329" alt="Capture d&#39;écran 2026-11-27 224505" src="https://github.com/user-attachments/assets/54a500a5-d45a-45d6-9239-f8c275bb069e" />


Résultat : le client crée deux comptes, verse 300, retire 200, consulte le compte 2, liste tous les comptes et convertit 100 € en 340 DT (taux fixé à 3,4).
