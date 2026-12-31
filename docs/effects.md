# TypingLabel Effects

This page shows the Javadocs for every effect registered in TextraTypist, converted to a Markdown page for GitHub.
This has the parameter descriptions, example usage, and a preview of every effect.
Some previews don't look like anything unusual because they need click/tap or hover interaction.

## ATTENTION

Makes the hovered-over glyph stretch on y, as well as some glyphs near it. Doesn't change over time, but does change
with pointer movement.

Parameters: `spread;stretchY`

The `spread` is a percentage from 0% to potentially much higher than 100%; it defaults to 500%.
The `stretchY` is a percentage from 0% (shrink to nothing) to 100% (no change) to higher, such as 200% to
double the height of affected glyphs.

Example usage:
```
{ATTENTION=1000;50}Roughly 10 glyphs in either direction will get squashed to a shorter height on mouse-over.{ENDATTENTION}
{ATTENTION=300;200}Roughly 3 glyphs in either direction will stretch to approach double-height on mouse-over.{ENDATTENTION}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/attention.gif)
This doesn't look different from the normal typing effect because it needs mouse/touch interaction.

## BLINK

Blinks the entire text in two different colors at once, without interpolation.
This can either blink between two different colors, or two different alpha levels for the default color. The alpha
levels can be useful to make text disappear (alpha 0.0) and reappear (alpha 1.0) instead of changing color.

Parameters: `color1;color2;frequency;threshold`

The `color1` can be a named color or hex color, but if it isn't valid as one of those, it will be parsed as a
float and treated as an alpha transparency value instead of a color, between 0.0 and 1.0.
The `color2` can be a named color or hex color, but if it isn't valid as one of those, it will be parsed as a
float and treated as an alpha transparency value instead of a color, between 0.0 and 1.0.
The `frequency` is how frequently the effect should blink, defaulting to 1.0 .
The `threshold` determines how much of the time is spent in color1; the rest is spent in color2. The default
is 0.5 .

Example usage:
```
{BLINK=RED;LIGHT BLUE}This text will blink between red and light blue.{ENDBLINK}
{BLINK=1.0;0.0;5.0;0.9}This text will briefly flicker to transparent several times a second.{ENDBLINK}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/blink.gif)

## CANNON

Starts the text large and shrinks into the final position/size, arcing up and then ending moving down; may optionally
shake once it arrives at its destination. Doesn't repeat itself.

Parameters: `initialStretch;extent;height;shakeDuration;shakePower`

The `initialStretch` affects how big the glyphs should be while they are in the "foreground;" defaults to 1.0 .
The `extent` extends how long it takes for the glyphs to enter their target positions; defaults to 1.0 .
The `height` is how many line-heights the glyphs should arc up and then down; defaults to 1.0 .
The `shakeDuration` is how many seconds the glyph should shake after it "hits" its target; defaults to 2.0 .
The `shakePower` affects how much each glyph should shake after it "hits" its target; defaults to 1.0 .

Example usage:
```
{CANNON=0.5;1.5;0.25;0.3;0.2}This text will start smaller, travel faster, arc less, and not shake much.{ENDCANNON}
{CANNON=2.5;0.75;1.5;1.7;2.1}This text will start larger, travel more slowly, arc more, shake longer, and shake much more.{ENDCANNON}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/cannon.gif)

## CAROUSEL

Makes each glyph spin in place, as if around a central pole.

Parameters: `frequency;duration`

The `frequency` is how often the spin repeats per 2-second interval.
The `duration` is how many seconds the spin should repeat, or `_` to repeat forever; defaults to
positive infinity.

Example usage:
```
{CAROUSEL=0.5;_}Each glyph here will slowly spin forever.{ENDCAROUSEL}
{CAROUSEL=2;5}Each glyph here will spin quickly for 5 seconds total.{ENDCAROUSEL}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/carousel.gif)

## CROWD

Rotates each glyph slightly back and forth, each one independently and randomly based on the current time.

Parameters: `rotationAmount;speed;duration`

The `rotationAmount` is how many degrees a glyph is allowed to rotate clockwise or counterclockwise; defaults
to 15 degrees.
The `speed` affects how fast the glyphs should rotate; defaults to 1.0 .
The `duration` is how many seconds the effect should repeat, or `_` to repeat forever; defaults to
positive infinity.

Example usage:
```
{CROWD=50;0.8;_}Each glyph here will rotate a lot, but slowly, and will do so forever.{ENDCROWD}
{CROWD=10;4;5}Each glyph here will rotate a little, but quickly, for 5 seconds total.{ENDCROWD}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/crowd.gif)

## EASE

Moves the text vertically easing it into the final position. Doesn't repeat itself.
This is similar to SlideEffect, except that this is vertical.

Parameters: `distance;extent;elastic`

The `distance` is how many line-heights each glyph should move as it gets into position; defaults to -2 .
The `extent` affects how long the animation should be extended by (not in any unit); defaults to 1.0 .
If `elastic` is true, the glyphs will wiggle into position; defaults to false, which uses linear movement.

Example usage:
```
{EASE=5;2.8;y}Each glyph here will wiggle into position from very high above, doing so quickly.{ENDEASE}
{EASE=-3;0.3}Each glyph here will slide up and into place very slowly.{ENDEASE}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/ease.gif)

