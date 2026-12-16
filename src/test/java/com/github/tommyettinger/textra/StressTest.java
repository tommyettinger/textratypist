/*
 * Copyright (c) 2022 See AUTHORS file.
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
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.TimeUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

// Checked with 2.6.0 .

/**
 * Tests creating a lot of TextraLabels with the "wrong way" or "right way" of using Styles.
 * <br>
 * Wrong way:
 * <pre>
 * [TIMING] create() took   : 452 ms
 * [HEAP] native heap used: 74521016
 * [HEAP] java heap used  : 74521016
 * [HEIGHT] label height    : 50.0
 * </pre>
 * <br>
 * Right way:
 * <pre>
 * [TIMING] create() took   : 377 ms
 * [HEAP] native heap used: 19510232
 * [HEAP] java heap used  : 19510232
 * [HEIGHT] label height    : 50.0
 * </pre>
 */
public class StressTest extends ApplicationAdapter {
    Stage stage;

    @Override
    public void create() {
        Gdx.app.setLogLevel(Application.LOG_INFO);
        long startMillis = TimeUtils.millis();
        // TextureArrayCpuPolygonSpriteBatch is an alternative to SpriteBatch that does some things better.
        TextureArrayCpuPolygonSpriteBatch batch = new TextureArrayCpuPolygonSpriteBatch(1000);
        // When using a TextureArray batch, you need to call this line before using anything from KnownFonts.
        // Usually this line goes right after creating a TextureArrayCpuPolygonSpriteBatch, at the start of create() .
        TextureArrayShaders.initializeTextureArrayShaders();

        stage = new Stage(new ScreenViewport(), batch);
        Skin skin = new FreeTypistSkin(Gdx.files.internal("uiskin3.json"));
        Table root = new Table(skin);

        Table labels = new Table();
        labels.defaults().pad(5);
        for (int i = 0; i < 120; i++) {
            // intentionally doing the wrong thing!
//            TextraLabel label = new TextraLabel("Lorem ipsum etc. " + i, new Styles.LabelStyle(skin.get(Label.LabelStyle.class)));
            // this would be better, but makes very little difference
            TextraLabel label = new TextraLabel("Lorem ipsum etc. " + i, skin);
            labels.add(label).expandX().left();
            // wrong thing again
//            TextraLabel label2 = new TextraLabel("Lorem ipsum etc. " + ++i, new Styles.LabelStyle(skin.get(Label.LabelStyle.class)));
            // this would be better
            TextraLabel label2 = new TextraLabel("Lorem ipsum etc. " + ++i, skin);
            labels.add(label2).expandX().center();
            // wrong thing again
//            TextraLabel label3 = new TextraLabel("Lorem ipsum etc. " + ++i, new Styles.LabelStyle(skin.get(Label.LabelStyle.class)));
            // this would be better
            TextraLabel label3 = new TextraLabel("Lorem ipsum etc. " + ++i, skin);
            labels.add(label3).expandX().right();
            labels.row();
        }
        root.setFillParent(true);
        ScrollPane pane = new ScrollPane(labels);
        root.add(pane);
        labels.pack();
        labels.debugAll();
        stage.addActor(root);
        Gdx.input.setInputProcessor(stage);
        Gdx.app.log("TIMING", "create() took   : " + TimeUtils.timeSinceMillis(startMillis) + " ms");
        Gdx.app.log("HEAP",   "native heap used: " + Gdx.app.getNativeHeap());
        Gdx.app.log("HEAP",   "java heap used  : " + Gdx.app.getJavaHeap());
        Gdx.app.log("HEIGHT", "label height    : " + labels.getCells().first().getActorHeight());
    }

    @Override
    public void render() {
        ScreenUtils.clear(Color.BLACK);

        stage.act();
        stage.draw();
        Gdx.graphics.setTitle(Gdx.graphics.getFramesPerSecond() + " FPS");
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void pause() {
        // Invoked when your application is paused.
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
    }

    @Override
    public void dispose() {
        // Destroy screen's assets here.
    }
    public static void main(String[] args){
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setTitle("TextraLabel Stress test");
        config.setWindowedMode(1800, 900);
        config.disableAudio(true);
//        config.setForegroundFPS(Lwjgl3ApplicationConfiguration.getDisplayMode().refreshRate);
        config.setForegroundFPS(0);
        config.useVsync(false);
        new Lwjgl3Application(new StressTest(), config);
    }
}
