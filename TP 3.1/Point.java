import java.lang.Math;
public class Point{
    int abs;
    int ord;
    String nom;
    public Point(){}
    public Point(int abs,int ord,String nom){
        this.abs=abs;
        this.ord=ord;
        this.nom=nom;
    }
    public void affiche(){
        System.out.println(nom+"("+abs+", "+ord+")");
    }
    double distance(Point p){
        return Math.sqrt((this.abs - p.abs)*(this.abs - p.abs) + (this.ord - p.ord)*(this.ord-p.ord));
    }
}