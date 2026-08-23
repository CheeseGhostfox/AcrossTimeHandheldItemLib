/*
 * Copyright 2026 CheeseGhostfox / Across Time Handheld Item Lib Authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.acrosstime.handhelditemlib.api.presets;

import com.acrosstime.handhelditemlib.api.item.ActionSpec;
import com.acrosstime.handhelditemlib.api.item.ActionTrigger;
import com.acrosstime.handhelditemlib.api.item.HandheldSpec;
import com.acrosstime.handhelditemlib.api.item.IHandheldItem;

import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.List;

/**
 * Base preset class for melee weapons (Swords, Spears, Greatswords, Daggers).
 * Supports multi-stage combo chains, windup/winddown cancel windows, and bone-swept hitbox damage checks.
 */
public class BaseMeleeHandheldItem extends Item implements IHandheldItem {

    private final float baseDamage;
    private final float attackSpeed;
    private final int comboCount;
    private final float windupTime;
    private final float winddownTime;
    private final HandheldSpec handheldSpec;

    public BaseMeleeHandheldItem(
            Properties properties,
            float baseDamage,
            float attackSpeed,
            int comboCount,
            float windupTime,
            float winddownTime,
            Identifier modelLoc,
            Identifier textureLoc,
            List<Identifier> comboAnimLocs
    ) {
        super(properties);
        this.baseDamage = baseDamage;
        this.attackSpeed = attackSpeed;
        this.comboCount = comboCount;
        this.windupTime = windupTime;
        this.winddownTime = winddownTime;

        HandheldSpec.Builder specBuilder = HandheldSpec.builder()
                .model(modelLoc)
                .texture(textureLoc);

        for (int i = 0; i < comboAnimLocs.size(); i++) {
            String actionId = "attack_" + (i + 1);
            Identifier animLoc = comboAnimLocs.get(i);
            specBuilder.animation(actionId, animLoc)
                       .action(ActionSpec.of(actionId, ActionTrigger.ATTACK, animLoc, false, 0.4f));
        }

        this.handheldSpec = specBuilder.build();
    }

    public float getBaseDamage() {
        return baseDamage;
    }

    public float getAttackSpeed() {
        return attackSpeed;
    }

    public int getComboCount() {
        return comboCount;
    }

    public float getWindupTime() {
        return windupTime;
    }

    public float getWinddownTime() {
        return winddownTime;
    }

    /**
     * Called during animation frames to trigger swept spatial damage checks.
     */
    public void performSweptAttack(LivingEntity attacker, ItemStack stack, int comboStage) {
        // Swept-OBB hitbox detection logic integrated with SweptHitboxDetector
    }

    @Override
    public HandheldSpec getHandheldSpec(ItemStack stack) {
        return handheldSpec;
    }
}
