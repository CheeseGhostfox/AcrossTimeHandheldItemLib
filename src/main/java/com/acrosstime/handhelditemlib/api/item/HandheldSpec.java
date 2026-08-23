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

package com.acrosstime.handhelditemlib.api.item;

import net.minecraft.resources.Identifier;
import java.util.Collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Encapsulates the complete visual, animation, and action specifications of a handheld item.
 */
public class HandheldSpec {
    private final Identifier modelLocation;
    private final Identifier textureLocation;
    private final Map<String, Identifier> animations;
    private final Map<String, ActionSpec> actions;

    private HandheldSpec(Builder builder) {
        this.modelLocation = Objects.requireNonNull(builder.modelLocation, "modelLocation must be specified");
        this.textureLocation = Objects.requireNonNull(builder.textureLocation, "textureLocation must be specified");
        this.animations = Collections.unmodifiableMap(new HashMap<>(builder.animations));
        this.actions = Collections.unmodifiableMap(new HashMap<>(builder.actions));
    }

    public Identifier getModelLocation() {
        return modelLocation;
    }

    public Identifier getTextureLocation() {
        return textureLocation;
    }

    public Map<String, Identifier> getAnimations() {
        return animations;
    }

    public Map<String, ActionSpec> getActions() {
        return actions;
    }

    public Optional<ActionSpec> getAction(String actionId) {
        return Optional.ofNullable(actions.get(actionId));
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Identifier modelLocation;
        private Identifier textureLocation;
        private final Map<String, Identifier> animations = new HashMap<>();
        private final Map<String, ActionSpec> actions = new HashMap<>();

        public Builder model(Identifier location) {
            this.modelLocation = location;
            return this;
        }

        public Builder texture(Identifier location) {
            this.textureLocation = location;
            return this;
        }

        public Builder animation(String name, Identifier location) {
            this.animations.put(name, location);
            return this;
        }

        public Builder action(ActionSpec actionSpec) {
            this.actions.put(actionSpec.actionId(), actionSpec);
            return this;
        }

        public HandheldSpec build() {
            return new HandheldSpec(this);
        }
    }
}
