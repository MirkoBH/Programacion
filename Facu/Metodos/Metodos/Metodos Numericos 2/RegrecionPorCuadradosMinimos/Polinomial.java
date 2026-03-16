package RegrecionPorCuadradosMinimos;
import java.text.DecimalFormat;
import java.util.Scanner;

public class Polinomial {
    public static void main(String[] args) {
        int TAM=3;//Cantidad de X e Y(Cantidad de datos)
        double P=3;//Valor a interpolar
        //Si TAM<P+1 error, faltan puntos
        double [] Xn= new double[TAM];
        double [] Yn= new double[TAM];
        double [] b= new double[TAM];
        double [][] a= new double[TAM][TAM];
        double sumXY=0;
        double sumX=0;
        CargarMatriz1(Xn, Yn);
        System.out.println("Contolar los datos:");
        ImprimirrMatriz1(Xn, Yn);

        for(int l=0;l<P;l++){//Puede que tenga que ir hasta P+1
            sumXY=0;
            for(int i=1;i<TAM;i++){//Puede que tenga que ir hasta TAM+1
                sumXY+=(Yn[i]*Math.pow(Xn[i], l));
            }
            b[l]=sumXY;
            for(int m=0;m<P;m++){
                sumX=0;
                for(int i=1;i<TAM;i++){
                    sumX+=Math.pow(Xn[i],(l+m));
                }
                a[l][m]=sumX;
            }
        }

        //METODO ELIMINACION GAUSSS--------------------------------------------------------------------------------------
        Scanner consola= new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00000");//Setear cantidad de decimales de la matriz
        String format =df.format(0);
        double [] xr= new double[TAM];
        double factor=0;
        double swap=0;
        double det=1;
        double xn=0;
        
        //ALGORITMO
        for(int i=0;i<TAM-1;i++){
            //-------------------------------------PIVOT
            if (Math.abs(a[i][i]) < 0.00001) {
                for (int j = i + 1; j < TAM; j++) {
                    if (Math.abs(a[j][i]) > Math.abs(a[i][i])) {
                        for (int k = i; k < TAM; ++k) {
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

            for(int j=i+1;j<TAM;j++){
                factor = -a[j][i] / a[i][i];
                for (int k = 0; k < TAM; ++k) {
                    a[j][k] = a[i][k] * factor + a[j][k];
                }
                b[j] = b[i] * factor + b[j];
            }
        }
        //-------------------------------------FIN ALGORITMO
        //DETERMINANTE
        for(int i = 0; i < TAM ; i++){
            det = det * a[i][i];
        }
        System.out.println("El determinante es:"+det);
        //-------------------------------------FIN DETERMINANTE
        //RETROSUSTITUCION
        if(det==0){
            System.out.println("La matriz no tiene solucion unica");
        }else{
            xn=b[TAM - 1] / a[TAM - 1][TAM - 1];
            xr[TAM - 1] = xn;
            for (int i = TAM - 2; i >= 0; --i) {
                double sum = 0;
                for (int j = i + 1; j < TAM; ++j) {
                    sum = sum + a[i][j] * xr[j];
                }
                xn = (b[i] - sum) / a[i][i];
                xr[i] = xn;
            }
            System.out.println("conjunto solucion:");
            System.out.println("MATRIZ POR GAUSS");
            ImprimirMatriz(a,b);
            System.out.println("CONJUNTO SOLUCION");
            for(int i=0;i<TAM;i++){
                format=df.format(xr[i]);
                System.out.print("| "+format+" ");
                System.out.println();
            }
        }
        //Este metodo no tiene error.(Solo de redondeo)
        consola.close();
        //---------------------------------------------------------------------------------------------------------------------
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
    public static void CargarMatriz1(double []Xn,double [] Yn){
        Scanner consola= new Scanner(System.in);
        for(int i=0;i<Xn.length;i++){
            System.out.println("Ingrese el Xn["+i+"]");
            Xn[i]=consola.nextDouble();
            System.out.println("Ingrese el Yn["+i+"]");
            Yn[i]=consola.nextDouble();
        }
    }
    public static void ImprimirrMatriz1(double []Xn,double [] Yn){
        DecimalFormat df = new DecimalFormat("0.00000");//Setear cantidad de decimales de la matriz
        String format =df.format(0);
        String formatY =df.format(0);
        System.out.println("  X  |  Y  ");
        for(int i=0;i<Xn.length;i++){
            format=df.format(Xn[i]);
            formatY=df.format(Yn[i]);
            System.out.println(format+" | "+formatY);
        }
    }
}
