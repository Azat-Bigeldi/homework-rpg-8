package com.narxoz.rpg;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.Monster;
import com.narxoz.rpg.floor.BossFloor;
import com.narxoz.rpg.floor.CombatFloor;
import com.narxoz.rpg.floor.RestFloor;
import com.narxoz.rpg.floor.TowerFloor;
import com.narxoz.rpg.state.BerserkState;
import com.narxoz.rpg.state.PoisonedState;
import com.narxoz.rpg.tower.TowerRunResult;
import com.narxoz.rpg.tower.TowerRunner;

import java.util.Arrays;
import java.util.List;

/**
 * Entry point for Homework 8 — The Haunted Tower: Ascending the Floors.
 *
 * Build your heroes, floors, tower runner, and execute the climb here.
 */
public class Main {

    public static void main(String[] args) {
        // TODO (student): Create at least 2 heroes with different starting states
        Hero gojo = new Hero("Satoru Gojo", 120, 22, 3);
        gojo.setState(new BerserkState());

        Hero geto = new Hero("Suguru Geto", 90, 18, 2);
        geto.setState(new PoisonedState());

        List<Hero> party = Arrays.asList(gojo, geto);

        // TODO (student): Create a sequence of ≥ 4 floors using ≥ 3 distinct floor subclasses
        // Floor 1: CombatFloor
        List<Monster> skeletons = Arrays.asList(new Monster("Skeleton Archer", 30, 8), new Monster("Skeleton Swordsman", 40, 10));
        TowerFloor floor1 = new CombatFloor("Skeleton Crypt", skeletons, false, false);

        // Floor 2: CombatFloor
        List<Monster> spiders = Arrays.asList(new Monster("Venomous Spider", 25, 7), new Monster("Giant Spider", 45, 11));
        TowerFloor floor2 = new CombatFloor("Spider Den", spiders, true, false);

        // Floor 3: RestFloor
        TowerFloor floor3 = new RestFloor();

        // Floor 4: CombatFloor
        List<Monster> golems = Arrays.asList(new Monster("Stone Golem", 70, 15));
        TowerFloor floor4 = new CombatFloor("Golem Vault", golems, false, true);

        // Floor5: BossFloor
        Monster boss = new Monster("The Hollow King", 150, 20);
        TowerFloor floor5 = new BossFloor(boss);

        List<TowerFloor> floors = Arrays.asList(floor1, floor2, floor3, floor4, floor5);

        // TODO (student): Instantiate a tower runner and execute the tower climb
        TowerRunner runner = new TowerRunner(floors);
        TowerRunResult result = runner.run(party);

        // TODO (student): Track and print results (floors cleared, heroes surviving, tower status)
        System.out.println("  Floors Cleared  : " + result.getFloorsCleared() + " / " + floors.size());
        System.out.println("  Heroes Surviving: " + result.getHeroesSurviving());
        System.out.println("  Tower Status    : " + (result.isReachedTop() ? "CONQUERED!" : "Unconquered."));

        // TODO (student): Demonstrate visible state transitions in the output
    }
}
