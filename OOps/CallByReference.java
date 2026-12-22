// there is no call by reference in java
public class CallByReference {
    public static void main(String[] args) {
        Random r1 = new Random(4, 5);
        Random r2 = new Random(r1); // different obj, it is called deep copy
        Random r3 = r2; // r2 and r3 is refering to same object, this is called shallow copy

        System.out.println(r1.x + ", " + r1.y);
        addTen(r1);
        System.out.println(r1.x + ", " + r1.y);

    }

    // we can use object return type
    static void addTen(Random r){
        r.x += 10;
        r.y += 10;
    }
}

class Random{
    int x;
    int y;

    Random(int x, int y){
        this.x = x;
        this.y = y;
    }

    // non-primitive args
    Random(Random r){
        this.x = r.x;
        this.y = r.y;
    }
}
