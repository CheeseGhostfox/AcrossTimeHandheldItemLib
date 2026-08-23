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

import com.acrosstime.handhelditemlib.api.item.HandheldSpec;
import com.acrosstime.handhelditemlib.api.item.IHandheldItem;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.function.Function;

/**
 * Highly extensible custom handheld item class that accepts dynamic HandheldSpec providers.
 * Allows mod developers to compose fully custom behaviors without inheriting specialized templates.
 */
public class CustomHandheldItem extends Item implements IHandheldItem {

    private final Function<ItemStack, HandheldSpec> specProvider;

    public CustomHandheldItem(Properties properties, HandheldSpec staticSpec) {
        super(properties);
        this.specProvider = stack -> staticSpec;
    }

    public CustomHandheldItem(Properties properties, Function<ItemStack, HandheldSpec> specProvider) {
        super(properties);
        this.specProvider = specProvider;
    }

    @Override
    public HandheldSpec getHandheldSpec(ItemStack stack) {
        return specProvider.apply(stack);
    }
}
