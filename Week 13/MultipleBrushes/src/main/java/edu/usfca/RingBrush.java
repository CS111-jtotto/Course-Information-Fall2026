// Everett's brush
package edu.usfca;

import processing.core.PApplet;

class Ring extends Brush {
  
  int x, y; // X-coordinate, y-coordinate
  float diameter; // Diameter of the ring
  boolean on = false; // Turns the display on and off
  PApplet apple;
  
  Ring(int xpos, int ypos, PApplet a) {
    super();
    x = xpos;
    y = ypos;
    on = true;
    diameter = 1;
    apple = a;

  }
  
  public void update() {
    if (on == true) {
      diameter += 1;
    }
  }
  
  public void display() {
    if (on == true) {
      apple.noFill();
      apple.strokeWeight(1);
      apple.stroke(30, 153);
      apple.ellipse(x, y, diameter, diameter);
    }
  }
}