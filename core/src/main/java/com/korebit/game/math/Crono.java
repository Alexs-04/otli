package com.korebit.game.math;

public class Crono {

    private long lastTime, deltaTime;
    private long time;
    private boolean krono;

    public Crono() {
        deltaTime = 0;
        lastTime = 0;
        krono = false;
    }

    public void run(long time) {
        krono = true;
        this.time = time;
    }

    public void update() {
        if (krono) {
            deltaTime += System.currentTimeMillis() - lastTime;
        }

        if (deltaTime >= time) {
            krono = false;
            deltaTime = 0;
        }
        lastTime = System.currentTimeMillis();
    }

    public boolean isRunning() {
        return krono;
    }
}
