package com.narxoz.rpg.state;

import com.narxoz.rpg.combatant.Hero;


public class StunnedState implements HeroState {

    @Override
    public String getName() {
        return "Stunned";
    }

    @Override
    public int modifyOutgoingDamage(int basePower) {
        return 0;
    }

    @Override
    public int modifyIncomingDamage(int rawDamage) {
        return (int) (rawDamage * 1.25);
    }

    @Override
    public void onTurnStart(Hero hero) {
        System.out.println("  [Stun] " + hero.getName() + " is stunned and cannot move!");
    }

    @Override
    public void onTurnEnd(Hero hero) {
        System.out.println("  [Stun] " + hero.getName() + " shakes off the stun.");
        hero.setState(new NormalState());
    }

    @Override
    public boolean canAct() {
        return false;
    }
}
