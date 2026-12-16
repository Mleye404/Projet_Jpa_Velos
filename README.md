# Projet JPA - Vente de vélos

Mouhamadou Leye, MILIA 2

Le projet utilise les deux bases `production` et `vente` données avec le sujet. Je suis parti des tables existantes pour générer les entités, puis j'ai fait les controllers demandés.

## Lancer le projet

Il faut Java 25 et MySQL 8.

Restaurer les bases :

```
mysql -u root -p < vente_velos.sql
```

Ensuite définir `DB_USER` et `DB_PWD` (utilisateur et mot de passe MySQL) dans les variables d'environnement d'IntelliJ et lancer `VenteVelosApiApplication`. L'utilisateur doit avoir les droits sur les deux bases.

L'application tourne sur le port 8090 :

- http://localhost:8090/employes
- http://localhost:8090/produits
- http://localhost:8090/stocks
- http://localhost:8090/clients
- http://localhost:8090/swagger-ui.html

## Ce qui a été fait

**1. Bases de données**

J'ai restauré le backup avec `source vente_velos.sql` dans MySQL. Pour vérifier, j'ai compté les lignes : 321 produits, 939 lignes de stock, 10 employés.

**2. Projet Spring**

Le projet est connecté à la base `production`. Je n'ai pas mis de `ddl-auto` dans `application.yaml` puisque les tables existent déjà.

**3. Entités**

Elles sont générées avec IntelliJ (Create JPA Entities from DB). J'ai ensuite modifié quelques points :

- `catalog = "vente"` ou `catalog = "production"` dans `@Table`, parce que les tables sont dans deux bases différentes
- suppression des `@OnDelete`, qui ne servent pas ici
- `actif` en `Boolean` au lieu de `Byte`

`stock` et `article_commande` ont une clé primaire sur deux colonnes, d'où les classes `StockId` et `ArticleCommandeId`.

**4. Liste des employés** : `/employes`

Affiche les employés avec le nom de leur magasin et de leur manager. Le manager peut être null.

**5. Liste des produits** : `/produits`

Affiche les produits avec leur marque et leur catégorie.

**6. Stock restant** : `/stocks`

Un produit peut être en stock dans plusieurs magasins, donc je fais la somme des quantités par produit. La requête est dans `StockRepository`. Les produits 314 à 321 n'ont aucune ligne dans la table `stock` : avec le `left join` ils sont quand même affichés, avec 0.

**7. Héritage**

`Employe` et `Client` héritent de `Personne`, qui contient le prénom, le nom, l'email et le téléphone. Avec `@MappedSuperclass`, il n'y a pas de table `personne` dans la base. L'id est resté dans chaque classe, car il est auto-incrémenté pour `client` mais pas pour `employe`.

**8. Vérification**

Après l'héritage, j'ai relancé l'application et testé à nouveau `/employes`, `/produits` et `/stocks`. Les trois marchent toujours.

**9. Adresse**

La classe `Adresse` (`@Embeddable`) contient la rue, la ville, l'état et le code zip. Elle est utilisée dans `Magasin` et `Client` avec `@Embedded`. Les colonnes n'ont pas changé dans la base.

Pour voir le résultat, j'ai ajouté `/clients`, qui affiche les clients avec leur adresse. Ce n'était pas demandé, mais ça permet de vérifier les questions 7 et 9 en même temps.
