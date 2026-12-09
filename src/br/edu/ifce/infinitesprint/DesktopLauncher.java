package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;

/** Ponto de entrada no computador. */
public final class DesktopLauncher {

    private DesktopLauncher() { }

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setTitle("Infinite Sprint");
        config.setWindowedMode(Jogo.LARGURA, Jogo.ALTURA);
        config.setResizable(false);
        config.useVsync(true);
        config.setForegroundFPS(60);
        new Lwjgl3Application(new Jogo(), config);
    }
}