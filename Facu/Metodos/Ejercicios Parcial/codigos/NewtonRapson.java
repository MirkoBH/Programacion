package LocalizacionDeRaizes.Abiertos;
import java.text.DecimalFormat;
public class NewtonRapson {
    public static void main(String[] args) {
        double xViejo=1; //Punto inicial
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
                xNuevo=xViejo-(f(xViejo)/fPri(xViejo));
                error=Math.abs(xNuevo-xViejo);
                xViejo=xNuevo;
            }
            System.out.println(contador);
            System.out.println("xv = "+ xViejo+"   xn = "+ xNuevo + "  error = " + error + "   raiz = " + xNuevo);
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
        return(Math.log(Math.pow(x, 2)+1)-Math.sin(x));
    }
    public static double fPri(double x) {//Funcion derivada exacta
        return(((1/(Math.pow(x, 2)+1))*(2*x)*2)-Math.cos(x));
    }
}