import com.sun.security.jgss.GSSUtil;

public class Main {
    public static void main(String[] args) {
point p = new point(2,5);
        point p1 = new point(1,2);
    complexnum n = new complexnum();
    point ans = n.add(p,p1);
    ans = n.subtract(p,p1);
    ans = n.multiply(p,p1);
    ans = n.divide(p,p1);
        System.out.println(ans.toString());
    }
}