## EMERGE

Stretches the text vertically from the baseline up to its full height. Doesn't repeat itself.

Parameters: `speed;elastic`

The `speed` affects how fast the glyphs should stretch out; defaults to 1.0 .
If `elastic` is true, the glyphs will wiggle to their full size; defaults to false, which uses linear movement.

Example usage:
```
{EMERGE=2.8;y}Each glyph here will wiggle into its full size quickly.{ENDEMERGE}
{EMERGE=0.3}Each glyph here will very slowly stretch to its full size.{ENDEMERGE}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/emerge.gif)

## FADE

Fades the text's color from between colors or alphas. Doesn't repeat itself.
This can either fade between two different colors, or two different alpha levels for the default color. The alpha
levels can be useful to make text go from invisible (alpha 0.0) to visible (alpha 1.0) instead of changing color.

Parameters: `color1;color2;duration`

The `color1` can be a named color or hex color, but if it isn't valid as one of those, it will be parsed as a
float and treated as an alpha transparency value instead of a color, between 0.0 and 1.0.
The `color2` can be a named color or hex color, but if it isn't valid as one of those, it will be parsed as a
float and treated as an alpha transparency value instead of a color, between 0.0 and 1.0.
The `duration` is how many seconds the fade should take to go from color1 to color2; defaults to 1.0 .

Example usage:
```
{FADE=RED;LIGHT BLUE;2.0}This text will fade from red to light blue over 2 seconds.{ENDFADE}
{FADE=0.0;1.0;0.5}This text will go from invisible to the default color in half a second.{ENDFADE}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/fade.gif)

## GRADIENT

Tints the text in a moving gradient pattern; never ends.

Parameters: `color1;color2;distance;frequency`

The `color1` can be a named color or hex color; defaults to `#FFFFFFFF` (white).
The `color2` should be a named color or hex color; defaults to `#888888FF` (medium gray).
The `distance` rarely needs to be changed from 1, but it affects how much the position of the glyph in the
affected text changes the effect.
The `frequency` affects how fast the effect should change; defaults to 1.0 .

Example usage:
```
{GRADIENT=RED;LIGHT BLUE;1.0;0.3}This text will blend slowly between from red to light blue.{ENDGRADIENT}
{GRADIENT=#111111FF;#EEEEEEFF;1.0;3.0}This text will blend quickly between from dark gray and light gray.{ENDGRADIENT}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/gradient.gif)

## HANG

Hangs the text in midair and suddenly drops it. Doesn't repeat itself.
See also SlamEffect, which is similar but starts elevated (instead of rising up), and shakes at the end.

Parameters: `distance;extent`

The `distance` is how many line-heights the glyphs should move up before dropping down; defaults to 1.0 .
The `extent` affects how long the animation should be extended by (not in any unit); defaults to 1.0 .

Example usage:
```
{HANG=2.0;1.3}Each glyph here will hang higher and drop a little more quickly.{ENDHANG}
{HANG=-0.5;3.0}Each glyph here will pop up quickly from a short distance below, instead of dropping down.{ENDHANG}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/hang.gif)

## HEARTBEAT

Makes the text expand and shrink like a beating heart.

Parameters: `expansion;frequency;duration`

The `expansion` is how much the text should expand by, relative to its original size, at most. Defaults to 1.0 .
The `frequency` is how quickly the "heart" "beats;" defaults to 1.0, and doesn't use any exact unit.
The `duration` is how many seconds the beating-heart should go on, or `_` to repeat forever; defaults to
positive infinity.

Example usage:
```
{HEARTBEAT=0.75;0.5;_}Each glyph here will slowly pulse by a smaller amount forever.{ENDHEARTBEAT}
{HEARTBEAT=2.5;2;5}Each glyph here will pulse quickly by a large amount for 5 seconds total.{ENDHEARTBEAT}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/heartbeat.gif)

## HIDE

Fades the text's color from between colors or alphas when clicked. Doesn't repeat itself.
To show the text can be clicked, it is differentiated by the fancy underline `Font.NOTE`, which
defaults to a blue wavy underline. Its color can be customized by changing `Font.PACKED_NOTE_COLOR`.
This can either fade between two different colors, or two different alpha levels for the default color. The alpha
levels can be useful to make text go from invisible (alpha 0.0) to visible (alpha 1.0) instead of changing color.
With no parameters, this only shows a blue wavy underline underneath invisible text, until that text is clicked.
Then, the invisible text fades into view over one second.

Parameters: `color1;color2;duration`

The `color1` can be a named color or hex color, but if it isn't valid as one of those, it will be parsed as a
float and treated as an alpha transparency value instead of a color, between 0.0 and 1.0.
The `color2` can be a named color or hex color, but if it isn't valid as one of those, it will be parsed as a
float and treated as an alpha transparency value instead of a color, between 0.0 and 1.0.
The `duration` is how many seconds the fade should take to go from color1 to color2; defaults to 1.0 .

Example usage:
```
{HIDE=RED;LIGHT BLUE;2.0}This text will fade from red to light blue over 2 seconds.{ENDHIDE}
{HIDE=0.0;1.0;0.5}This text will go from invisible to the default color in half a second.{ENDHIDE}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/gradient.gif)
This doesn't show anything other than the "note" underline because it needs mouse/touch interaction.

