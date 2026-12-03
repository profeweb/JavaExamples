package tad2;

import processing.core.PApplet;

public class MainArbreBST extends PApplet {

    ArbreBST arbreBST;
    int valorMaxim, valorMinim;

    public static void main(String[] args) {
        PApplet.main("tad2.MainArbreBST");
    }

    public void settings(){
        size(1400, 800);
    }

    public void setup(){
        creaArbreBST();
    }

    public void creaArbreBST(){
        arbreBST = new ArbreBST();
        for(int i=0; i<10; i++){
            int nr = (int) random(0, 100);
            arbreBST.addElement(nr);
        }
        arbreBST.addElement(50);

        arbreBST.inordre();
        arbreBST.preordre();
        arbreBST.postordre();
        arbreBST.revers();

        arbreBST.bfs(arbreBST.arrel, 50);

        valorMaxim = arbreBST.getMaxim();
        valorMinim = arbreBST.getMinim();
    }

    public void draw(){
        background(255);
        arbreBST.display(this, arbreBST.arrel, width/2, 100, 50, 0);

        fill(0); textSize(18); textAlign(LEFT);
        text("MINIM: " + valorMinim, 100, 100);
        text("MAXIM: " + valorMaxim, 100, 140);
    }

    public void mousePressed(){
        creaArbreBST();

    }


}
