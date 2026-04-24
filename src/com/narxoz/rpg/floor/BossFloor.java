package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.Monster;
import com.narxoz.rpg.state.BerserkState;
import com.narxoz.rpg.state.StunnedState;

import java.util.List;

public class BossFloor extends TowerFloor {

    private final Monster boss;

    public BossFloor(Monster boss) {
        this.boss = boss;
    }

    @Override
    protected String getFloorName() {
        return "The Boss Chamber — " + boss.getName();
    }

    @Override
    protected void announce() {
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║   !! BOSS ENCOUNTER !!           ║");
        System.out.println("╚══════════════════════════════════╝");
        System.out.println("  The ground shakes. A massive shadow falls over the party.");
        System.out.println("  " + boss.getName().toUpperCase() + " AWAKENS.");
        System.out.println("  HP: " + boss.getHp() + " | ATK: " + boss.getAttackPower());
    }

    @Override
    protected void setup(List<Hero> party) {
        System.out.println("  [Boss] The chamber doors seal shut. There is no escape.");
    }

    @Override
    protected FloorResult resolveChallenge(List<Hero> party) {
        int totalDamage = 0;
        int round = 1;

        while (boss.isAlive() && anyAlive(party)) {
            System.out.println("\n  -- Round " + round + " --");

            for (Hero hero : party) {
                if (!hero.isAlive() || !boss.isAlive()) continue;

                hero.getState().onTurnStart(hero);
                if (!hero.isAlive()) continue;

                if (hero.getHp() <= hero.getMaxHp() * 0.4
                        && !(hero.getState() instanceof BerserkState)) {
                    System.out.println("  " + hero.getName() + " sees death approaching and snaps!");
                    hero.setState(new BerserkState());
                }

                if (!hero.getState().canAct()) {
                    hero.getState().onTurnEnd(hero);
                    continue;
                }

                int dmg = hero.getEffectiveDamage();
                boss.takeDamage(dmg);
                System.out.println("  " + hero.getName() + " strikes " + boss.getName()
                        + " for " + dmg + " damage! (" + boss.getHp() + " HP left)");

                hero.getState().onTurnEnd(hero);
            }

            if (boss.isAlive()) {
                Hero target = firstAlive(party);
                if (target != null) {
                    int rawDmg = boss.getAttackPower();
                    int modDmg = target.getState().modifyIncomingDamage(rawDmg);
                    target.takeDamage(modDmg);
                    totalDamage += modDmg;
                    System.out.println("  " + boss.getName() + " smashes " + target.getName()
                            + " for " + modDmg + " damage! (" + target.getHp() + " HP left)");

                    if (round % 3 == 0 && !(target.getState() instanceof StunnedState)) {
                        System.out.println("  " + boss.getName() + "'s CRITICAL STRIKE sends "
                                + target.getName() + " reeling!");
                        target.setState(new StunnedState());
                    }
                }
            }

            round++;
        }

        boolean cleared = !boss.isAlive() && anyAlive(party);
        String summary = cleared ? boss.getName() + " has been defeated!"
                : "The party fell before " + boss.getName() + "...";
        return new FloorResult(cleared, totalDamage, summary);
    }

    @Override
    protected void awardLoot(List<Hero> party, FloorResult result) {
        if (!result.isCleared()) return;
        System.out.println("  [Loot] A radiant chest materialises. The party finds powerful elixirs!");
        for (Hero hero : party) {
            if (!hero.isAlive()) continue;
            hero.heal(40);
            System.out.println("  [Loot] " + hero.getName() + " drinks the elixir. (" + hero.getHp() + "/" + hero.getMaxHp() + ")");
        }
    }

    @Override
    protected void cleanup(List<Hero> party) {
        System.out.println("  [Cleanup] The chamber doors grind open. The tower summit awaits.");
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
