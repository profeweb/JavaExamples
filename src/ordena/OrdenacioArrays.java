package ordena;

public class OrdenacioArrays {

    public static void main(String[] args) {

        int[] nums = { 3, 7, 2, 5, 1, 8, 6};

        // Posició del valor mínim dins l'array
        System.out.println("Pos Mínim: " + posMinim(nums, 0, nums.length-1));

        // Abans d'ordenar
        printArray(nums);

        insertion(nums);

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
}
