package com.korebit.game.entity;

import com.korebit.game.math.Const;
import com.korebit.game.math.Vector2D;
import com.korebit.game.state.GameState;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Enemy extends MobileEntity {

    private final ArrayList<Vector2D> path;
    private int index;
    private boolean following;

    public Enemy(BufferedImage texture, Vector2D position, Vector2D velocity, double maxVel,
                 GameState gameState, ArrayList<Vector2D> path) {
        super(texture, position, velocity, maxVel, gameState);
        this.path = path;
        index = 0;
        following = true;
    }

    private Vector2D pathFollowing() {
        Vector2D currentNode = path.get(index);
        double distanceToNode = currentNode.subtraction(getCenter()).getMagnitude();
        if (distanceToNode < Const.NODE_RADIUS) {
            index++;
            if (index >= path.size()) {
                following = false;
            }
        }
        return seekForce(currentNode);
    }

    private Vector2D seekForce(Vector2D target) {
        Vector2D desiredVelocity = target.subtraction(getCenter());
        desiredVelocity.normalize().scale(maxVel);
        return desiredVelocity.subtraction(velocity);
    }

    @Override
    public void update() {
        Vector2D pathFollowing;
        if (following) {
            pathFollowing = pathFollowing();
        } else {
            pathFollowing = new Vector2D();
        }
        pathFollowing = pathFollowing.scale((double) 1 / Const.ENEMY_MASS);

        velocity = velocity.add(pathFollowing);
        velocity = velocity.limit(maxVel);

        position = position.add(velocity);

        if (position.getX() < 0 || position.getX() > Const.WIDTH
                || position.getY() < 0 || position.getY() > Const.HEIGHT) {

            Destroy();
        }

        angle+=0.05;
        collidesWith();
    }

    @Override
    public void draw(Graphics g) {

    }

}
