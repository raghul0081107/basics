class point{
    int a,b;
    point(int a,int b){
        this.a=a;
        this.b=b;
    }
    int distance(point p){
        return p.a-p.b;
    }
}
class Overload{
    public static void main(String[] args){
        point p = new point(10,8);
        System.out.println(p.distance(p));
    }
}