public class BangunBeraksi extends BangunRuang{
    public static void main(String[] args) {
        BangunRuang nzl = new BangunRuang();

        nzl.persegiPanjang(6,3);
        nzl.segitiga(2,3,6,3);
        nzl.lingkaran(7);
        nzl.persegiEmpat(4);
        nzl.balok(8,5,3);
        nzl.prisma(10,8,5);
        nzl.tabung(3,6);
        nzl.kubus(6);
    }
}