package com.Scripts;

import com.badlogic.gdx.Files;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;

public class DesktopLauncher {
    public static void main(String[] args) {
        LwjglApplicationConfiguration var11 = new LwjglApplicationConfiguration();
        var11.title = "Huyền Thoại Rồng Thần";
        //var11.resizable = false;
        var11.width = 1366;
        var11.height = 768;
        var11.addIcon("resource/logo_128.png", Files.FileType.Internal);
        var11.addIcon("resource/logo_32.png", Files.FileType.Internal);
        var11.addIcon("resource/logo_16.png", Files.FileType.Internal);
        new LwjglApplication(new C_fa37b48a16(), var11);
    }
}
