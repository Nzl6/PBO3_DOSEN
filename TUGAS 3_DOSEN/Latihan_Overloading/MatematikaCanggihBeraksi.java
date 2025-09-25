public class MatematikaCanggihBeraksi{
    
    public static void main(String[] args){
        MatematikaCanggih nzl = new MatematikaCanggih("00001", "Nazla Arina");

        System.out.println("NPM                                : " + nzl.nim);
        System.out.println("Nama                               : " + nzl.nama);
        System.out.println("Pertambahan                        : 20 + 10 = " + nzl.pertambahan(20, 10));
        System.out.println("Pertambahan Desimal                : 23 + 34.5 = " + nzl.pertambahan(23, 34.5));
        System.out.println("Pertambahan 3 Variable             : 3 + 5 + 7 = " + nzl.pertambahanTiga(3, 5, 7));
        System.out.println("Pertambahan 3 Variable ver desimal : 12.5 + 28.7 + 14.2 = " + nzl.pertambahanTiga(12.5, 28.7, 14.2));
        System.out.println("Pengurangan                        : 10 - 5 = " + nzl.pengurangan(10, 5));
        System.out.println("Pengurangan Desimal                : 34.5-12.5 =" + nzl.pengurangan(34.5, 12.5));
        System.out.println("Perkalian                          : 10 * 3 = " + nzl.perkalian(10, 3));
        System.out.println("Pembagian                          : 21 / 2 = " + nzl.pembagian(21, 2));
        System.out.println("Modulus                            : 20 % 7 = " + nzl.modulus(20, 7));
    }
}