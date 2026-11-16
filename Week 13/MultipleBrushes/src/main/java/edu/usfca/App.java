package edu.usfca;

import java.util.ArrayList;
import java.util.HashMap;
import processing.core.PApplet;

public class App extends PApplet {
    ArrayList<Brush> shapes = new ArrayList<Brush>();
    
    HashMap<Character, BrushMode> keyMap = new HashMap<Character, BrushMode>();
    BrushMode mode = BrushMode.CUSTOM;

    public static void main(String[] args) {
        PApplet.main(new String[] { "edu.usfca.App" });
    }

    @Override
    public void settings() {
        size(800, 600);
        keyMap.put('1', BrushMode.CUSTOM);
        keyMap.put('2', BrushMode.STACK);
        keyMap.put('3', BrushMode.RING);
        keyMap.put('4', BrushMode.RAINBOW);
    }

    @Override
    public void draw() {
        background(255);

        if (mousePressed) {
            // TODO: depending on `mode`, change which Brush we use
            // shapes.add(new Brush(this, mouseX, mouseY, frameCount));
            if (mode == BrushMode.CUSTOM) {

            }
            else if (mode == BrushMode.STACK) {

            }
            else if (mode == BrushMode.RING) {
                
            }
            else if (mode == BrushMode.RAINBOW) {
                // HINT: the RainbowBrush takes a fourth `float` argument, try frameCount / 20.0f
            }
        }

        for (Brush u : shapes) {
            u.update();
            u.display();
        }

        if (keyPressed && keyMap.containsKey(key)) {
            mode = keyMap.get(key);
        }
        // System.out.println(mode); // verify keyboard input
    }
}