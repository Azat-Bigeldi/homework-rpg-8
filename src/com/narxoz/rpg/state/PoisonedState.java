package com.narxoz.rpg.state;

import com.narxoz.rpg.combatant.Hero;

public class PoisonedState implements HeroState {

    private static final int POISON_DAMAGE = 5;
    private static final int DURATION = 3;

    private int turnsRemaining;

    public PoisonedState() {
        this.turnsRemaining = DURATION;
    }

    @Override
    public String getName() {
        return "Poisoned(" + turnsRemaining + " turns left)";
    }

    @Override
    public int modifyOutgoingDamage(int basePower) {
        return (int) (basePower * 0.75);
    }

    @Override
    public int modifyIncomingDamage(int rawDamage) {
        return (int) (rawDamage * 1.1);
    }

    @Override
    public void onTurnStart(Hero hero) {
        System.out.println("  [Poison] " + hero.getName() + " writhes in pain, taking " + POISON_DAMAGE + " poison damage!");
        hero.takeDamage(POISON_DAMAGE);
    }

    @Override
    public void onTurnEnd(Hero hero) {
        turnsRemaining--;
        if (turnsRemaining <= 0) {
            System.out.println("  [Poison] The poison fades from " + hero.getName() + ".");
            hero.setState(new NormalState());
        }
    }

    @Override
    public boolean canAct() {
        return true;
    }
}
