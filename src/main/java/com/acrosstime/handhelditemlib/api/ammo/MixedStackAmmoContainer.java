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

import java.util.ArrayList;
import java.util.List;

/**
 * Immersive mixed-stack ammo container allowing different bullet types loaded into the magazine in order.
 */
public class MixedStackAmmoContainer implements IAmmoContainer {
    private final int maxSlots;
    private final List<ItemStack> loadedRounds = new ArrayList<>();

    public MixedStackAmmoContainer(int maxSlots) {
        this.maxSlots = maxSlots;
    }

    @Override
    public int getCapacity(ItemStack weaponStack) {
        return maxSlots;
    }

    @Override
    public int getAmmoCount(ItemStack weaponStack) {
        return loadedRounds.size();
    }

    @Override
    public boolean consumeAmmo(ItemStack weaponStack, int count) {
        if (loadedRounds.size() >= count) {
            for (int i = 0; i < count; i++) {
                loadedRounds.remove(loadedRounds.size() - 1);
            }
            return true;
        }
        return false;
    }

    @Override
    public int reloadAmmo(ItemStack weaponStack, ItemStack ammoItem) {
        if (loadedRounds.size() >= maxSlots || ammoItem.isEmpty()) {
            return 0;
        }
        ItemStack singleRound = ammoItem.copyWithCount(1);
        ammoItem.shrink(1);
        loadedRounds.add(singleRound);
        return 1;
    }

    public List<ItemStack> getLoadedRounds() {
        return loadedRounds;
    }
}
