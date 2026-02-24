/*
* File: Treasure.java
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

package com.example;

//Importáljuk a Scanner-t:
import java.util.Scanner;

//Itt jön a bekérőosztály:
public class Treasure {
    /* A tényelges bekérés a makeFile megtódusban van */
    public static void tryMakeFile() {
        //TODO: Meg kell oldani, ogy Windows terminalban (852) működjön
        /* A try() szerkezet, nem egyenlő a try-catch szerkezettel.
        A try() szerkezet a zárójelben megnyitott fájlt automatikusan
        lezárja, ha try(){} blokk végetér. */
        try(Scanner scanner = new Scanner(System.in)) {
            System.out.print("Műkincs: ");
            String nextLine = scanner.nextLine();

            Tame.getInput(nextLine);
        }
    }

    public static void makeFile() {
        try {
            tryMakeFile();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

}
