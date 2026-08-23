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

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Dispatches keyframe events (sound, particle, hitbox activate/deactivate, ammo insert step).
 */
public class AnimationEventDispatcher {

    public record KeyframeEvent(String eventName, float timeInSeconds, String payload) {}

    private final List<KeyframeEvent> registeredEvents = new ArrayList<>();

    public void registerEvent(String eventName, float timeInSeconds, String payload) {
        registeredEvents.add(new KeyframeEvent(eventName, timeInSeconds, payload));
    }

    public void pollAndDispatch(float prevTime, float currTime, LivingEntity entity, ItemStack stack, Consumer<KeyframeEvent> handler) {
        for (KeyframeEvent event : registeredEvents) {
            if (event.timeInSeconds() > prevTime && event.timeInSeconds() <= currTime) {
                handler.accept(event);
            }
        }
    }
}
