public class MatematikaCanggihBeraksi{
    public static void main(String[] args){
        MatematikaCanggih nzl = new MatematikaCanggih();

        System.out.println("Pertambahan : 20 + 10 = " + nzl.pertambahan(20, 10));
        System.out.println("Pengurangan : 10 - 5 = " + nzl.pengurangan(10, 5));
        System.out.println("Perkalian   : 10 * 3 = " + nzl.perkalian(10, 3));
        System.out.println("Pembagian   : 21 / 2 = " + nzl.pembagian(21, 2));
        System.out.println("Modulus     : 20 % 7 = " + nzl.modulus(20, 7));
    }
}