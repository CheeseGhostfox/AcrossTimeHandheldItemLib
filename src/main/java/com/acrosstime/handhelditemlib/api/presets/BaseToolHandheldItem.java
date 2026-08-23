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
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;

/**
 * Base preset class for tool-type handheld items (Pickaxes, Axes, Shovels, Hoes, Multi-tools).
 * Provides parametric mining attributes, special block interaction abilities, inspect actions, and animation pipelines.
 */
public class BaseToolHandheldItem extends Item implements IHandheldItem {

    public enum SpecialAbility {
        STRIP_LOG,
        TILL_FARMLAND,
        MAKE_PATH,
        NONE
    }

    private final float miningSpeed;
    private final int harvestLevel;
    private final SpecialAbility specialAbility;
    private final HandheldSpec handheldSpec;

    public BaseToolHandheldItem(Properties properties, float miningSpeed, int harvestLevel, SpecialAbility specialAbility, Identifier modelLoc, Identifier textureLoc, Identifier inspectAnimLoc) {
        super(properties);
        this.miningSpeed = miningSpeed;
        this.harvestLevel = harvestLevel;
        this.specialAbility = specialAbility;

        HandheldSpec.Builder specBuilder = HandheldSpec.builder()
                .model(modelLoc)
                .texture(textureLoc);

        if (inspectAnimLoc != null) {
            specBuilder.animation("inspect", inspectAnimLoc)
                       .action(ActionSpec.of("inspect", ActionTrigger.INSPECT, inspectAnimLoc, false, 2.0f));
        }

        this.handheldSpec = specBuilder.build();
    }

    public float getMiningSpeed() {
        return miningSpeed;
    }

    public int getHarvestLevel() {
        return harvestLevel;
    }

    public SpecialAbility getSpecialAbility() {
        return specialAbility;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        // Preset special ability hooks (strip log, till farmland, etc.)
        if (specialAbility == SpecialAbility.STRIP_LOG) {
            // Log stripping behavior
            return InteractionResult.SUCCESS;
        } else if (specialAbility == SpecialAbility.TILL_FARMLAND) {
            // Farmland tilling behavior
            return InteractionResult.SUCCESS;
        } else if (specialAbility == SpecialAbility.MAKE_PATH) {
            // Path making behavior
            return InteractionResult.SUCCESS;
        }
        return super.useOn(context);
    }

    @Override
    public HandheldSpec getHandheldSpec(ItemStack stack) {
        return handheldSpec;
    }
}
