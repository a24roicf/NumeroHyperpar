import java.util.Scanner;

public class NumeroHyperpar {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce el numero: ");
        String numStr=teclado.nextLine();
        int num = Integer.valueOf(numStr);

        while(num>=0){
            boolean hiperpar = verificarHyperpar(numStr);
            if(hiperpar){
                System.out.println("SI");
            }else{
                System.out.println("NO");
            }
            numStr= teclado.nextLine();
            num=Integer.valueOf(numStr);
        }
    }

    /**
     * Verifica si un numero es hyperpar
     * @param numStr
     * @return
     */
    public static boolean verificarHyperpar(String numStr){
        boolean hyperpar=true;
        int i = 0;
        while(hyperpar && i<numStr.length()){
            char dixito=numStr.charAt(i);
            if (dixito%2==1){
                hyperpar= false;
            }
            i++;
        }
        return hyperpar;
    }
}