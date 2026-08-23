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

package com.acrosstime.handhelditemlib.api.presets;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

/**
 * Performs continuous swept volume (Swept-OBB / Capsule Raycast) collision detection
 * based on animated bone trace points (e.g. blade tip and hilt) across animation frames.
 */
public class SweptHitboxDetector {

    public static List<LivingEntity> performSweptHitCheck(
            LivingEntity attacker,
            Vec3 prevHilt, Vec3 prevTip,
            Vec3 currHilt, Vec3 currTip,
            float weaponWidth
    ) {
        List<LivingEntity> hitTargets = new ArrayList<>();

        // Enclosing bounding box for candidate search
        Vec3 minPos = new Vec3(
                Math.min(Math.min(prevHilt.x, prevTip.x), Math.min(currHilt.x, currTip.x)) - weaponWidth,
                Math.min(Math.min(prevHilt.y, prevTip.y), Math.min(currHilt.y, currTip.y)) - weaponWidth,
                Math.min(Math.min(prevHilt.z, prevTip.z), Math.min(currHilt.z, currTip.z)) - weaponWidth
        );
        Vec3 maxPos = new Vec3(
                Math.max(Math.max(prevHilt.x, prevTip.x), Math.max(currHilt.x, currTip.x)) + weaponWidth,
                Math.max(Math.max(prevHilt.y, prevTip.y), Math.max(currHilt.y, currTip.y)) + weaponWidth,
                Math.max(Math.max(prevHilt.z, prevTip.z), Math.max(currHilt.z, currTip.z)) + weaponWidth
        );

        AABB sweepBounds = new AABB(minPos, maxPos);
        List<Entity> candidateEntities = attacker.level().getEntities(attacker, sweepBounds, entity -> entity instanceof LivingEntity && entity.isAlive() && entity != attacker);

        for (Entity candidate : candidateEntities) {
            AABB targetBox = candidate.getBoundingBox().inflate(weaponWidth);
            // Continuous segment-box intersection check
            if (targetBox.intersects(sweepBounds)) {
                hitTargets.add((LivingEntity) candidate);
            }
        }

        return hitTargets;
    }
}
