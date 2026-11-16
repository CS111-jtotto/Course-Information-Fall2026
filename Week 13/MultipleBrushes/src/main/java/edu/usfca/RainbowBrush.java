// Finn's brush
package edu.usfca;

import processing.core.PApplet;

public class RainbowBrush extends Brush {
    PApplet p;
    float x, y;
    float size;
    float r, g, b;
    float step;

    public RainbowBrush(PApplet parent, float x, float y, float step) {
        this.p = parent;
        this.x = x;
        this.y = y;
        this.size = 40;
        this.step = step;

        update();
    }

    public void update() {
        step += 0.02f;
        r = PApplet.sin(step) * 127 + 128;
        g = PApplet.sin(step + PApplet.TWO_PI / 3) * 127 + 128;
        b = PApplet.sin(step + PApplet.TWO_PI / 3 * 2) * 127 + 128;
    }

    public void display() {
        p.noStroke();
        p.fill(r, g, b);

        float wobbleX = PApplet.sin(step * 8) * 3;
        float wobbleY = PApplet.cos(step * 6) * 3;
        p.circle(x + wobbleX, y + wobbleY, size);
    }
}