## HIGHLIGHT

Tints the single glyph (or affected text, if all is true) underneath the pointer/mouse in a rainbow pattern.

Parameters: `color;distance;frequency;saturation;lightness;all`

The `color` can be any named color, potentially with modifiers, or a hex color (optionally starting with #), or
"default" to use the existing default color of the label.
The `distance` rarely needs to be changed from 1, but it affects how much the position of the mouse in the
affected text changes the effect.
The `frequency` makes the effect faster when higher than 1, or slower when lower than 1.
The `saturation` affects the rainbow's "colorful-ness", with 1 making it maximally colorful and 0 making it
grayscale.
The `lightness` affects how light the rainbow will be, with 0.5 the default, 1 being all white, and 0 being all
black. Colors can appear the most saturated when lightness is 0.5.
The parameter `all` makes the whole span of text become affected when true, or individual glyphs be the only
things affected when false.

Example usage:
```
{HIGHLIGHT=default;1;1;1;0.5;true}This whole span of text will be highlighted vividly on mouse-over.{ENDHIGHLIGHT}
{HIGHLIGHT=default;1;0.4;0.6;0.7;false}Individual glyphs will be highlighted slowly in pastel colors on mouse-over.{ENDHIGHLIGHT}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/highlight.gif)
This doesn't look different from the normal typing effect because it needs mouse/touch interaction.

## INSTANT

Makes a span of text appear instantly, without the typing delay taking place per-glyph. Text after the span will be
set to a speed of `TypingConfig.DEFAULT_SPEED_PER_CHAR`. Doesn't change over time and doesn't have parameters.

Parameters: `` (this has no parameters)

Example usage:
```
{INSTANT}This text will show up all at once.{ENDINSTANT}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/instant.gif)
This doesn't look different from still text because it appears immediately (after a blank frame).

## JOLT

Randomly selects and shakes individual characters in the text, changing their color while shaking.

Parameters: `shakeDistance;shakeSpeed;duration;likelihood;baseColor;joltColor`

The `shakeDistance` affects how far a shaking glyph should move from its original position; defaults to 1.0 .
The `shakeSpeed` affects how fast a shaking glyph should move; defaults to 1.0 .
The `duration` affects how long the effect will continue for, in seconds; defaults to positive infinity.
The `likelihood` affects how often a glyph is selected to be shaken; defaults to 0.05 .
The `baseColor` can be a named color or hex color, but if not a color this will only shake glyphs, not color them
while shaking. Defaults to `_` (not a color).
The `joltColor` can be a named color or hex color, and will be used as the color for shaking glyphs as long as
`baseColor` has an actual color value (not `_`). Defaults to `#FFFF88FF` (light yellow).

Example usage:
```
{JOLT=1;0.8;_;0.25;dddddd;fff0cc}This text will shake more slowly, and select glyphs to shake much more frequently;
it will start light gray and become pale yellow when shaking. The effect won't ever end.{ENDJOLT}
{JOLT=1;1;_;0.05;DARKEST RED;RED}This text will default to very dark red but will make individual characters pop out
in shaking bright red text. The effect won't ever end.{ENDJOLT}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/jolt.gif)

## JUMP

Makes the text jumps and falls as if there was gravity.

Parameters: `jumpHeight;frequency;speed;duration`

The `jumpHeight` is how many line-heights each glyph should move up (and back down) by; defaults to 1.0 .
The `frequency` is how often the glyphs should jump, in a wave; defaults to 1.0 .
The `speed` is how quickly each jumping glyph should move; defaults to 1.0 .
The `duration` is how many seconds the jumping should go on, or `_` to repeat forever; defaults to
positive infinity.

Example usage:
```
{JUMP=0.5;1.5;0.8;_}Each glyph here will jump a little and with slower movement, but more often; the jumps will go on forever.{ENDJUMP}
{JUMP=2.5;0.25;1.0;5}Each glyph here will jump very high, infrequently, at normal speed, for 5 seconds total.{ENDJUMP}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/jump.gif)

## LINK

