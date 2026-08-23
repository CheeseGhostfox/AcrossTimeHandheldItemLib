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

import com.acrosstime.handhelditemlib.api.item.HandheldSpec;
import com.acrosstime.handhelditemlib.api.item.IHandheldItem;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/**
 * Client-side item renderer for 3D handheld models, animations, and first/third person rendering.
 */
public class HandheldModelRenderer {

    public static final HandheldModelRenderer INSTANCE = new HandheldModelRenderer();

    public void renderItem(
            ItemStack stack,
            ItemDisplayContext displayContext,
            PoseStack poseStack,
            int packedLight,
            int packedOverlay
    ) {
        if (!(stack.getItem() instanceof IHandheldItem handheldItem)) {
            return;
        }

        HandheldSpec spec = handheldItem.getHandheldSpec(stack);
        if (spec == null) {
            return;
        }

        poseStack.pushPose();

        boolean isFirstPerson = displayContext == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND ||
                                displayContext == ItemDisplayContext.FIRST_PERSON_LEFT_HAND;

        if (isFirstPerson) {
            FirstPersonViewPipeline.applyFirstPersonTransforms(
                    poseStack,
                    displayContext == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND ?
                            net.minecraft.world.entity.HumanoidArm.RIGHT : net.minecraft.world.entity.HumanoidArm.LEFT,
                    0.0f,
                    0.0f
            );
        }

        // Model & Mesh vertex rendering pipeline
        // (Renders Bedrock geometry / custom mesh model with spec.getModelLocation() and spec.getTextureLocation())

        poseStack.popPose();
    }
}
