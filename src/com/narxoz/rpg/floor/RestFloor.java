package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.state.NormalState;
import java.util.List;


public class RestFloor extends TowerFloor {

    private static final int HEAL_AMOUNT = 25;

    @Override
    protected String getFloorName() {
        return "Dusty Safe Room";
    }

    @Override
    protected void announce() {
        System.out.println("\n--- Entering " + getFloorName() + " ---");
        System.out.println("  A dim lantern flickers. For a moment, the tower feels almost peaceful.");
    }

    @Override
    protected void setup(List<Hero> party) {
        System.out.println("  The party drops their packs and breathes.");
    }

    @Override
    protected FloorResult resolveChallenge(List<Hero> party) {
        System.out.println("  [Rest] The party rests for a short while...");
        int totalHealed = 0;
        for (Hero hero : party) {
            if (!hero.isAlive()) continue;

            if (!(hero.getState() instanceof NormalState)) {
                System.out.println("  [Rest] " + hero.getName() + "'s ailment fades with the rest.");
                hero.setState(new NormalState());
            }

            int before = hero.getHp();
            hero.heal(HEAL_AMOUNT);
            int healed = hero.getHp() - before;
            totalHealed += healed;
            System.out.println("  [Rest] " + hero.getName() + " recovers " + healed + " HP. (" + hero.getHp() + "/" + hero.getMaxHp() + ")");
        }
        return new FloorResult(true, 0, "The party rested and recovered " + totalHealed + " total HP.");
    }


    @Override
    protected boolean shouldAwardLoot(FloorResult result) {
        return false;
    }

    @Override
    protected void awardLoot(List<Hero> party, FloorResult result) {
    }
}
