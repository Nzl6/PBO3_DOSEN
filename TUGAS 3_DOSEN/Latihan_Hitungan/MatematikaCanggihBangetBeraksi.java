public class MatematikaCanggihBangetBeraksi{
    public static void main(String[] args){
        MatematikaCanggihBanget nzl = new MatematikaCanggihBanget();

        System.out.println("Pertambahan         : 20 + 10 = " + nzl.pertambahan(20, 10));
        System.out.println("Pengurangan         : 10 - 5 = " + nzl.pengurangan(10, 5));
        System.out.println("Perkalian           : 10 * 3 = " + nzl.perkalian(10, 3));
        System.out.println("Pembagian           : 21 / 2 = " + nzl.pembagian(21, 2));
        System.out.println("Modulus             : 20 % 7 = " + nzl.modulus(20, 7));
        System.out.println("pertambahan 3 nilai : 3 + 5 +7 = " + nzl.pertambahanTiga(3, 5, 7));
    }
}