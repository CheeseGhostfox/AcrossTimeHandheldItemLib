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

import com.acrosstime.handhelditemlib.api.ammo.CountAmmoContainer;
import com.acrosstime.handhelditemlib.api.presets.BaseLauncherHandheldItem;
import com.acrosstime.handhelditemlib.client.scope.ScopeManager;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Test item for testing scope aiming, screen centering, and optical zooming on right-click.
 */
public class TestScopeBoxItem extends BaseLauncherHandheldItem {

    public TestScopeBoxItem(Properties properties) {
        super(
                properties,
                new CountAmmoContainer(100),
                BallisticMode.RAYCAST,
                ScopeMode.GLOBAL_FOV,
                4.0f,
                Identifier.parse("acrosstime_handhelditemlib:models/item/test_scope_box"),
                Identifier.parse("acrosstime_handhelditemlib:textures/item/scope_box.png"),
                Identifier.parse("acrosstime_handhelditemlib:animations/scope_box_aim.json"),
                null,
                null
        );
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) {
            boolean currentlyAiming = ScopeManager.isAiming();
            ScopeManager.setAiming(!currentlyAiming, getScopeMode());
            player.sendSystemMessage(
                    Component.literal(!currentlyAiming ? "🔍 [ATHIL 测试] 瞄准镜已启动: 举起至屏幕中央，开启 4x 光学放大！" : "🔍 [ATHIL 测试] 退出瞄准镜模式")
            );
        }
        return InteractionResult.SUCCESS;
    }
}
