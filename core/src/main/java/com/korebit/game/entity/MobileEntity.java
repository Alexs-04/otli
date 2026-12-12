package com.korebit.game.entity;

import com.korebit.game.math.Vector2D;
import com.korebit.game.state.GameState;

import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public abstract class MobileEntity extends Entity {

    protected Vector2D velocity;
    protected AffineTransform at;
    protected double angle;
    protected double maxVel;
    protected int width;
    protected int height;
    protected GameState gameState;

    public MobileEntity(BufferedImage texture, Vector2D position, Vector2D velocity, double maxVel, GameState gameState) {
        super(texture, position);
        this.velocity = velocity;
        this.maxVel = maxVel;
        this.gameState = gameState;
        width = texture.getWidth();
        height = texture.getHeight();
        angle = 0;
    }

    protected void collidesWith() {

        ArrayList<MobileEntity> entities = gameState.getMobileEntities();
        for (int i = 0; i < entities.size(); i++) {
            MobileEntity other = entities.get(i);
            if (other.equals(this) || (this instanceof Player && other instanceof Laser)) {
                continue;  // Ignorar colisiones con uno mismo o con láseres disparados por el jugador
            }

            double distance = other.getCenter().subtraction(getCenter()).getMagnitude();

            if (distance < (double) other.width / 2 + (double) width / 2) {
                collision(other, this);
            }
        }
    }

    @SuppressWarnings("")
    private void collision(MobileEntity a, MobileEntity b) {
        if (!(a instanceof Meteor && b instanceof Meteor)) {
            gameState.playExplosion(getCenter());
            a.Destroy();
            b.Destroy();
        }
    }

    protected void Destroy() {
        gameState.getMobileEntities().remove(this);
    }

    protected Vector2D getCenter() {
        return new Vector2D(position.getX() + (double) width / 2, position.getY() + (double) height / 2);
    }

}
