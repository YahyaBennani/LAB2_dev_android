# video de lab 2

https://github.com/user-attachments/assets/e1be9b68-8f44-498c-9b87-1b5eff2e7b07



## Fonctionnalités

| Fonctionnalité | Description |
|---|---|
|  **Surface** | Saisie de la surface habitable en m² |
|  **Pièces** | Saisie du nombre de pièces |
|  **Piscine** | Case à cocher pour la majoration piscine |
|  **Validation** | Messages d'erreur si champ vide ou valeur ≤ 0 |
|  **Détail** | Affichage ligne par ligne de chaque composante |
|  **Reset** | Réinitialisation complète du formulaire |

---

## Structure du projet

```
app/src/main/
├── java/com/example/impots/
│   └── MainActivity.java          ← Logique + calcul
└── res/
    └── layout/
        └── activity_main.xml      ← Interface utilisateur
```

## Formule de calcul

```
Total = (surface × 12,50 €) + (nb_pièces × 85,00 €) + (piscine ? 200,00 € : 0 €)
```

| Composante | Taux | Base |
|---|---|---|
| Taxe foncière (surface) | 12,50 € | par m² |
| Taxe d'habitation (pièces) | 85,00 € | par pièce |
| Majoration piscine | 200,00 € | forfait fixe |

## Explication des fichiers

### `MainActivity.java`

#### Variables d'instance

```java
private EditText     editSurface;
private EditText     editPieces;
private CheckBox     checkPiscine;
private LinearLayout layoutResultat;
// ...

private static final double TAUX_SURFACE = 12.50;
private static final double TAUX_PIECE   = 85.00;
private static final double TAXE_PISCINE = 200.00;
```

- Les composants sont déclarés en `private` au niveau de la classe pour être accessibles dans toutes les méthodes.
- Les taux sont `static final` (constantes) : une seule valeur partagée, non modifiable.

---

#### `onCreate()` — initialisation

```java
setContentView(R.layout.activity_main);   // charge le XML
layoutResultat.setVisibility(View.GONE);  // cache le résultat au départ
btnCalculer.setOnClickListener(v -> calculer());
btnReset.setOnClickListener(v -> reinitialiser());
```

#### `calculer()` — validation + calcul

```java
// 1. Récupération des valeurs saisies
String strSurface = editSurface.getText().toString().trim();

// 2. Vérification champ vide
if (strSurface.isEmpty()) {
    editSurface.setError("Champ obligatoire");
    return;
}

// 3. Conversion String → nombre
double surface = Double.parseDouble(strSurface);

// 4. Vérification valeur logique
if (surface <= 0) {
    editSurface.setError("Valeur invalide");
    return;
}

// 5. Calcul
double partSurface = surface * TAUX_SURFACE;
double partPiscine = checkPiscine.isChecked() ? TAXE_PISCINE : 0;
```

Flux de validation en 4 étapes : champ vide → conversion → valeur logique → calcul. Si une étape échoue, `return` arrête la méthode immédiatement.

---

#### `reinitialiser()` — remise à zéro

```java
editSurface.setText("");
editPieces.setText("");
checkPiscine.setChecked(false);
layoutResultat.setVisibility(View.GONE);
editSurface.requestFocus();
```

Efface les champs, décoche la piscine, cache le résultat et replace le curseur sur le premier champ.

---

### `activity_main.xml`

#### Structure générale

```
ScrollView                         ← défilement si écran trop petit
  └── LinearLayout (vertical)      ← conteneur principal
        ├── TextView                ← titre
        ├── TextView                ← sous-titre
        ├── TextView + EditText     ← champ surface
        ├── TextView + EditText     ← champ pièces
        ├── LinearLayout horizontal ← zone piscine (CheckBox)
        ├── Button                  ← Calculer
        ├── Button                  ← Réinitialiser
        └── LinearLayout            ← zone résultat (cachée par défaut)
              ├── TextView           ← détail surface
              ├── TextView           ← détail pièces
              ├── TextView           ← détail piscine (conditionnel)
              ├── View               ← séparateur horizontal
              └── TextView           ← total en gras
```

#### Points importants du XML

```xml
<!-- ScrollView permet de défiler si l'écran est petit -->
<ScrollView android:fillViewport="true">

<!-- inputType contrôle le clavier affiché -->
<EditText android:inputType="numberDecimal"/>  <!-- chiffres + virgule -->
<EditText android:inputType="number"/>          <!-- chiffres entiers -->

<!-- fond natif Android, aucun fichier drawable requis -->
<EditText android:background="@android:drawable/edit_text"/>

<!-- visibility="gone" : invisible ET sans espace réservé -->
<LinearLayout android:visibility="gone"/>
```
## Exemple de calcul

**Maison de 90 m², 5 pièces, avec piscine :**

| Composante | Calcul | Montant |
|---|---|---|
| Surface | 90 × 12,50 € | 1 125,00 € |
| Pièces | 5 × 85,00 € | 425,00 € |
| Piscine | forfait | 200,00 € |
| **TOTAL** | | **1 750,00 €** |
