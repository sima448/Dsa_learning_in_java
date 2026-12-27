public class Datatype {
    public static void main(String[] args) {
        //Byte age = 23 //1 Byte (-127 to 128)
        float siu = 6.8f;
        boolean att = true;
        char ch = 'न';
        System.out.println(ch);

        int x = 10; //immutable type
        int y = x;
        System.out.println(x); // no change
        System.out.println(x + 10); // change, create defferent place of the store value
        System.out.println(x); //no change
        y++;
        System.out.println(y);
        System.out.println(x);
    }
}
