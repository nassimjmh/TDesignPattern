# État / State (TD7)

> Corrigé : `etat/digicode` et `etat/state` (extraits de `td7.jar`). `etat/naif` (réponse à la question 1) et le `Main` racine sont des compléments écrits ici.

## Intention

Permettre de modifier le comportement d'un objet lorsque son état interne change.

Famille : **comportement**.

## UML global (cours)

```
 +----------------------+  etat   +---------------------------+
 |  Context             |-------->|   «interface» State       |
 +----------------------+  1      +---------------------------+
 | - etat : State       |         | + handle(c : Context)     |
 | + request()          |         +---------------------------+
 | + setEtat(s : State) |                  ^            ^
 +----------------------+                  |            |
   request() : etat.handle(this)   +----------------+ +----------------+
                                   | ConcreteStateA | | ConcreteStateB |
                                   +----------------+ +----------------+
                                   | + handle(c) :  | | + handle(c)    |
                                   |  c.setEtat(    | +----------------+
                                   |   new StateB())|
                                   +----------------+
```

À retenir : le **contexte** garde une référence vers l'état courant et lui **délègue** ses requêtes. Ce sont les **états** (ou le contexte) qui décident de la transition. Le client ne voit jamais les classes d'état.

## UML de l'exercice (digicode "a b c" : corrigé)

Machine à états : `0 --a--> 1 --b--> 2 --c--> 3 (OK, la porte s'ouvre)`. Toute autre touche mène à `notOK`, d'où l'on ne sort plus.

```
 +--------------------------+ currentState +----------------------------+
 |        Digicode          |------------->|   «abstract» State         |
 +--------------------------+              +----------------------------+
 | - currentState : State   |              | + handle(k : char) : State |
 | + push(entry : char)     |              |   return new StateNotOK()  |
 | + main(args)             |              +----------------------------+
 +--------------------------+                 ^      ^      ^      ^      ^
                                              |      |      |      |      |
                                          State0  State1  State2  State3  StateNotOK
 push(c) : currentState = currentState.handle(c)

 State0.handle     : k == 'a' ? new State1() : super.handle(k)
 State1.handle     : k == 'b' ? new State2() : super.handle(k)
 State2.handle     : k == 'c' ? "Porte ouverte !" + new State3() : super.handle(k)
 State3.handle     : new State3()      (état final)
 StateNotOK        : ne redéfinit rien (hérite : new StateNotOK())
```

Rôles : Context = `Digicode`, State = `State`, ConcreteState = `State0` à `State3` et `StateNotOK`.

Points clés du corrigé :

- `State` est une **classe abstraite** (et non une interface) car elle fournit le **comportement par défaut** : mener à `StateNotOK`. Chaque état ne redéfinit que la transition valide et appelle `super.handle(k)` sinon.
- `handle` **retourne** l'état suivant : les états n'ont pas besoin de connaître le `Digicode`.

## Réponses aux questions du TD

1. **Sans pattern** : voir `etat/naif/DigicodeNaif` (état = constante entière, `appuyer` = gros `switch`).
2. **Test** : le `main` de `Digicode` lit les touches `a`, `b`, `c`, `d` ; toute autre saisie arrête le programme.
3. **Inconvénients de la version naïve** : pour changer le code (`"a c d c"`), il faut **modifier le `switch`** ; la logique de **tous les états est mélangée** dans une seule méthode ; ajouter un état = retoucher le code existant (non respect du principe ouvert/fermé).
4. et 5. **Pattern État** : le diagramme et les classes ci-dessus.
6. **Changer le code pour `"a b b a"`** (non fourni dans le corrigé) : il faut une classe d'état de plus. `State2` attend `b` et mène à un nouvel état qui attend `a`, affiche « Porte ouverte ! » et mène à l'état final. `Digicode` ne change pas.

## Pièges d'examen

- **État vs Stratégie** : même structure (contexte + interface + classes concrètes). Dans **État**, l'objet **change lui-même** d'état au fil du temps (les transitions sont dans les états) ; dans **Stratégie**, c'est le **client** qui choisit l'algorithme, et il ne change pas tout seul.
- Les états sans attribut peuvent être **partagés** (un seul objet par classe, poids-mouche) au lieu d'être recréés (`new State1()`) à chaque transition.
- Qui décide de la transition : le contexte ou les états ? Ici ce sont les états (plus souple, mais ils connaissent leurs successeurs).

## Arborescence

Les sous-packages `digicode/` et `state/` reprennent ceux de `td7.jar`.

```
etat/
├── digicode/
│   └── Digicode.java
├── naif/
│   └── DigicodeNaif.java
├── state/
│   ├── State.java
│   ├── State0.java
│   ├── State1.java
│   ├── State2.java
│   ├── State3.java
│   └── StateNotOK.java
└── Main.java
```

## Lancer

Depuis la racine du dépôt (PowerShell) :

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src/etat -Filter *.java).FullName
java -cp out etat.Main
java -cp out etat.digicode.Digicode
java -cp out etat.naif.DigicodeNaif
```

Ou directement dans IntelliJ : clic droit sur `etat/Main.java` > Run.
