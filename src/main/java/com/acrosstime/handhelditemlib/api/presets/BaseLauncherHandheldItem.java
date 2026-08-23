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

import com.acrosstime.handhelditemlib.api.ammo.IAmmoContainer;
import com.acrosstime.handhelditemlib.api.item.ActionSpec;
import com.acrosstime.handhelditemlib.api.item.ActionTrigger;
import com.acrosstime.handhelditemlib.api.item.HandheldSpec;
import com.acrosstime.handhelditemlib.api.item.IHandheldItem;

import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * Base preset class for launchers and projectile weapons (Guns, Bows, Magic Launchers, Energy Cannons).
 * Features multi-stage fire/bolt/reload/inspect animations, customizable ballistics, scope zoom modes, and flexible ammo containers.
 */
public class BaseLauncherHandheldItem extends Item implements IHandheldItem {

    public enum BallisticMode {
        RAYCAST,
        PARABOLIC_ENTITY,
        SPREAD_PELLET
    }

    public enum ScopeMode {
        GLOBAL_FOV,
        PIP_STENCIL
    }

    private final IAmmoContainer ammoContainer;
    private final BallisticMode ballisticMode;
    private final ScopeMode scopeMode;
    private final float zoomMultiplier;
    private final HandheldSpec handheldSpec;

    public BaseLauncherHandheldItem(
            Properties properties,
            IAmmoContainer ammoContainer,
            BallisticMode ballisticMode,
            ScopeMode scopeMode,
            float zoomMultiplier,
            Identifier modelLoc,
            Identifier textureLoc,
            Identifier fireAnimLoc,
            Identifier reloadAnimLoc,
            Identifier inspectAnimLoc
    ) {
        super(properties);
        this.ammoContainer = ammoContainer;
        this.ballisticMode = ballisticMode;
        this.scopeMode = scopeMode;
        this.zoomMultiplier = zoomMultiplier;

        HandheldSpec.Builder specBuilder = HandheldSpec.builder()
                .model(modelLoc)
                .texture(textureLoc);

        if (fireAnimLoc != null) {
            specBuilder.animation("fire", fireAnimLoc)
                       .action(ActionSpec.of("fire", ActionTrigger.ATTACK, fireAnimLoc, false, 0.2f));
        }

        if (reloadAnimLoc != null) {
            specBuilder.animation("reload", reloadAnimLoc)
                       .action(ActionSpec.of("reload", ActionTrigger.RELOAD, reloadAnimLoc, false, 1.5f));
        }

        if (inspectAnimLoc != null) {
            specBuilder.animation("inspect", inspectAnimLoc)
                       .action(ActionSpec.of("inspect", ActionTrigger.INSPECT, inspectAnimLoc, false, 2.0f));
        }

        this.handheldSpec = specBuilder.build();
    }

    public IAmmoContainer getAmmoContainer() {
        return ammoContainer;
    }

    public BallisticMode getBallisticMode() {
        return ballisticMode;
    }

    public ScopeMode getScopeMode() {
        return scopeMode;
    }

    public float getZoomMultiplier() {
        return zoomMultiplier;
    }

    public void fireLauncher(LivingEntity shooter, ItemStack launcherStack) {
        if (ammoContainer.consumeAmmo(launcherStack, 1)) {
            // Ballistic calculation & shooting logic according to ballisticMode
        }
    }

    @Override
    public HandheldSpec getHandheldSpec(ItemStack stack) {
        return handheldSpec;
    }
}
