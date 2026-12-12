package com.korebit.game.entity;


import com.korebit.game.enums.Size;
import com.korebit.game.math.Const;
import com.korebit.game.math.Vector2D;
import com.korebit.game.state.GameState;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;

public class Meteor extends MobileEntity {

    private final Size size;

    public Meteor(BufferedImage texture, Vector2D position, Vector2D velocity, double maxVel, GameState gameState, Size size) {
        super(texture, position, velocity, maxVel, gameState);
        this.size = size;
        this.velocity = velocity.scale(maxVel);
    }

    @Override
    public void update() {
        position = position.add(velocity);

        if (position.getX() > Const.WIDTH) {
            position.setX(-width);
        }
        if (position.getY() > Const.HEIGHT) {
            position.setY(-height);
        }
        if (position.getX() < -width) {
            position.setX(Const.WIDTH);
        }
        if (position.getY() < -height) {
            position.setY(Const.HEIGHT);
        }

        angle += Const.DELTA_ANGLE / 2;
    }

    @Override
    public void draw(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        at = AffineTransform.getTranslateInstance(position.getX(), position.getY());
        at.rotate(angle, (double) width / 2, (double) height / 2);

        g2d.drawImage(texture, at, null);
    }

    @Override
    public void Destroy(){
        gameState.divMeteor(this);
        super.Destroy();
    }

    public Size getSize() {
        return size;
    }

}
