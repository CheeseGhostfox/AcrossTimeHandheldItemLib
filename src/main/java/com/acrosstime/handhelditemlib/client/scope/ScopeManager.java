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

package com.acrosstime.handhelditemlib.client.scope;

import com.acrosstime.handhelditemlib.api.presets.BaseLauncherHandheldItem.ScopeMode;

/**
 * Manages scope aiming state, FOV smooth zoom transitions, and Picture-In-Picture (PIP) stencil rendering.
 */
public class ScopeManager {
    private static boolean isAiming = false;
    private static float currentZoomProgress = 0.0f;
    private static ScopeMode currentScopeMode = ScopeMode.GLOBAL_FOV;

    public static void setAiming(boolean aiming, ScopeMode mode) {
        isAiming = aiming;
        currentScopeMode = mode;
    }

    public static boolean isAiming() {
        return isAiming;
    }

    public static ScopeMode getCurrentScopeMode() {
        return currentScopeMode;
    }

    public static float getFovModifier(float baseFov, float zoomMultiplier) {
        if (!isAiming) {
            currentZoomProgress = Math.max(0.0f, currentZoomProgress - 0.1f);
        } else {
            currentZoomProgress = Math.min(1.0f, currentZoomProgress + 0.1f);
        }

        if (currentScopeMode == ScopeMode.GLOBAL_FOV) {
            return baseFov / (1.0f + (zoomMultiplier - 1.0f) * currentZoomProgress);
        }
        return baseFov;
    }
}
