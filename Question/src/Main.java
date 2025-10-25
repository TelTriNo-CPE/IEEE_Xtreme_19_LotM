import java.util.*;
import java.math.BigInteger;

class Point {
    BigInteger x;
    BigInteger y;
    public Point (int x, int y) {
        this.x = BigInteger.valueOf(x);
        this.y = BigInteger.valueOf(y);
    }
}

class PointAddition {
    BigInteger a;
    BigInteger b;
    BigInteger p;
    Point A;
    Point B;
    boolean isInfinity;
    public PointAddition(Point A, Point B, int a, int b, int p) {
        this.A = A;
        this.B = B;
        this.a = BigInteger.valueOf(a);
       this.b = BigInteger.valueOf(b);
       this.p = BigInteger.valueOf(p);
       this.isInfinity = false;
    }

    private BigInteger calcLambda() {
        if (A.x.equals(B.x) && A.y.equals(B.y)) {
            BigInteger dividend = A.x.pow(2).multiply(BigInteger.valueOf(3)).add(a).mod(p);
            BigInteger divisor = A.y.multiply(BigInteger.valueOf(2)).modInverse(p);
            return dividend.multiply(divisor).mod(p);
        }
        else {
            BigInteger dividend = B.y.subtract(A.y).mod(p);
            BigInteger divisor = B.x.subtract(A.x).modInverse(p);
            return dividend.multiply(divisor).mod(p);
        }
    }

    public Point add() {
        Point sum = new Point(0, 0);
        if (A.x.equals(B.x) && A.y.add(B.y).mod(p).equals(BigInteger.valueOf(0))) {
            return sum;
        }

        if (A.x.equals(B.x) && A.y.equals(B.y) && A.y.equals(BigInteger.valueOf(0))) {
            return sum;
        }

        BigInteger lambda = calcLambda();
        sum.x = lambda.pow(2).subtract(A.x).subtract(B.x).mod(p);
        sum.y = lambda.multiply(A.x.subtract(sum.x)).subtract(A.y).mod(p);

        return sum;
    }
}

public class Main {
    public static void isInfinity() {

    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int T = in.nextInt();

        for (int i = 0; i < T; i++) {
            int a = in.nextInt();
            int b = in.nextInt();
            int p = in.nextInt();
            int x1 = in.nextInt();
            int y1 = in.nextInt();
            int x2 = in.nextInt();
            int y2 = in.nextInt();

            Point A = new Point(x1, y1);
            Point B = new Point(x2, y2);
            PointAddition pa = new PointAddition(A, B, a, b, p);
            Point sum = pa.add();

            if (sum.x.equals(BigInteger.valueOf(0)) && sum.y.equals(BigInteger.valueOf(0))) {
                System.out.println("POINT_AT_INFINITY");
            }
            else {
                System.out.println(sum.x + " " + sum.y);
            }
        }
    }
}