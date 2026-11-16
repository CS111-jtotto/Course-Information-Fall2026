// Ari's brush
package edu.usfca;
import processing.core.PApplet;

public class StackBrush extends Brush{
    PApplet p;
    float x,y;
    float size = 51;

    public StackBrush(PApplet parent, float x, float y, float t){
        super();
        this.p = parent;
        this.x = x;
        this.y = y;
    }

    public void update(){
        if (size <= 50 && size >= 10){
       size++;
       p.circle(x, y, size);
     }
       if (size >= 50)
         size = 10;
     }
}