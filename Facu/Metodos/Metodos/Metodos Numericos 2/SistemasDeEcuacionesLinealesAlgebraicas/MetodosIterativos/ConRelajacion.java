package SistemasDeEcuacionesLinealesAlgebraicas.MetodosIterativos;

import java.text.DecimalFormat;
import java.util.Scanner;

public class ConRelajacion {
    public static void main(String[] args) {
        Scanner consola= new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00000");//Setear cantidad de decimales del Error(Tambien cambiarlo en cargar matriz(Funciones))

        System.out.println("Ingrese el tamanio de la matriz");
        int tam=consola.nextInt();

        double [][] a= new double[tam][tam];
        double [] b= new double[tam];
        double [] Xviejo= new double[tam];//Xviejo
        double [] Xnuevo= new double[tam];
        double tolerancia=1e-4;//Tolerancia
        double swap=0;
        double suma=0;
        double error=0;
        double errorT=0;
        int itera=0;

        int W=0;//Coeficiente de relajacion
        /*
        Si W = 1 Metodo Gauss-Sidel
        Si W = 0 Metodo Jacobi
        ---------------------------
        Si W entre [0 ; 1] Subrelajacion
        Si W entre (1 ; 2] Sobrerelajacion
        */

        System.out.println("Cargando matriz A y B");
        CargarMatriz(a,b);
        System.out.println("La matriz quedo:");
        ImprimirMatriz(a,b);
        
        //Ver que no tegan 0 la diagonal (Uso Pivot)
        for(int i=0;i<tam-1;i++){
            if (Math.abs(a[i][i]) < 0.00001) {
                for (int j = i + 1; j < tam; j++) {
                    if (Math.abs(a[j][i]) > Math.abs(a[i][i])) {
                        for (int k = i; k < tam; ++k) {
                            System.out.println("Se realizo pivoteo");
                            swap = a[i][k];
                            a[i][k] = a[j][k];
                            a[j][k] = swap;
                        }
                        swap = b[i];
                        b[i] = b[j];
                        b[j] = swap;
                    }
                }
            }
        }
        //------------------------------------------------------------
        //Check Matriz DG(Diagonalmente dominante)
        for(int i=0 ;i<tam;i++){
            suma=0;
            itera++;
            for(int j=0; j<tam;j++){
                if(j!=i){
                    suma+= Math.abs(a[i][j]);
                }
            }
            if(Math.abs(a[i][i])< suma){
                System.out.println("La matriz no es diagonalmente dominante");
                System.out.println("Intentamos igual");
                break;
            }
        }
        //------------------------------------------------------------
        //Codigo en si
        itera=0;
        do {
            itera++;
            //--------------------------------------------
            for (int i = 0; i < tam; i++) {
                suma = 0;
                if(i == 0){
                    for(int j = 1 ; j < tam ; j++){
                        suma+= a[i][j] * Xnuevo[j];
                    }
                    Xnuevo[i] = W * Xnuevo[i] + (1-W) * Xviejo[i]; //va aca
                }else{
                    for(int j = 0 ; j < i  ; j++){
                        suma += a[i][j] * Xnuevo[j];
                    }
                    
                    for(int j = i+1 ; j < tam ; j++){
                        suma+= a[i][j] * Xviejo[j]; 
                    }
                    
                    Xnuevo[i] = W * Xnuevo[i] + (1-W) * Xviejo[i]; //va aca
                }
            }
            //--------------------------------------------
            suma=0;
            for (int i = 1; i < tam; i++) {
                suma +=Math.pow( (Xnuevo[i] - Xviejo[i]), 2);
            }
            error=Math.sqrt(suma);
            if(itera>=3 && error>errorT){
                System.out.println("El metodo no va a converger (error>errorT)");
                System.exit(123);
            }
            errorT=error;
            for (int i = 0; i < tam; i++) {
                Xviejo[i] = Xnuevo[i];
            }
        } while (error>tolerancia && itera<=10000);
        //------------------------------------------------------------
        //Muestra de resultados y error
        System.out.println("El resultado es:");
	    for (int i = 0; i < tam; i++) {
		    System.out.println("Xnuevo["+i+"]="+ Xnuevo[i]);
	    }
        String formattedError = df.format(error);
        System.out.println("Con un error de ±"+formattedError);

        System.out.println("La cantidad de iteraciones fueron:"+itera);
        //------------------------------------------------------------
        consola.close();
    }
    public static void CargarMatriz(double [][]matriz,double [] matrizb){//Cargar matiz A junto con B
        Scanner consola= new Scanner(System.in);
        for(int i=0;i<matriz.length;i++){
            for(int j=0;j<matriz[0].length;j++){
                System.out.println("Ingrese el valor de A["+i+"]["+j+"]: ");
                matriz[i][j]=consola.nextDouble();
            }
            System.out.println("----------------------");
            System.out.println("Ingrese el valor de B["+i+"]: ");
            matrizb[i]=consola.nextDouble();
            System.out.println("----------------------");
        }
        consola.close();
    }
    public static void ImprimirMatriz(double [][] matriz,double [] matrizb){//Imprimir la matriz A junto con B
        DecimalFormat df = new DecimalFormat("0.00000");//Setear cantidad de decimales de la matriz
        String format =df.format(0);
        for(int i=0; i<matriz.length;i++){
            for(int j=0;j<matriz[0].length;j++){
                format=df.format(matriz[i][j]);
                System.out.print(format+" ");
            }
            format=df.format(matrizb[i]);
            System.out.print("| "+format+" ");
            System.out.println();
        }
    }
}
