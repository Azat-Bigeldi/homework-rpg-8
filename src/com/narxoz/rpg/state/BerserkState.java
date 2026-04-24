package com.narxoz.rpg.state;

import com.narxoz.rpg.combatant.Hero;


public class BerserkState implements HeroState {

    private static final int DURATION = 4;
    private int turnsRemaining;

    public BerserkState() {
        this.turnsRemaining = DURATION;
    }

    @Override
    public String getName() {
        return "Berserk(" + turnsRemaining + " turns left)";
    }

    @Override
    public int modifyOutgoingDamage(int basePower) {
        return (int) (basePower * 1.8);
    }

    @Override
    public int modifyIncomingDamage(int rawDamage) {
        return (int) (rawDamage * 1.3);
    }

    @Override
    public void onTurnStart(Hero hero) {
        System.out.println("  [Berserk] " + hero.getName() + " rages with wild fury! (HP: " + hero.getHp() + "/" + hero.getMaxHp() + ")");

        if (hero.getHp() <= hero.getMaxHp() * 0.2) {
            System.out.println("  [Berserk] " + hero.getName() + " is too wounded to maintain berserk rage!");
            hero.setState(new NormalState());
        }
    }

    @Override
    public void onTurnEnd(Hero hero) {
        turnsRemaining--;
        if (turnsRemaining <= 0) {
            System.out.println("  [Berserk] " + hero.getName() + "'s berserk rage fades.");
            hero.setState(new NormalState());
        }
    }

    @Override
    public boolean canAct() {
        return true;
    }
}
