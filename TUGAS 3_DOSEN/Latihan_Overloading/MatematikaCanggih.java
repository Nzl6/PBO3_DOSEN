public class MatematikaCanggih extends Matematika {
    String nim;
    String nama;

    public MatematikaCanggih(){}
    public MatematikaCanggih(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    public int modulus(int a, int b) {
        if (b != 0) {
            return a % b;
        }
        System.out.println("Pembagian tidak boleh nol");
        return 0;
    }
}