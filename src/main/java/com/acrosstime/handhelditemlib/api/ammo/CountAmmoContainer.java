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

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;

/**
 * Standard numerical ammo container (TACZ style discrete count).
 */
public class CountAmmoContainer implements IAmmoContainer {
    private final int maxCapacity;

    public CountAmmoContainer(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    @Override
    public int getCapacity(ItemStack weaponStack) {
        return maxCapacity;
    }

    @Override
    public int getAmmoCount(ItemStack weaponStack) {
        // Read stored ammo count component or fallback to max
        return weaponStack.getDamageValue(); // Configured via custom component or damage
    }

    @Override
    public boolean consumeAmmo(ItemStack weaponStack, int count) {
        int current = getAmmoCount(weaponStack);
        if (current >= count) {
            weaponStack.setDamageValue(current - count);
            return true;
        }
        return false;
    }

    @Override
    public int reloadAmmo(ItemStack weaponStack, ItemStack ammoItem) {
        int current = getAmmoCount(weaponStack);
        int needed = maxCapacity - current;
        if (needed <= 0) return 0;

        int toAdd = Math.min(needed, ammoItem.getCount());
        ammoItem.shrink(toAdd);
        weaponStack.setDamageValue(current + toAdd);
        return toAdd;
    }
}
