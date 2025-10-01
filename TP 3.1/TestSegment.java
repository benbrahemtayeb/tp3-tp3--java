public class TestSegment {
    public static void main(String[] args) {
        Point A = new Point(0, 0, "A");
        Point B = new Point(3, 4, "B");
        Point C = new Point(1, 2, "C");

        Segment s1 = new Segment(A, B);

        System.out.println("Segment s1: " + s1);
        System.out.println("Longueur de s1: " + s1.Longeur());

        System.out.println("Distance AB = " + A.distance(B));
        System.out.println("C appartient au segment? " + s1.Appartient(C));

        System.out.println("Après translation de (2,2):");
        s1.translaterSeg(2, 2);
        System.out.println("Segment s1: " + s1);
        System.out.println("Longueur de s1: " + s1.Longeur());
    }
}

