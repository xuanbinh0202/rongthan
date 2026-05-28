package com.Scripts;

import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_d5b16f76be;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_80f5da5e8b;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.InputCustoms.C_fb9c2cd109;
import com.Scripts.Models.C_8a16424191;
import com.Scripts.Networks.C_86e622d440;
import com.Scripts.Screens.C_d52334bc0e;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.math.Vector3;


public class C_fa37b48a16 extends ApplicationAdapter implements InputProcessor {

    public static boolean isPC;
    public static String mainThreadName;
    private static C_a97feab23d myGraphic;
    public static C_fa37b48a16 main;
    private final Vector3 mousePos = new Vector3();
    public int count;
    public boolean isRun;

    @Override
    public void create() {
        C_80f5da5e8b.onLoad();
        try {
            Init();
        } catch (Exception e) {
            e.printStackTrace();
        }
        Gdx.input.setInputProcessor(this);
    }

    @Override
    public void resize(int w, int h) {
        C_80f5da5e8b.onResize(w, h);
    }

    long startCpuTime = 0;
    public int k = 0;
    private static final float UPDATE_STEP = 1f / 60f;
    private static final int MAX_UPDATES_PER_FRAME = 5;
    private float accumulator = 0f;

    @Override
    public void render() {
        try {
            if (k < 10) {
                k++;
            } else {
                Init();

                float delta = Gdx.graphics.getDeltaTime();
                if (delta > 0.25f) {
                    delta = 0.25f;
                }

                accumulator += delta;

                int v_e3c83c524d = 0;
                while (accumulator >= UPDATE_STEP && v_e3c83c524d < MAX_UPDATES_PER_FRAME) {
                    C_19d3544ad4.Update();

                    if (C_86e622d440.instance != null) {
                        C_86e622d440.instance.Update();
                        if (C_86e622d440.instance.session != null) {
                            C_86e622d440.instance.session.Update();
                        }
                    }

                    accumulator -= UPDATE_STEP;
                    v_e3c83c524d++;
                }

                if (v_e3c83c524d >= MAX_UPDATES_PER_FRAME) {
                    accumulator = 0f;
                }
            }

            C_80f5da5e8b.beginGameArea();
            C_19d3544ad4.Paint(myGraphic);
            C_80f5da5e8b.endGameArea();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void dispose() {
        C_8a16424191.dispose();
    }

    @Override
    public boolean keyDown(int v_a10925b2ea) {
        C_19d3544ad4.KeyPress(v_a10925b2ea);
        return false;
    }

    @Override
    public boolean keyUp(int v_a10925b2ea) {
        switch (v_a10925b2ea) {
            case Input.Keys.UP:
                C_22ff7b969a.isMoveUp = false;
                break;
            case Input.Keys.LEFT:
                C_22ff7b969a.isMoveLeft = false;
                break;
            case Input.Keys.RIGHT:
                C_22ff7b969a.isMoveRight = false;
                break;
        }
        return false;
    }

    @Override
    public boolean keyTyped(char c) {
        try {
            //GameCanvas.KeyPress(c);
        } catch (Exception e) {
            C_c1ab3d310e.m_0a0c2016d4(e);
        }
        return false;
    }

    @Override
    public boolean touchDown(int x, int y, int p, int b) {
        C_80f5da5e8b.screenToWorld(x, y, mousePos);
        int mx = (int) (mousePos.x / C_80f5da5e8b.finalScale);
        int my = (int) (mousePos.y / C_80f5da5e8b.finalScale);
        C_19d3544ad4.PointerClicked(mx, my);
        return false;
    }

    @Override
    public boolean touchUp(int x, int y, int p, int b) {
        C_80f5da5e8b.screenToWorld(x, y, mousePos);
        int mx = (int) (mousePos.x / C_80f5da5e8b.finalScale);
        int my = (int) (mousePos.y / C_80f5da5e8b.finalScale);
        C_19d3544ad4.PointerReleased(mx, my);
        return false;
    }
    @Override
    public boolean touchCancelled(int v_085e63e28a, int v_3056e576c1, int v_61415eeb0b, int v_d0f95bb873) {
        return false;
    }

    @Override
    public boolean touchDragged(int x, int y, int p) {
        C_80f5da5e8b.screenToWorld(x, y, mousePos);
        int mx = (int) (mousePos.x / C_80f5da5e8b.finalScale);
        int my = (int) (mousePos.y / C_80f5da5e8b.finalScale);
        C_19d3544ad4.PointerMove(mx, my);
        return false;
    }

    @Override
    public boolean mouseMoved(int x, int y) {
        C_80f5da5e8b.screenToWorld(x, y, mousePos);
        int mx = (int) (mousePos.x / C_80f5da5e8b.finalScale);
        int my = (int) (mousePos.y / C_80f5da5e8b.finalScale);
        C_19d3544ad4.PointerMove(mx, my);
        return false;
    }

    @Override
    public boolean scrolled(float v_9706190f59, float v_f3ef036821) {
        return false;
    }

    public void Init() {
        if (isRun) {
            return;
        }

        try {
            myGraphic = new C_a97feab23d();

            Application.ApplicationType type = Gdx.app.getType();
            isPC = (type == Application.ApplicationType.Desktop);
            mainThreadName = "Main";

            C_d52334bc0e.instance.Init();
            C_86e622d440.instance = new C_86e622d440(C_d52334bc0e.instance);
            C_19d3544ad4.m_7405d0b28a();
            C_8a16424191.m_79b17d4e1c();

            main = this;

            isRun = true;
        } catch (Exception e) {
            isRun = false;
            e.printStackTrace();
        }
    }

    public void Exit() {
        Gdx.app.exit();
    }

    private boolean mouseLeftDown = false;

    private void checkInput() {
        C_80f5da5e8b.screenToWorld(Gdx.input.getX(), Gdx.input.getY(), mousePos);
        int mx = (int) mousePos.x;
        int my = (int) mousePos.y;

        // ===== MOUSE CLICK =====
        if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            mouseLeftDown = true;
            C_19d3544ad4.PointerClicked(mx, my);
        }

        if (mouseLeftDown && !Gdx.input.isButtonPressed(Input.Buttons.LEFT)) {
            mouseLeftDown = false;
            C_19d3544ad4.PointerReleased(mx, my);
        }

        C_19d3544ad4.PointerMove(mx, my);

        // ===== KEY PRESS =====
        for (int key : C_fb9c2cd109.KeyInputs) {
            if (Gdx.input.isKeyJustPressed(key)) {
                C_19d3544ad4.KeyPress(key);
            }
        }

        for (int key : C_fb9c2cd109.KeyActions) {
            if (Gdx.input.isKeyJustPressed(key)) {
                C_19d3544ad4.KeyPress(key);
            }
        }

        // ===== KEY RELEASE (MOVE) =====
        if (!Gdx.input.isKeyPressed(Input.Keys.UP)) {
            C_22ff7b969a.isMoveUp = false;
        }
        if (!Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            C_22ff7b969a.isMoveLeft = false;
        }
        if (!Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            C_22ff7b969a.isMoveRight = false;
        }

        // ===== SCROLL =====
        int v_e69d88618a = (int) (Gdx.input.getRoll() * 10f);
        if (v_e69d88618a != 0) {
            C_19d3544ad4.m_bca2e38cd9(v_e69d88618a);
        }
    }

    private void handleKeyPress(int key) {
        C_19d3544ad4.KeyPress(key);
    }


    /*
    void Start()
    {
        Screen.sleepTimeout = SleepTimeout.NeverSleep;
        Screen.orientation = ScreenOrientation.LandscapeLeft;
        isPC = !(Application.platform == RuntimePlatform.Android || Application.platform == RuntimePlatform.IPhonePlayer);
        if (!isPC)
        {
            Screen.fullScreen = true;
            Screen.SetResolution(720 * Screen.width / Screen.height, 720, false);
        }
        else
        {
            Screen.SetResolution(maxW, maxH, false);
            Camera.main.orthographicSize = originalSize * (Screen.height / (float)originalHeight);
        }
    }

    void Update()
    {
        if (!isPC)
            return;
        if (Screen.height != lastHeight)
        {
            Camera.main.orthographicSize = originalSize * (Screen.height / (float)originalHeight);
            lastHeight = Screen.height;
        }
    }

    void OnApplicationQuit()
    {
        Debug.Log("Application Quit");
        if (count >= 10)
        {
            ServerManager.instance.session.Close();
        }
        Application.Quit();
    }

    public void Exit()
    {
        OnApplicationQuit();
    }

    void FixedUpdate()
    {
        Rms.update();
        count++;
        if (count >= 10)
        {
            Init();
            GameCanvas.Update();
            Image.Update();
            ServerManager.instance.Update();
            count = 10;
        }
    }

    public void Init()
    {
        if (isRun)
        {
            return;
        }
        isRun = true;
        if ((Application.platform == RuntimePlatform.Android) || (Application.platform == RuntimePlatform.IPhonePlayer))
        {
            isPC = false;
        }
        else
        {
            isPC = true;
        }
        mainThreadName = "Main";
        Screen.orientation = ScreenOrientation.LandscapeLeft;
        Application.targetFrameRate = 60;
        Application.runInBackground = true;
        base.useGUILayout = false;
        if (isPC)
        {
            Screen.fullScreen = false;
        }
        ScreenManager.instance.Init();
        ServerManager.instance = new ServerManager(ScreenManager.instance);
        GameCanvas.LoadData();
        SoundMn.Load();
        myGraphic = new MyGraphics();
        myGraphic.CreateLineMaterial();
        main = this;
    }

    void OnGUI()
    {
        if (count >= 10)
        {
            CheckInput();
            ServerManager.instance.session.Update();
            if (Event.current.type.Equals(EventType.Repaint))
            {
                GameCanvas.Paint(myGraphic);
                myGraphic.Reset();
            }
        }
    }

    void OnHideUnity(bool isGameShown)
    {
        if (!isGameShown)
        {
            Time.timeScale = 0f;
        }
        else
        {
            Time.timeScale = 1f;
        }
    }

    void SetInit()
    {
        base.enabled = true;
    }

    private void CheckInput()
    {
        if (Input.GetMouseButtonDown(0))
        {
            GameCanvas.PointerClicked((int)Input.mousePosition.x, (int)(((float)Screen.height - Input.mousePosition.y)));
        }
        if (Input.GetMouseButtonUp(0))
        {
            GameCanvas.PointerReleased((int)(Input.mousePosition.x), (int)((float)Screen.height - Input.mousePosition.y));
        }

        GameCanvas.PointerMove((int)Input.mousePosition.x, (int)(((float)Screen.height - Input.mousePosition.y)));

        if (Input.anyKeyDown && Event.current.type == EventType.KeyDown
                && (MyKeyMap.KeyInputs.Contains(Event.current.keyCode) || MyKeyMap.KeyActions.Contains(Event.current.keyCode)))
        {
            KeyCode keyCode = Event.current.keyCode;
            if (Input.GetKey(KeyCode.LeftShift) || Input.GetKey(KeyCode.RightShift))
            {
                switch (keyCode)
                {
                    case KeyCode.BackQuote:
                        keyCode = KeyCode.Tilde;
                        break;
                    case KeyCode.Alpha1:
                        keyCode = KeyCode.Exclaim;
                        break;
                    case KeyCode.Alpha2:
                        keyCode = KeyCode.At;
                        break;
                    case KeyCode.Alpha3:
                        keyCode = KeyCode.Hash;
                        break;
                    case KeyCode.Alpha4:
                        keyCode = KeyCode.Dollar;
                        break;
                    case KeyCode.Alpha5:
                        keyCode = KeyCode.Percent;
                        break;
                    case KeyCode.Alpha6:
                        keyCode = KeyCode.Caret;
                        break;
                    case KeyCode.Alpha7:
                        keyCode = KeyCode.Ampersand;
                        break;
                    case KeyCode.Alpha8:
                        keyCode = KeyCode.Asterisk;
                        break;
                    case KeyCode.Alpha9:
                        keyCode = KeyCode.LeftParen;
                        break;
                    case KeyCode.Alpha0:
                        keyCode = KeyCode.RightParen;
                        break;
                    case KeyCode.Minus:
                        keyCode = KeyCode.Underscore;
                        break;
                    case KeyCode.Equals:
                        keyCode = KeyCode.Plus;
                        break;
                    case KeyCode.Quote:
                        keyCode = KeyCode.DoubleQuote;
                        break;
                    case KeyCode.LeftBracket:
                        keyCode = KeyCode.LeftCurlyBracket;
                        break;
                    case KeyCode.RightBracket:
                        keyCode = KeyCode.RightCurlyBracket;
                        break;
                    case KeyCode.Backslash:
                        keyCode = KeyCode.Pipe;
                        break;
                    case KeyCode.Semicolon:
                        keyCode = KeyCode.Colon;
                        break;
                    case KeyCode.Comma:
                        keyCode = KeyCode.Less;
                        break;
                    case KeyCode.Period:
                        keyCode = KeyCode.Greater;
                        break;
                    case KeyCode.Slash:
                        keyCode = KeyCode.Question;
                        break;
                }
            }
            GameCanvas.KeyPress(keyCode);
        }

        if (Event.current.type == EventType.KeyUp && MyKeyMap.KeyActions.Contains(Event.current.keyCode))
        {
            KeyCode keyCode = Event.current.keyCode;
            switch (keyCode)
            {
                case KeyCode.UpArrow:
                    Player.isMoveUp = false;
                    break;
                case KeyCode.LeftArrow:
                    Player.isMoveLeft = false;
                    break;
                case KeyCode.RightArrow:
                    Player.isMoveRight = false;
                    break;
            }
        }

        GameCanvas.PointerScroll((int)(Input.GetAxis("Mouse ScrollWheel") * 10f));
    }
     */

 /*
    boolean isMouseDown = false;

    @Override
    public boolean touchDown(int x, int y, int p, int b) {
        isMouseDown = true;
        toWorld(x, y);
        GameCanvas.PointerClicked(mx, my);
        return true;
    }

    @Override
    public boolean touchDragged(int x, int y, int p) {
        if (isMouseDown) {
            toWorld(x, y);
            GameCanvas.PointerClickMove(mx, my);
        }
        return true;
    }

    @Override
    public boolean touchUp(int x, int y, int p, int b) {
        isMouseDown = false;
        toWorld(x, y);
        GameCanvas.PointerReleased(mx, my);
        return true;
    }
     */
}
