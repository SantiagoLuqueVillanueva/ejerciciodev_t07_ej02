public class App {
    public static void main(String[] args) throws Exception {
        int[] ind  = new int[10];

        for (int i = 0; i < ind.length; i++) {
            System.out.print((ind[i] = i) + " ");
        }

        System.out.println();

        char[] simbolo = new char[10];

        for (int i = 0; i < simbolo.length; i++) {
            simbolo[i] = ' '; 
        }

        simbolo[0] = 'a';
        simbolo[1] = 'x';
        simbolo[4] = '@';
        simbolo[6] = ' ';
        simbolo[7] = '+';
        simbolo[8] = 'Q';

        for (int i = 0; i < simbolo.length; i++) {
            System.out.print((simbolo[i]) + " ");
        }
    }
}
