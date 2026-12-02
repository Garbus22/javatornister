import java.util.Scanner;

public class Main {
    private static int[] tab;

    public static void main(String[] args) {
        tab = new int[10];
        Scanner sc = new Scanner(System.in);

        System.out.println("Wpisz dane: ");
        for(int i=0;i<tab.length;i++){
            System.out.print("tab[" + i + "] = ");
            tab[i] = sc.nextInt();
        }
        wyswietl(tab);
        bubbleSort(tab);
    }

    public static void wyswietl(int[] tab){
        for(int i=0;i<tab.length-1;i++){
            System.out.print(tab[i] + ", ");
        }
        System.out.println(tab[tab.length-1]);
    }

    public static void bubbleSort(int[] tab){
        for(int i=0;i<tab.length-1;i++){
            for(int j=0;j<tab.length-1;j++){
                int smaller = tab[j];

                if(smaller < tab[j+1]){
                    tab[j] = tab[j+1];
                    tab[j+1] = smaller;
                }
            }
        }
        wyswietl(tab);
    }
}
