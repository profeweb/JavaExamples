package tad2;

import processing.core.PApplet;

import javax.annotation.processing.SupportedSourceVersion;

public class ArbreBST {

    NodeBST arrel;

    public ArbreBST(){
        this.arrel = null;
    }

    public ArbreBST(int v){
        this.arrel = new NodeBST(v);
    }

    public boolean isEmpty(){
        return this.arrel == null;
    }

    public void addElement(int v) {
        if (isEmpty()) {
            this.arrel = new NodeBST(v);
        } else {
            NodeBST pare = this.arrel;
            while ((pare.esq != null && v < pare.valor) ||
                    (pare.dret != null && v > pare.valor)) {
                if (v < pare.valor) {
                    pare = pare.esq;
                } else {
                    pare = pare.dret;
                }
            }
            if (v < pare.valor) {
                pare.esq = new NodeBST(v);
            } else {
                pare.dret = new NodeBST(v);
            }
        }
    }

    public void display(PApplet p5, NodeBST n, float x, float y, float r, int level){

            float dx = (p5.width/3)/(level+2);
            n.display(p5, x, y, r, level);

            if(n.esq != null){
                display(p5, n.esq, x-dx, y + 2*r, r, level +1);
            }

            if(n.dret != null){
                display(p5, n.dret, x+dx, y + 2*r, r, level +1);
            }
        }

        public void inordre(){
            System.out.print("\nINORDRE: ");
            this.arrel.inordre();
        }

    public void preordre(){
        System.out.print("\nPREORDRE: ");
        this.arrel.preordre();
    }

    public void postordre(){
        System.out.print("\nPOSTORDRE: ");
        this.arrel.postordre();
    }

    public void revers(){
        System.out.print("\nREVERS: ");
        this.arrel.revers();
    }

    public int getMinim(){
        NodeBST pare = this.arrel;
        while(pare.esq!=null){
            pare = pare.esq;
        }
        return pare.valor;
    }

    public int getMaxim(){
        NodeBST pare = this.arrel;
        while(pare.dret!=null){
            pare = pare.dret;
        }
        return pare.valor;
    }

    public boolean cercaElement(int valor, NodeBST n){
        if(n==null){
            return false;
        }
        else if(n.valor==valor){
            return true;
        }
        else {
            if(n.esq!=null && valor < n.valor){
                return cercaElement(valor, n.esq);
            }
            else if(n.dret!=null && valor > n.valor){
                return cercaElement(valor, n.dret);
            }
            else {
                return false;
            }
        }
    }

    public NodeBST[] adjacents(NodeBST n){
        NodeBST[] nodes = new NodeBST[2];
        nodes[0] = n.esq;
        nodes[1] = n.dret;
        return nodes;
    }

    public void bfs(NodeBST node, int valor){
        System.out.print("\nBFS: ");
        CuaNodeBST c = new CuaNodeBST();
        node.setVisitat(true);
        node.visitar();
        c.encola(node);
        while(! c.isEmpty()){
            NodeBST nodeActual = c.desencola();
            if(nodeActual.valor == valor){
                System.out.println("TROBAT!!!!");
            }
            NodeBST[] adjs = adjacents(nodeActual);
            for(int i=0; i< adjs.length; i++){
                if(adjs[i]!=null && adjs[i].visitat == false){
                    adjs[i].setVisitat(true);
                    adjs[i].visitar();
                    c.encola(adjs[i]);
                }
            }

        }
        System.out.println();
    }





}
