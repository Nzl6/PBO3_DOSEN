public class BangunDatar {
    public int persegiPanjang (int a, int b){
        int kelPersegiPanjang = (a * 2)+(b * 2);
        int luPersegiPanjang = a*b;
        System.out.println("Keliling persegi panjang : " + kelPersegiPanjang);
        System.out.println("Luas persegi panjang     : " + luPersegiPanjang);
        return 0;
    }

    public int segitiga (int a, int b, int c, int t){
        int kelSegitiga = (a+b+c);
        double luSegitiga = (a*t)/2;
        System.out.println("Keliling segitiga : " + kelSegitiga);
        System.out.println("Luas segitigas    : " + luSegitiga);
        return 0;
    }

    public double lingkaran (int r){
        double kelLing = 2*Math.PI*r;
        double luLing = Math.sqrt(r*r)*3.14;
        System.out.println("Keliling lingkaran : " + kelLing);
        System.out.println("Luas Lingkaran     : " + luLing);
        return 0;
    }

    public int persegiEmpat (int a){
        int kelPersegi = 4*a;
        int luPersegi = a*a;
        System.out.println("Keliling persegi empat : " + kelPersegi);
        System.out.println("Luas persegi empat     : " + luPersegi);
        return 0;
    }
}