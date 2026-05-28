package com.Scripts.GraphicCustoms;

import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.IOs.C_e4b8f6ee35;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;

import java.util.Stack;

public class C_7cc051e905 {

    public static C_7cc051e905 text_big_white;

    public static C_7cc051e905 text_big_yellow;

    public static C_7cc051e905 text_big_blue;

    public static C_7cc051e905 text_big_red;

    public static C_7cc051e905 text_big_green;

    public static C_7cc051e905 text_big_black;

    public static C_7cc051e905 text_big_grey;

    public static C_7cc051e905 text_big_brown;

    public static C_7cc051e905 text_black;

    public static C_7cc051e905 text_red;

    public static C_7cc051e905 text_green;

    public static C_7cc051e905 text_green_2;

    public static C_7cc051e905 text_blue;

    public static C_7cc051e905 text_brown;

    public static C_7cc051e905 text_white;

    public static C_7cc051e905 text_yellow;

    public static C_7cc051e905 text_orange;

    public static C_7cc051e905 text_grey;

    public static C_7cc051e905 text_fly_red;

    public static C_7cc051e905 text_fly_blue;

    public static C_7cc051e905 text_fly_yellow;

    public static C_7cc051e905 text_fly_white;

    public static C_7cc051e905 text_fly_green;

    public static C_7cc051e905 text_fly_black;

    public static C_7cc051e905 text_fly_orange;

    public static C_7cc051e905 text_violet;

    public static C_7cc051e905 text_mini_brown;

    public static C_7cc051e905 text_mini_white;

    public static C_7cc051e905 text_mini_yellow;

    public static C_7cc051e905 text_mini_black;

    public static C_7cc051e905 text_mini_blue;

    public static C_7cc051e905 text_mini_orange;

    public static C_7cc051e905 text_mini_red;

    public static C_7cc051e905 text_mini_grey;

    public static C_7cc051e905 text_mini_green;

    public static C_7cc051e905 text_small_brown;

    public static C_7cc051e905 text_small_white;

    public static C_7cc051e905 text_small_yellow;

    public static C_7cc051e905 text_small_black;

    public static C_7cc051e905 text_small_blue;

    public static C_7cc051e905 text_small_orange;

    public static C_7cc051e905 text_small_red;

    public static C_7cc051e905 text_small_grey;

    public static C_7cc051e905 text_small_green;
    public static C_7cc051e905 text_input;

    public static C_7cc051e905 text_input_hint;

    public static C_7cc051e905 text_input_game;
    public static C_7cc051e905 text_input_hint_game;

    public static C_7cc051e905 text_input_login;
    public static C_7cc051e905 text_input_hint_login;


    public static C_7cc051e905 text_menu_black;

    public static C_7cc051e905 text_menu_main;

    public static C_7cc051e905 text_menu_shadow;

    public static final int[] colorJava = new int[]{0, 16711680, 6520319, 16777215, 16755200, 5449989, 21285, 52224, 7386228, 16771788, 0, 65535, 21285, 16776960, 5592405, 16742263, 33023, 8701737, 15723503, 7999781, 16768815, 14961237, 4124899, 4671303, 16096312, 16711680, 16755200, 52224, 16777215, 6520319, 16096312};

    public static final String str = " 0123456789+-*='_?.,<>/[]{}!@#$%^&*():aáàảãạâấầẩẫậăắằẳẵặbcdđeéèẻẽẹêếềểễệfghiíìỉĩịjklmnoóòỏõọôốồổỗộơớờởỡợpqrstuúùủũụưứừửữựvxyýỳỷỹỵzwAÁÀẢÃẠĂẰẮẲẴẶÂẤẦẨẪẬBCDĐEÉÈẺẼẸÊẾỀỂỄỆFGHIÍÌỈĨỊJKLMNOÓÒỎÕỌÔỐỒỔỖỘƠỚỜỞỠỢPQRSTUÚÙỦŨỤƯỨỪỬỮỰVXYÝỲỶỸỴZW";

    public BitmapFont myFont;

    private int height;

    private int wO;

    public Color color = Color.WHITE;

    public int type;

    private int id;

