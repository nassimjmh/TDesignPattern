# État / State (TD7)

> **Pas encore de corrigé** pour ce TD : `etat/digicode` est ma proposition pour étudier le pattern, à comparer avec la correction quand elle arrivera. Seule la partie « État » du TD7 est ajoutée (pas la partie Stratégie).

## Intention

Permettre à un objet de **modifier son comportement quand son état interne change** : l'objet semble changer de classe. Chaque état devient une classe, et les `if` / `switch` sur l'état disparaissent.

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

## UML de l'exercice (digicode "a b c")

Machine à états : `0 --a--> 1 --b--> 2 --c--> 3 (OK, la porte s'ouvre)`. Toute autre touche mène à `notOK`, d'où l'on ne sort plus.

```
 +--------------------------+  etat   +----------------------------+
 |        Digicode          |-------->|      «interface» Etat      |
 +--------------------------+         +----------------------------+
 | - etat : Etat = Etat0    |         | + appuyer(d : Digicode, c) |
 | + appuyer(c : char)      |         +----------------------------+
 | + setEtat(e : Etat)      |             ^      ^      ^      ^      ^
 | + ouvrirPorte()          |             |      |      |      |      |
 +--------------------------+          Etat0  Etat1  Etat2  Etat3  EtatNotOK
   appuyer(c) : etat.appuyer(this, c)

 Etat0.appuyer  : c == 'a' ? setEtat(new Etat1())  : setEtat(new EtatNotOK())
 Etat1.appuyer  : c == 'b' ? setEtat(new Etat2())  : setEtat(new EtatNotOK())
 Etat2.appuyer  : c == 'c' ? setEtat(new Etat3()) + ouvrirPorte() : setEtat(new EtatNotOK())
 Etat3, EtatNotOK : ne font rien (on reste dans l'état)
```

Rôles : Context = `Digicode`, State = `Etat`, ConcreteState = `Etat0`, `Etat1`, `Etat2`, `Etat3`, `EtatNotOK`.

## Réponses aux questions du TD

1. **Sans pattern** : voir `etat/naif/DigicodeNaif` (état = constante entière, `appuyer` = gros `switch`).
2. **Test** : le `main` du `Digicode` de base (fourni) est conservé dans `Digicode` et `DigicodeNaif` : on tape les touches `a`, `b`, `c`, `d` séparées par des espaces ou des retours à la ligne, toute autre saisie arrête le programme. `Main` lance en plus des séquences scriptées.
3. **Inconvénients de la version naïve** : pour changer le code (`"a c d c"`), il faut **modifier le `switch`** (et les constantes) ; la logique de **tous les états est mélangée** dans une seule méthode qui grossit ; ajouter un état = retoucher tout le code existant (non respect du principe ouvert/fermé) ; le `switch` est dupliqué dès qu'une 2e méthode dépend de l'état.
4. et 5. **Pattern État** : le diagramme et les classes ci-dessus. Chaque état ne connaît que sa propre transition.
6. **Changer le code pour `"a b b a"`** : il faut une classe d'état de plus (`0, 1, 2, 3, OK`) car il y a une touche de plus. `Etat2` attend `b` (et non `c`) et mène vers un nouvel état qui attend `a` ; l'ancien `Etat3` devient l'état final (porte ouverte). `Digicode` et le client ne changent pas : seules les classes d'état concernées sont touchées.

## Pièges d'examen

- **État vs Stratégie** : même structure (contexte + interface + classes concrètes). Dans **État**, l'objet **change lui-même** d'état au fil du temps (les transitions sont dans les états) ; dans **Stratégie**, c'est le **client** qui choisit l'algorithme, et il ne change pas tout seul.
- Les états sans attribut peuvent être **partagés** (un seul objet par classe, poids-mouche) au lieu d'être recréés (`new Etat1()`) à chaque transition.
- Qui décide de la transition : le contexte ou les états ? Ici ce sont les états (plus souple, mais ils connaissent leurs successeurs).

## Arborescence

```
etat/
├── digicode/
│   ├── etat/
│   │   ├── Etat.java
│   │   ├── Etat0.java
│   │   ├── Etat1.java
│   │   ├── Etat2.java
│   │   ├── Etat3.java
│   │   └── EtatNotOK.java
│   └── Digicode.java
├── naif/
│   └── DigicodeNaif.java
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
