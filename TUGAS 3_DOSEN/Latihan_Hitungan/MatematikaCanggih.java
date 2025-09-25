public class MatematikaCanggih extends Matematika {
    public int modulus(int a, int b) {
        if (b != 0) {
            return a % b;
        }
        System.out.println("Pembagian tidak boleh nol");
        return 0;
    }
}