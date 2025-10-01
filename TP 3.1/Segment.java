import java.lang.Math;
public class Segment {
    private Point extr1;
    private Point extr2;
    public Segment(){}
    public Segment(Point extr1,Point extr2){
        this.extr1=extr1;
        this.extr2=extr2;
    }
    public String toString(){
        return ("["+extr1.nom+"("+extr1.abs+","+extr1.ord+") "+extr2.nom+"("+extr2.abs+","+extr2.ord+")]");
    }
    double Longeur(){
        return Math.sqrt((extr2.abs-extr1.abs)*(extr2.abs-extr1.abs) + (extr2.ord-extr1.ord)*(extr2.ord-extr1.ord));
    }
    boolean Appartient(Point c){
        return (extr2.abs - extr1.abs)*(c.ord-extr1.ord)-(extr2.ord-extr1.ord)*(c.abs-extr1.abs)==0;
    } 
    void translaterSeg(int a,int b){
        extr1.abs+=a;
        extr1.ord+=b;
        extr2.abs+=a;
        extr2.ord+=b;
    }
    
}
