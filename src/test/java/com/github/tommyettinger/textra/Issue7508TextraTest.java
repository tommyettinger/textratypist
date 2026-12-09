/*
 * Copyright (c) 2024 See AUTHORS file.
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
 */

package com.github.tommyettinger.textra;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

import java.lang.management.ManagementFactory;
/*
[MEMORY] text size: 10000000 bytes
[MEMORY] ThreadMXBean reports font16 uses
4262928 bytes.
[MEMORY] ThreadMXBean reports label uses
208282576 bytes.
[MEMORY] Java heap:
258793992, Native heap: 258793992

with 1000 chars, version 2.4.1:
[MEMORY] text size: 1000 bytes
[MEMORY] ThreadMXBean reports font16 uses
2168376 bytes.
[MEMORY] ThreadMXBean reports label uses
1141368 bytes.
[MEMORY] Java heap:
4797768, Native heap: 4797768
[MEMORY] Java heap:
4831440, Native heap: 4831440
[MEMORY] Java heap:
5167008, Native heap: 5167008

With 100000 chars, version 2.4.2-SNAPSHOT:
[MEMORY] text size: 100000 bytes
[MEMORY] ThreadMXBean reports font16 uses
2169168 bytes.
[MEMORY] ThreadMXBean reports label uses
4013216744 bytes.
[MEMORY] Java heap:
4147433136, Native heap: 4147433136

With shrink() in calculateSize():
[MEMORY] text size: 100000 bytes
[MEMORY] ThreadMXBean reports font16 uses
34906992 bytes.
[MEMORY] ThreadMXBean reports label uses
4014174672 bytes.
[MEMORY] Java heap:
13765440, Native heap: 13765440
[MEMORY] Java heap:
15443280, Native heap: 15443280
[MEMORY] Java heap:
16403592, Native heap: 16403592

With major huge probably breaking removal of Line and its whole story:
[MEMORY] text size: 100000 bytes
[MEMORY] ThreadMXBean reports font16 uses
34701640 bytes.
[MEMORY] ThreadMXBean reports label uses
10312432 bytes.
[MEMORY] Java heap:
9344504, Native heap: 9344504
[MEMORY] Java heap:
9435160, Native heap: 9435160

After Line was fully removed and RegExodus updated to 0.1.22, using Iosevka Charon as the Font:
[MEMORY] text size: 100000 bytes
[MEMORY] ThreadMXBean reports font16 uses
34701448 bytes.
[MEMORY] ThreadMXBean reports label uses
10062120 bytes.
[MEMORY] Java heap:
9321088, Native heap: 9321088
[MEMORY] Java heap:
9321088, Native heap: 9321088

 */

// Checked with 2.6.0 .

/**
 * Tests <a href="https://github.com/libgdx/libgdx/issues/7508">libGDX issue 7508</a> but for TextraTypist, using
 * a stress-test for very large TextraLabels.
 */
public class Issue7508TextraTest extends ApplicationAdapter {
  private static final long OFFSET = measureInternal(() -> { });

  /**
   * @return amount of memory allocated while executing provided {@link Runnable}
   */
  private static long measureInternal(final Runnable x) {
    final long now = getCurrentThreadAllocatedBytes();
    x.run();
    System.gc();
    return getCurrentThreadAllocatedBytes() - now;
  }

  public static long measure(final Runnable x)
  {
    System.gc();
    final long mi = measureInternal(x);
    return mi - OFFSET;
  }

  @SuppressWarnings("restriction")
  private static long getCurrentThreadAllocatedBytes() {
    return ((com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean())
            .getThreadAllocatedBytes(Thread.currentThread().getId());
  }

  private Stage stage;

  public Issue7508TextraTest() {
  }

  @Override
  public void create() {

    Gdx.app.setLogLevel(Application.LOG_DEBUG);
    StringBuilder stringBuilder = new StringBuilder(100_000);
    for (int i = 0; i < 10_000; i++) {
      stringBuilder.append("aaaaaaaaa\n");
    }

    String text = stringBuilder.toString();
    Gdx.app.log("MEMORY", "text size: " + text.length() + " bytes"); // size is 10 MB

    // TextureArrayCpuPolygonSpriteBatch is an alternative to SpriteBatch that does some things better.
    TextureArrayCpuPolygonSpriteBatch batch = new TextureArrayCpuPolygonSpriteBatch(1000);
    // When using a TextureArray batch, you need to call this line before using anything from KnownFonts.
    // Usually this line goes right after creating a TextureArrayCpuPolygonSpriteBatch, at the start of create() .
    TextureArrayShaders.initializeTextureArrayShaders();

    stage = new Stage(new ScreenViewport(), batch);
    final Font[] font16 = new Font[1];
    long memory;

    // Old uses 1615733248 for both Java and Native heap
    // New uses  266092552 for both Java and Native heap
    // 2.6.1:
    //[MEMORY] text size: 100000 bytes
    //[MEMORY] ThreadMXBean reports font16 uses
    //2041968 bytes.
    //[MEMORY] ThreadMXBean reports label uses
    //10064288 bytes.
    //[MEMORY] Java heap:
    //8542960, Native heap: 8542960
    memory = measure(() -> {
      FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("OpenSans-standard.ttf"));
      FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
      parameter.size = 16;
      BitmapFont bmFont = generator.generateFont(parameter);
      generator.dispose();
      font16[0] = new Font(bmFont);
    });

    // Old uses 1623910080 for both Java and Native heap
    // New uses  266370560 for both Java and Native heap
    // ThreadMXBean reports 208281760 bytes used.
//    memory = measure(() -> {
//      BitmapFont bmFont = new BitmapFont();
//      font16[0] = new Font(bmFont);
//    });
/*
[MEMORY] text size: 100000 bytes
[MEMORY] ThreadMXBean reports font16 uses
34907680 bytes.
[MEMORY] ThreadMXBean reports label uses
4013214816 bytes.
[MEMORY] Java heap:
4150093784, Native heap: 4150093784

 */
//    memory = measure(() -> {
//      font16[0] = KnownFonts.getIosevkaCharon();
//    });

    Gdx.app.log("MEMORY", "ThreadMXBean reports font16 uses\n" + memory + " bytes.");

    Styles.LabelStyle labelStyle = new Styles.LabelStyle(font16[0], Color.WHITE);
    final TextraLabel[] label = {new TextraLabel("", labelStyle, font16[0], 500)};
    memory = measure(() -> {
      label[0] = new TextraLabel(text, labelStyle, font16[0], 500);
    });
    Gdx.app.log("MEMORY", "ThreadMXBean reports label uses\n" + memory + " bytes.");

    stage.addActor(label[0]);
    stage.act(0.5f);
  }

  @Override
  public void render() {
    ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
    stage.act();
    stage.getViewport().apply(true);
    stage.draw();
    Gdx.app.log("MEMORY", "Java heap:\n" + Gdx.app.getJavaHeap() + ", Native heap: " + Gdx.app.getNativeHeap());
  }

  @Override
  public void dispose() {
    stage.dispose();
  }

  @Override
  public void resize(int width, int height) {
    stage.getViewport().update(width, height);
  }

  public static void main(String[] args){
    Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
    config.setTitle("Large Label memory usage test");
    config.setWindowedMode(660, 500);
    config.disableAudio(true);
    config.setForegroundFPS(1);
    config.useVsync(true);
    new Lwjgl3Application(new Issue7508TextraTest(), config);
  }
}
