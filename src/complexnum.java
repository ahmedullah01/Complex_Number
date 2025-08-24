
public class complexnum {
    point ans;

    public complexnum() {
        ans = new point(); // object ban gaya
    }

    public point add(point other, point other1) {
        this.ans.x = other.x + other1.x;
        this.ans.y = other.y + other1.y;
        return new point(ans.x, ans.y);
    }

    public point multiply(point other, point other1) {
        double real = other.x * other1.x - other.y * other1.y;   // ac - bd
        double imag = other.x * other1.y + other.y * other1.x;   // ad + bc
        return new point(real, imag);

    }

    public point divide(point other, point other1) {
        double deno = (other1.x * other1.x) + (other1.y * other1.y);
            this.ans.x = (other.x * other1.x + other.y * other1.y)/deno;
        this.ans.y = (other.y * other1.x - other.x * other1.y)/deno;

        return new point(ans.x, ans.y);
    }

    public point subtract(point other, point other1) {
        this.ans.x = other.x - other1.x;
        this.ans.y = other.y - other1.y;
        return new point(ans.x, ans.y);
    }

}





