package minggu5;

public class Faktorial16 {

    public int faktorial16BF(int n){
        int hasil = 1;
        int i = 1;
        while (i<=n) {
            hasil = hasil*i;
            i++;    
        }
        
        return hasil;
    }

    public int faktorial16DC(int n){
        if (n == 1){
            return 1;
        } else {
            return n * faktorial16DC(n-1);
        }
    }

}