# Activitat 06: Espera `wait`

## Preguntes teòriques

### 1. Per què s'atura l'execució al cap d'un temps?

El programa no acaba: els fils continuen vius, però pot deixar d'imprimir missatges perquè queden bloquejats a `wait()`.

Quan no queden places, `Reserva` espera. Mentrestant, l'assistent continua ocupant la reserva que ja havia fet. Com que el codi permet que un mateix assistent torni a reservar, pot acabar esperant una altra plaça sense haver cancel·lat l'anterior. Si tots els assistents que ocupen les places queden esperant, cap fil pot arribar a `CancelaReserva` i cridar `notifyAll()`. Per tant, ningú no els desperta: és un bloqueig (deadlock).

La probabilitat de reserva del 50% fa que aquest bloqueig pugui trigar més o menys a aparèixer. Si el programa queda bloquejat, cal aturar-lo manualment.

### 2. Què passa amb probabilitats 70%-30% i 30%-70%?

La probabilitat s'aplica a la decisió de cada assistent. Per provar un 70% de reserves i un 30% de cancel·lacions, es canvia la constant a:

```java
private static final int PROBABILITAT_RESERVA = 70;
```

I per provar el cas invers, a:

```java
private static final int PROBABILITAT_RESERVA = 30;
```

La sortida concreta és aleatòria i varia a cada execució. Amb un 70% de reserves és més probable que les places s'omplin ràpidament i que el bloqueig aparegui abans. Amb un 30% de reserves hi ha més cancel·lacions i sovint es tarda més a omplir-les, però el bloqueig encara és possible.

Exemples de missatges que es poden veure en cada cas:

**70% reservar / 30% cancel·lar**

```text
Assistent-0 ha fet una reserva. Places disponibles: 4
Assistent-1 ha fet una reserva. Places disponibles: 3
Assistent-2 ha fet una reserva. Places disponibles: 2
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 2
```

**30% reservar / 70% cancel·lar**

```text
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-1 ha fet una reserva. Places disponibles: 4
Assistent-1 ha cancel·lat una reserva. Places disponibles: 5
Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
```

Són exemples no una sortida fixa: l'ordre i els valors depenen de l'atzar i de l'execució dels fils.

### 3. Per què cal una llista i no només un enter?

Un enter permet saber quantes places estan ocupades, però no quins assistents les han reservat. La llista permet comprovar si un assistent pot cancel·lar una reserva i eliminar-ne una reserva concreta. També representa cada reserva individual, fins i tot si un mateix assistent n'ha fet més d'una.
