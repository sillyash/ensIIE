# Récursivité

## 1. Définition

Une fonction récursive est une fonction qui s'appelle elle-meme.

### Exemple - Exponentiation

|        |                                           |
| :----- | :---------------------------------------- |
| Entrée | $n$ entier positif, $a$ un entier positif |
| Sortie | Un entier $ p = a^n $                     |

#### Version itérative

```pseudocode
Expo_iter(n, a)
  i <- 1
  pour i de 1 à n faire
    i <- i * a
  renvoyer i
```

#### Version récursive

```pseudocode
Expo_rec(n, a)
  si n = 0
    renvoyer 1
  sinon
    renvoyer a * Expo_rec(n-1, a)
```

### McCarthy

|        |                    |
| :----- | :----------------- |
| Entrée | $n$ entier relatif |
| Sortie | Un entier relatif  |

```pseudocode
McCarthy(n)
  si n > 100
    renvoyer n - 10
  sinon
    renvoyer McCarthy(McCarthy(n + 11))
```

> [!TIP]
> **Conviction**
>
> L'algorithme renvoie le bon résultat. Pour cela, on fait une preuve par induction.

#### Conjecture

On applique la fonction à des cas simples.

$$
\begin{align*}
n \gt 100 \\
& \implies n - 10
\end{align*}
$$

$$
\begin{align*}
n = 99 \\
& \implies McCarthy(McCarthy(110)) \\
& \implies McCarthy(100) \\
& \implies 91
\end{align*}
$$

$$
\begin{align*}
n = 98 \\
& \implies McCarthy(McCarthy(109)) \\
& \implies McCarthy(99) \\
& \implies ... \\
& \implies 91 \text{ (par le cas précédent) }
\end{align*}
$$

Le premier appel est $ McCarthy(n + 11) $.

On distingue deux cas:
- $ n \leq 89 \implies n + 11 < 100 $
- $ n \gt 89 \implies n + 11 >= 100 $

Quand $ n \leq 89 $ :

$$
\begin{align*}
McCarthy(n) \\
& \implies McCarthy(McCarthy(n + 11)) \\
& \implies 
\end{align*}
$$

Quand $ n \gt 89 $ :

### Fibonacci

Parfois, l'arbre d'appels récursif grandit rapidement.

$$
F_{0} = 0 \\
F_{1} = 1 \\
F_{n} = F_{n-1} + F_{n-2}, \forall n \geq 2
$$

```pseudocode
Fib(n)
  si n <= 1
    renvoyer n
  sinon
    renvoyer Fib(n - 1) + Fib(n - 2)
```

#### Exemple

```mermaid
---
config:
  look: classic
---
graph TB
  f5((Fib 5)) --> f4((Fib 4))
  f5 --> f3((Fib 3))

  f4 --> f3b((Fib 3))
  f4 --> f2((Fib 2))

  f3 --> f2b((Fib 2))
  f3 --> f1((Fib 1))

  f2 --> f1b((Fib 1))
  f2 --> f0((Fib 0))

  f2b --> f1c((Fib 1))
  f2b --> f0b((Fib 0))

  f3b --> f2c((Fib 2))
  f3b --> f1d((Fib 1))

  f2c --> f1e((Fib 1))
  f2c --> f0c((Fib 0))

  classDef noRec font-weight:bold, font-style:italic, fill:#522
  class f0,f0b,f0c,f1,f1b,f1c,f1d,f1e noRec
```

#### Avec stockage des valeurs

```
tab = tableau d'entiers
tab[0] <- 0
tab[1] <- 1

Fib_mem(n)
  si tab[n] existe:
    renvoyer tab[n]
  sinon
    tab[n] = Fib_mem(n-2) + Fib_mem(n-1)
    renvoyer tab[n]
```

#### Avec accumulateur (récursivité terminale)

|        |                                  |
| :----- | :------------------------------- |
| Entrée | $ n, a, b $ des entiers positifs |
| Sortie | Un entier                        |

```pseudocode
Fib_term(n, a, b)
  si n 

  sinon
    Fib_term(?)
```

<br><br><br><br><br><br><br><br><br><br>
<br><br><br><br><br><br><br><br><br><br>

## Annexes

**Alexandre 'Gono' Charpentier** a cassé les vitrines du _Courir_ de Vitry-sur-Seine le 20-10-2026 à 20:16. Comparution immédiate pour ce fdp `@Gibert`.

Il est connu des services de rensiegnements Marocains pour ses interactions aggressives fréquentes avec **Hakeem 'Kimsoo' Bhatoo**, chargé de défense chez `@Safran`.

### Perquisition

- Disque dur
  - Fonds d'écrans - appel au terrorisme, pédocriminalité, gauchisme
  - Historique de pratiques dites de 'hacking' et manquements à la loi Hadopi
- Voiture
  - Restes de BK - volés ? pillés ?
- Chambre
  - Disques de Julien Doré - atteinte à l'intégrité des français et de la République