Allows clicking the affected text to open a URL in the browser. You may want to use other markup with this, such as
underlining or especially a color change; using StylistEffect may be useful to indicate that the user is
currently hovering over a link. Doesn't change over time. This doesn't validate the URL or sanity-check it
in any way, so try not to allow users to write arbitrary URLS and send them to other users.

Parameters: `url`

The `url` can be any URL text not containing curly braces or brackets, and can actually have semicolons in it
and still be treated as one parameter. This URL is what clicking the affected text will try to open in a browser.
Defaults to "https://libgdx.com".

Example usage:
```
{LINK=https://github.com/tommyettinger/textratypist}Text effects!{ENDLINK}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/link.gif)
This doesn't look different from the normal typing effect because it needs mouse/touch interaction.

## LOCKSTEP

Rotates each glyph sharply back and forth, with no smoothing, and all glyphs moving in the same way based on the
current time.

Parameters: `rotationAmount;tilt;speed;duration`

The `rotationAmount` is how many degrees a glyph will rotate, going between clockwise, 0, counterclockwise, and
0; default to 15 degrees.
The `tilt` is how many degrees counterclockwise to rotate the center of the back-and-forth turning; defaults
to +0 degrees.
The `speed` affects how fast the glyphs should rotate; defaults to 1.0 .
The `duration` is how many seconds the effect should repeat, or `_` to repeat forever; defaults to
positive infinity.

Example usage:
```
{LOCKSTEP=50;0;0.8;_}Each glyph here will rotate a lot, but slowly, and will do so forever.{ENDLOCKSTEP}
{LOCKSTEP=10;20;4;5}Each glyph here will rotate a little, but quickly, for 5 seconds total, with a 20 degree tilt.{ENDLOCKSTEP}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/lockstep.gif)

## MEET

Moves the text from random starting points, easing glyphs into their final positions. Doesn't repeat itself.
This is similar to SlideEffect and EaseEffect, except this uses random starting points.

Parameters: `distance;extent;elastic;inside`

The `distance` is how many line-heights each glyph should start away from its destination; defaults to 2 .
The `extent` affects how long the animation should be extended by (not in any unit); defaults to 1.0 .
If `elastic` is true, the glyphs will wiggle into position; defaults to false, which uses linear movement.
If `inside` is true, glyphs will start a random amount less than `distance` to their destination; defaults to false.

Example usage:
```
{MEET=5;2.8;y;y}Each glyph here will wiggle into position from very randomly-scattered points, doing so quickly.{ENDMEET}
{MEET=-3;0.3}Each glyph here will slide from an equal distance and random angle, going into place very slowly.{ENDMEET}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/meet.gif)

## METRONOME

Rotates each glyph slightly back and forth, all glyphs moving in the same way based on the current time.

Parameters: `rotationAmount;tilt;speed;duration`

The `rotationAmount` is how many degrees a glyph is allowed to rotate clockwise or counterclockwise; defaults
to 15 degrees.
The `tilt` is how many degrees counterclockwise to rotate the center of the back-and-forth turning; defaults
to +0 degrees.
The `speed` affects how fast the glyphs should rotate; defaults to 1.0 .
The `duration` is how many seconds the effect should repeat, or `_` to repeat forever; defaults to
positive infinity.

Example usage:
```
{METRONOME=50;0;0.8;_}Each glyph here will rotate a lot, but slowly, and will do so forever.{ENDMETRONOME}
{METRONOME=10;20;4;5}Each glyph here will rotate a little, but quickly, for 5 seconds total, with a 20 degree tilt.{ENDMETRONOME}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/metronome.gif)

## OCEAN

Tints the text in an irregular, flowing color pattern that defaults to using sea green through deep blue, but can be
changed to other colors. This can also make a decent fire effect, or various other natural swirling effects.

Parameters: `distance;frequency;hue;saturation;brightness`

The `distance` rarely needs to be changed from 1, but it affects how much the position of the glyph in the
affected text changes the effect.
The `frequency` affects how fast the effect should change; defaults to 0.25 .
The `hue` is the middle hue of the colors this uses; it can go up or down by 0.15, wrapping around at 1.0 . Defaults to 0.5 .
The `saturation` is the saturation of all colors this will use; doesn't vary. Defaults to 0.8 .
The `lightness` is the middle lightness of the colors this uses; it can go up or down by 0.15, clamping at 0.0 and 1.0 . Defaults to 0.25 .

