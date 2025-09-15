import java.util.Scanner;

public class NumeroHyperpar {
    public static void main(String[] args) {
        int entrada;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce el numero: ");
        String numStr=teclado.nextLine();
        int num = Integer.valueOf(numStr);
        entrada = teclado.nextInt();

        while(num>=0){
            boolean hiperpar = verificarHyperpar(numStr);
            if(hiperpar == true){
                System.out.println("SI");
            }else{
                System.out.println("NO");
            }
            numStr= teclado.nextLine();
            num=Integer.valueOf(numStr);
        }


    }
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