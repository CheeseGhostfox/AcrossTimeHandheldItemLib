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

package com.acrosstime.handhelditemlib;

import com.acrosstime.handhelditemlib.samples.SampleRegistrar;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(AcrossTimeHandheldItemLib.MODID)
public class AcrossTimeHandheldItemLib {

    public static final String MODID = "acrosstime_handhelditemlib";
    public static final Logger LOGGER = LoggerFactory.getLogger(MODID);

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TEST_TAB = CREATIVE_MODE_TABS.register("test_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.acrosstime_handhelditemlib.test_tab"))
            .icon(() -> SampleRegistrar.TEST_SCOPE_BOX.isBound() ? new ItemStack(SampleRegistrar.TEST_SCOPE_BOX.get()) : new ItemStack(Items.SPYGLASS))
            .displayItems((parameters, output) -> {
                if (SampleRegistrar.TEST_SCOPE_BOX.isBound()) {
                    output.accept(SampleRegistrar.TEST_SCOPE_BOX.get());
                }
                if (SampleRegistrar.TEST_MELEE_STICK.isBound()) {
                    output.accept(SampleRegistrar.TEST_MELEE_STICK.get());
                }
            }).build());

    public AcrossTimeHandheldItemLib(IEventBus modEventBus, ModContainer modContainer) {
        SampleRegistrar.init();

        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        LOGGER.info("Across Time Handheld Item Lib initialized successfully.");
    }
}
