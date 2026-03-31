# Projet analyse syntaxique : language d'opérations sur vecteurs

Johan Le Fol, groupe A22

## Fonctionnalités

Comme décrit dans le fichier ArrayOperations.g4, les fonctionnalités du languqge sont:
- Déclaration de variables de type int ou array
- Affectation ou réaffectations des variables avec des valeurs du bon type.
- Utilisation de différentes fonctions sur des vecteurs (sum, prod, min, max, secondmin, secondmax, median, sort)
- Fonctions sur 2 vecteurs (intersection, union, difference)
- Les fonctions peuvent être appelées sur des variables si elles sont du bon type
- L'instruction `print` permet d'afficher une variable dans la sortie standard
- D'autres fonctionnalités auraient pu êtres réalisés en utilisant des outils de génération de code, mais dans un souci de pédagogie, j'ai préféré ne pas réaliser plus de "Bonus" et plutot chercher à réaliser le maximum possible dans le temps imparti en comprenant le code fourni.

## Architecture

le projet est découpé en plusieurs packages:

### antlr
Contient le fichier .g4 ainsi que tous les fichiers générés automatiquement par ANTLR.
Nottament, ce package contient la classe `ArrayOperationBaseVisitor` qui est utilisé dans tous les visiteurs.

### apps
C'est ici que se trouvent les programmes principaux:
- `ArrayLanguageApp`: l'interpréteur principal, permet d'éxécuter un fichier se trouvant dans le dossier `tests`, et affiche les potentielles erreures syntaxiques et sémantiques.
- `ProduceTheModel`: Crée le modèle du programme, mais sans l'éxécuter.

### evaluationVisitor
Visiteur principal de l'interpréteur, ainsi que les différentes classes liées (Listener d'erreurs syntaxiques et classe variable pour la table des symboles).

### model
Contient toutes les classes du modèle pour représenter le programme sous forme d'objets.

### ParseTreeVisitor
Différents visiteurs permettant de visiter chaque type d'instruction ou partie du programme.


## Tester la grammaire
Pour tester la le language, il suffit de compiler le programme principal (`ArrayLanguageApp`) et de l'éxécuter avec comme paramètre le fichier à éxécuter
Dans le cas de IntelliJ, il est possible de créer une configuration en choisissant la classe `ArrayLanguageApp` comme cible et en entrant `tests/$Prompt$` comme paramètres. L'IDE demandera alors un nom de fichier au lancement de l'application.

Les différents fichiers de tests sont:
### test_affect
Ce test déclare 2 variables et leur affecte une valeur.
les 2 variables sont ensuite affichées
le retours attendu est donc:
```
[10, 20, 30]
10
```
### test_simpleops
Ce test déclare une variable par opération simple, éxécute chaque opération simple sur différents vecteurs, et affiche le résultat.
la trace attendue est donc:
```
14
24
9
1
7
2
4
[1, 2, 3, 4, 5]
```
### test_complexops
Ce test éxécute chaque opération complexe (opérations sur 2 vecteurs) et en affiche le résultat
Les vecteurs d'entrée sont [1, 2, 3, 4, 5] et [3, 4, 5, 6, 7]
la trace attendue est donc:
```
[3, 4, 5]
[1, 2, 3, 4, 5, 6, 7]
[1, 2]
[6, 7]
```
### test_variable_ops
Ce fichier teste la fonctionnalité de passer des variables aux opérations au lieu de vecteurs bruts.
Le test déclare donc un vecteur, le donne en paramètre a différentes opérations et en affiche le résultat.
la trace attendur est donc:
```
8
12
[1, 3, 4]
```
### test_initdecl
Ce fichier teste la fonctionnalité de déclarer et initialiser une variable sur la meme ligne.
Le test déclare et initialise donc 2 variables, un int et un array.
la trace attendue est donc
```
42
[1, 2, 3, 4, 5]
```

### test_err_typemismatch
Ce test cause une erreur de types en déclarant une variable de type int et en lui affectant un array.
Le test utilise ausse cette variable int comme opérande d'une opération, ce qui cause aussi une erreur.
la trace attendue est donc une erreur:
```
Semantic errors detected:
  Error: type mismatch for variable x (expected int but got array)
  Error: operand x is not an array
```
### test_err_undeclared
Ce test tente d'afficher une variable non déclarée, puis tente de lui affecter une valeur.
Une opération est aussi appelée avec comme paramètre une variable non déclarée.
Ce code produit donc 3 erreurs:
```
Semantic errors detected:
  Error: variable x not declared.
  Error: operand v not declared.
  Error: variable x not declared.
```
### test_err_uninitialized
Ce test déclare 2 variables et tente d'afficher la première et d'utiliser l'autre comme paramètre d'une opération.
Cela produit donc 2 erreurs:
```
Semantic errors detected:
  Error: variable x not initialized.
  Error: variable v not initialized.
```
