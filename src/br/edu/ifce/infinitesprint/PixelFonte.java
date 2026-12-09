package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Fonte "pixel art" desenhada com retangulos.
 * Cada letra e uma grade 5x7; o texto sai amarelo com contorno escuro,
 * brilho no topo e sombra, no estilo da imagem de referencia.
 */
public final class PixelFonte {

    public static final int LINHAS = 12;      // 3 acima (acentos) + 7 letra + 2 abaixo (cedilha)
    public static final int TOPO = 3;         // linha onde comeca a letra
    private static final Map<Character, String[]> GLIFOS = new HashMap<>();

    private PixelFonte() { }

    private static void g(char c, String... linhas) { GLIFOS.put(c, linhas); }

    static {
        g('A', ".###.", "#...#", "#...#", "#####", "#...#", "#...#", "#...#");
        g('B', "####.", "#...#", "#...#", "####.", "#...#", "#...#", "####.");
        g('C', ".####", "#....", "#....", "#....", "#....", "#....", ".####");
        g('D', "####.", "#...#", "#...#", "#...#", "#...#", "#...#", "####.");
        g('E', "#####", "#....", "#....", "####.", "#....", "#....", "#####");
        g('F', "#####", "#....", "#....", "####.", "#....", "#....", "#....");
        g('G', ".####", "#....", "#....", "#..##", "#...#", "#...#", ".###.");
        g('H', "#...#", "#...#", "#...#", "#####", "#...#", "#...#", "#...#");
        g('I', "#####", "..#..", "..#..", "..#..", "..#..", "..#..", "#####");
        g('J', "..###", "...#.", "...#.", "...#.", "...#.", "#..#.", ".##..");
        g('K', "#...#", "#..#.", "#.#..", "##...", "#.#..", "#..#.", "#...#");
        g('L', "#....", "#....", "#....", "#....", "#....", "#....", "#####");
        g('M', "#...#", "##.##", "#.#.#", "#.#.#", "#...#", "#...#", "#...#");
        g('N', "#...#", "##..#", "#.#.#", "#..##", "#...#", "#...#", "#...#");
        g('O', ".###.", "#...#", "#...#", "#...#", "#...#", "#...#", ".###.");
        g('P', "####.", "#...#", "#...#", "####.", "#....", "#....", "#....");
        g('Q', ".###.", "#...#", "#...#", "#...#", "#.#.#", "#..#.", ".##.#");
        g('R', "####.", "#...#", "#...#", "####.", "#.#..", "#..#.", "#...#");
        g('S', ".####", "#....", "#....", ".###.", "....#", "....#", "####.");
        g('T', "#####", "..#..", "..#..", "..#..", "..#..", "..#..", "..#..");
        g('U', "#...#", "#...#", "#...#", "#...#", "#...#", "#...#", ".###.");
        g('V', "#...#", "#...#", "#...#", "#...#", "#...#", ".#.#.", "..#..");
        g('W', "#...#", "#...#", "#...#", "#.#.#", "#.#.#", "##.##", "#...#");
        g('X', "#...#", "#...#", ".#.#.", "..#..", ".#.#.", "#...#", "#...#");
        g('Y', "#...#", "#...#", ".#.#.", "..#..", "..#..", "..#..", "..#..");
        g('Z', "#####", "....#", "...#.", "..#..", ".#...", "#....", "#####");
        g('0', ".###.", "#..##", "#.#.#", "##..#", "#...#", "#...#", ".###.");
        g('1', "..#..", ".##..", "..#..", "..#..", "..#..", "..#..", ".###.");
        g('2', ".###.", "#...#", "....#", "...#.", "..#..", ".#...", "#####");
        g('3', "####.", "....#", "....#", ".###.", "....#", "....#", "####.");
        g('4', "#...#", "#...#", "#...#", "#####", "....#", "....#", "....#");
        g('5', "#####", "#....", "####.", "....#", "....#", "#...#", ".###.");
        g('6', ".###.", "#....", "#....", "####.", "#...#", "#...#", ".###.");
        g('7', "#####", "....#", "...#.", "..#..", ".#...", ".#...", ".#...");
        g('8', ".###.", "#...#", "#...#", ".###.", "#...#", "#...#", ".###.");
        g('9', ".###.", "#...#", "#...#", ".####", "....#", "....#", ".###.");
        g('!', "..#..", "..#..", "..#..", "..#..", "..#..", ".....", "..#..");
        g('?', ".###.", "#...#", "....#", "...#.", "..#..", ".....", "..#..");
        g(':', ".....", "..#..", ".....", ".....", ".....", "..#..", ".....");
        g('.', ".....", ".....", ".....", ".....", ".....", ".....", "..#..");
        g('-', ".....", ".....", ".....", "#####", ".....", ".....", ".....");
    }

