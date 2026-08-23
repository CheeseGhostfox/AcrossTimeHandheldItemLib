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

import com.acrosstime.handhelditemlib.api.presets.BaseMeleeHandheldItem;
import com.acrosstime.handhelditemlib.api.presets.SweptHitboxDetector;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

import java.util.List;

/**
 * Test item for testing melee swing animation and Swept-OBB spatial collision logic.
 */
public class TestMeleeStickItem extends BaseMeleeHandheldItem {

    public TestMeleeStickItem(Properties properties) {
        super(
                properties,
                8.0f,
                1.6f,
                3,
                0.1f,
                0.2f,
                Identifier.parse("acrosstime_handhelditemlib:models/item/test_melee_stick"),
                Identifier.parse("acrosstime_handhelditemlib:textures/item/melee_stick.png"),
                List.of(
                        Identifier.parse("acrosstime_handhelditemlib:animations/stick_swing_1.json"),
                        Identifier.parse("acrosstime_handhelditemlib:animations/stick_swing_2.json"),
                        Identifier.parse("acrosstime_handhelditemlib:animations/stick_swing_3.json")
                )
        );
    }

    @Override
    public void postHurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (attacker instanceof Player player) {
            // Demonstrate Swept spatial hitbox check
            Vec3 eyePos = player.getEyePosition();
            Vec3 lookVec = player.getLookAngle();
            Vec3 tipPos = eyePos.add(lookVec.scale(3.0));

            List<LivingEntity> sweptHits = SweptHitboxDetector.performSweptHitCheck(
                    player,
                    eyePos, eyePos.add(lookVec.scale(0.5)),
                    eyePos, tipPos,
                    1.2f
            );

            player.sendSystemMessage(
                    Component.literal("⚔️ [ATHIL 测试] 挥棍击中目标: " + target.getName().getString() + " ( Swept 空间扫掠碰撞检测到 " + sweptHits.size() + " 个实体 )")
            );
        }
        super.postHurtEnemy(stack, target, attacker);
    }
}
