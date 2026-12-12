package com.korebit.game.entity;


import com.korebit.game.controller.KeyBoard;
import com.korebit.game.math.Const;
import com.korebit.game.math.Crono;
import com.korebit.game.math.Vector2D;
import com.korebit.game.state.GameState;
import com.korebit.game.util.Assets;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;

public class Player extends MobileEntity {

    private Vector2D heading;
    private Vector2D acceleration;
    private boolean accelerating = false;
    private final Crono fireRate;

    public Player(BufferedImage texture, Vector2D position, Vector2D velocity,
                  double maxVel, GameState gameState) {
        super(texture, position, velocity, maxVel, gameState);
        heading = new Vector2D(0, 1);
        acceleration = new Vector2D();
        fireRate = new Crono();
    }

    @Override
    public void update() {

        if (KeyBoard.SHOOT && !fireRate.isRunning()) {
            gameState.getMobileEntities().addFirst(new Laser(
                    Assets.blueLaser,
                    getCenter().add(heading.scale((double) width / 2)),
                    heading,
                    Const.LASER_VEL,
                    angle, // Usar el ángulo del jugador
                    gameState
            ));
            fireRate.run(Const.FIRE_RATE);
        }

        if (KeyBoard.UP) {
            acceleration = heading.scale(Const.ACC);
            accelerating = true;
        } else {
            if (velocity.getMagnitude() != 0) {
                acceleration = (velocity.scale(-1).normalize()).scale(Const.ACC);
            }
            accelerating = false;
        }
        if (KeyBoard.RIGHT) {
            angle += Const.DELTA_ANGLE;
        }
        if (KeyBoard.LEFT) {
            angle -= Const.DELTA_ANGLE;
        }

        velocity = velocity.add(acceleration);
        velocity = velocity.limit(maxVel);

        heading = heading.setDirection(angle - Math.PI / 2);

        position = position.add(velocity);

        if (position.getX() > Const.WIDTH) {
            position.setX(0);
        }
        if (position.getY() > Const.HEIGHT) {
            position.setY(0);
        }

        if (position.getX() < 0) {
            position.setX(Const.WIDTH);
        }
        if (position.getY() < 0) {
            position.setY(Const.HEIGHT);
        }
        fireRate.update();
        collidesWith();
    }

    @Override
    public void draw(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        AffineTransform at1 = AffineTransform.getTranslateInstance(position.getX() + (double) width / 2 + 5,
                position.getY() + (double) height / 2 + 10);
        AffineTransform at2 = AffineTransform.getTranslateInstance(position.getX() + 5,
                position.getY() + (double) height / 2 + 10);

        at2.rotate(angle, (double) width / 2 - 5, -10);
        at1.rotate(angle, -5, -10);

        if (accelerating) {
            g2d.drawImage(Assets.speed, at2, null);
            g2d.drawImage(Assets.speed, at1, null);
        }

        at = AffineTransform.getTranslateInstance(position.getX(), position.getY());
        at.rotate(angle, (double) width / 2, (double) height / 2);

        g2d.drawImage(texture, at, null);
    }

}
