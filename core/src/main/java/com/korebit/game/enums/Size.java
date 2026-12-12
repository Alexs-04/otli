package com.korebit.game.enums;

import com.korebit.game.util.Assets;

import java.awt.image.BufferedImage;

public enum Size {

    BIG(2, Assets.med_meteor), MED(2, Assets.small_meteor),
    SMALL(2, Assets.tiny_meteor), TINY(0, null);

    public final int quantity;

    public final BufferedImage[] texture;

    private Size(int quantity, BufferedImage[] texture) {
        this.quantity = quantity;
        this.texture = texture;
    }
}

