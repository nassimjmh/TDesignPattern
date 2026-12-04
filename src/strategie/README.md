# Stratégie / Strategy (TD7)

> Corrigé : `strategie/shifumi` et `strategie/strategy` (extraits de `td7.jar`). Le `Main` racine est une démonstration sans saisie écrite ici.

## Intention

Définir une **famille d'algorithmes**, **encapsuler** chacun d'eux, et les rendre **interchangeables**.

Utiliser différents algorithmes **identiques sur le plan conceptuel** en fonction du **contexte**.

Permettre aux algorithmes d'**évoluer indépendamment des clients** qui les utilisent.

Famille : **comportement**.

## UML global (cours)

```
 +------------------------+ strategy +---------------------------+
 |  Context               |--------->|  «interface» Strategy     |
 +------------------------+  1       +---------------------------+
 | - strategy : Strategy  |          | + algorithm()             |
 | + operation()          |          +---------------------------+
 +------------------------+                   ^             ^
   operation() : strategy.algorithm()         |             |
                                   +-------------------+ +-------------------+
                                   | ConcreteStrategyA | | ConcreteStrategyB |
                                   +-------------------+ +-------------------+
                                   | + algorithm()     | | + algorithm()     |
                                   +-------------------+ +-------------------+
```

Le **client** choisit la stratégie concrète et la donne au contexte (ici par le constructeur).

## UML de l'exercice (pierre-feuille-ciseaux : corrigé)

```
 +----------------------------+ strategy +----------------------------+
 |          Player            |--------->|   «interface» Strategy     |
 +----------------------------+          +----------------------------+
 | - name : String            |          | + getAttack() : Attack     |
 | - score : int              |          +----------------------------+
 | - strategy : Strategy      |              ^          ^          ^
 | + Player(name, strategy)   |              |          |          |
 | + play() : Attack          |    RandomStrategy  SameAttackStrategy  InteractiveStrategy
 | + addPoints(points : int)  |                    - attack : Attack   - sc : Scanner {static}
 | - fight(p1, p2, nbTurns)   |
 +----------------------------+          «enum» Attack : PIERRE, FEUILLE, CISEAUX
                                         + compare(a : Attack) : int
 play() : return strategy.getAttack()
```

Rôles : Context = `Player`, Strategy = `Strategy`, ConcreteStrategy = `RandomStrategy`, `SameAttackStrategy`, `InteractiveStrategy`.

`Attack.compare` renvoie un nombre positif si `this` gagne : cas particulier pierre / ciseaux, sinon l'ordre de l'`enum` suffit (feuille > pierre, ciseaux > feuille).

**Différence avec le corrigé d'origine** : dans `Player.fight`, la condition du second joueur utilisait `a1.compareTo(a2) < 0` (ordre de l'`enum`) au lieu de `a1.compare(a2) < 0`. Avec ciseaux contre pierre, le point du joueur 2 était perdu. C'est corrigé ici.

L'énoncé parle d'une méthode `ajouterUnPoint()` et `jouer()` ; le corrigé les nomme `addPoints(int)` et `play()`.

## Question 6 : `LayoutManager`

`java.awt.Container` est le **contexte** : il garde un `LayoutManager` (la **stratégie**) et lui délègue le placement de ses composants. `BorderLayout`, `FlowLayout`, `GridLayout` sont des **stratégies concrètes**, interchangeables avec `setLayout(...)` sans modifier le conteneur.

## Pièges d'examen

- **Stratégie vs État** : même structure. En Stratégie le **client** choisit l'algorithme ; en État l'objet **change lui-même** d'état.
- **Stratégie vs Patron de méthode** : composition (changeable à l'exécution) contre héritage (fixé à la compilation).
- Ajouter une stratégie = une nouvelle classe, sans toucher à `Player` (principe ouvert/fermé).

## Arborescence

Les sous-packages `shifumi/` et `strategy/` reprennent ceux de `td7.jar`.

```
strategie/
├── shifumi/
│   ├── Attack.java
│   └── Player.java
├── strategy/
│   ├── InteractiveStrategy.java
│   ├── RandomStrategy.java
│   ├── SameAttackStrategy.java
│   └── Strategy.java
└── Main.java
```

## Lancer

Depuis la racine du dépôt (PowerShell) :

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src/strategie -Filter *.java).FullName
java -cp out strategie.Main
java -cp out strategie.shifumi.Player
```

Ou directement dans IntelliJ : clic droit sur `strategie/Main.java` > Run.
