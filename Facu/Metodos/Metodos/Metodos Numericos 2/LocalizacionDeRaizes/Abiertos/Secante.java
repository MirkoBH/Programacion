package LocalizacionDeRaizes.Abiertos;
import java.text.DecimalFormat;
public class Secante {
    public static void main(String[] args) {
        double xViejo=1; //Punto inicial
        double xViejoViejo=0;
        double xNuevo=0;
        int contador = 0;
        double error = 0;
        double tolerancia=1e-4;
        do {
            contador++;
            if (Math.abs(fPri(xViejo))< 1e-10) {
                System.out.println("Derivada muy pequenia");
                break;
            }else{
                xNuevo= xViejo - (f(xViejo)*(xViejoViejo-xViejo))/(f(xViejoViejo)-f(xViejo));
                error=Math.abs(xNuevo-xViejo);
                xViejoViejo=xViejo;
                xViejo=xNuevo;
                
            }
        } while (error > tolerancia && contador < 10000 );
        DecimalFormat df = new DecimalFormat("0.00000");// Define el formato con 5 decimales
        //------------------------------------------------------------------------------------------------------
        System.out.println("----------Errores Estimado----------\n");

        System.out.println("~~~~~~Error comun~~~~~~");
        String formattedError = df.format(error);// Calcular la cantidad de decimales según la tolerancia
        System.out.println("La raiz es aproximadamente:("+xNuevo+"±"+formattedError+")\n");//Este error se calcula en el loop
        //------------------------------------------------------------------------------------------------------
        System.out.println("Se realizaron "+contador+" iteraciones");
    }
    public static double f(double x) {
        return(Math.exp(-x)-x);
    }
    public static double fPri(double x) {//Funcion derivada exacta
        return(-Math.exp(-x)-1);
    }
}