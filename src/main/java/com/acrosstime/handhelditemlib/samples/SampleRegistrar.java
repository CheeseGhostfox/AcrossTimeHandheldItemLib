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

package com.acrosstime.handhelditemlib.samples;

import com.acrosstime.handhelditemlib.AcrossTimeHandheldItemLib;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;

/**
 * Registers demonstration test items for Scope Box and Melee Stick.
 */
public class SampleRegistrar {

    // 1. Test Scope Box Item (Right-click to Aim Down Sight & Zoom 4x)
    public static final DeferredItem<TestScopeBoxItem> TEST_SCOPE_BOX = AcrossTimeHandheldItemLib.ITEMS.register(
            "test_scope_box",
            () -> new TestScopeBoxItem(new Item.Properties().stacksTo(1))
    );

    // 2. Test Melee Stick Item (Left-click to Swing & Swept Hitbox Detection)
    public static final DeferredItem<TestMeleeStickItem> TEST_MELEE_STICK = AcrossTimeHandheldItemLib.ITEMS.register(
            "test_melee_stick",
            () -> new TestMeleeStickItem(new Item.Properties().stacksTo(1).durability(250))
    );

    /**
     * Called during mod initialization to force class loading of sample items before registration events fire.
     */
    public static void init() {
        // Class loading trigger
    }
}
