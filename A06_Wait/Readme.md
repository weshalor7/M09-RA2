# Activitat 06 - Espera_wait

## Preguntes teòriques

### 1. Per què s'atura l'execució al cap d'un temps?
L'execució s'atura (es produeix un bloqueig o *deadlock* lògic) quan s'omplen totes les places disponibles (5 places) i, per atzar, **tots els assistents que tenen una reserva feta decideixen intentar fer una nova reserva** en lloc de cancel·lar-la.

Com que `placesDisponibles == 0`, aquests fils entren al bucle `while` i es queden bloquejats al `wait()`. D'altra banda, els assistents restants que no tenen reserva no poden cancel·lar cap plaça (només mostren el missatge de *reserva inexistent*) i, quan intenten reservar, també queden bloquejats al `wait()`. Quan tots els 10 fils acaben atrapats al `wait()`, ningú pot executar `cancelaReserva()` per cridar a `notifyAll()`, i el programa queda completament aturat.

---

### 2. Què passaria si en lloc d'una probabilitat de 50%-50% fora de 70% (`ferReserva`) - 30% (`cancel·lar`)? I si foren al revés les probabilitats?

#### Cas A: 70% ferReserva - 30% cancel·lar
**Què passaria:** Les 5 places disponibles s'omplen molt ràpidament a l'inici de l'execució. Com que hi ha molta més tendència a reservar que a cancel·lar, els fils que ja tenen plaça tornen a intentar reservar de seguida i queden bloquejats al `wait()`. El programa s'atura (bloqueig total) en molt pocs segons.

**Porció de codi modificada (`Assistent.java`):**
```java
if (random.nextInt(100) < 70) { // 70% de probabilitat
    esdeveniment.ferReserva(this);
} else { // 30% de probabilitat
    esdeveniment.cancelaReserva(this);
}