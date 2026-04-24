package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.Monster;
import com.narxoz.rpg.state.PoisonedState;
import com.narxoz.rpg.state.StunnedState;

import java.util.ArrayList;
import java.util.List;

public class CombatFloor extends TowerFloor {

    private final String floorName;
    private final List<Monster> monsters;
    private final boolean monstersPoisonOnHit;
    private final boolean monstersStunOnHit;

    public CombatFloor(String floorName, List<Monster> monsters, boolean monstersPoisonOnHit, boolean monstersStunOnHit) {
        this.floorName = floorName;
        this.monsters = monsters;
        this.monstersPoisonOnHit = monstersPoisonOnHit;
        this.monstersStunOnHit = monstersStunOnHit;
    }

    @Override
    protected String getFloorName() {
        return floorName;
    }

    @Override
    protected void setup(List<Hero> party) {
        System.out.println("  " + monsters.size() + " monster(s) appear:");
        for (Monster m : monsters) {
            System.out.println("    - " + m.getName() + " (HP: " + m.getHp() + ", ATK: " + m.getAttackPower() + ")");
        }
    }

    @Override
    protected FloorResult resolveChallenge(List<Hero> party) {
        List<Monster> remaining = new ArrayList<>(monsters);
        int totalDamage = 0;
        int round = 1;

        while (!remaining.isEmpty() && anyAlive(party)) {
            System.out.println("\n  -- Round " + round + " --");

            for (Hero hero : party) {
                if (!hero.isAlive()) continue;

                hero.getState().onTurnStart(hero);

                if (!hero.isAlive()) continue;

                if (!hero.getState().canAct()) {
                    hero.getState().onTurnEnd(hero);
                    continue;
                }

                if (!remaining.isEmpty()) {
                    Monster target = remaining.get(0);
                    int dmg = hero.getEffectiveDamage();
                    target.takeDamage(dmg);
                    System.out.println("  " + hero.getName() + " attacks " + target.getName() + " for " + dmg + " damage! (" + target.getHp() + " HP left)");

                    if (!target.isAlive()) {
                        System.out.println("  " + target.getName() + " is defeated!");
                        remaining.remove(0);
                    }
                }

                hero.getState().onTurnEnd(hero);
            }

            for (Monster m : remaining) {
                if (!m.isAlive()) continue;

                Hero target = firstAlive(party);
                if (target == null) break;

                int rawDmg = m.getAttackPower();
                int modDmg = target.getState().modifyIncomingDamage(rawDmg);
                target.takeDamage(modDmg);
                totalDamage += modDmg;
                System.out.println("  " + m.getName() + " strikes " + target.getName() + " for " + modDmg + " damage! (" + target.getHp() + " HP left)");

                if (monstersPoisonOnHit && !(target.getState() instanceof PoisonedState)) {
                    System.out.println("  " + m.getName() + "'s attack is coated in venom!");
                    target.setState(new PoisonedState());
                }
                if (monstersStunOnHit && !(target.getState() instanceof StunnedState)) {
                    System.out.println("  " + m.getName() + "'s blow dazes " + target.getName() + "!");
                    target.setState(new StunnedState());
                }
            }

            round++;
        }

        boolean cleared = remaining.isEmpty() && anyAlive(party);
        String summary = cleared
                ? "The party defeated all enemies on " + floorName + "."
                : "The party was overwhelmed on " + floorName + "!";
        return new FloorResult(cleared, totalDamage, summary);
    }

    @Override
    protected void awardLoot(List<Hero> party, FloorResult result) {
        if (!result.isCleared()) return;
        System.out.println("  [Loot] The party searches the bodies and finds a small health potion.");
        Hero wounded = firstAlive(party);
        if (wounded != null) {
            wounded.heal(15);
            System.out.println("  [Loot] " + wounded.getName() + " drinks it and recovers 15 HP. (" + wounded.getHp() + "/" + wounded.getMaxHp() + ")");
        }
    }

    private boolean anyAlive(List<Hero> party) {
        for (Hero h : party) {
            if (h.isAlive()) return true;
        }
        return false;
    }

    private Hero firstAlive(List<Hero> party) {
        for (Hero h : party) {
            if (h.isAlive()) return h;
        }
        return null;
    }
}
