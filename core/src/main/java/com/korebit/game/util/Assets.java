package com.korebit.game.util;

import java.awt.image.BufferedImage;

public class Assets {

    public static BufferedImage background;
    public static BufferedImage player;
    public static BufferedImage speed;
    public static BufferedImage blueLaser, greenLaser, redlaser;
    public static BufferedImage enemy;

    public static BufferedImage[] big_meteor = new BufferedImage[4];
    public static BufferedImage[] med_meteor = new BufferedImage[2];
    public static BufferedImage[] small_meteor = new BufferedImage[2];
    public static BufferedImage[] tiny_meteor = new BufferedImage[2];

    public static BufferedImage[] animation = new BufferedImage[2];

    public static void init() {
        background = Loader.ImageLoader("/images/Backgrounds/blue.png");
        player = Loader.ImageLoader("/images/ships/player.png");
        speed = Loader.ImageLoader("/images/Effects/fire09.png");
        blueLaser = Loader.ImageLoader("/images/Lasers/laserBlue01.png");
        greenLaser = Loader.ImageLoader("/images/Lasers/laserGreen03.png");
        redlaser = Loader.ImageLoader("/images/Lasers/laserRed01.png");
        enemy = Loader.ImageLoader("/images/Enemies/enemyBlack4.png");

        for (int i = 0; i < big_meteor.length; i++) {
            big_meteor[i] = Loader.ImageLoader("/images/Meteors/meteorBrown_big" + (i + 1) + ".png");
        }

        for (int i = 0; i < med_meteor.length; i++) {
            med_meteor[i] = Loader.ImageLoader("/images/Meteors/meteorGrey_med" + (i + 1) + ".png");
        }

        for (int i = 0; i < small_meteor.length; i++) {
            small_meteor[i] = Loader.ImageLoader("/images/Meteors/meteorBrown_small" + (i + 1) + ".png");
        }

        for (int i = 0; i < tiny_meteor.length; i++) {
            tiny_meteor[i] = Loader.ImageLoader("/images/Meteors/meteorGrey_tiny" + (i + 1) + ".png");
        }

        for (int i = 0; i < animation.length; i++) {
            animation[i] = Loader.ImageLoader("/images/animation/" + i + ".png");
        }

    }
}
