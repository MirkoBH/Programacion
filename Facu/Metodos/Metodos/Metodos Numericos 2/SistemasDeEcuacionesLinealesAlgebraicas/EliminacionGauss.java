package SistemasDeEcuacionesLinealesAlgebraicas;

import java.text.DecimalFormat;
import java.util.Scanner;

public class EliminacionGauss {
    public static void main(String[] args) {
        Scanner consola= new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00000");//Setear cantidad de decimales de la matriz
        String format =df.format(0);

        System.out.println("Ingrese el tamanio de la matriz");
        int tam=consola.nextInt();

        double [][] a= new double[tam][tam];
        double [] b= new double[tam];
        double [] xr= new double[tam];
        double factor=0;
        double swap=0;
        double det=1;
        double xn=0;

        System.out.println("Cargando matriz A y B");
        CargarMatriz(a,b);
        System.out.println("La matriz quedo:");
        ImprimirMatriz(a,b);
        
        //ALGORITMO
        for(int i=0;i<tam-1;i++){
            //-------------------------------------PIVOT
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
            //-------------------------------------

            for(int j=i+1;j<tam;j++){
                factor = -a[j][i] / a[i][i];
			    for (int k = 0; k < tam; ++k) {
				    a[j][k] = a[i][k] * factor + a[j][k];
			    }
			    b[j] = b[i] * factor + b[j];
            }
        }
        //-------------------------------------FIN ALGORITMO
        //DETERMINANTE
        for(int i = 0; i < tam ; i++){
            det = det * a[i][i];
        }
        System.out.println("El determinante es:"+det);
        //-------------------------------------FIN DETERMINANTE
        //RETROSUSTITUCION
        if(det==0){
            System.out.println("La matriz no tiene solucion unica");
        }else{
            xn=b[tam - 1] / a[tam - 1][tam - 1];
            xr[tam - 1] = xn;
            for (int i = tam - 2; i >= 0; --i) {
                double sum = 0;
                for (int j = i + 1; j < tam; ++j) {
                    sum = sum + a[i][j] * xr[j];
                }
                xn = (b[i] - sum) / a[i][i];
                xr[i] = xn;
            }
            System.out.println("conjunto solucion:");
            System.out.println("MATRIZ POR GAUSS");
            ImprimirMatriz(a,b);
            System.out.println("CONJUNTO SOLUCION");
            for(int i=0;i<tam;i++){
                format=df.format(xr[i]);
                System.out.print("| "+format+" ");
                System.out.println();
            }
        }
        //Este metodo no tiene error.(Solo de redondeo)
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
