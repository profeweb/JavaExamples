package tad2;

import processing.core.PApplet;

public class MainLlistaNodes extends PApplet {

    LlistaNodes lista;

    public static void main(String[] args) {
        PApplet.main("tad2.MainLlistaNodes");
    }

    public void settings(){
        size(1600, 800);
    }

    public void setup(){
        lista = new LlistaNodes();
        lista.append(23);
        lista.append(17);
        lista.append(8);
        lista.append(5);
    }

    public void draw(){
        background(255);
        lista.display(this, 50, 120, 50);
    }

    public void keyPressed(){
        if(key=='a' || key=='A'){
            int n = (int)random(0, 100);
            lista.append(n);
            println("APPEND: " + n);
        }
        else if(key=='p' || key=='P'){
            int n = (int)random(0, 100);
            lista.preppend(n);
            println("PREPPEND: " + n);
        }
        else if(key=='i' || key=='I'){
            int i = (int)random(0, lista.numNodes);
            int n = (int)random(0, 100);
            lista.insertAt(i, n);
            println("INSERT: " + n + " AT: " + i);
        }
        else if(key=='f' || key=='F'){
            int n = lista.removeFirst();
            println("REMOVE FIRST: "+ n);
        }
        else if(key=='l' || key=='L'){
            int n = lista.removeLast();
            println("REMOVE LAST: "+ n);
        }
        else if(key=='r' || key=='R'){
            int i = (int) random(0, lista.numNodes);
            int n = lista.removeAt(i);
            println("REMOVE " + n +" AT: "+ i);
        }
    }
}
