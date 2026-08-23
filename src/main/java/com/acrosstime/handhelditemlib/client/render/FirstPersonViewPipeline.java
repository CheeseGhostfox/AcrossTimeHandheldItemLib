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

package com.acrosstime.handhelditemlib.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.world.entity.HumanoidArm;
import org.joml.Quaternionf;

/**
 * Handles ViewModel offset, camera transform alignment, bobbing matrix, and arm-item linkage.
 */
public class FirstPersonViewPipeline {

    public static void applyFirstPersonTransforms(PoseStack poseStack, HumanoidArm arm, float equipProgress, float swingProgress) {
        int sideSign = arm == HumanoidArm.RIGHT ? 1 : -1;
        
        // Base ViewModel offset
        poseStack.translate(sideSign * 0.56F, -0.52F, -0.72F);

        // Equip / Swing translation & rotation
        poseStack.translate(0.0F, equipProgress * -0.6F, 0.0F);
        float radians = (float) Math.toRadians(sideSign * 45.0F);
        poseStack.mulPose(new Quaternionf().rotationY(radians));
    }
}
