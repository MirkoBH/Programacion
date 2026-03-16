package LocalizacionDeRaizes.Abiertos;
import java.text.DecimalFormat;
public class PuntoFijo {
    public static void main(String[] args) {
    double xViejo=1.0; //Punto inicial
    double xNuevo=0;
    int contador = 0;
    double error = 0;
    double tolerancia=1e-12;
    /*System.out.println("TEST 1");
    System.out.println("Condicion if:"+Math.abs(g(xViejo + 0.01) - g(xViejo)) / 0.01);
    System.out.println("Xnuevo:"+g(xViejo));*/
    do {
        contador++;

        if (Math.abs((g(xViejo + 0.01) - g(xViejo)) / 0.01) > 1) // Derivada > 1
        { 

            System.out.println("No cumple con el criterio de convergencia. El metodo diverge (|g'(x)|>1)");
            break;
        }
        //else
        //{

            xNuevo = g(xViejo);
            error = Math.abs(xNuevo - xViejo);
            xViejo = xNuevo;
        //}
    } while (error>tolerancia);
    DecimalFormat df = new DecimalFormat("0.000000000000");// Define el formato con 12 decimales
    //------------------------------------------------------------------------------------------------------
    System.out.println("----------Errores Estimado----------\n");

    System.out.println("~~~~~~Error comun~~~~~~");
    String formattedError = df.format(error);// Calcular la cantidad de decimales según la tolerancia
    System.out.println("La raiz es aproximadamente:("+xNuevo+"±"+formattedError+")\n");//Este error se calcula en el loop
    //------------------------------------------------------------------------------------------------------
    System.out.println("Se realizaron "+contador+" iteraciones");
    }
    public static double g(double x) {//Funcion en la cual despeje el X
        return(Math.log(Math.pow(x, 2)+1)-Math.sin(x)); 
    }//Math.pow(x,5) - 3*Math.pow(x,3) - 2*Math.pow(x,2) +2 => en g => Math.pow((3*Math.pow(x,3)+2*Math.pow(x,2)-2), 1.0 / 5.0)
}
/* Math.pow((3*Math.pow(x,3)+2*Math.pow(x,2)-2), 1.0 / 5.0);
 */