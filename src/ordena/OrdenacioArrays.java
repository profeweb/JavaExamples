package ordena;

public class OrdenacioArrays {

    public static void main(String[] args) {

        int[] nums = { 3, 7, 2, 5, 1, 8, 6};

        // Posició del valor mínim dins l'array
        //System.out.println("Pos Mínim: " + posMinim(nums, 0, nums.length-1));

        // Abans d'ordenar
        printArray(nums);

        //insertion(nums);
        //selection(nums);
        //bubble(nums);
        //bubbleRec(nums,nums.length-1);
        mergeSort(nums, 0, nums.length-1);

        // Després d'ordenar
        printArray(nums);



    }


    public static void insertion(int[] a){
        for(int k=1; k<a.length; k++){
            int temp = a[k];
            int j = k - 1;
            while(j>=0 && temp<=a[j]){
                a[j+1] = a[j];
                j--;
            }
            a[j+1] = temp;
        }
    }

    public static void printArray(int[] a){
        System.out.println("\nArray A: ");
        for(int i=0; i<a.length; i++){
            System.out.print(a[i] + ", ");
        }
    }

    public static int posMinim(int[] a, int i, int j){
        int m = a[i];
        int pos = i;
        for(int k=i+1; k<=j; k++){
            if(a[k] < m){
                m = a[k];
                pos = k;
            }
        }
        return pos;
    }

    public static void selection(int[] a){

        for(int i=0; i<a.length-1; i++){
            int pos = posMinim(a, i, a.length-1);
            int temp = a[i];
            a[i] = a[pos];
            a[pos] = temp;
        }
    }

    public static void bubble(int[] a){
        for(int i=0; i<a.length-1; i++){
            for(int j=i+1; j<a.length; j++){
                if(a[i]>a[j]){
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
    }

    public static void swap(int[] a, int i, int j){
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    public static void bubbleRec(int[] a, int f){
        if(f>0){
            for(int i=0; i<f; i++){
                if(a[i] > a[i+1]){
                    swap(a, i, i+1);
                }
            }
            bubbleRec(a, f-1);
        }
    }

    public static void mergeSort(int[] a, int b, int t){
        if(b<t){
            int mid = (b + t) / 2;
            mergeSort(a, b, mid);
            mergeSort(a, mid+1, t);
            merge(a, b, mid, t);
        }
    }

    public static void merge(int[] A, int b, int m, int e){
        int i = b;
        int j = m + 1;
        int index = b;
        int k;

        int[] temp = new int[A.length];

        while(i<=m && j<=e){
            if(A[i]<A[j]){
                temp[index] = A[i];
                i = i+1;
            }
            else {
                temp[index] = A[j];
                j = j+1;
            }
            index++;
        }

        if(i>m){
            while(j<=e){
                temp[index] = A[j];
                index++;
                j++;
            }
        }
        else   {
            while(i<=m){
                temp[index] = A[i];
                index++;
                i++;
            }
        }
        k = b;
        while(k<index)  {
            A[k]=temp[k];
            k++;
        }
    }
}



