public class Matematika {

    public int pertambahan(int a, int b){
        return a + b;
    }

    public int pertambahanTiga(int a, int b, int c){
        return a + b + c;
    }

    public double pertambahanTiga(double a, double b, double c){
        return a + b + c;
    }

    public double pertambahan(double a, double b){
        return a + b;
    }

    public int pengurangan(int a, int b){
        return a - b;
    }

    public double pengurangan(double a, double b){
        return a - b;
    }

    public int perkalian(int a, int b){
        return a * b;
    }

    public int pembagian(int a, int b){
        if (b != 0){
            return a / b;
        }
        System.out.println("Pembagi tidak boleh nol");
        return 0;
    }
}
