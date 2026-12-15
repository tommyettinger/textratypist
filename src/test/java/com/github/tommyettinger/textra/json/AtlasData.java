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

package com.github.tommyettinger.textra.json;

/**
 * Data about the atlas stored once in a Structured JSON font.
 * <br>
 * This was part of an experiment to see if loading .json.lzma fonts using alternative JSON libraries (not libGDX Json)
 * could speed up loading times. In short, both Fory-JSON and JsonBiter had enough startup overhead doing dynamic
 * class building to overshadow the time needed to load a relatively-small .json.lzma file.
 * The experiment was stopped there.
 */
public class AtlasData {
    public String type = "softmask";
    public float distanceRange = 0f;
    public float distanceRangeMiddle = 0f;
    public float size = 0f;
    public float width = 0f;
    public float height = 0f;
    public String yOrigin = "bottom";

    public AtlasData() {
    }

    public AtlasData(String type, float distanceRange, float distanceRangeMiddle, float size, float width, float height, String yOrigin) {
        this.type = type;
        this.distanceRange = distanceRange;
        this.distanceRangeMiddle = distanceRangeMiddle;
        this.size = size;
        this.width = width;
        this.height = height;
        this.yOrigin = yOrigin;
    }

    public AtlasData(float size, float width, float height) {
        this.size = size;
        this.width = width;
        this.height = height;
    }
}
