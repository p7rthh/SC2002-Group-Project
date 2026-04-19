package com.sc2002.arena.action;

import com.sc2002.arena.combat.Combatant;
import com.sc2002.arena.effect.DefendBuff;
import com.sc2002.arena.engine.ActionResult;
import com.sc2002.arena.engine.BattleContext;
import com.sc2002.arena.shared.ActionType;

public class DefendAction implements Action {
    private final Combatant actor;
    private final BattleContext context;

    public DefendAction(Combatant actor, BattleContext context) {
        this.actor = actor;
        this.context = context;
    }

    @Override
    public ActionResult execute() {
        // DefendBuff lasts for 2 turns: this turn + next turn
        actor.addEffect(new DefendBuff(), context);
        String message = String.format("%s uses Defend and gains +10 defense for this and next round.",
                actor.getName());
        int damage = 0;
        boolean isKill = false;
        return new ActionResult(damage, message, isKill);
    }

    @Override
    public ActionType getActionType() {
        return ActionType.DEFEND;
    }
}
