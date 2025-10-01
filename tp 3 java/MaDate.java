import java.util.Scanner;
import java.lang.System;
public class MaDate{
    private int Jours;
    private int Mois;
    private int Année;
    public String toString(){
        return(Jours+"/"+Mois+"/"+Année);
    }
    public int getJours(){
        return Jours;
    }
    public int getMois(){
        return Mois;
    }
    public int getAnnée(){
        return Année;
    }
    public void setJours(int x){
        Jours=x;
    }
    public void setMois(int x){
        Mois=x;
    }
    public void setAnnée(int x){
        Année=x;
    }
    public MaDate(int Jours, int Mois, int Année){
        this.Jours=Jours;
        this.Mois=Mois;
        this.Année=Année;
    }
    public MaDate(int Année){
        this.Année=Année;
    }
    public void ajouterUnJour(){
        Jours++;
        switch (Mois) {
            case 1:
                if(Jours==32){
                    Jours=1;
                    Mois++;
                }
                break;
            case 2:
                if(Jours==29){
                    Jours=1;
                    Mois++;
                }
                break;
            case 3:
                if(Jours==32){
                    Jours=1;
                    Mois++;
                }
                break;
            case 4:
                if(Jours==31){
                    Jours=1;
                    Mois++;
                }
                break;
            case 5:
                if(Jours==32){
                    Jours=1;
                    Mois++;
                }
                break;
            case 6:
                if(Jours==31){
                    Jours=1;
                    Mois++;
                }
                break;
            case 7:
                if(Jours==32){
                    Jours=1;
                    Mois++;
                }
                break;
            case 8:
                if(Jours==32){
                    Jours=1;
                    Mois++;
                }
                break;
            case 9:
                if(Jours==31){
                    Jours=1;
                    Mois++;
                }
                break;
            case 10:
                if(Jours==32){
                    Jours=1;
                    Mois++;
                }
                break;
            case 11:
                if(Jours==31){
                    Jours=1;
                    Mois++;
                }
                break;
            case 12:
                if(Jours==32){
                    Jours=1;
                    Mois=1;
                    Année++;
                }
                break;
            default:System.out.println("Erreur!");
                break;
        }  
    }
    public void ajouterPlusieursJours(int n){
        for(int i=1;i<=n;i++){
            ajouterUnJour();
        }
    }
    public void ajouterUnMoi(){
        if(Mois==12){
            Mois=1;
            Année++;
        }
        else{Mois++;}
    }
    public void ajouterUnAn(){
        Année++;
    }
    public static void main(String[]args){
        MaDate d1=new MaDate(01,10,2025);
        MaDate d2=new MaDate(31,12,2024);
        MaDate d3=new MaDate(2009);
        d1.setJours(5);
        d2.setAnnée(2023);
        d3.setJours(20);
        d3.setMois(4);
        System.out.println(d1.toString());
        System.out.println("\n================\n");
        System.out.println(d2.toString());
        System.out.println("\n================\n");
        System.out.println(d3.toString());
        System.out.println("\n================\n");
        Scanner a = new Scanner(System.in);
        System.out.println("===========Menu==========\n");
        System.out.println("1- Ajout d'un jour\n");
        System.out.println("2- Ajout de plusieurs jours\n");
        System.out.println("3- Ajout d'un mois\n");
        System.out.println("4- Ajout d'une année\n");
        int x = a.nextInt();
        switch (x) {
            case 1:
                d1.ajouterUnJour();
                d2.ajouterUnJour();
                d3.ajouterUnJour();
                System.out.println(d1.toString());
                System.out.println("\n================\n");
                System.out.println(d2.toString());
                System.out.println("\n================\n");
                System.out.println(d3.toString());
                break;
            case 2:
                System.out.println("Donner le nombre des jours: ");
                int y = a.nextInt();
                d1.ajouterPlusieursJours(y);
                d2.ajouterPlusieursJours(y);
                d3.ajouterPlusieursJours(y);
                System.out.println(d1.toString());
                System.out.println("\n================\n");
                System.out.println(d2.toString());
                System.out.println("\n================\n");
                System.out.println(d3.toString());
                break;
            case 3:
                d1.ajouterUnMoi();
                d2.ajouterUnMoi();
                d3.ajouterUnMoi();
                System.out.println(d1.toString());
                System.out.println("\n================\n");
                System.out.println(d2.toString());
                System.out.println("\n================\n");
                System.out.println(d3.toString());
                break;
            case 4:
                d1.ajouterUnAn();
                d2.ajouterUnAn();
                d3.ajouterUnAn();
                System.out.println(d1.toString());
                System.out.println("\n================\n");
                System.out.println(d2.toString());
                System.out.println("\n================\n");
                System.out.println(d3.toString());
                break;
            default:System.out.println("Donner un nombre entre 1 et 4 svp!!!!");
                break;
        }
    }
}
