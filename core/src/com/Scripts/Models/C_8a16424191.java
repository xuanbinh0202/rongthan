package com.Scripts.Models;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.IOs.C_e4b8f6ee35;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.files.FileHandle;

public class C_8a16424191 {
    public static int PICK_ITEM = 0;

    public static int MOVE = 1;

    public static int MEDIUM_PUNCH = 2;

    public static int MEDIUM_KICK = 3;

    public static int FLY = 4;

    public static int PANEL_OPEN = 5;

    public static int LOW_PUNCH = 6;

    public static int LOW_KICK = 7;

    public static int PANEL_CLICK = 8;

    public static int EAT_PEAN = 9;

    public static int NAMEK_KAME = 10;

    public static int XAYDA_KAME = 11;

    public static int EXPLODE_1 = 12;

    public static int TRAIDAT_KAME = 13;

    public static int HP_UP = 14;

    public static int THAIDUONGHASAN = 15;

    public static int HOISINH = 16;

    public static int BIG_EXPLODE = 17;

    public static int NAMEK_LAZER = 18;

    public static int FIREWORK = 19;

    public static int AIR_SHIP = 20;

    public static int TAITAONANGLUONG = 21;

    public static int GONG = 22;

    public static int BUTTON_CLOSE = 23;

    public static int BUTTON_CLICK = 24;

    public static int OPEN_DIALOG = 25;

    public static int MONSTER_KAME = 26;

    public static int status;

    public static int postem;

    public static int timestart;

    private static String filenametemp;

    private static float volumetem;

    public static boolean isSound = true;

    public static boolean isPlay = true;

    public static boolean isNotPlay = false;

    private static Music soundBGLoop;

    private static Sound[] sounds;

    private static final int SOUND_COUNT = 27;

    public static void m_79b17d4e1c() {
        try {
            soundBGLoop = Gdx.audio.newMusic(
                    C_e4b8f6ee35.m_53363dccf5("Sounds/train.wav")
            );
            if (soundBGLoop != null) {
                soundBGLoop.setLooping(true);
            }
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
            soundBGLoop = null;
        }

        sounds = new Sound[SOUND_COUNT];
        for (int i = 0; i < SOUND_COUNT; i++) {
            loadSound("Sounds/" + i + ".wav", i);
        }
    }

    private static void loadSound(String v_3417cc7cff, int v_70b44e69c7) {
        try {
            FileHandle file = C_e4b8f6ee35.m_53363dccf5(v_3417cc7cff);
            if (file != null && file.exists()) {
                sounds[v_70b44e69c7] = Gdx.audio.newSound(file);
            }
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
            sounds[v_70b44e69c7] = null;
        }
    }

    public static void playerFly() {
        C_8a16424191.playSound(FLY, 0.5f);
    }

    public static void playerRun(float v_40f7858a4d) {
        C_8a16424191.playSound(MOVE, v_40f7858a4d / 2f);
    }

    public static void playerFall() {
        C_8a16424191.playSound(MOVE, 0.3f);
    }

    public static void playerJump() {
        C_8a16424191.playSound(MOVE, 0.1f);
    }

    public static void playerPunch(boolean v_317cbc0682) {
        int num = C_2851929e80.random(0, 3);
        if (v_317cbc0682) {
            C_8a16424191.playSound((num != 0) ? MEDIUM_KICK : LOW_KICK, 1f);
        } else {
            C_8a16424191.playSound((num != 0) ? MEDIUM_PUNCH : LOW_PUNCH, 1f);
        }
    }

    public static void panelOpen() {
        C_8a16424191.playSound(PANEL_OPEN, 0.5f);
    }

    public static void m_d6a29fff52() {
        C_8a16424191.playSound(BUTTON_CLOSE, 0.5f);
    }

    public static void buttonClick() {
        C_8a16424191.playSound(BUTTON_CLICK, 0.5f);
    }

    public static void m_83c465fd7e() {
        C_8a16424191.playSound(BUTTON_CLOSE, 0.5f);
    }

    public static void panelClick() {
        C_8a16424191.playSound(PANEL_CLICK, 0.5f);
    }

    public static void eatPeans() {
        C_8a16424191.playSound(EAT_PEAN, 0.5f);
    }

    public static void m_ad1de5e13a() {
        C_8a16424191.playSound(OPEN_DIALOG, 0.5f);
    }

    public static void thaiduonghasan() {
        C_8a16424191.playSound(THAIDUONGHASAN, 1f);
    }

    public static void taitao(float v_d5e9943d76) {
        C_8a16424191.playSound(TAITAONANGLUONG, v_d5e9943d76);
    }

    public static void taitao2(float v_d5e9943d76) {
        C_8a16424191.playSound(FIREWORK, v_d5e9943d76);
    }

    public static void traidatKame() {
        C_8a16424191.playSound(TRAIDAT_KAME, 1f);
    }

    public static void namekKame() {
        C_8a16424191.playSound(NAMEK_KAME, 0.3f);
    }

    public static void nameLazer() {
        C_8a16424191.playSound(NAMEK_LAZER, 0.3f);
    }

    public static void xaydaKame() {
        C_8a16424191.playSound(XAYDA_KAME, 0.3f);
    }

    public static void explodeKame() {
        C_8a16424191.playSound(EXPLODE_1, 0.3f);
    }

    public static void hoisinh() {
        C_8a16424191.playSound(HOISINH, 0.5f);
    }

    public static void explode() {
        C_8a16424191.playSound(BIG_EXPLODE, 0.5f);
    }

    public static void startExplode() {
        C_8a16424191.playSound(GONG, 1f);
    }

    public static void airShip() {
        C_8a16424191.playSound(AIR_SHIP, 1f);
    }

    public static void pickItem() {
        C_8a16424191.playSound(PICK_ITEM, 0.3f);
    }

    public static void playSoundBgr() {
        if (isPlay && soundBGLoop != null) {
            soundBGLoop.play();
        }
    }

    public static void stopSoundBgr() {
        if (soundBGLoop != null) {
            soundBGLoop.stop();
        }
    }

    public static void stopAll() {
        stopSoundBgr();
        if (sounds == null) return;
        for (Sound s : sounds) {
            if (s != null) {
                s.stop();
            }
        }
    }

    public static void playSound(int id, float v_d5e9943d76) {
        if (isNotPlay || !isPlay || sounds == null) return;
        if (id < 0 || id >= sounds.length) return;

        Sound s = sounds[id];
        if (s != null) {
            s.play(v_d5e9943d76);
        }
    }

    public static void dispose() {
        if (soundBGLoop != null) {
            soundBGLoop.dispose();
        }
        if (sounds == null) return;
        for (Sound s : sounds) {
            if (s != null) {
                s.dispose();
            }
        }
    }
}
