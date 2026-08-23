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
import com.acrosstime.handhelditemlib.api.ammo.CountAmmoContainer;
import com.acrosstime.handhelditemlib.api.item.HandheldSpec;
import com.acrosstime.handhelditemlib.api.presets.BaseLauncherHandheldItem;
import com.acrosstime.handhelditemlib.api.presets.BaseLauncherHandheldItem.BallisticMode;
import com.acrosstime.handhelditemlib.api.presets.BaseLauncherHandheldItem.ScopeMode;
import com.acrosstime.handhelditemlib.api.presets.BaseMeleeHandheldItem;
import com.acrosstime.handhelditemlib.api.presets.BaseToolHandheldItem;
import com.acrosstime.handhelditemlib.api.presets.BaseToolHandheldItem.SpecialAbility;
import com.acrosstime.handhelditemlib.api.presets.CustomHandheldItem;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.List;

/**
 * Registers sample items for all four preset categories (Tool, Melee, Launcher, Custom).
 */
public class SampleRegistrar {

    // 1. Tool Preset Sample (Multi-Tool)
    public static final DeferredItem<BaseToolHandheldItem> SAMPLE_TOOL = AcrossTimeHandheldItemLib.ITEMS.register(
            "sample_tool",
            () -> new BaseToolHandheldItem(
                    new Item.Properties().stacksTo(1).durability(500),
                    8.0f,
                    3,
                    SpecialAbility.STRIP_LOG,
                    Identifier.parse("acrosstime_handhelditemlib:models/bedrock/sample_tool.json"),
                    Identifier.parse("acrosstime_handhelditemlib:textures/item/sample_tool.png"),
                    Identifier.parse("acrosstime_handhelditemlib:animations/sample_tool_inspect.json")
            )
    );

    // 2. Melee Preset Sample (Greatsword)
    public static final DeferredItem<BaseMeleeHandheldItem> SAMPLE_MELEE = AcrossTimeHandheldItemLib.ITEMS.register(
            "sample_melee",
            () -> new BaseMeleeHandheldItem(
                    new Item.Properties().stacksTo(1).durability(1000),
                    12.0f,
                    1.2f,
                    3,
                    0.15f,
                    0.2f,
                    Identifier.parse("acrosstime_handhelditemlib:models/bedrock/sample_melee.json"),
                    Identifier.parse("acrosstime_handhelditemlib:textures/item/sample_melee.png"),
                    List.of(
                            Identifier.parse("acrosstime_handhelditemlib:animations/melee_combo_1.json"),
                            Identifier.parse("acrosstime_handhelditemlib:animations/melee_combo_2.json"),
                            Identifier.parse("acrosstime_handhelditemlib:animations/melee_combo_3.json")
                    )
            )
    );

    // 3. Launcher Preset Sample (Rifle)
    public static final DeferredItem<BaseLauncherHandheldItem> SAMPLE_LAUNCHER = AcrossTimeHandheldItemLib.ITEMS.register(
            "sample_launcher",
            () -> new BaseLauncherHandheldItem(
                    new Item.Properties().stacksTo(1),
                    new CountAmmoContainer(30),
                    BallisticMode.RAYCAST,
                    ScopeMode.GLOBAL_FOV,
                    2.5f,
                    Identifier.parse("acrosstime_handhelditemlib:models/bedrock/sample_launcher.json"),
                    Identifier.parse("acrosstime_handhelditemlib:textures/item/sample_launcher.png"),
                    Identifier.parse("acrosstime_handhelditemlib:animations/launcher_fire.json"),
                    Identifier.parse("acrosstime_handhelditemlib:animations/launcher_reload.json"),
                    Identifier.parse("acrosstime_handhelditemlib:animations/launcher_inspect.json")
            )
    );

    // 4. Custom Preset Sample (Magic Staff)
    public static final DeferredItem<CustomHandheldItem> SAMPLE_CUSTOM = AcrossTimeHandheldItemLib.ITEMS.register(
            "sample_custom",
            () -> new CustomHandheldItem(
                    new Item.Properties().stacksTo(1),
                    HandheldSpec.builder()
                            .model(Identifier.parse("acrosstime_handhelditemlib:models/bedrock/sample_custom.json"))
                            .texture(Identifier.parse("acrosstime_handhelditemlib:textures/item/sample_custom.png"))
                            .build()
            )
    );
}
