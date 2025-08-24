public class point {
    double x;
    double y;
    point(){

    }
    point(double x , double y){
        this.x = x;
        this.y = y ;
    }

    point(point other){
        this.x = other.x;
        this.y = other.y;
    }
    public void set(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public void setX(double x) {
        this.x = x;
    }

    public double getX() {
        return x;
    }
    public void setY(double y){
        this.y = y;
    }
    public double getY(){
        return y;
    }
    public String toString(){
        return "( " + x + " , " + y + " )"  ;
}}
