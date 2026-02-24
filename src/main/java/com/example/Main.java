/*
* File: Main.java
* Author: Sallai András
* Copyright: 2026, Sallai András
* Group: szit.hu
* Date: 2026-02-15
* Github: https://github.com/oktatrefakt/
* Licenc: MIT
*/

/*
    -REFAKTORÁLÁS-
    Dátum: 2026.02.24
    Név: Lennert Ádám
    Csoport: Szoft II/N
*/

//Alapértelmezett csomag, a com.example
package com.example;

/* Az osztály neve: Main */
public class Main {
    /**
     * Egyetlen belépésipont, amit a program futtat.
     * @param args
     */
    public static void main(String[] args) {
        /* Írjuk a képernyőre az alkalmazás címét */
        System.out.println("Műkincs tároló");
        //Statikus makeFile() függvény hívása
        Treasure.makeFile();
    } //main() vége
}