/*
 * Copyright (c) 2026 See AUTHORS file.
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

/**
 * <h2>ATTENTION</h2>
 * <br>
 * Makes the hovered-over glyph stretch on y, as well as some glyphs near it. Doesn't change over time, but does change
 * with pointer movement.
 * <br>
 * Parameters: {@code spread;stretchY}
 * <br>
 * The {@code spread} is a percentage from 0% to potentially much higher than 100%; it defaults to 500%.
 * The {@code stretchY} is a percentage from 0% (shrink to nothing) to 100% (no change) to higher, such as 200% to
 * double the height of affected glyphs.
 * <br>
 * Example usage:
 * <code>
 * {ATTENTION=1000;50}Roughly 10 glyphs in either direction will get squashed to a shorter height on mouse-over.{ENDATTENTION}
 * {ATTENTION=300;200}Roughly 3 glyphs in either direction will stretch to approach double-height on mouse-over.{ENDATTENTION}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/attention.gif">Animated preview here.</a>
 * This doesn't look different from the normal typing effect because it needs mouse/touch interaction.
 * <br>
 * <h2>BLINK</h2>
 * Blinks the entire text in two different colors at once, without interpolation.
 * This can either blink between two different colors, or two different alpha levels for the default color. The alpha
 * levels can be useful to make text disappear (alpha 0.0) and reappear (alpha 1.0) instead of changing color.
 * <br>
 * Parameters: {@code color1;color2;frequency;threshold}
 * <br>
 * The {@code color1} can be a named color or hex color, but if it isn't valid as one of those, it will be parsed as a
 * float and treated as an alpha transparency value instead of a color, between 0.0 and 1.0.
 * The {@code color2} can be a named color or hex color, but if it isn't valid as one of those, it will be parsed as a
 * float and treated as an alpha transparency value instead of a color, between 0.0 and 1.0.
 * The {@code frequency} is how frequently the effect should blink, defaulting to 1.0 .
 * The {@code threshold} determines how much of the time is spent in color1; the rest is spent in color2. The default
 * is 0.5 .
 * <br>
 * Example usage:
 * <code>
 * {BLINK=RED;LIGHT BLUE}This text will blink between red and light blue.{ENDBLINK}
 * {BLINK=1.0;0.0;5.0;0.9}This text will briefly flicker to transparent several times a second.{ENDBLINK}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/blink.gif">Animated preview here.</a>
 * <br>
 * <h2>CANNON</h2>
 * <br>
 * Starts the text large and shrinks into the final position/size, arcing up and then ending moving down; may optionally
 * shake once it arrives at its destination. Doesn't repeat itself.
 * <br>
 * Parameters: {@code initialStretch;extent;height;shakeDuration;shakePower}
 * <br>
 * The {@code initialStretch} affects how big the glyphs should be while they are in the "foreground;" defaults to 1.0 .
 * The {@code extent} extends how long it takes for the glyphs to enter their target positions; defaults to 1.0 .
 * The {@code height} is how many line-heights the glyphs should arc up and then down; defaults to 1.0 .
 * The {@code shakeDuration} is how many seconds the glyph should shake after it "hits" its target; defaults to 2.0 .
 * The {@code shakePower} affects how much each glyph should shake after it "hits" its target; defaults to 1.0 .
 * <br>
 * Example usage:
 * <code>
 * {CANNON=0.5;1.5;0.25;0.3;0.2}This text will start smaller, travel faster, arc less, and not shake much.{ENDCANNON}
 * {CANNON=2.5;0.75;1.5;1.7;2.1}This text will start larger, travel more slowly, arc more, shake longer, and shake much more.{ENDCANNON}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/cannon.gif">Animated preview here.</a>
 * <br>
 * <h2>CAROUSEL</h2>
 * <br>
 * Makes each glyph spin in place, as if around a central pole.
 * <br>
 * Parameters: {@code frequency;duration}
 * <br>
 * The {@code frequency} is how often the spin repeats per 2-second interval.
 * The {@code duration} is how many seconds the spin should repeat, or {@code _} to repeat forever; defaults to
 * positive infinity.
 * <br>
 * Example usage:
 * <code>
 * {CAROUSEL=0.5;_}Each glyph here will slowly spin forever.{ENDCAROUSEL}
 * {CAROUSEL=2;5}Each glyph here will spin quickly for 5 seconds total.{ENDCAROUSEL}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/carousel.gif">Animated preview here.</a>
 * <br>
 * <h2>CROWD</h2>
 * <br>
 * Rotates each glyph slightly back and forth, each one independently and randomly based on the current time.
 * <br>
 * Parameters: {@code rotationAmount;speed;duration}
 * <br>
 * The {@code rotationAmount} is how many degrees a glyph is allowed to rotate clockwise or counterclockwise; defaults
 * to 15 degrees.
 * The {@code speed} affects how fast the glyphs should rotate; defaults to 1.0 .
 * The {@code duration} is how many seconds the effect should repeat, or {@code _} to repeat forever; defaults to
 * positive infinity.
 * <br>
 * Example usage:
 * <code>
 * {CROWD=50;0.8;_}Each glyph here will rotate a lot, but slowly, and will do so forever.{ENDCROWD}
 * {CROWD=10;4;5}Each glyph here will rotate a little, but quickly, for 5 seconds total.{ENDCROWD}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/crowd.gif">Animated preview here.</a>
 * <br>
 * <h2>EASE</h2>
 * <br>
 * Moves the text vertically easing it into the final position. Doesn't repeat itself.
 * This is similar to {@link SlideEffect}, except that this is vertical.
 * <br>
 * Parameters: {@code distance;extent;elastic}
 * <br>
 * The {@code distance} is how many line-heights each glyph should move as it gets into position; defaults to -2 .
 * The {@code extent} affects how long the animation should be extended by (not in any unit); defaults to 1.0 .
 * If {@code elastic} is true, the glyphs will wiggle into position; defaults to false, which uses linear movement.
 * <br>
 * Example usage:
 * <code>
 * {EASE=5;2.8;y}Each glyph here will wiggle into position from very high above, doing so quickly.{ENDEASE}
 * {EASE=-3;0.3}Each glyph here will slide up and into place very slowly.{ENDEASE}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/ease.gif">Animated preview here.</a>
 * <br>
 * <h2>EMERGE</h2>
 * <br>
 * Stretches the text vertically from the baseline up to its full height. Doesn't repeat itself.
 * <br>
 * Parameters: {@code speed;elastic}
 * <br>
 * The {@code speed} affects how fast the glyphs should stretch out; defaults to 1.0 .
 * If {@code elastic} is true, the glyphs will wiggle to their full size; defaults to false, which uses linear movement.
 * <br>
 * Example usage:
 * <code>
 * {EMERGE=2.8;y}Each glyph here will wiggle into its full size quickly.{ENDEMERGE}
 * {EMERGE=0.3}Each glyph here will very slowly stretch to its full size.{ENDEMERGE}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/emerge.gif">Animated preview here.</a>
 * <br>
 * <h2>FADE</h2>
 * <br>
 * Fades the text's color from between colors or alphas. Doesn't repeat itself.
 * This can either fade between two different colors, or two different alpha levels for the default color. The alpha
 * levels can be useful to make text go from invisible (alpha 0.0) to visible (alpha 1.0) instead of changing color.
 * <br>
 * Parameters: {@code color1;color2;duration}
 * <br>
 * The {@code color1} can be a named color or hex color, but if it isn't valid as one of those, it will be parsed as a
 * float and treated as an alpha transparency value instead of a color, between 0.0 and 1.0.
 * The {@code color2} can be a named color or hex color, but if it isn't valid as one of those, it will be parsed as a
 * float and treated as an alpha transparency value instead of a color, between 0.0 and 1.0.
 * The {@code duration} is how many seconds the fade should take to go from color1 to color2; defaults to 1.0 .
 * <br>
 * Example usage:
 * <code>
 * {FADE=RED;LIGHT BLUE;2.0}This text will fade from red to light blue over 2 seconds.{ENDFADE}
 * {FADE=0.0;1.0;0.5}This text will go from invisible to the default color in half a second.{ENDFADE}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/fade.gif">Animated preview here.</a>
 * <br>
 * <h2>GRADIENT</h2>
 * <br>
 * Tints the text in a moving gradient pattern; never ends.
 * <br>
 * Parameters: {@code color1;color2;distance;frequency}
 * <br>
 * The {@code color1} can be a named color or hex color; defaults to {@code #FFFFFFFF} (white).
 * The {@code color2} should be a named color or hex color; defaults to {@code #888888FF} (medium gray).
 * The {@code distance} rarely needs to be changed from 1, but it affects how much the position of the glyph in the
 * affected text changes the effect.
 * The {@code frequency} affects how fast the effect should change; defaults to 1.0 .
 * <br>
 * Example usage:
 * <code>
 * {GRADIENT=RED;LIGHT BLUE;1.0;0.3}This text will blend slowly between from red to light blue.{ENDGRADIENT}
 * {GRADIENT=#111111FF;#EEEEEEFF;1.0;3.0}This text will blend quickly between from dark gray and light gray.{ENDGRADIENT}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/gradient.gif">Animated preview here.</a>
 * <br>
 * <h2>HANG</h2>
 * <br>
 * Hangs the text in midair and suddenly drops it. Doesn't repeat itself.
 * See also {@link SlamEffect}, which is similar but starts elevated (instead of rising up), and shakes at the end.
 * <br>
 * Parameters: {@code distance;extent}
 * <br>
 * The {@code distance} is how many line-heights the glyphs should move up before dropping down; defaults to 1.0 .
 * The {@code extent} affects how long the animation should be extended by (not in any unit); defaults to 1.0 .
 * <br>
 * Example usage:
 * <code>
 * {HANG=2.0;1.3}Each glyph here will hang higher and drop a little more quickly.{ENDHANG}
 * {HANG=-0.5;3.0}Each glyph here will pop up quickly from a short distance below, instead of dropping down.{ENDHANG}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/hang.gif">Animated preview here.</a>
 * <br>
 * <h2>HEARTBEAT</h2>
 * <br>
 * Makes the text expand and shrink like a beating heart.
 * <br>
 * Parameters: {@code expansion;frequency;duration}
 * <br>
 * The {@code expansion} is how much the text should expand by, relative to its original size, at most. Defaults to 1.0 .
 * The {@code frequency} is how quickly the "heart" "beats;" defaults to 1.0, and doesn't use any exact unit.
 * The {@code duration} is how many seconds the beating-heart should go on, or {@code _} to repeat forever; defaults to
 * positive infinity.
 * <br>
 * Example usage:
 * <code>
 * {HEARTBEAT=0.75;0.5;_}Each glyph here will slowly pulse by a smaller amount forever.{ENDHEARTBEAT}
 * {HEARTBEAT=2.5;2;5}Each glyph here will pulse quickly by a large amount for 5 seconds total.{ENDHEARTBEAT}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/heartbeat.gif">Animated preview here.</a>
 * <br>
 * <h2>HIDE</h2>
 * <br>
 * Fades the text's color from between colors or alphas when clicked. Doesn't repeat itself.
 * To show the text can be clicked, it is differentiated by the fancy underline {@code Font.NOTE}, which
 * defaults to a blue wavy underline. Its color can be customized by changing {@code  Font.PACKED_NOTE_COLOR}.
 * This can either fade between two different colors, or two different alpha levels for the default color. The alpha
 * levels can be useful to make text go from invisible (alpha 0.0) to visible (alpha 1.0) instead of changing color.
 * With no parameters, this only shows a blue wavy underline underneath invisible text, until that text is clicked.
 * Then, the invisible text fades into view over one second.
 * <br>
 * Parameters: {@code color1;color2;duration}
 * <br>
 * The {@code color1} can be a named color or hex color, but if it isn't valid as one of those, it will be parsed as a
 * float and treated as an alpha transparency value instead of a color, between 0.0 and 1.0.
 * The {@code color2} can be a named color or hex color, but if it isn't valid as one of those, it will be parsed as a
 * float and treated as an alpha transparency value instead of a color, between 0.0 and 1.0.
 * The {@code duration} is how many seconds the fade should take to go from color1 to color2; defaults to 1.0 .
 * <br>
 * Example usage:
 * <code>
 * {HIDE=RED;LIGHT BLUE;2.0}This text will fade from red to light blue over 2 seconds.{ENDHIDE}
 * {HIDE=0.0;1.0;0.5}This text will go from invisible to the default color in half a second.{ENDHIDE}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/gradient.gif">Animated preview here.</a>
 * This doesn't show anything other than the "note" underline because it needs mouse/touch interaction.
 * <br>
 * <h2>HIGHLIGHT</h2>
 * <br>
 * Tints the single glyph (or affected text, if all is true) underneath the pointer/mouse in a rainbow pattern.
 * <br>
 * Parameters: {@code color;distance;frequency;saturation;lightness;all}
 * <br>
 * The {@code color} can be any named color, potentially with modifiers, or a hex color (optionally starting with #), or
 * "default" to use the existing default color of the label.
 * The {@code distance} rarely needs to be changed from 1, but it affects how much the position of the mouse in the
 * affected text changes the effect.
 * The {@code frequency} makes the effect faster when higher than 1, or slower when lower than 1.
 * The {@code saturation} affects the rainbow's "colorful-ness", with 1 making it maximally colorful and 0 making it
 * grayscale.
 * The {@code lightness} affects how light the rainbow will be, with 0.5 the default, 1 being all white, and 0 being all
 * black. Colors can appear the most saturated when lightness is 0.5.
 * The parameter {@code all} makes the whole span of text become affected when true, or individual glyphs be the only
 * things affected when false.
 * <br>
 * Example usage:
 * <code>
 * {HIGHLIGHT=default;1;1;1;0.5;true}This whole span of text will be highlighted vividly on mouse-over.{ENDHIGHLIGHT}
 * {HIGHLIGHT=default;1;0.4;0.6;0.7;false}Individual glyphs will be highlighted slowly in pastel colors on mouse-over.{ENDHIGHLIGHT}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/highlight.gif">Animated preview here.</a>
 * This doesn't look different from the normal typing effect because it needs mouse/touch interaction.
 * <br>
 * <h2>INSTANT</h2>
 * <br>
 * Makes a span of text appear instantly, without the typing delay taking place per-glyph. Text after the span will be
 * set to a speed of {@code TypingConfig.DEFAULT_SPEED_PER_CHAR}. Doesn't change over time and doesn't have parameters.
 * <br>
 * Parameters: {@code } (this has no parameters)
 * <br>
 * <br>
 * Example usage:
 * <code>
 * {INSTANT}This text will show up all at once.{ENDINSTANT}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/instant.gif">Animated preview here.</a>
 * This doesn't look different from still text because it appears immediately (after a blank frame).
 * <br>
 * <h2>JOLT</h2>
 * <br>
 * Randomly selects and shakes individual characters in the text, changing their color while shaking.
 * <br>
 * Parameters: {@code shakeDistance;shakeSpeed;duration;likelihood;baseColor;joltColor}
 * <br>
 * The {@code shakeDistance} affects how far a shaking glyph should move from its original position; defaults to 1.0 .
 * The {@code shakeSpeed} affects how fast a shaking glyph should move; defaults to 1.0 .
 * The {@code duration} affects how long the effect will continue for, in seconds; defaults to positive infinity.
 * The {@code likelihood} affects how often a glyph is selected to be shaken; defaults to 0.05 .
 * The {@code baseColor} can be a named color or hex color, but if not a color this will only shake glyphs, not color them
 * while shaking. Defaults to {@code _} (not a color).
 * The {@code joltColor} can be a named color or hex color, and will be used as the color for shaking glyphs as long as
 * {@code baseColor} has an actual color value (not {@code _}). Defaults to {@code #FFFF88FF} (light yellow).
 * <br>
 * Example usage:
 * <code>
 * {JOLT=1;0.8;_;0.25;dddddd;fff0cc}This text will shake more slowly, and select glyphs to shake much more frequently;
 * it will start light gray and become pale yellow when shaking. The effect won't ever end.{ENDJOLT}
 * {JOLT=1;1;_;0.05;DARKEST RED;RED}This text will default to very dark red but will make individual characters pop out
 * in shaking bright red text. The effect won't ever end.{ENDJOLT}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/jolt.gif">Animated preview here.</a>
 * <br>
 * <h2>JUMP</h2>
 * <br>
 * Makes the text jumps and falls as if there was gravity.
 * <br>
 * Parameters: {@code jumpHeight;frequency;speed;duration}
 * <br>
 * The {@code jumpHeight} is how many line-heights each glyph should move up (and back down) by; defaults to 1.0 .
 * The {@code frequency} is how often the glyphs should jump, in a wave; defaults to 1.0 .
 * The {@code speed} is how quickly each jumping glyph should move; defaults to 1.0 .
 * The {@code duration} is how many seconds the jumping should go on, or {@code _} to repeat forever; defaults to
 * positive infinity.
 * <br>
 * Example usage:
 * <code>
 * {JUMP=0.5;1.5;0.8;_}Each glyph here will jump a little and with slower movement, but more often; the jumps will go on forever.{ENDJUMP}
 * {JUMP=2.5;0.25;1.0;5}Each glyph here will jump very high, infrequently, at normal speed, for 5 seconds total.{ENDJUMP}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/jump.gif">Animated preview here.</a>
 * <br>
 * <h2>LINK</h2>
 * <br>
 * Allows clicking the affected text to open a URL in the browser. You may want to use other markup with this, such as
 * underlining or especially a color change; using {@link StylistEffect} may be useful to indicate that the user is
 * currently hovering over a link. Doesn't change over time. This doesn't validate the URL or sanity-check it
 * in any way, so try not to allow users to write arbitrary URLS and send them to other users.
 * <br>
 * Parameters: {@code url}
 * <br>
 * The {@code url} can be any URL text not containing curly braces or brackets, and can actually have semicolons in it
 * and still be treated as one parameter. This URL is what clicking the affected text will try to open in a browser.
 * Defaults to "https://libgdx.com".
 * <br>
 * Example usage:
 * <code>
 * {LINK=https://github.com/tommyettinger/textratypist}Text effects!{ENDLINK}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/link.gif">Animated preview here.</a>
 * This doesn't look different from the normal typing effect because it needs mouse/touch interaction.
 * <br>
 * <h2>LOCKSTEP</h2>
 * <br>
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
 * <br>
 * <h2>MEET</h2>
 * <br>
 * Moves the text from random starting points, easing glyphs into their final positions. Doesn't repeat itself.
 * This is similar to {@link SlideEffect} and {@link EaseEffect}, except this uses random starting points.
 * <br>
 * Parameters: {@code distance;extent;elastic;inside}
 * <br>
 * The {@code distance} is how many line-heights each glyph should start away from its destination; defaults to 2 .
 * The {@code extent} affects how long the animation should be extended by (not in any unit); defaults to 1.0 .
 * If {@code elastic} is true, the glyphs will wiggle into position; defaults to false, which uses linear movement.
 * If {@code inside} is true, glyphs will start a random amount less than {@code distance} to their destination; defaults to false.
 * <br>
 * Example usage:
 * <code>
 * {MEET=5;2.8;y;y}Each glyph here will wiggle into position from very randomly-scattered points, doing so quickly.{ENDMEET}
 * {MEET=-3;0.3}Each glyph here will slide from an equal distance and random angle, going into place very slowly.{ENDMEET}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/meet.gif">Animated preview here.</a>
 * <br>
 * <h2>METRONOME</h2>
 * <br>
 * Rotates each glyph slightly back and forth, all glyphs moving in the same way based on the current time.
 * <br>
 * Parameters: {@code rotationAmount;tilt;speed;duration}
 * <br>
 * The {@code rotationAmount} is how many degrees a glyph is allowed to rotate clockwise or counterclockwise; defaults
 * to 15 degrees.
 * The {@code tilt} is how many degrees counterclockwise to rotate the center of the back-and-forth turning; defaults
 * to +0 degrees.
 * The {@code speed} affects how fast the glyphs should rotate; defaults to 1.0 .
 * The {@code duration} is how many seconds the effect should repeat, or {@code _} to repeat forever; defaults to
 * positive infinity.
 * <br>
 * Example usage:
 * <code>
 * {METRONOME=50;0;0.8;_}Each glyph here will rotate a lot, but slowly, and will do so forever.{ENDMETRONOME}
 * {METRONOME=10;20;4;5}Each glyph here will rotate a little, but quickly, for 5 seconds total, with a 20 degree tilt.{ENDMETRONOME}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/metronome.gif">Animated preview here.</a>
 * <br>
 * <h2>OCEAN</h2>
 * <br>
 * Tints the text in an irregular, flowing color pattern that defaults to using sea green through deep blue, but can be
 * changed to other colors. This can also make a decent fire effect, or various other natural swirling effects.
 * <br>
 * Parameters: {@code distance;frequency;hue;saturation;brightness}
 * <br>
 * The {@code distance} rarely needs to be changed from 1, but it affects how much the position of the glyph in the
 * affected text changes the effect.
 * The {@code frequency} affects how fast the effect should change; defaults to 0.25 .
 * The {@code hue} is the middle hue of the colors this uses; it can go up or down by 0.15, wrapping around at 1.0 . Defaults to 0.5 .
 * The {@code saturation} is the saturation of all colors this will use; doesn't vary. Defaults to 0.8 .
 * The {@code lightness} is the middle lightness of the colors this uses; it can go up or down by 0.15, clamping at 0.0 and 1.0 . Defaults to 0.25 .
 * <br>
 * Example usage:
 * <code>
 * {OCEAN=1;0.25;0.5;0.8;0.25}This text will slowly shift between darker and lighter blue and blue-green.{ENDOCEAN}
 * {OCEAN=0.7;1.25;0.11;1.0;0.65}This text will burn with the cleansing power of fire!{ENDOCEAN}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/ocean.gif">Animated preview here.</a>
 * <br>
 * <h2>PINCH</h2>
 * <br>
 * Randomly selects and squeezes individual characters in the text, reducing their width and increasing their height.
 * <br>
 * Parameters: {@code strength;duration;likelihood;elastic}
 * <br>
 * The {@code strength} affects how much a selected glyph should be scaled in and up, as a fraction between 0 and 1; defaults to 0.5 .
 * The {@code duration} affects how long the effect will continue for, in seconds; defaults to positive infinity.
 * The {@code likelihood} affects how often a glyph is selected to be squeezed; defaults to 0.1 .
 * If {@code elastic} is true, the glyphs will wiggle to their squashed and then full size; defaults to false, which uses linear movement.
 * <br>
 * Example usage:
 * <code>
 * {PINCH=0.8;_;0.25;f}This text will select glyphs to squeeze much more frequently, and squeeze them more than usual;
 * it won't be elastic. The effect won't ever end.{ENDPINCH}
 * {PINCH=0.3;5;0.03;t}This text will select glyphs to squeeze infrequently, and squeeze less than usual; it will be
 * elastic at the end of each pinch. The effect will end after 5 seconds.{ENDPINCH}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/pinch.gif">Animated preview here.</a>
 * <br>
 * <h2>RAINBOW</h2>
 * <br>
 * Tints the text in a rainbow pattern.
 * <br>
 * Parameters: {@code distance;frequency;saturation;lightness}
 * <br>
 * The {@code distance} rarely needs to be changed from 1, but it affects how much the position of the mouse in the
 * affected text changes the effect.
 * The {@code frequency} makes the effect faster when higher than 1, or slower when lower than 1; defaults to 1.0 .
 * The {@code saturation} affects the rainbow's "colorful-ness", with 1 making it maximally colorful and 0 making it
 * grayscale; defaults to 1.0 .
 * The {@code lightness} affects how light the rainbow will be, with 0.5 the default, 1 being all white, and 0 being all
 * black. Colors can appear the most saturated when lightness is 0.5.
 * <br>
 * Example usage:
 * <code>
 * {RAINBOW=1;1;1;0.5}This span of text will use a vividly-saturated rainbow.{ENDRAINBOW}
 * {RAINBOW=1;0.4;0.6;0.7}This span of text will use a slower-changing pastel rainbow.{ENDRAINBOW}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/rainbow.gif">Animated preview here.</a>
 * <br>
 * <h2>ROTATE</h2>
 * <br>
 * Permanently rotates text in-place for each cell. Doesn't change over time.
 * <br>
 * Parameters: {@code rotation}
 * <br>
 * The {@code rotation} is measured in degrees counterclockwise, and defaults to 90 .
 * <br>
 * Example usage:
 * <code>
 * {ROTATE=30}Rotates characters 30 degrees counterclockwise, which would "undo" italic effects, mostly.{ENDROTATE}
 * {ROTATE=180}Rotates characters 180 degrees counterclockwise, which flips them upside-down.{ENDROTATE}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/rotate.gif">Animated preview here.</a>
 * <br>
 * <h2>SCALE</h2>
 * <br>
 * Permanently sets the size of text. Doesn't change over time. Note, this does not affect line height,
 * but does affect y-offset so it centers the scaling effect in the cell, and does affect x-advance by the same amount
 * as x-scaling.
 * <br>
 * Parameters: {@code sizeX;sizeY}
 * <br>
 * The {@code sizeX} is multiplied with the width of a cell. If sizeY is not specified, this is multiplied with the
 * height of a cell as well. Defaults to 0.75 .
 * The {@code sizeY} is multiplied with the height of a cell. If sizeY is present, then sizeX only affects width.
 * Defaults to 2.0 .
 * <br>
 * Example usage:
 * <code>
 * {SCALE=1.5}Makes glyphs 1.5x wider and 1.5x taller.{ENDSCALE}
 * {SCALE=2;1}Makes glyphs 2x wider and their normal height.{ENDSCALE}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/scale.gif">Animated preview here.</a>
 * <br>
 * <h2>SHAKE</h2>
 * <br>
 * Shakes the text in a random pattern.
 * <br>
 * Parameters: {@code distance;speed;duration}
 * <br>
 * The {@code distance} is how many line-heights each glyph should move at most in any direction; defaults to 1.0 .
 * The {@code speed} is how quickly each glyph should move; defaults to 1.0 .
 * The {@code duration} is how many seconds the shaking should go on, or {@code _} to repeat forever; defaults to
 * positive infinity.
 * <br>
 * Example usage:
 * <code>
 * {SHAKE=0.5;0.8;_}Each glyph here will shake a little and with slower movement; the shaking will go on forever.{ENDSHAKE}
 * {SHAKE=2.5;1.0;5}Each glyph here will shake a lot, at normal speed, for 5 seconds total.{ENDSHAKE}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/shake.gif">Animated preview here.</a>
 * <br>
 * <h2>SHOOT</h2>
 * <br>
 * Moves an underline or strikethrough line through part of the affected text repeatedly.
 * <br>
 * Parameters: {@code underline;strikethrough;distance;frequency}
 * <br>
 * The {@code underline} should be true if an underline should be drawn; defaults to true.
 * The {@code strikethrough} should be true if a strikethrough line should be drawn; defaults to false.
 * The {@code distance} affects how long the line(s) should be; it should be between 0 and 1, and defaults to 0.3 .
 * The {@code frequency} affects how fast the effect should move, and may be negative to reverse the direction; defaults to 1.0 .
 * <br>
 * Example usage:
 * <code>
 * {SHOOT=f;t;0.4;2}This text will draw a longer line than usual as strikethrough only, and will move more quickly.{ENDSHOOT}
 * {SHOOT=t;f;0.1;0.5}This text will draw a shorter line as underline only, and will move more slowly.{ENDSHOOT}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/shoot.gif">Animated preview here.</a>
 * <br>
 * <h2>SHRINK</h2>
 * <br>
 * Starts the text large and shrinks into the final position/size. Doesn't repeat itself.
 * <br>
 * Parameters: {@code expansion;extent;elastic}
 * <br>
 * The {@code expansion} is how many line-heights each glyph should be stretched out by at the start; defaults to 1.0 .
 * The {@code extent} affects how long the animation should be extended by (not in any unit); defaults to 1.0 .
 * If {@code elastic} is true, the glyphs will wiggle into position; defaults to false, which uses linear movement.
 * <br>
 * Example usage:
 * <code>
 * {SHRINK=5;2.8;y}Each glyph here will shrink "bouncily" into position from a very large size, doing so quickly.{ENDSHRINK}
 * {SHRINK=1.5;0.3}Each glyph here will shrink into position from a somewhat-large size, and very slowly.{ENDSHRINK}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/shrink.gif">Animated preview here.</a>
 * <br>
 * <h2>SICK</h2>
 * <br>
 * Drips the text down and back up from its normal position in a random pattern.
 * This can work well with {@link CrowdEffect} to incorporate random rotation.
 * <br>
 * Parameters: {@code distance;speed;duration}
 * <br>
 * The {@code distance} is how many line-heights each glyph should move down, at most; defaults to 1.0 .
 * The {@code speed} is how quickly each glyph should move; defaults to 1.0 .
 * The {@code duration} is how many seconds the dripping should go on, or {@code _} to repeat forever; defaults to
 * positive infinity.
 * <br>
 * Example usage:
 * <code>
 * {SICK=0.5;0.8;_}Each glyph here will shake a little and with slower movement; the shaking will go on forever.{ENDSICK}
 * {SICK=2.5;1.0;5}Each glyph here will shake a lot, at normal speed, for 5 seconds total.{ENDSICK}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/sick.gif">Animated preview here.</a>
 * <br>
 * <h2>SLAM</h2>
 * <br>
 * Starts the text with a y-offset, holds there for a short time, drops quickly into the final position/size, and may
 * optionally shake after dropping in. Doesn't repeat itself.
 * <br>
 * Parameters: {@code initialStretch;extent;height;shakeDuration;shakePower}
 * <br>
 * The {@code hangTime} is how many seconds the glyph should stay elevated before dropping; defaults to 0.25 .
 * The {@code extent} affects how long the animation should be extended by (not in any unit); defaults to 1.0 .
 * The {@code height} is how many line-heights the glyphs should start above the destination; defaults to 1.0 .
 * The {@code shakeDuration} is how many seconds the glyph should shake after it reaches its target; defaults to 2.0 .
 * The {@code shakePower} affects how much each glyph should shake after it reaches its target; defaults to 1.0 .
 * <br>
 * Example usage:
 * <code>
 * {SLAM=0.5;2.0;2.5;1.5;2.0}This text will hang briefly, travel faster, start higher, and shake longer, and shake a lot.{ENDSLAM}
 * {SLAM=2.5;0.75;-0.5;0.7;0.9}This text will hang longer, travel more slowly, start a little below the destination, shake less time, and shake less.{ENDSLAM}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/slam.gif">Animated preview here.</a>
 * <br>
 * <h2>SLIDE</h2>
 * <br>
 * Moves the text horizontally easing it into the final position. Doesn't repeat itself.
 * This is similar to {@link EaseEffect}, except that this is horizontal.
 * <br>
 * Parameters: {@code distance;extent;elastic}
 * <br>
 * The {@code distance} is how many line-heights each glyph should move as it gets into position; defaults to 1.0 .
 * The {@code extent} affects how long the animation should be extended by (not in any unit); defaults to 1.0 .
 * If {@code elastic} is true, the glyphs will wiggle into position; defaults to false, which uses linear movement.
 * <br>
 * Example usage:
 * <code>
 * {EASE=5;2.8;y}Each glyph here will wiggle into position from very far to the right, doing so quickly.{ENDEASE}
 * {EASE=-2;0.3}Each glyph here will slide into place from the left, very slowly.{ENDEASE}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/slide.gif">Animated preview here.</a>
 * <br>
 * <h2>SLIP</h2>
 * <br>
 * Adds a small value to each glyph's x-offset, each one independently and randomly based on the current time.
 * <br>
 * Parameters: {@code distance;speed;duration}
 * <br>
 * The {@code distance} determines how far a glyph can be offset from its original position, in viewport units;
 * defaults to 5.
 * The {@code speed} affects how fast the glyphs should change position; defaults to 1.0 .
 * The {@code duration} is how many seconds the effect should repeat, or {@code _} to repeat forever; defaults to
 * positive infinity.
 * <br>
 * Example usage:
 * <code>
 * {SLIP=5;0.8;_}Each glyph here will slip a lot, but slowly, and will do so forever.{ENDSLIP}
 * {SLIP=0.25;4;5}Each glyph here will slip a little, but quickly, for 5 seconds total.{ENDSLIP}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/slip.gif">Animated preview here.</a>
 * <br>
 * <h2>SPIN</h2>
 * <br>
 * Rotates each glyph quickly and slows down as it approaches some count of rotations. Doesn't repeat itself.
 * <br>
 * Parameters: {@code extent;rotations;elastic}
 * <br>
 * The {@code extent} affects how long the animation should be extended by (not in any unit); defaults to 1.0 .
 * The {@code rotations} affects how many times each glyph should fully rotate before stopping; defaults to 1.0 . Negative values rotate the same amount as positive, but do so clockwise.
 * If {@code elastic} is true, the glyphs will wiggle into their final rotation; defaults to false, which uses linear movement.
 * <br>
 * Example usage:
 * <code>
 * {SPIN=5;2;y}Each glyph here will wiggle-spin very quickly twice.{ENDSPIN}
 * {SPIN=0.4;6}Each glyph here will spin slowly six times.{ENDSPIN}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/spin.gif">Animated preview here.</a>
 * <br>
 * <h2>SPIRAL</h2>
 * <br>
 * Moves the text in a round spiral from outwards-in, easing it into the final position. Doesn't repeat itself.
 * <br>
 * Parameters: {@code distance;speed;rotations}
 * <br>
 * The {@code distance} is how many line-heights each glyph will move from outwards-in; defaults to 1.0 .
 * The {@code speed} affects how fast the glyphs should move; defaults to 1.0 .
 * The {@code rotations} affects how many times each glyph should circle its position before stopping; defaults to 1.0 .
 * <br>
 * Example usage:
 * <code>
 * {SPIN=2.5;5;2}Each glyph here will spiral in twice from fairly far away, very quickly.{ENDSPIN}
 * {SPIN=0.8;0.5;4}Each glyph here will spiral in four times from close-by, slowly.{ENDSPIN}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/spiral.gif">Animated preview here.</a>
 * <br>
 * <h2>SPUTTER</h2>
 * <br>
 * Scales each glyph randomly, with each one scaled independently.
 * <br>
 * Parameters: {@code widen;heighten;speed;duration}
 * <br>
 * The {@code widen} value is the fraction of the original width a glyph can stretch or shrink on x by; defaults to 0.25 .
 * The {@code heighten} value is the fraction of the original height a glyph can stretch or shrink on y by; defaults to 0.25 .
 * The {@code speed} affects how fast the glyphs should change size; defaults to 1.0 .
 * The {@code duration} is how many seconds the effect should repeat, or {@code _} to repeat forever; defaults to
 * positive infinity.
 * <br>
 * Example usage:
 * <code>
 * {SPUTTER=50;0.8;_}Each glyph here will rotate a lot, but slowly, and will do so forever.{ENDSPUTTER}
 * {SPUTTER=10;4;5}Each glyph here will rotate a little, but quickly, for 5 seconds total.{ENDSPUTTER}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/sputter.gif">Animated preview here.</a>
 * <br>
 * <h2>SQUASH</h2>
 * <br>
 * Shrinks the text vertically toward the baseline while stretching a little outward horizontally, then returns to
 * normal. Doesn't repeat itself.
 * <br>
 * Parameters: {@code speed;elastic}
 * <br>
 * The {@code speed} affects how fast the glyphs should be squashed down and out; defaults to 0.25 .
 * If {@code elastic} is true, the glyphs will wiggle to their squashed and then full size; defaults to false, which uses linear movement.
 * <br>
 * Example usage:
 * <code>
 * {SQUASH=2.8;y}Each glyph here will wiggle "bouncily" into a squashed size and back again quickly.{ENDSQUASH}
 * {SQUASH=0.3}Each glyph here will very slowly be crushed down to a squashed size and back again.{ENDSQUASH}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/squash.gif">Animated preview here.</a>
 * <br>
 * <h2>STYLIST</h2>
 * <br>
 * Enables style properties for the single glyph (or affected text, if all is true) underneath the pointer/mouse, and
 * disables them when not underneath. The style properties this effect controls are things like bold and underline.
 * There are many situations when you will want "all" mode enabled, such as to underline all of an area affected by
 * Stylist, or change all of it to oblique instead of just one glyph at a time. Stylist can use the textual syntax:
 * <code>
 *     {STYLIST=bold underline all}
 * </code>
 * or its abbreviated form:
 * <code>
 *     {STYLIST=b u a}
 * </code>
 * Or symbolic abbreviated form, matching square-bracket markup where possible:
 * <code>
 *     {STYLIST=* _ a}
 * </code>
 * It also just so happens that entering <code>{STYLIST}</code> will enable bold, underline, and 'all' mode.
 * <br>
 * All of these textual options are case-insensitive and apply to whole words only (separated by whitespace, tab, or
 * comma):
 * <ul>
 *     <li>Bold can be enabled with {@code bold}, {@code b}, or {@code *}.</li>
 *     <li>Oblique can be enabled with {@code oblique}, {@code o}, {@code italic}, {@code i}, or {@code /}.</li>
 *     <li>Underline can be enabled with {@code underline}, {@code u}, or {@code _}.</li>
 *     <li>Strikethrough can be enabled with {@code strikethrough}, {@code strike}, {@code s}, or {@code ~}.</li>
 *     <li>Subscript can be enabled with {@code subscript}, {@code sub}, or {@code .}.</li>
 *     <li>Midscript can be enabled with {@code midscript}, {@code mid}, or {@code =}.</li>
 *     <li>Superscript can be enabled with {@code superscript}, {@code super}, or {@code ^}.</li>
 *     <li>Enabling 'all' mode can be done by having {@code all} or {@code a} in the String.</li>
 * </ul>
 * <br>
 * Stylist can instead use the positional syntax:
 * <code>
 *     {STYLIST=y;n;y;n;0;y}
 * </code>
 * Which, in order, enables bold (y for yes), does not change oblique (n for no), enables underline, does not change
 * strikethrough, does not change any of the script options (subscript would be 1, midscript 2, or superscript 3, but
 * since this is 0 it won't change), and enables "all" mode as the last 'y' (which highlights the whole area using the
 * effect, instead of just the char being hovered over).
 * <br>
 * The textual syntax is preferred now, but the positional syntax was here first. Note that if a semicolon is present at
 * all, this will treat the input as positional.
 * <br>
 * Positional syntax parameters: {@code bold;oblique;underline;strikethrough;script;all}
 * <br>
 * Setting {@code bold} to true, y, 1, or some other true-indicating value makes this toggle bold.
 * Setting {@code oblique} to true, y, 1, or some other true-indicating value makes this toggle oblique.
 * Setting {@code underline} to true, y, 1, or some other true-indicating value makes this toggle underline.
 * Setting {@code strikethrough} to true, y, 1, or some other true-indicating value makes this toggle strikethrough.
 * Setting {@code script} to 0 will have this not affect script mode, 1 will have it enable subscript, 2 will have it
 * enable midscript, and 3 will have it enable superscript.
 * The parameter {@code all} makes the whole span of text become affected when true, or individual glyphs be the only
 * things affected when false.
 * <br>
 * Example usage:
 * <code>
 * {STYLIST=italic all}This whole span of text will become oblique/italicized on mouse-over.{ENDSTYLIST}
 * {STYLIST=bold strike}Individual glyphs will be set to bold and be struck through while moused-over.{ENDSTYLIST}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/stylist.gif">Animated preview here.</a>
 * This doesn't look different from the normal typing effect because it needs mouse/touch interaction.
 * <br>
 * <h2>THINKING</h2>
 * <br>
 * Positions each glyph at random starting points, then has each fade and reappear in the intended position after a
 * short span of time. Doesn't repeat itself.
 * This is similar to {@link MeetEffect}, but doesn't move points into their final position (they "blink" out and into
 * their final position, though not instantly).
 * <br>
 * Parameters: {@code distance;extent;drift;inside}
 * <br>
 * The {@code distance} is how many line-heights each glyph should start away from its destination; defaults to 2 .
 * The {@code extent} affects how long the animation should be extended by (not in any unit); defaults to 1.0 .
 * The {@code drift} is greater than 0, each glyph will move up to that distance (in line-heights) in a random direction before disappearing; defaults to 1.0.
 * If {@code inside} is true, glyphs will start a random amount less than {@code distance} to their destination; defaults to false.
 * <br>
 * Example usage:
 * <code>
 * {THINKING=5;10;1;y}Each glyph here will fade into position from very randomly-scattered points, drifting before doing so slowly.{ENDTHINKING}
 * {THINKING=-3;0.3;0}Each glyph here will start at an equal distance and random angle, not drifting and blinking into place very quickly.{ENDTHINKING}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/thinking.gif">Animated preview here.</a>
 * <br>
 * <h2>THROB</h2>
 * <br>
 * Vibrates the text in a pattern, with the effect strengthening and weakening at a regular interval.
 * <br>
 * This might be useful to indicate a ringing phone or a headache.
 * <br>
 * Parameters: {@code distance;speed;frequency;duration}
 * <br>
 * The {@code distance} is how many line-heights each glyph should move at most in any direction; defaults to 1.0 .
 * The {@code speed} is how quickly each glyph should move; defaults to 1.0 .
 * The {@code frequency} is how quickly the strength should change; defaults to 1.0.
 * The {@code duration} is how many seconds the shaking should go on, or {@code _} to repeat forever; defaults to
 * positive infinity.
 * <br>
 * Example usage:
 * <code>
 * {THROB=0.5;0.8;0.5;_}Each glyph here will shake a little, with slower movement, and will change strength slowly; the shaking will go on forever.{ENDTHROB}
 * {THROB=2.5;1.0;3.0;5}Each glyph here will shake a lot, at normal speed, with rapidly changing strength, for 5 seconds total.{ENDTHROB}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/throb.gif">Animated preview here.</a>
 * <br>
 * <h2>TRIGGER</h2>
 * <br>
 * Allows clicking the affected text to trigger an event. You may want to use other markup with this, such as
 * underlining or especially a color change. Doesn't change over time. This is fully dependent on what the TypingLabel's
 * TypingListener/TypingAdapter does with the event by name.
 * <br>
 * Parameters: {@code event}
 * <br>
 * The {@code event} is a normal String that will be passed to any registered
 * {@link com.github.tommyettinger.textra.TypingListener} or {@link com.github.tommyettinger.textra.TypingAdapter} when
 * this text is clicked. Defaults to "start".
 * <br>
 * Example usage:
 * <code>
 * {TRIGGER=party}When you click this, the party starts! If an event is registered for "party"...{ENDTRIGGER}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/trigger.gif">Animated preview here.</a>
 * This doesn't look different from the normal typing effect because it needs mouse/touch interaction.
 * <br>
 * <h2>WAVE</h2>
 * <br>
 * Moves the text vertically in a sine wave pattern.
 * <br>
 * Parameters: {@code distance;frequency;speed;duration}
 * <br>
 * The {@code distance} is how many line-heights each glyph should move up and down by; defaults to 1.0 .
 * The {@code frequency} is how often the glyphs should rise and fall, in a wave; defaults to 1.0 .
 * The {@code speed} is how quickly each glyph should move; defaults to 1.0 .
 * The {@code duration} is how many seconds the wave should go on, or {@code _} to repeat forever; defaults to
 * positive infinity.
 * <br>
 * Example usage:
 * <code>
 * {WAVE=0.5;1.5;0.8;_}Each glyph here will rise/fall a little and with slower movement, but more often; the wave will go on forever.{ENDWAVE}
 * {WAVE=2.5;0.25;1.0;5}Each glyph here will rise/fall a lot, infrequently, at normal speed, for 5 seconds total.{ENDWAVE}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/wave.gif">Animated preview here.</a>
 * <br>
 * <h2>WIND</h2>
 * <br>
 * Moves the text as if it is being blown around by wind.
 * <br>
 * Parameters: {@code distanceX;distanceY;spacing;intensity;duration}
 * <br>
 * The {@code distanceX} is how many line-heights each glyph should move left and right by; defaults to 1.0 .
 * The {@code distanceX} is how many line-heights each glyph should move up and down by; defaults to 1.0 .
 * The {@code spacing} affects how much space there should be between stronger gusts; defaults to 1.0 .
 * The {@code intensity} is how strongly the wind should appear to push on each glyph; defaults to 1.0 .
 * The {@code duration} is how many seconds the wind should go on, or {@code _} to repeat forever; defaults to
 * positive infinity.
 * <br>
 * Example usage:
 * <code>
 * {WIND=2;4;0.5;0.5;_}Glyphs here will move more vertically than horizontally, with little spacing and lower intensity; the wind will go on forever.{ENDWIND}
 * {WIND=3;0.5;2.5;1.5;10}Glyphs here will move much more horizontally than vertically, with more spacing and stronger intensity; the wind will go on for 10 seconds.{ENDWIND}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/wind.gif">Animated preview here.</a>
 * <br>
 * <h2>ZIPPER</h2>
 * <br>
 * Moves the text vertically easing it into the final position, alternating glyphs moving down and glyphs moving up.
 * Doesn't repeat itself. This is similar to {@link EaseEffect}, except that this alternates directions.
 * <br>
 * Parameters: {@code distance;extent;elastic}
 * <br>
 * The {@code distance} is how many line-heights each glyph should move as it gets into position; defaults to 2 .
 * The {@code extent} affects how long the animation should be extended by (not in any unit); defaults to 1.0 .
 * If {@code elastic} is true, the glyphs will wiggle into position; defaults to false, which uses linear movement.
 * <br>
 * Example usage:
 * <code>
 * {ZIPPER=5;2.8;y}Each glyph here will zip elastically into position from very high out, doing so quickly.{ENDZIPPER}
 * {ZIPPER=-3;0.3}Each glyph here will zip smoothly into place very slowly.{ENDZIPPER}
 * </code>
 * <br>
 * <a href="https://tommyettinger.github.io/textratypist/effects/zipper.gif">Animated preview here.</a>
 */
class Documentation {
}
