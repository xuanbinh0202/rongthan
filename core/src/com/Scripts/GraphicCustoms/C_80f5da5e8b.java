package com.Scripts.GraphicCustoms;

import com.Scripts.GraphicCustoms.event.C_df28d25eb5;
import com.Scripts.GraphicCustoms.event.C_8526fa982c;
import com.Scripts.C_fa37b48a16;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.SpriteCache;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.FillViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import java.util.HashMap;

public class C_80f5da5e8b {

    public static int worldW;
    public static int worldH;
    public static int lastW;
    public static int lastH;
    public static final int originW = 480;
    public static final int originH = 678;
    public static final int finalScale = 1;
    public static float brightness = 1.0F;
    public static SpriteBatch spriteBatch;
    public static OrthographicCamera camera;
    public static Viewport viewport;
    public static final GlyphLayout layout = new GlyphLayout();
    public static final Texture pix;
    public static final Texture round;
    public static final Texture round2;
    public static final C_05bd58bbbc image;

    public static TextureRegion roundTL, roundTR, roundBL, roundBR;
    public static HashMap<String, Texture> cache = new HashMap<>();

    static {
        image = C_05bd58bbbc.createImage(1, 1);
        Pixmap pm = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pm.setColor(Color.WHITE);
        pm.fill();
        pix = new Texture(pm);
        pm.dispose();

        int size = 128;
        int v_9ddbd4245d = 10;

        Pixmap p = new Pixmap(size, size, Pixmap.Format.RGBA8888);
        //p.setColor(0, 0, 0, 0);

        p.setColor(Color.CLEAR);
        p.fill();
        p.setColor(Color.WHITE);
        p.fillRectangle(v_9ddbd4245d, 0, size - v_9ddbd4245d * 2, size);
        p.fillRectangle(0, v_9ddbd4245d, size, size - v_9ddbd4245d * 2);

        p.fillCircle(v_9ddbd4245d, v_9ddbd4245d, v_9ddbd4245d);
        p.fillCircle(size - v_9ddbd4245d - 1, v_9ddbd4245d, v_9ddbd4245d);
        p.fillCircle(v_9ddbd4245d, size - v_9ddbd4245d - 1, v_9ddbd4245d);
        p.fillCircle(size - v_9ddbd4245d - 1, size - v_9ddbd4245d - 1, v_9ddbd4245d);

        round = new Texture(p);
        round.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        p.dispose();

        size = 128;
        
        round2 = createRoundedRect(128, 128, 10);

        int s = round2.getWidth();
        int r = s / 2;

        roundBL = new TextureRegion(round2, 0, 0, r, r);
        roundBR = new TextureRegion(round2, r, 0, r, r);
        roundTL = new TextureRegion(round2, 0, r, r, r);
        roundTR = new TextureRegion(round2, r, r, r, r);

    }

    public static Texture createRoundedRect_(int w, int h, int v_9ddbd4245d) {
        int size = 64;
        v_9ddbd4245d = 10;
        Pixmap p = new Pixmap(size, size, Pixmap.Format.RGBA8888);
        p.setColor(Color.CLEAR);
        p.fill();
        p.setColor(Color.WHITE);
        p.fillRectangle(v_9ddbd4245d, 0, size - v_9ddbd4245d * 2, size);
        p.fillRectangle(0, v_9ddbd4245d, size, size - v_9ddbd4245d * 2);

        p.fillCircle(v_9ddbd4245d, v_9ddbd4245d, v_9ddbd4245d);
        p.fillCircle(size - v_9ddbd4245d - 1, v_9ddbd4245d, v_9ddbd4245d);
        p.fillCircle(v_9ddbd4245d, size - v_9ddbd4245d - 1, v_9ddbd4245d);
        p.fillCircle(size - v_9ddbd4245d - 1, size - v_9ddbd4245d - 1, v_9ddbd4245d);
        Texture tex = new Texture(p);
        tex.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        p.dispose();
        return tex;
    }

    public static Texture createRoundedRect(int w, int h, int r) {
        Pixmap p = new Pixmap(w, h, Pixmap.Format.RGBA8888);
        p.setColor(Color.CLEAR);
        p.fill();
        p.setColor(Color.WHITE);
        p.fillRectangle(r, 0, w - r * 2, h);
        p.fillRectangle(0, r, w, h - r * 2);
        p.fillCircle(r, r, r);
        p.fillCircle(w - r - 1, r, r);
        p.fillCircle(r, h - r - 1, r);
        p.fillCircle(w - r - 1, h - r - 1, r);
        Texture tex = new Texture(p);
        tex.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        p.dispose();
        return tex;
    }

    public static void onLoad() {
        lastW = Gdx.graphics.getWidth();
        lastH = Gdx.graphics.getHeight();
        worldH = originH * finalScale;
        float v_c1f8bd9481 = (float) Gdx.graphics.getWidth() / Gdx.graphics.getHeight();
        worldW = MathUtils.round(worldH * v_c1f8bd9481);
        spriteBatch = new SpriteBatch();
        camera = new OrthographicCamera();
        //camera.setToOrtho(false, worldW, worldH); // QUAN TRỌNG
        camera.position.set(worldW / 2f, worldH / 2f, 0);
        camera.update();
        if (isDesktop()) {
            worldW = (int) (worldW / 0.9f);
            worldH = (int) (worldH / 0.9f);
        }
        viewport = new FillViewport(worldW, worldH, camera);
        viewport.apply(true);
    }

    public static void onResize(int width, int height) {
        viewport.update(width, height, true);
        camera.update();
    }

    public static void beginGameArea() {
        Gdx.gl.glClearColor(0f, 0f, 0f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        spriteBatch.setProjectionMatrix(camera.combined);
        spriteBatch.setColor(brightness, brightness, brightness, 1f);
        spriteBatch.begin();
    }

    public static void endGameArea() {
        spriteBatch.setColor(Color.WHITE);
        spriteBatch.end();
    }

    public static boolean isDesktop() {
        return Gdx.app.getType() == Application.ApplicationType.Desktop;
    }

    public static boolean isAndroid() {
        return Gdx.app.getType() == Application.ApplicationType.Android;
    }

    public static boolean isIOS() {
        return Gdx.app.getType() == Application.ApplicationType.iOS;
    }

    public static int getWidthUnscaled() {
        return (int) (worldW / finalScale + worldW % finalScale);
    }

    public static int getHeightUnscaled() {
        return (int) (worldH / finalScale + worldH % finalScale);
    }

    public static void screenToWorld(int v_c9adbe60ce, int v_a561ae38de, Vector3 v_4967a738b8) {
        v_4967a738b8.set(v_c9adbe60ce, v_a561ae38de, 0);
        viewport.unproject(v_4967a738b8);
        v_4967a738b8.y = toScreenY(v_4967a738b8.y);
    }

    public static float toScreenY(float y) {
        return C_80f5da5e8b.worldH - y;
    }

    public static Color fromColor32(int r, int g, int b, int a) {
        return new Color(r / 255f, g / 255f, b / 255f, a / 255f);
    }
}
