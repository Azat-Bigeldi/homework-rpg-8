package com.narxoz.rpg.tower;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.floor.FloorResult;
import com.narxoz.rpg.floor.TowerFloor;

import java.util.List;

public class TowerRunner {

    private final List<TowerFloor> floors;

    public TowerRunner(List<TowerFloor> floors) {
        this.floors = floors;
    }

    public TowerRunResult run(List<Hero> party) {
        int floorsCleared = 0;

        System.out.println("========================================");
        System.out.println("  THE HAUNTED TOWER — ASCENT BEGINS");
        System.out.println("========================================");
        System.out.println("Party:");
        for (Hero h : party) {
            System.out.println("  " + h);
        }

        for (int i = 0; i < floors.size(); i++) {
            TowerFloor floor = floors.get(i);

            if (!anyAlive(party)) {
                System.out.println("\n  All heroes have fallen. The tower claims them.");
                break;
            }

            FloorResult result = floor.explore(party);

            System.out.println("\n  [Result] " + result.getSummary());

            if (result.isCleared()) {
                floorsCleared++;
                System.out.println("  Floor cleared! (" + floorsCleared + "/" + floors.size() + ")");
            } else {
                System.out.println("  The party could not clear this floor.");
                if (!anyAlive(party)) {
                    break;
                }
            }

            System.out.println("\n  Party Status:");
            for (Hero h : party) {
                System.out.println("    " + h);
            }
        }

        int surviving = countAlive(party);
        boolean reachedTop = floorsCleared == floors.size() && surviving > 0;

        System.out.println("\n========================================");
        System.out.println("  TOWER RUN COMPLETE");
        System.out.println("========================================");

        return new TowerRunResult(floorsCleared, surviving, reachedTop);
    }

    private boolean anyAlive(List<Hero> party) {
        for (Hero h : party) {
            if (h.isAlive()) return true;
        }
        return false;
    }

    private int countAlive(List<Hero> party) {
        int count = 0;
        for (Hero h : party) {
            if (h.isAlive()) count++;
        }
        return count;
    }
}
