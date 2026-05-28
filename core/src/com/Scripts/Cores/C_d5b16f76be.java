package com.Scripts.Cores;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.TimeUtils;
import com.badlogic.gdx.utils.Base64Coder;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.Closeable;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Date;

public class C_d5b16f76be {

    public static String toHHmm(long v_a9031e732e) {
        try {
            return new SimpleDateFormat("HH:mm").format(new Date(v_a9031e732e));
        } catch (Exception e) {
            return "00:00";
        }
    }

    public static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            C_c1ab3d310e.m_0a0c2016d4(e);
        }
    }

    public static void safeClose(Closeable task){
        if (task != null){
            try {
                task.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static long currentTimeMillis(){
        return TimeUtils.millis();
    }

    public static long nanoTime(){
        return TimeUtils.nanoTime();
    }

    public static String m_9da448a98b(String v_4456624272, String key) {
        try {
            // UTF-8 bytes
            byte[] data = v_4456624272.getBytes(StandardCharsets.UTF_8);

            // MD5(key)
            MessageDigest v_71eb197441 = MessageDigest.getInstance("MD5");
            byte[] keyBytes = v_71eb197441.digest(key.getBytes(StandardCharsets.UTF_8));

            // C# MD5 = 16 byte → Java DESede cần 24 byte
            byte[] desKey = new byte[24];
            System.arraycopy(keyBytes, 0, desKey, 0, 16);
            System.arraycopy(keyBytes, 0, desKey, 16, 8);

            SecretKey v_62a69fdda5 = new SecretKeySpec(desKey, "DESede");

            Cipher v_54010df51b = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            v_54010df51b.init(Cipher.ENCRYPT_MODE, v_62a69fdda5);

            byte[] encrypted = v_54010df51b.doFinal(data);

            // Base64 encode
            return String.valueOf(Base64Coder.encode(encrypted));

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String m_5871aa39da(String text, String key) {
        try {
            byte[] encrypted = Base64Coder.decode(text);
            MessageDigest v_71eb197441 = MessageDigest.getInstance("MD5");
            byte[] keyBytes = v_71eb197441.digest(key.getBytes(StandardCharsets.UTF_8));
            byte[] desKey = new byte[24];
            System.arraycopy(keyBytes, 0, desKey, 0, 16);
            System.arraycopy(keyBytes, 0, desKey, 16, 8);
            SecretKey v_62a69fdda5 = new SecretKeySpec(desKey, "DESede");
            Cipher v_54010df51b = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            v_54010df51b.init(Cipher.DECRYPT_MODE, v_62a69fdda5);
            byte[] decrypted = v_54010df51b.doFinal(encrypted);
            return new String(decrypted, StandardCharsets.UTF_8);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String m_575bc16946(String text) {
        int v_f3087cabc3 = text.length();
        byte[] data = new byte[v_f3087cabc3 / 2];
        for (int i = 0; i < v_f3087cabc3; i += 2) {
            data[i / 2] = (byte) Integer.parseInt(text.substring(i, i + 2), 16);
        }
        return new String(data, StandardCharsets.UTF_8);
    }


    public static String m_98148aa4d5(String str) {
        StringBuilder sb = new StringBuilder();
        for (byte b : str.getBytes()) {
            sb.append(String.format("%02X", b));
        }
        return sb.toString();
    }

    private static byte[] md5(String text) throws Exception {
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] digest = md.digest(text.getBytes("UTF-8"));

        byte[] keyBytes = new byte[24];
        System.arraycopy(digest, 0, keyBytes, 0, digest.length);
        System.arraycopy(digest, 0, keyBytes, digest.length, 8); // thêm 8 byte để đủ 24
        return keyBytes;
    }

    public static void m_f8940b18ff() {
        Gdx.app.exit();
    }

    public static void m_f3801ffae6(String v_25643ac9ac) {
        Gdx.net.openURI(v_25643ac9ac);
    }
}
