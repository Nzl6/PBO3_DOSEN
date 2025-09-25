public class BangunRuang extends BangunDatar{

    public int balok(int p, int l, int t){
        int luasPermukaanBalok = 2*(p*l + p*t + l*t);
        int volumeBalok = p*l*t;
        System.out.println("Hasil luas permukaan balok : " + luasPermukaanBalok);
        System.out.println("Hasil volume balok         : " + volumeBalok);
        return 0;
    }

    public int prisma (int luasAlas, int kelilingAlas, int tinggi){
        int luasPermukaanPrisma = ((2*luasAlas) + (kelilingAlas*tinggi));
        int volumePrisma = luasAlas*tinggi;
        System.out.println("Hasil luas permukaan prisma: " + luasPermukaanPrisma);
        System.out.println("Hasil volume prisma        : " + volumePrisma);
        return 0;
    }

    public double tabung (int r, int t){
        double luasPermukaanTabung = 2*Math.PI*r*(r+t);
        double volumeTabung = Math.PI*r*r*t;
        System.out.println("Hasil luas permukaan tabung : " + luasPermukaanTabung);
        System.out.println("Hasil volume tabung         : " + volumeTabung);
        return 0;
    }

    public int kubus (int s){
        int luasPermukaanKubus = 6*s*s;
        int volumeKubus = s*s*s;
        System.out.println("Hasil luas permukaan kubus : " + luasPermukaanKubus);
        System.out.println("Hasil volume kubus         : " + volumeKubus);
        return 0;
    }



}