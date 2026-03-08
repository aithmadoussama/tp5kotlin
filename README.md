# Kotlin Recursion Lab – Factorial

## Description

Ce laboratoire montre trois façons de calculer la **factorielle d’un nombre en Kotlin** :

1. Version **itérative**
2. Version **récursive**
3. Version **récursive avec trace**

L'objectif est de comprendre :

- la **récursion**
- le **cas de base (base case)**
- le fonctionnement des **appels récursifs**

---

# Définition de la factorielle

La **factorielle** d’un nombre `n` est définie par :

    n! = n × (n-1) × (n-2) × ... × 1

Exemples :

    1! = 1
    4! = 4 × 3 × 2 × 1 = 24
    5! = 5 × 4 × 3 × 2 × 1 = 120

---

# Implémentations

## 1️⃣ Version itérative

Utilise une **boucle for** pour calculer la factorielle.

```kotlin
fun factorialIterative(number: Int): Int {
    var accumulator = 1

    for (i in 1..number) {
        accumulator = accumulator * i
    }

    return accumulator
}
```

Avantages :

- simple
- rapide
- pas de surcharge de pile

---

## 2️⃣ Version récursive

La fonction s'appelle **elle-même** jusqu'à atteindre le **cas de base**.

```kotlin
fun factorialRecursive(number: Int): Int {
    if (number <= 1) {
        return 1
    }

    return factorialRecursive(number - 1) * number
}
```

Principe :

    factorialRecursive(4)
    = 4 × factorialRecursive(3)
    = 4 × 3 × factorialRecursive(2)
    = 4 × 3 × 2 × factorialRecursive(1)
    = 4 × 3 × 2 × 1
    = 24

---

## 3️⃣ Version récursive avec trace

Cette version affiche **chaque appel récursif** pour visualiser l'exécution.

```kotlin
fun factorialTrace(number: Int): Int {
    println("Appel de factorialTrace($number)")

    if (number <= 1) {
        println("Base case atteint pour $number, retour 1")
        return 1
    }

    val result = factorialTrace(number - 1) * number
    println("Retour de factorialTrace($number) = $result")
    return result
}
```

---

# Programme principal

```kotlin
fun main() {
    println("Lab récursion – Factorielle")

    println("factorialIterative(1) = " + factorialIterative(1))
    println("factorialIterative(4) = " + factorialIterative(4))
    println("factorialIterative(5) = " + factorialIterative(5))

    println("=== Version itérative ===")
    println("factorialIterative(4) = " + factorialIterative(4))

    println("=== Version récursive ===")
    println("factorialRecursive(4) = " + factorialRecursive(4))
    println("factorialRecursive(5) = " + factorialRecursive(5))

    println("=== Trace récursive ===")
    val r = factorialTrace(4)
    println("Résultat final = $r")
}
```

---

# 🖥 Exemple de sortie

<img width="1051" height="541" alt="Capture d’écran du 2026-03-08 14-15-45" src="https://github.com/user-attachments/assets/7cd2f963-5f33-4a64-92c9-d4fb41a3410d" />


# 🎯 Objectifs pédagogiques

Après ce lab, l’étudiant doit être capable de :

- comprendre la **récursion**
- identifier le **cas de base**
- suivre les **appels récursifs**
- comparer **récursion et itération**

---

# 🛠 Technologies

- Kotlin
- Programmation récursive
- Application console

---