    static {
        text_mini_orange = new C_7cc051e905(C_80f5da5e8b.fromColor32(223, 116, 20, 255), 3);

        text_green_2 = new C_7cc051e905(m_d217a1c998(8701737), 1);

        text_orange = new C_7cc051e905(C_80f5da5e8b.fromColor32(223, 116, 20, 255), 1);

        text_input_game = new C_7cc051e905(C_80f5da5e8b.fromColor32(120, 75, 35, 255), 1);
        text_input_hint_game = new C_7cc051e905(C_80f5da5e8b.fromColor32(155, 115, 70, 255), 1);

        text_input_login = new C_7cc051e905(C_80f5da5e8b.fromColor32(245, 245, 245, 255), 1);
        text_input_hint_login = new C_7cc051e905(C_80f5da5e8b.fromColor32(175, 175, 175, 255), 1);

        text_input = text_input_game;
        text_input_hint = text_input_hint_game;

        text_big_white = new C_7cc051e905(0, 0);
        text_big_yellow = new C_7cc051e905(1, 0);
        text_big_black = new C_7cc051e905(2, 0);
        text_big_red = new C_7cc051e905(3, 0);
        text_big_grey = new C_7cc051e905(4, 0);
        text_big_brown = new C_7cc051e905(5, 0);
        text_big_blue = new C_7cc051e905(6, 0);
        text_big_green = new C_7cc051e905(7, 0);

        text_white = new C_7cc051e905(0, 1);
        text_yellow = new C_7cc051e905(1, 1);
        text_black = new C_7cc051e905(2, 1);
        text_red = new C_7cc051e905(3, 1);
        text_grey = new C_7cc051e905(4, 1);
        text_brown = new C_7cc051e905(5, 1);
        text_blue = new C_7cc051e905(6, 1);
        text_green = new C_7cc051e905(7, 1);

        text_small_white = new C_7cc051e905(0, 2);
        text_small_yellow = new C_7cc051e905(1, 2);
        text_small_black = new C_7cc051e905(2, 2);
        text_small_red = new C_7cc051e905(3, 2);
        text_small_grey = new C_7cc051e905(4, 2);
        text_small_brown = new C_7cc051e905(5, 2);
        text_small_blue = new C_7cc051e905(6, 2);
        text_small_green = new C_7cc051e905(7, 2);

        text_mini_white = new C_7cc051e905(0, 3);
        text_mini_yellow = new C_7cc051e905(1, 3);
        text_mini_black = new C_7cc051e905(2, 3);
        text_mini_red = new C_7cc051e905(3, 3);
        text_mini_grey = new C_7cc051e905(4, 3);
        text_mini_brown = new C_7cc051e905(5, 3);
        text_mini_blue = new C_7cc051e905(6, 3);
        text_mini_green = new C_7cc051e905(7, 3);

        text_fly_red = new C_7cc051e905(0, 4);
        text_fly_yellow = new C_7cc051e905(1, 4);
        text_fly_green = new C_7cc051e905(2, 4);
        text_fly_white = new C_7cc051e905(3, 4);
        text_fly_blue = new C_7cc051e905(4, 4);
        text_fly_orange = new C_7cc051e905(5, 4);
        text_fly_black = new C_7cc051e905(6, 4);
        text_menu_main   = new C_7cc051e905(C_80f5da5e8b.fromColor32(45, 22, 0, 255), "Fonts/00148-UTM-Nokia-StandardB", 21, 23);
    }
    public C_7cc051e905(Color color, String path, int size, int v_a5fbb54e96) {
        FreeTypeFontGenerator v_8872250039 = new FreeTypeFontGenerator(C_e4b8f6ee35.m_53363dccf5(path + ".ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter p = new FreeTypeFontGenerator.FreeTypeFontParameter();

        p.characters = str;
        p.size = size;
        p.magFilter = Texture.TextureFilter.Linear;
        p.minFilter = Texture.TextureFilter.Linear;
        p.kerning = true;
        p.flip = false;
        p.incremental = false;
        p.gamma = 1.0f;

        myFont = v_8872250039.generateFont(p);
        myFont.getData().markupEnabled = true;
        myFont.getData().setLineHeight(v_a5fbb54e96);
        myFont.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        v_8872250039.dispose();

        this.color = color;
        this.type = 1;
        wO = getWidthExactOf("o");
    }
    public C_7cc051e905(int id, int type) {
        this.id = id;
        this.type = type;
        String path = "Fonts/font_fly_text";
        if (type == 0) {
            path = "Fonts/font_normal_big";
            switch (id) {
                case 0:
                    //this.color = SetColor(15723503); // white
                    this.color = Color.WHITE; // white
                    break;
                case 1:
                    this.color = m_d217a1c998(16776960); // yellow
                    break;
                case 2:
                    this.color = m_d217a1c998(0); // black
                    break;
                case 3:
                    this.color = m_d217a1c998(16711680); // red
                    break;
                case 4:
                    this.color = m_d217a1c998(4671303); // grey
                    break;
                case 5:
                    this.color = C_80f5da5e8b.fromColor32(119, 69, 6, 255); // brown
                    break;
                case 6:
                    this.color = C_80f5da5e8b.fromColor32(58, 210, 248, 255); // blue
                    break;
                case 7:
                    this.color = Color.GREEN; // green
                    break;
            }
        } else if (type == 1) {
            path = "Fonts/font_normal";
            switch (id) {
                case 0:
                    //this.color = SetColor(15723503); // white
                    this.color = Color.WHITE; // white
                    break;
                case 1:
                    this.color = m_d217a1c998(16776960); // yellow
                    break;
                case 2:
                    this.color = m_d217a1c998(0); // black
                    break;
                case 3:
                    this.color = m_d217a1c998(16711680); // red
                    break;
                case 4:
                    this.color = m_d217a1c998(4671303); // grey
                    break;
                case 5:
                    this.color = C_80f5da5e8b.fromColor32(119, 69, 6, 255); // brown
                    break;
                case 6:
                    this.color = C_80f5da5e8b.fromColor32(58, 210, 248, 255); // blue
                    break;
                case 7:
                    this.color = Color.GREEN; // green
                    break;
            }
        } else if (type == 2) {
            path = "Fonts/font_normal_small";
            switch (id) {
                case 0:
                    //this.color = SetColor(15723503); // white
                    this.color = Color.WHITE; // white
                    break;
                case 1:
                    this.color = m_d217a1c998(16776960); // yellow
                    break;
                case 2:
                    this.color = m_d217a1c998(0); // black
                    break;
                case 3:
                    this.color = m_d217a1c998(16711680); // red
                    break;
                case 4:
                    this.color = m_d217a1c998(4671303); // grey
                    break;
                case 5:
                    this.color = C_80f5da5e8b.fromColor32(119, 69, 6, 255); // brown
                    break;
                case 6:
                    this.color = C_80f5da5e8b.fromColor32(58, 210, 248, 255); // blue
                    break;
                case 7:
                    this.color = Color.GREEN; // green
                    break;
            }
        } else if (type == 3) {
            path = "Fonts/font_normal_mini";
            switch (id) {
                case 0:
                    //this.color = SetColor(15723503); // white
                    this.color = Color.WHITE; // white
                    break;
                case 1:
                    this.color = m_d217a1c998(16776960); // yellow
                    break;
                case 2:
                    this.color = m_d217a1c998(0); // black
                    break;
                case 3:
                    this.color = m_d217a1c998(16711680); // red
                    break;
                case 4:
                    this.color = m_d217a1c998(4671303); // grey
                    break;
                case 5:
                    this.color = C_80f5da5e8b.fromColor32(119, 69, 6, 255); // brown
                    break;
                case 6:
                    this.color = C_80f5da5e8b.fromColor32(58, 210, 248, 255); // blue
                    break;
            }
        } else if (type == 4) {
            path = "Fonts/font_fly_text";
            this.color = m_a7c99e3551(id);
        }
        FreeTypeFontGenerator v_8872250039 = new FreeTypeFontGenerator(C_e4b8f6ee35.m_53363dccf5(path + ".ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter p = new FreeTypeFontGenerator.FreeTypeFontParameter();
        p.characters = str;
        p.size = 18;
        p.magFilter = Texture.TextureFilter.Nearest;
        p.minFilter = Texture.TextureFilter.Nearest;
        //p.genMipMaps = true;
        p.kerning = true;              // ⭐ rất quan trọng
        p.flip = false;                // desktop
        p.incremental = false;         // build 1 lần cho nhẹ
        p.gamma = 1.2f;
        myFont = v_8872250039.generateFont(p);
        myFont.getData().markupEnabled = true;
        myFont.getRegion().getTexture().setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);        v_8872250039.dispose();
        wO = getWidthExactOf("o");
    }

    public C_7cc051e905(Color color, String path) {
        FreeTypeFontGenerator v_8872250039 = new FreeTypeFontGenerator(C_e4b8f6ee35.m_53363dccf5(path + ".ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter p = new FreeTypeFontGenerator.FreeTypeFontParameter();
        p.characters = str;
        p.size = 18;
        p.magFilter = Texture.TextureFilter.Linear;
        p.minFilter = Texture.TextureFilter.Linear;
        //p.genMipMaps = true;
        p.kerning = true;              // ⭐ rất quan trọng
        p.flip = false;                // desktop
        p.incremental = false;         // build 1 lần cho nhẹ
        p.gamma = 1.2f;
        myFont = v_8872250039.generateFont(p);
        myFont.getData().markupEnabled = true;
        myFont.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        v_8872250039.dispose();

        this.color = color;
        wO = getWidthExactOf("o");
        type = 4;
    }

    public C_7cc051e905(Color color, int type) {
        this.type = type;
        String file = "Fonts/normal"; // type 0
        if (type == 1) {
            file = "Fonts/font_normal";
        } else if (type == 2) {
            file = "Fonts/normal";
        } else if (type == 3) {
            file = "Fonts/normal";
        }
        FreeTypeFontGenerator v_8872250039 = new FreeTypeFontGenerator(C_e4b8f6ee35.m_53363dccf5(file + ".ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter p = new FreeTypeFontGenerator.FreeTypeFontParameter();
        p.characters = str;
        p.size = 18;
        p.magFilter = Texture.TextureFilter.Linear;
        p.minFilter = Texture.TextureFilter.Linear;
        //p.genMipMaps = true;
        p.kerning = true;              // ⭐ rất quan trọng
        p.flip = false;                // desktop
        p.incremental = false;         // build 1 lần cho nhẹ
        p.gamma = 1.2f;
        myFont = v_8872250039.generateFont(p);
        myFont.getData().markupEnabled = true;
        myFont.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        v_8872250039.dispose();

        this.color = color;
        wO = getWidthExactOf("o");
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void m_c444e8768f(C_a97feab23d g, String st, int x, int y, int v_f506ad48df) {
        m_e0cce9139b(g, st, x, y, v_f506ad48df, null);
    }

    public void m_c444e8768f(C_a97feab23d g, String st, int x, int y, int v_f506ad48df, C_7cc051e905 font) {
        m_e0cce9139b(g, st, x, y + 2, v_f506ad48df, font);
        m_e0cce9139b(g, st, x, y, v_f506ad48df, null);
    }

    public void m_2e9920980b(C_a97feab23d g, String st, int x, int y, int v_f506ad48df) {
        m_e0cce9139b(g, st, x - 1, y - 1, v_f506ad48df, null);
        m_e0cce9139b(g, st, x - 1, y + 1, v_f506ad48df, null);
        m_e0cce9139b(g, st, x + 1, y - 1, v_f506ad48df, null);
        m_e0cce9139b(g, st, x + 1, y + 1, v_f506ad48df, null);
        m_e0cce9139b(g, st, x, y - 1, v_f506ad48df, null);
        m_e0cce9139b(g, st, x, y + 1, v_f506ad48df, null);
        m_e0cce9139b(g, st, x + 1, y, v_f506ad48df, null);
        m_e0cce9139b(g, st, x - 1, y, v_f506ad48df, null);
        m_e0cce9139b(g, st, x, y, v_f506ad48df, null);
    }

    private Color m_a7c99e3551(int id) {
        Color[] v_cbb21219f5 = new Color[]{Color.RED, Color.YELLOW, Color.GREEN, Color.WHITE, m_d217a1c998(40404), Color.RED, Color.BLACK};
        return v_cbb21219f5[id];
    }

    public C_2f74640b42<String> splitFontVector(String v_da5f75ec77, int v_c225a60f6a) {
        C_2f74640b42<String> v_3d72497a0b = new C_2f74640b42<>();
        String text = "";

        for (int i = 0; i < v_da5f75ec77.length(); i++) {
            char c = v_da5f75ec77.charAt(i);

            if (c == '\n' || c == '\b') {
                v_3d72497a0b.add(text);
                text = "";
                continue;
            }

            text += c;

            if (m_07a912561e(text) > v_c225a60f6a) {
                int num = text.length() - 1;

                while (num >= 0 && text.charAt(num) != ' ') {
                    num--;
                }

                if (num < 0) {
                    num = text.length() - 1;
                }

                String v_90cf236c62 = text.substring(0, num);
                String v_bc88c08f2c = text.substring(num).trim();

                String v_4778cb336c = m_9331fbb6a8(v_90cf236c62);
                if (v_4778cb336c != null && !v_4778cb336c.isEmpty()) {
                    v_90cf236c62 += "</color>";
                    v_bc88c08f2c = v_4778cb336c + v_bc88c08f2c;
                }

                v_3d72497a0b.add(v_90cf236c62);
                text = v_bc88c08f2c;
            }

            if (i == v_da5f75ec77.length() - 1 && !text.trim().isEmpty()) {
                v_3d72497a0b.add(text);
            }
        }

        return v_3d72497a0b;
    }

    private String m_9331fbb6a8(String text) {
        Stack<String> v_3fd360b391 = new Stack<>();
        int v_1512e868fb = 0;

        while (v_1512e868fb < text.length()) {
            int v_d13cc78f60 = text.indexOf("<color=", v_1512e868fb);
            int close = text.indexOf("</color>", v_1512e868fb);

            if (v_d13cc78f60 != -1 && (close == -1 || v_d13cc78f60 < close)) {
                // lấy tag open
                int v_fefbcd9f94 = text.indexOf(">", v_d13cc78f60);
                if (v_fefbcd9f94 > v_d13cc78f60) {
                    String v_07176c0eeb = text.substring(v_d13cc78f60, v_fefbcd9f94 + 1);
                    v_3fd360b391.push(v_07176c0eeb);
                    v_1512e868fb = v_fefbcd9f94 + 1;
                    continue;
                }
            }

            if (close != -1) {
                if (!v_3fd360b391.isEmpty()) {
                    v_3fd360b391.pop();
                }
                v_1512e868fb = close + "</color>".length(); // = 8
                continue;
            }

            break;
        }

        return v_3fd360b391.isEmpty() ? null : v_3fd360b391.peek();
    }

    public static Color m_d217a1c998(int v_d774100d3e) {
        int num = v_d774100d3e & 0xFF;
        int v_d3f540eb48 = (v_d774100d3e >> 8) & 0xFF;
        int v_fd208047ee = (v_d774100d3e >> 16) & 0xFF;
        float b = (float) num / 256f;
        float g = (float) v_d3f540eb48 / 256f;
        float r = (float) v_fd208047ee / 256f;
        float a = 1f;
        return new Color(r, g, b, a);
    }

    public String[] m_4ac840b2ce(String v_da5f75ec77, int v_c225a60f6a) {
        C_2f74640b42<String> v_3d72497a0b = splitFontVector(v_da5f75ec77, v_c225a60f6a);
        String[] v_cbb21219f5 = new String[v_3d72497a0b.Count()];
        for (int i = 0; i < v_3d72497a0b.Count(); i++) {
            v_cbb21219f5[i] = v_3d72497a0b.Get(i);
        }
        return v_cbb21219f5;
    }

    public int m_07a912561e(String s) {
        return getWidthExactOf(s);
    }

    public int getWidthExactOf(String s) {
        try {
            C_80f5da5e8b.layout.setText(myFont, s);
            return Math.round(C_80f5da5e8b.layout.width);
        } catch (Exception e) {
            return getWidthNotExactOf(s);
        }
    }

    public int getWidthNotExactOf(String s) {
        return s.length() * wO;
    }

    public int m_831f5eb1fe() {
        if (height > 0) {
            return height;
        }
        try {
            height = (int) myFont.getLineHeight();
        } catch (Exception ex) {
            height = 20;
        }
        return height;
    }

    public void _drawString(C_a97feab23d g, String st, int x0, int y0, int v_f506ad48df) {
        int anchor = 0;
        if (v_f506ad48df == 0) {
            anchor = C_a97feab23d.LEFT;
        } else if (v_f506ad48df == 1) {
            anchor = C_a97feab23d.RIGHT;
        } else if (v_f506ad48df == 2) {
            anchor = C_a97feab23d.HCENTER;
        }
        if (!myFont.getColor().equals(color)) {
            myFont.setColor(color);
        }
        g.m_c444e8768f(myFont, st, x0, y0, anchor);
    }

    public void m_e0cce9139b(C_a97feab23d g, String st, int x, int y, int v_f506ad48df, C_7cc051e905 font) {
        x--;
        Color root = this.color;
        if (type == 4) {
            Color[] v_cbb21219f5 = new Color[]{m_d217a1c998(6029312), m_d217a1c998(7169025), m_d217a1c998(7680), m_d217a1c998(0), m_d217a1c998(9264), m_d217a1c998(6029312)};
            this.color = v_cbb21219f5[id];
            _drawString(g, st, x + 1, y, v_f506ad48df);
            _drawString(g, st, x - 1, y, v_f506ad48df);
            _drawString(g, st, x, y - 1, v_f506ad48df);
            _drawString(g, st, x, y + 1, v_f506ad48df);
            _drawString(g, st, x + 1, y + 1, v_f506ad48df);
            _drawString(g, st, x + 1, y - 1, v_f506ad48df);
            _drawString(g, st, x - 1, y - 1, v_f506ad48df);
            _drawString(g, st, x - 1, y + 1, v_f506ad48df);
            this.color = m_a7c99e3551(id);
        } else if (font != null) {
            this.color = font.color;
        }
        _drawString(g, st, x, y, v_f506ad48df);
        this.color = root;

    }
}