Example usage:
```
{OCEAN=1;0.25;0.5;0.8;0.25}This text will slowly shift between darker and lighter blue and blue-green.{ENDOCEAN}
{OCEAN=0.7;1.25;0.11;1.0;0.65}This text will burn with the cleansing power of fire!{ENDOCEAN}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/ocean.gif)

## PINCH

Randomly selects and squeezes individual characters in the text, reducing their width and increasing their height.

Parameters: `strength;duration;likelihood;elastic`

The `strength` affects how much a selected glyph should be scaled in and up, as a fraction between 0 and 1; defaults to 0.5 .
The `duration` affects how long the effect will continue for, in seconds; defaults to positive infinity.
The `likelihood` affects how often a glyph is selected to be squeezed; defaults to 0.1 .
If `elastic` is true, the glyphs will wiggle to their squashed and then full size; defaults to false, which uses linear movement.

Example usage:
```
{PINCH=0.8;_;0.25;f}This text will select glyphs to squeeze much more frequently, and squeeze them more than usual;
it won't be elastic. The effect won't ever end.{ENDPINCH}
{PINCH=0.3;5;0.03;t}This text will select glyphs to squeeze infrequently, and squeeze less than usual; it will be
elastic at the end of each pinch. The effect will end after 5 seconds.{ENDPINCH}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/pinch.gif)

## RAINBOW

Tints the text in a rainbow pattern.

Parameters: `distance;frequency;saturation;lightness`

The `distance` rarely needs to be changed from 1, but it affects how much the position of the mouse in the
affected text changes the effect.
The `frequency` makes the effect faster when higher than 1, or slower when lower than 1; defaults to 1.0 .
The `saturation` affects the rainbow's "colorful-ness", with 1 making it maximally colorful and 0 making it
grayscale; defaults to 1.0 .
The `lightness` affects how light the rainbow will be, with 0.5 the default, 1 being all white, and 0 being all
black. Colors can appear the most saturated when lightness is 0.5.

Example usage:
```
{RAINBOW=1;1;1;0.5}This span of text will use a vividly-saturated rainbow.{ENDRAINBOW}
{RAINBOW=1;0.4;0.6;0.7}This span of text will use a slower-changing pastel rainbow.{ENDRAINBOW}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/rainbow.gif)

## ROTATE

Permanently rotates text in-place for each cell. Doesn't change over time.

Parameters: `rotation`

The `rotation` is measured in degrees counterclockwise, and defaults to 90 .

Example usage:
```
{ROTATE=30}Rotates characters 30 degrees counterclockwise, which would "undo" italic effects, mostly.{ENDROTATE}
{ROTATE=180}Rotates characters 180 degrees counterclockwise, which flips them upside-down.{ENDROTATE}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/rotate.gif)

## SCALE

Permanently sets the size of text. Doesn't change over time. Note, this does not affect line height,
but does affect y-offset so it centers the scaling effect in the cell, and does affect x-advance by the same amount
as x-scaling.

Parameters: `sizeX;sizeY`

The `sizeX` is multiplied with the width of a cell. If sizeY is not specified, this is multiplied with the
height of a cell as well. Defaults to 0.75 .
The `sizeY` is multiplied with the height of a cell. If sizeY is present, then sizeX only affects width.
Defaults to 2.0 .

Example usage:
```
{SCALE=1.5}Makes glyphs 1.5x wider and 1.5x taller.{ENDSCALE}
{SCALE=2;1}Makes glyphs 2x wider and their normal height.{ENDSCALE}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/scale.gif)

## SHAKE

Shakes the text in a random pattern.

Parameters: `distance;speed;duration`

The `distance` is how many line-heights each glyph should move at most in any direction; defaults to 1.0 .
The `speed` is how quickly each glyph should move; defaults to 1.0 .
The `duration` is how many seconds the shaking should go on, or `_` to repeat forever; defaults to
positive infinity.

Example usage:
```
{SHAKE=0.5;0.8;_}Each glyph here will shake a little and with slower movement; the shaking will go on forever.{ENDSHAKE}
{SHAKE=2.5;1.0;5}Each glyph here will shake a lot, at normal speed, for 5 seconds total.{ENDSHAKE}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/shake.gif)

## SHOOT

Moves an underline or strikethrough line through part of the affected text repeatedly.

Parameters: `underline;strikethrough;distance;frequency`

The `underline` should be true if an underline should be drawn; defaults to true.
The `strikethrough` should be true if a strikethrough line should be drawn; defaults to false.
The `distance` affects how long the line(s) should be; it should be between 0 and 1, and defaults to 0.3 .
The `frequency` affects how fast the effect should move, and may be negative to reverse the direction; defaults to 1.0 .

Example usage:
```
{SHOOT=f;t;0.4;2}This text will draw a longer line than usual as strikethrough only, and will move more quickly.{ENDSHOOT}
{SHOOT=t;f;0.1;0.5}This text will draw a shorter line as underline only, and will move more slowly.{ENDSHOOT}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/shoot.gif)

## SHRINK

Starts the text large and shrinks into the final position/size. Doesn't repeat itself.

Parameters: `expansion;extent;elastic`

The `expansion` is how many line-heights each glyph should be stretched out by at the start; defaults to 1.0 .
The `extent` affects how long the animation should be extended by (not in any unit); defaults to 1.0 .
If `elastic` is true, the glyphs will wiggle into position; defaults to false, which uses linear movement.

Example usage:
```
{SHRINK=5;2.8;y}Each glyph here will shrink "bouncily" into position from a very large size, doing so quickly.{ENDSHRINK}
{SHRINK=1.5;0.3}Each glyph here will shrink into position from a somewhat-large size, and very slowly.{ENDSHRINK}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/shrink.gif)

