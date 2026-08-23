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

package com.acrosstime.handhelditemlib.client.animation;

import com.acrosstime.handhelditemlib.api.item.ActionSpec;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

/**
 * Manages playback, state transition, blending, and animation ticks for handheld items.
 */
public class AnimationController {

    public enum State {
        IDLE,
        SWINGING,
        RELOADING,
        INSPECTING,
        AIMING
    }

    private State currentState = State.IDLE;
    private ActionSpec currentAction = null;
    private float progressInSeconds = 0.0f;
    private float blendProgress = 0.0f;
    private final AnimationEventDispatcher dispatcher = new AnimationEventDispatcher();

    public void triggerAction(ActionSpec action) {
        this.currentAction = action;
        this.progressInSeconds = 0.0f;
        this.blendProgress = 0.0f;
        this.currentState = State.SWINGING;
    }

    public void update(float partialTicks, LivingEntity entity, ItemStack stack) {
        if (currentAction != null) {
            float prevTime = progressInSeconds;
            progressInSeconds += 0.05f; // 20 TPS simulation step

            dispatcher.pollAndDispatch(prevTime, progressInSeconds, entity, stack, event -> {
                // Keyframe trigger handler
            });

            if (progressInSeconds >= currentAction.durationInSeconds()) {
                if (currentAction.isLooping()) {
                    progressInSeconds = 0.0f;
                } else {
                    currentState = State.IDLE;
                    currentAction = null;
                }
            }
        }
    }

    public State getCurrentState() {
        return currentState;
    }

    public float getProgressInSeconds() {
        return progressInSeconds;
    }

    public AnimationEventDispatcher getDispatcher() {
        return dispatcher;
    }
}
