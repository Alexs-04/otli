package com.korebit.game.state;


import com.korebit.game.entity.Meteor;
import com.korebit.game.entity.MobileEntity;
import com.korebit.game.entity.Player;
import com.korebit.game.enums.Size;
import com.korebit.game.math.Const;
import com.korebit.game.math.Vector2D;
import com.korebit.game.util.Animation;
import com.korebit.game.util.Assets;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import static com.korebit.game.enums.Size.MED;

public class GameState {

    private final ArrayList<MobileEntity> mobileEntities = new ArrayList<>();
    private final ArrayList<Animation> explosions = new ArrayList<>();

    private int meteors;

    public GameState() {
        Player player = new Player(Assets.player, new Vector2D(400, 300), new Vector2D(), Const.MAX_VEL, this);
        mobileEntities.add(player);
        meteors = 1;
    }

    public void update() {
        for (int i = 0; i < mobileEntities.size(); i++) {
            mobileEntities.get(i).update();
        }
        for (int i = 0; i < explosions.size(); i++) {
            Animation animation = explosions.get(i);
            animation.update();
            if (!animation.isRunning()) {
                explosions.remove(i);
            }
        }
        for (int i = 0; i < mobileEntities.size(); i++) {
            if (mobileEntities.get(i) instanceof Meteor) {
                return;
            }
        }
        startWave();
    }

    public void draw(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        for (int i = 0; i < mobileEntities.size(); i++) {
            mobileEntities.get(i).draw(g);
        }

        for (int i = 0; i < explosions.size(); i++) {
            Animation animation = explosions.get(i);
            g2d.drawImage(animation.getCurrentFrame(), (int) animation.getPosition().getX(),
                    (int) animation.getPosition().getY(), null);
        }
    }

    public void divMeteor(Meteor meteor) {
        Size size = meteor.getSize();
        BufferedImage[] textures;
        textures = size.texture;

        Size newSize = null;

        switch (size) {
            case BIG -> {
                newSize = Size.MED;
            }
            case MED -> {
                newSize = Size.SMALL;
            }
            case SMALL -> {
                newSize = Size.TINY;
            }
            case TINY -> {
                return;
            }
        }

        for (int i = 0; i < size.quantity; i++) {
            mobileEntities.add(new Meteor(textures[(int) (Math.random() * textures.length)],
                    meteor.getPosition(),
                    new Vector2D(0, 1).setDirection(Math.random() * Math.PI * 2),
                    Const.VEL_METEOR * Math.random() + 1,
                    this,
                    newSize));
        }
    }

    public ArrayList<MobileEntity> getMobileEntities() {
        return mobileEntities;
    }

    public void playExplosion(Vector2D position) {
        explosions.add(new Animation(
                Assets.animation, 50, position.subtraction(
                new Vector2D((double) Assets.animation[0].getWidth() / 2, (double) Assets.animation[0].getHeight() / 2))));
    }

    private void startWave() {
        double x, y;

        for (int i = 0; i < meteors; i++) {
            x = i % 2 == 0 ? Math.random() * Const.WIDTH : 0;
            y = i % 2 == 0 ? 0 : Math.random() * Const.HEIGHT;

            BufferedImage texture = Assets.big_meteor[(int) (Math.random() * Assets.big_meteor.length)];
            mobileEntities.add(new Meteor(texture,
                    new Vector2D(x, y),
                    new Vector2D(0, 1).setDirection(Math.random() * Math.PI * 2),
                    Const.VEL_METEOR * Math.random() + 1,
                    this,
                    Size.BIG));
        }
        meteors++;
    }

}