## SICK

Drips the text down and back up from its normal position in a random pattern.
This can work well with CrowdEffect to incorporate random rotation.

Parameters: `distance;speed;duration`

The `distance` is how many line-heights each glyph should move down, at most; defaults to 1.0 .
The `speed` is how quickly each glyph should move; defaults to 1.0 .
The `duration` is how many seconds the dripping should go on, or `_` to repeat forever; defaults to
positive infinity.

Example usage:
```
{SICK=0.5;0.8;_}Each glyph here will shake a little and with slower movement; the shaking will go on forever.{ENDSICK}
{SICK=2.5;1.0;5}Each glyph here will shake a lot, at normal speed, for 5 seconds total.{ENDSICK}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/sick.gif)

## SLAM

Starts the text with a y-offset, holds there for a short time, drops quickly into the final position/size, and may
optionally shake after dropping in. Doesn't repeat itself.

Parameters: `initialStretch;extent;height;shakeDuration;shakePower`

The `hangTime` is how many seconds the glyph should stay elevated before dropping; defaults to 0.25 .
The `extent` affects how long the animation should be extended by (not in any unit); defaults to 1.0 .
The `height` is how many line-heights the glyphs should start above the destination; defaults to 1.0 .
The `shakeDuration` is how many seconds the glyph should shake after it reaches its target; defaults to 2.0 .
The `shakePower` affects how much each glyph should shake after it reaches its target; defaults to 1.0 .

Example usage:
```
{SLAM=0.5;2.0;2.5;1.5;2.0}This text will hang briefly, travel faster, start higher, and shake longer, and shake a lot.{ENDSLAM}
{SLAM=2.5;0.75;-0.5;0.7;0.9}This text will hang longer, travel more slowly, start a little below the destination, shake less time, and shake less.{ENDSLAM}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/slam.gif)

## SLIDE

Moves the text horizontally easing it into the final position. Doesn't repeat itself.
This is similar to [EaseEffect], except that this is horizontal.

Parameters: `distance;extent;elastic`

The `distance` is how many line-heights each glyph should move as it gets into position; defaults to 1.0 .
The `extent` affects how long the animation should be extended by (not in any unit); defaults to 1.0 .
If `elastic` is true, the glyphs will wiggle into position; defaults to false, which uses linear movement.

Example usage:
```
{EASE=5;2.8;y}Each glyph here will wiggle into position from very far to the right, doing so quickly.{ENDEASE}
{EASE=-2;0.3}Each glyph here will slide into place from the left, very slowly.{ENDEASE}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/slide.gif)

## SLIP

Adds a small value to each glyph's x-offset, each one independently and randomly based on the current time.

Parameters: `distance;speed;duration`

The `distance` determines how far a glyph can be offset from its original position, in viewport units;
defaults to 5.
The `speed` affects how fast the glyphs should change position; defaults to 1.0 .
The `duration` is how many seconds the effect should repeat, or `_` to repeat forever; defaults to
positive infinity.

Example usage:
```
{SLIP=5;0.8;_}Each glyph here will slip a lot, but slowly, and will do so forever.{ENDSLIP}
{SLIP=0.25;4;5}Each glyph here will slip a little, but quickly, for 5 seconds total.{ENDSLIP}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/slip.gif)

## SPIN

Rotates each glyph quickly and slows down as it approaches some count of rotations. Doesn't repeat itself.

Parameters: `extent;rotations;elastic`

The `extent` affects how long the animation should be extended by (not in any unit); defaults to 1.0 .
The `rotations` affects how many times each glyph should fully rotate before stopping; defaults to 1.0 . Negative values rotate the same amount as positive, but do so clockwise.
If `elastic` is true, the glyphs will wiggle into their final rotation; defaults to false, which uses linear movement.

Example usage:
```
{SPIN=5;2;y}Each glyph here will wiggle-spin very quickly twice.{ENDSPIN}
{SPIN=0.4;6}Each glyph here will spin slowly six times.{ENDSPIN}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/spin.gif)

## SPIRAL

Moves the text in a round spiral from outwards-in, easing it into the final position. Doesn't repeat itself.

Parameters: `distance;speed;rotations`

The `distance` is how many line-heights each glyph will move from outwards-in; defaults to 1.0 .
The `speed` affects how fast the glyphs should move; defaults to 1.0 .
The `rotations` affects how many times each glyph should circle its position before stopping; defaults to 1.0 .

Example usage:
```
{SPIN=2.5;5;2}Each glyph here will spiral in twice from fairly far away, very quickly.{ENDSPIN}
{SPIN=0.8;0.5;4}Each glyph here will spiral in four times from close-by, slowly.{ENDSPIN}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/spiral.gif)

