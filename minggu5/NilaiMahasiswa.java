package minggu5;
public class NilaiMahasiswa {
    int utsTertinggi(Mahasiswa arr[], int l, int r){
        if(l == r){
            return arr[l].nilaiUTS;
        }

        int mid = (l + r) / 2;

        int left = utsTertinggi(arr, l, mid);
        int right = utsTertinggi(arr, mid + 1, r);

        if(left > right){
            return left;
        }else{
            return right;
        }
    }
    int utsTerendah(Mahasiswa arr[], int l, int r){
        if(l == r){
            return arr[l].nilaiUTS;
        }

        int mid = (l + r) / 2;

        int left = utsTerendah(arr, l, mid);
        int right = utsTerendah(arr, mid + 1, r);

        if(left < right){
            return left;
        }else{
            return right;
        }
    }
    double rataUAS(Mahasiswa arr[]){
        double total = 0;

        for(int i = 0; i < arr.length; i++){
            total = total + arr[i].nilaiUAS;
        }

        return total / arr.length;
    }
}