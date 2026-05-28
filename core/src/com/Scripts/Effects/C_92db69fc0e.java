package com.Scripts.Effects;

import com.Scripts.Entites.C_aa912bb9b3;
import com.Scripts.GraphicCustoms.C_a97feab23d;

public abstract class C_92db69fc0e
{
    public C_aa912bb9b3 entity;

    public int tick;

    public long currentTick;

    public abstract void Paint(C_a97feab23d g);

    public abstract void Update();

    public abstract boolean IsClear();

}