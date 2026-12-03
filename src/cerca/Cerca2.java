package cerca;

public class Cerca2 {

    public static void main(String[] args) {
        int[] nums = {4, 8, 2, 5, 0, 11, 33, 17, 9};
        int[] numsOrd = {0, 2, 4, 5, 8, 9, 11, 17, 33};

        int pos33 = cercaLineal(nums, 33);
        System.out.println("Posició del 33 dins l'array: " + pos33);

        int pos55 = cercaLineal(nums, 55);
        System.out.println("Posició del 55 dins l'array: " + pos55);

        pos33 = cercaLinealOrdenada(numsOrd, 33);
        System.out.println("Posició del 33 dins l'array Ordenat: " + pos33);

        pos55 = cercaLinealOrdenada(numsOrd, 55);
        System.out.println("Posició del 55 dins l'array Ordenat: " + pos55);

        int pos9 = cercaBinaria(numsOrd, 0, numsOrd.length, 9);
        System.out.println("Posició del 9 dins l'array Ordenat: " + pos9);

        pos9 = cercaBinariaRec(numsOrd, 0, numsOrd.length, 9);
        System.out.println("Posició del 9 dins l'array Ordenat: " + pos9);

    }

    public static int cercaLineal(int[] a, int valor){
        for(int i=0; i<a.length; i++){
            if(a[i] == valor){
                return i;
            }
        }
        return -1;
    }

    public static int cercaLinealOrdenada(int[] a, int valor){
        for(int i=0; i<a.length; i++){
            if(a[i] == valor){
                return i;
            }
            else if(a[i] > valor){
                return -1;
            }
        }
        return -1;
    }

    public static int cercaBinaria(int[] a, int bot, int top, int valor){
        while(bot<=top){
            int mid = (bot + top)/2;
            if(a[mid]==valor){
                return mid;
            }
            else if(a[mid]>valor){
                top = mid - 1;
            }
            else if(a[mid]<valor){
                bot = mid + 1;
            }
        }
        return -1;
    }

    public static int cercaBinariaRec(int[] a, int bot, int top, int valor){
        if(bot<=top){
            int mid = (bot + top)/2;
            if(a[mid]== valor){
                return mid;
            }
            else if(a[mid]>valor){
                return cercaBinariaRec(a, bot, mid-1, valor);
            }
            else if(a[mid]<valor){
                return cercaBinariaRec(a, mid+1, top, valor);
            }
        }
        return -1;
    }
}
