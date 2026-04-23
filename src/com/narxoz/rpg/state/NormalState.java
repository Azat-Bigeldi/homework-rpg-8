package com.narxoz.rpg.state;

import com.narxoz.rpg.combatant.Hero;

/**
 * The default, unmodified hero state.
 * Passes through damage values unchanged and allows the hero to act freely.
 */
public class NormalState implements HeroState {

    @Override
    public String getName() {
        return "Normal";
    }

    @Override
    public int modifyOutgoingDamage(int basePower) {
        return basePower;
    }

    @Override
    public int modifyIncomingDamage(int rawDamage) {
        return rawDamage;
    }

    @Override
    public void onTurnStart(Hero hero) {
        // No effect in normal state
    }

    @Override
    public void onTurnEnd(Hero hero) {
        // No effect in normal state
    }

    @Override
    public boolean canAct() {
        return true;
    }
}