    /** Monta a grade de pixels do texto (acentos tratados via decomposicao Unicode). */
    private static boolean[][] mascara(String texto) {
        String n = Normalizer.normalize(texto.toUpperCase(Locale.ROOT), Normalizer.Form.NFD);
        List<Character> bases = new ArrayList<>();
        List<Character> marcas = new ArrayList<>();
        for (char c : n.toCharArray()) {
            if (Character.getType(c) == Character.NON_SPACING_MARK && !bases.isEmpty()) {
                marcas.set(marcas.size() - 1, c);
            } else {
                bases.add(c);
                marcas.add('\0');
            }
        }
        int cols = Math.max(1, bases.size() * 6 - 1);
        boolean[][] m = new boolean[LINHAS][cols];
        for (int i = 0; i < bases.size(); i++) {
            int x0 = i * 6;
            String[] gl = GLIFOS.get(bases.get(i));
            if (gl != null) {
                for (int r = 0; r < 7; r++) {
                    for (int c = 0; c < 5; c++) {
                        if (gl[r].charAt(c) == '#') m[TOPO + r][x0 + c] = true;
                    }
                }
            }
            switch (marcas.get(i)) {
                case '̃': aplicar(m, x0, 0, ".##.#", "#.##."); break;   // til
                case '́': aplicar(m, x0, 0, "...#.", "..#.."); break;   // agudo
                case '̂': aplicar(m, x0, 0, "..#..", ".#.#."); break;   // circunflexo
                case '̧': aplicar(m, x0, TOPO + 7, "..#..", ".##.."); break; // cedilha
                default: break;
            }
        }
        return m;
    }

    private static void aplicar(boolean[][] m, int x0, int y0, String... linhas) {
        for (int r = 0; r < linhas.length; r++) {
            for (int c = 0; c < 5; c++) {
                if (linhas[r].charAt(c) == '#') m[y0 + r][x0 + c] = true;
            }
        }
    }

    public static int largura(String texto, int esc) {
        return mascara(texto)[0].length * esc;
    }

    public static Color clarear(Color c, float f) {
        return new Color(c.r + (1 - c.r) * f, c.g + (1 - c.g) * f, c.b + (1 - c.b) * f, 1);
    }

    public static Color escurecer(Color c, float f) {
        return new Color(c.r * (1 - f), c.g * (1 - f), c.b * (1 - f), 1);
    }

    /**
     * Desenha o texto. (x, y) e o canto superior esquerdo da grade, com y medido
     * a partir do topo da tela (a letra em si comeca TOPO*esc abaixo de y).
     */
    static void desenhar(Pintor p, Batch b, String texto, int x, int y, int esc, Color preench, Color borda) {
        boolean[][] m = mascara(texto);
        int o = Math.max(1, esc / 2);
        Color brilho = clarear(preench, 0.55f);
        Color sombra = escurecer(preench, 0.22f);
        Color sombraChao = new Color(0, 0, 0, 110 / 255f);

        for (int r = 0; r < m.length; r++) {
            for (int c = 0; c < m[r].length; c++) {
                if (m[r][c]) p.ret(b, sombraChao, x + c * esc - o, y + r * esc - o + esc, esc + 2 * o, esc + 2 * o);
            }
        }
        for (int r = 0; r < m.length; r++) {
            for (int c = 0; c < m[r].length; c++) {
                if (m[r][c]) p.ret(b, borda, x + c * esc - o, y + r * esc - o, esc + 2 * o, esc + 2 * o);
            }
        }
        int faixa = Math.max(1, esc / 3);
        for (int r = 0; r < m.length; r++) {
            for (int c = 0; c < m[r].length; c++) {
                if (!m[r][c]) continue;
                int px = x + c * esc, py = y + r * esc;
                p.ret(b, preench, px, py, esc, esc);
                if (r == 0 || !m[r - 1][c]) p.ret(b, brilho, px, py, esc, faixa);
                if (r == m.length - 1 || !m[r + 1][c]) p.ret(b, sombra, px, py + esc - faixa, esc, faixa);
            }
        }
    }

    /** Desenha centralizado horizontalmente em cx. */
    static void desenharCentrado(Pintor p, Batch b, String texto, int cx, int y, int esc, Color preench, Color borda) {
        desenhar(p, b, texto, cx - largura(texto, esc) / 2, y, esc, preench, borda);
    }
}