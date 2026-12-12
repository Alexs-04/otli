package com.korebit.game.util;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public final class Loader {

    private Loader() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BufferedImage ImageLoader(String url) {
        try {
            return ImageIO.read(Objects.requireNonNull(Loader.class.getResource(url)));
        } catch (IOException e) {
            return null;
        }
    }
}
