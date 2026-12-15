/*
 * Copyright (c) 2021-2026 See AUTHORS file.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package com.github.tommyettinger.textra.effects;

import com.badlogic.gdx.math.MathUtils;
import com.github.tommyettinger.textra.Effect;
import com.github.tommyettinger.textra.TypingLabel;

/**
 * Rotates each glyph sharply back and forth, with no smoothing, and all glyphs moving in the same way based on the
 * current time.
 * <br>
 * Parameters: {@code rotationAmount;tilt;speed;duration}
 * <br>
 * The {@code rotationAmount} is how many degrees a glyph will rotate, going between clockwise, 0, counterclockwise, and
 * 0; default to 15 degrees.
 * The {@code tilt} is how many degrees counterclockwise to rotate the center of the back-and-forth turning; defaults
 * to +0 degrees.
 * The {@code speed} affects how fast the glyphs should rotate; defaults to 1.0 .
 * The {@code duration} is how many seconds the effect should repeat, or {@code _} to repeat forever; defaults to
 * positive infinity.
 * <br>
 * Example usage:
 * <code>
 * {LOCKSTEP=50;0;0.8;_}Each glyph here will rotate a lot, but slowly, and will do so forever.{ENDLOCKSTEP}
 * {LOCKSTEP=10;20;4;5}Each glyph here will rotate a little, but quickly, for 5 seconds total, with a 20 degree tilt.{ENDLOCKSTEP}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/lockstep.gif">Animated preview here.</a>
 */
public class LockstepEffect extends Effect {
    private float rotationAmount = 15; // How many degrees a glyph can rotate, clockwise or counterclockwise
    private float tilt = 0; // How many degrees the center of the rotation should be offset
    private float speed = 1; // How fast the glyphs should move

    public LockstepEffect(TypingLabel label, String[] params) {
        super(label);

        // Rotation Amount
        if (params.length > 0) {
            this.rotationAmount = paramAsFloat(params[0], 15);
        }

        // Speed
        if (params.length > 1) {
            this.tilt = paramAsFloat(params[1], 0);
        }

        // Speed
        if (params.length > 2) {
            this.speed = paramAsFloat(params[1], 1);
        }

        // Duration
        if (params.length > 3) {
            this.duration = paramAsFloat(params[2], Float.POSITIVE_INFINITY);
        }
    }

    @Override
    protected void onApply(long glyph, int localIndex, int globalIndex, float delta) {
        // Calculate offset
        // I'm only using sqrt(2) times sin, truncated, because it's similar to the existing metronome effect.
        float rot = (int)(MathUtils.sin(totalTime * speed * MathUtils.PI2) * 1.41421356237f) * rotationAmount + tilt;

        // Calculate fadeout
        float fadeout = calculateFadeout();
        rot *= fadeout;

        // Apply changes
        label.getRotations().incr(globalIndex, rot);
    }

}
