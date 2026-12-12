package com.korebit.game.entity;

import com.korebit.game.math.Const;
import com.korebit.game.math.Vector2D;
import com.korebit.game.state.GameState;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;

public class Laser extends MobileEntity {

    public Laser(BufferedImage texture, Vector2D position, Vector2D velocity, double maxVel, double angle, GameState gameState) {
        super(texture, position, velocity, maxVel, gameState);
        this.angle = angle;
        this.velocity = velocity.scale(maxVel);
    }

    @Override
    public void update() {
        position = position.add(velocity);
        if (position.getX() < 0 || position.getX() > Const.WIDTH
                || position.getY() < 0 || position.getY() > Const.HEIGHT) {
            Destroy();
        }
        collidesWith();
    }

    @Override
    public void draw(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        at = AffineTransform.getTranslateInstance(position.getX(), position.getY());

        // Rotar en el punto correcto basado en el ángulo.
        at.rotate(angle, (double) width / 2, (double) height / 2);

        // Dibujar la imagen con la transformación aplicada.
        g2d.drawImage(texture, at, null);
    }

    @Override
    public Vector2D getCenter() {
        return new Vector2D(position.getX() + (double) width / 2, position.getY() + (double) width / 2);
    }

}