## SPUTTER

Scales each glyph randomly, with each one scaled independently.

Parameters: `widen;heighten;speed;duration`

The `widen` value is the fraction of the original width a glyph can stretch or shrink on x by; defaults to 0.25 .
The `heighten` value is the fraction of the original height a glyph can stretch or shrink on y by; defaults to 0.25 .
The `speed` affects how fast the glyphs should change size; defaults to 1.0 .
The `duration` is how many seconds the effect should repeat, or `_` to repeat forever; defaults to
positive infinity.

Example usage:
```
{SPUTTER=50;0.8;_}Each glyph here will rotate a lot, but slowly, and will do so forever.{ENDSPUTTER}
{SPUTTER=10;4;5}Each glyph here will rotate a little, but quickly, for 5 seconds total.{ENDSPUTTER}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/sputter.gif)

## SQUASH

Shrinks the text vertically toward the baseline while stretching a little outward horizontally, then returns to
normal. Doesn't repeat itself.

Parameters: `speed;elastic`

The `speed` affects how fast the glyphs should be squashed down and out; defaults to 0.25 .
If `elastic` is true, the glyphs will wiggle to their squashed and then full size; defaults to false, which uses linear movement.

Example usage:
```
{SQUASH=2.8;y}Each glyph here will wiggle "bouncily" into a squashed size and back again quickly.{ENDSQUASH}
{SQUASH=0.3}Each glyph here will very slowly be crushed down to a squashed size and back again.{ENDSQUASH}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/squash.gif)

## STYLIST

Enables style properties for the single glyph (or affected text, if all is true) underneath the pointer/mouse, and
disables them when not underneath. The style properties this effect controls are things like bold and underline.
There are many situations when you will want "all" mode enabled, such as to underline all of an area affected by
Stylist, or change all of it to oblique instead of just one glyph at a time. Stylist can use the textual syntax:
```
///     {STYLIST=bold underline all}
```
or its abbreviated form:
```
///     {STYLIST=b u a}
```
Or symbolic abbreviated form, matching square-bracket markup where possible:
```
///     {STYLIST=* _ a}
```
It also just so happens that entering `{STYLIST}` will enable bold, underline, and 'all' mode.

All of these textual options are case-insensitive and apply to whole words only (separated by whitespace, tab, or
comma):

///   - Bold can be enabled with `bold`, `b`, or `*`.
///   - Oblique can be enabled with `oblique`, `o`, `italic`, `i`, or `/`.
///   - Underline can be enabled with `underline`, `u`, or `_`.
///   - Strikethrough can be enabled with `strikethrough`, `strike`, `s`, or `~`.
///   - Subscript can be enabled with `subscript`, `sub`, or `.`.
///   - Midscript can be enabled with `midscript`, `mid`, or `=`.
///   - Superscript can be enabled with `superscript`, `super`, or `^`.
///   - Enabling 'all' mode can be done by having `all` or `a` in the String.

Stylist can instead use the positional syntax:
```
///     {STYLIST=y;n;y;n;0;y}
```
Which, in order, enables bold (y for yes), does not change oblique (n for no), enables underline, does not change
strikethrough, does not change any of the script options (subscript would be 1, midscript 2, or superscript 3, but
since this is 0 it won't change), and enables "all" mode as the last 'y' (which highlights the whole area using the
effect, instead of just the char being hovered over).

The textual syntax is preferred now, but the positional syntax was here first. Note that if a semicolon is present at
all, this will treat the input as positional.

Positional syntax parameters: `bold;oblique;underline;strikethrough;script;all`

Setting `bold` to true, y, 1, or some other true-indicating value makes this toggle bold.
Setting `oblique` to true, y, 1, or some other true-indicating value makes this toggle oblique.
Setting `underline` to true, y, 1, or some other true-indicating value makes this toggle underline.
Setting `strikethrough` to true, y, 1, or some other true-indicating value makes this toggle strikethrough.
Setting `script` to 0 will have this not affect script mode, 1 will have it enable subscript, 2 will have it
enable midscript, and 3 will have it enable superscript.
The parameter `all` makes the whole span of text become affected when true, or individual glyphs be the only
things affected when false.

Example usage:
```
{STYLIST=italic all}This whole span of text will become oblique/italicized on mouse-over.{ENDSTYLIST}
{STYLIST=bold strike}Individual glyphs will be set to bold and be struck through while moused-over.{ENDSTYLIST}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/stylist.gif)
This doesn't look different from the normal typing effect because it needs mouse/touch interaction.

## THINKING

Positions each glyph at random starting points, then has each fade and reappear in the intended position after a
short span of time. Doesn't repeat itself.
This is similar to [MeetEffect], but doesn't move points into their final position (they "blink" out and into
their final position, though not instantly).

Parameters: `distance;extent;drift;inside`

The `distance` is how many line-heights each glyph should start away from its destination; defaults to 2 .
The `extent` affects how long the animation should be extended by (not in any unit); defaults to 1.0 .
The `drift` is greater than 0, each glyph will move up to that distance (in line-heights) in a random direction before disappearing; defaults to 1.0.
If `inside` is true, glyphs will start a random amount less than `distance` to their destination; defaults to false.

Example usage:
```
{THINKING=5;10;1;y}Each glyph here will fade into position from very randomly-scattered points, drifting before doing so slowly.{ENDTHINKING}
{THINKING=-3;0.3;0}Each glyph here will start at an equal distance and random angle, not drifting and blinking into place very quickly.{ENDTHINKING}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/thinking.gif)

