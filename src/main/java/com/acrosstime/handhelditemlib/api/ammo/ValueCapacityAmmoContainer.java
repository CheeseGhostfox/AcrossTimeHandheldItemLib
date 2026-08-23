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

package com.acrosstime.handhelditemlib.api.ammo;

import net.minecraft.world.item.ItemStack;

/**
 * Continuous value capacity ammo container (for FE energy, plasma, percentage durability, fluid energy).
 */
public class ValueCapacityAmmoContainer implements IAmmoContainer {
    private final float maxEnergy;
    private float currentEnergy;

    public ValueCapacityAmmoContainer(float maxEnergy) {
        this.maxEnergy = maxEnergy;
        this.currentEnergy = maxEnergy;
    }

    @Override
    public int getCapacity(ItemStack weaponStack) {
        return (int) maxEnergy;
    }

    @Override
    public int getAmmoCount(ItemStack weaponStack) {
        return (int) currentEnergy;
    }

    public float getCurrentEnergy() {
        return currentEnergy;
    }

    public float getEnergyPercentage() {
        return currentEnergy / maxEnergy;
    }

    @Override
    public boolean consumeAmmo(ItemStack weaponStack, int count) {
        if (currentEnergy >= count) {
            currentEnergy -= count;
            return true;
        }
        return false;
    }

    public boolean consumeEnergy(ItemStack weaponStack, float amount) {
        if (currentEnergy >= amount) {
            currentEnergy -= amount;
            return true;
        }
        return false;
    }

    @Override
    public int reloadAmmo(ItemStack weaponStack, ItemStack ammoItem) {
        float space = maxEnergy - currentEnergy;
        if (space <= 0) return 0;
        currentEnergy = maxEnergy;
        return (int) space;
    }
}
