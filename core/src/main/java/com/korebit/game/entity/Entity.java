package com.korebit.game.entity;

import com.korebit.game.math.Vector2D;

import java.awt.*;
import java.awt.image.BufferedImage;

public abstract class Entity {

    protected BufferedImage texture;
    protected Vector2D position;

    public Entity(BufferedImage texture, Vector2D position) {
        this.texture = texture;
        this.position = position;
    }

    public abstract void update();

    public abstract void draw(Graphics g);

    public Vector2D getPosition() {
        return position;
    }

    public void setPosition(Vector2D position) {
        this.position = position;
    }

}