## THROB

Vibrates the text in a pattern, with the effect strengthening and weakening at a regular interval.

This might be useful to indicate a ringing phone or a headache.

Parameters: `distance;speed;frequency;duration`

The `distance` is how many line-heights each glyph should move at most in any direction; defaults to 1.0 .
The `speed` is how quickly each glyph should move; defaults to 1.0 .
The `frequency` is how quickly the strength should change; defaults to 1.0.
The `duration` is how many seconds the shaking should go on, or `_` to repeat forever; defaults to
positive infinity.

Example usage:
```
{THROB=0.5;0.8;0.5;_}Each glyph here will shake a little, with slower movement, and will change strength slowly; the shaking will go on forever.{ENDTHROB}
{THROB=2.5;1.0;3.0;5}Each glyph here will shake a lot, at normal speed, with rapidly changing strength, for 5 seconds total.{ENDTHROB}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/throb.gif)

## TRIGGER

Allows clicking the affected text to trigger an event. You may want to use other markup with this, such as
underlining or especially a color change. Doesn't change over time. This is fully dependent on what the TypingLabel's
TypingListener/TypingAdapter does with the event by name.

Parameters: `event`

The `event` is a normal String that will be passed to any registered
com.github.tommyettinger.textra.TypingListener or com.github.tommyettinger.textra.TypingAdapter when
this text is clicked. Defaults to "start".

Example usage:
```
{TRIGGER=party}When you click this, the party starts! If an event is registered for "party"...{ENDTRIGGER}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/trigger.gif)
This doesn't look different from the normal typing effect because it needs mouse/touch interaction.

## WAVE

Moves the text vertically in a sine wave pattern.

Parameters: `distance;frequency;speed;duration`

The `distance` is how many line-heights each glyph should move up and down by; defaults to 1.0 .
The `frequency` is how often the glyphs should rise and fall, in a wave; defaults to 1.0 .
The `speed` is how quickly each glyph should move; defaults to 1.0 .
The `duration` is how many seconds the wave should go on, or `_` to repeat forever; defaults to
positive infinity.

Example usage:
```
{WAVE=0.5;1.5;0.8;_}Each glyph here will rise/fall a little and with slower movement, but more often; the wave will go on forever.{ENDWAVE}
{WAVE=2.5;0.25;1.0;5}Each glyph here will rise/fall a lot, infrequently, at normal speed, for 5 seconds total.{ENDWAVE}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/wave.gif)

## WIND

Moves the text as if it is being blown around by wind.

Parameters: `distanceX;distanceY;spacing;intensity;duration`

The `distanceX` is how many line-heights each glyph should move left and right by; defaults to 1.0 .
The `distanceX` is how many line-heights each glyph should move up and down by; defaults to 1.0 .
The `spacing` affects how much space there should be between stronger gusts; defaults to 1.0 .
The `intensity` is how strongly the wind should appear to push on each glyph; defaults to 1.0 .
The `duration` is how many seconds the wind should go on, or `_` to repeat forever; defaults to
positive infinity.

Example usage:
```
{WIND=2;4;0.5;0.5;_}Glyphs here will move more vertically than horizontally, with little spacing and lower intensity; the wind will go on forever.{ENDWIND}
{WIND=3;0.5;2.5;1.5;10}Glyphs here will move much more horizontally than vertically, with more spacing and stronger intensity; the wind will go on for 10 seconds.{ENDWIND}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/wind.gif)

## ZIPPER

Moves the text vertically easing it into the final position, alternating glyphs moving down and glyphs moving up.
Doesn't repeat itself. This is similar to EaseEffect, except that this alternates directions.

Parameters: `distance;extent;elastic`

The `distance` is how many line-heights each glyph should move as it gets into position; defaults to 2 .
The `extent` affects how long the animation should be extended by (not in any unit); defaults to 1.0 .
If `elastic` is true, the glyphs will wiggle into position; defaults to false, which uses linear movement.

Example usage:
```
{ZIPPER=5;2.8;y}Each glyph here will zip elastically into position from very high out, doing so quickly.{ENDZIPPER}
{ZIPPER=-3;0.3}Each glyph here will zip smoothly into place very slowly.{ENDZIPPER}
```

![Animated preview here.](https://tommyettinger.github.io/textratypist/effects/zipper.gif)

