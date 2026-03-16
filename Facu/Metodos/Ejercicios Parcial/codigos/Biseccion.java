package LocalizacionDeRaizes.Cerrados;
import java.text.DecimalFormat;
public class Biseccion {
    public static void main(String[] args) {
        double a=1.0;
        double b=2.0;
        double c=0;
        double error=0;
        int itera=0;
        double tolerancia=1e-10;//Math.pow(10, -10);//Criterio corte

        if((f(a)*f(b))>0.0){
            System.out.println("f(a)*f(b))<0");
            System.out.println("Revisar intervalo");
        }

        do {
            System.out.println(itera+1);
            c=(a+b)/2;
            System.out.println("a = "+a +" b = "+b+"  c = "+ c);
            
            if((f(a)*f(c))>0){
                a=c;
            }else if((f(a)*f(c))<0){
                b=c;
            }else{
                System.out.println("La raiz es justo:"+c);
                break;
            }
            error=Math.abs((b-a)/2);
            System.out.println("error = "+error);
            itera++;
            System.out.println("La raiz es aproximadamente:("+c+")\n");//Este error se calcula en el loop
        } while (error>tolerancia);

        DecimalFormat df = new DecimalFormat("0.0000000000");// Define el formato con 5 decimales

        //Distintos errores---------------------------
        System.out.println("----------Errores Estimado----------\n");

        System.out.println("~~~~~~Error comun~~~~~~");
        String formattedError = df.format(error);// Calcular la cantidad de decimales según la tolerancia
        System.out.println("La raiz es aproximadamente:("+c+"±"+formattedError+")\n");//Este error se calcula en el loop

        System.out.println("~~~~~~Error Porcentual~~~~~~");
        double errorPorcentual = ((b-a)/2)*(1/c)*100;
        System.out.println("El error porcentual es de:"+errorPorcentual+"%\n");

        //Exactos~~~~~~~~~~~~~
        System.out.println("----------Errores exactos----------\n");
        double raizReal = (double) 1/3;

        System.out.println("~~~~~~Error comun~~~~~~");
        double errorAbsolutoExacto = Math.abs((c-raizReal));
        String formattedErrorAbsolutoExacto = df.format(errorAbsolutoExacto);
        System.out.println("La raiz es aproximadamente:("+c+"±"+formattedErrorAbsolutoExacto+")\n");

        System.out.println("~~~~~~Error Porcentual~~~~~~");
        double errorPorcentualAbsolutoExacto = Math.abs((raizReal-c)/raizReal)*100;
        System.out.println("El error porcentual es de:"+errorPorcentualAbsolutoExacto+"%\n");

        //--------------------------------------------
        
        System.out.println("Se realizaron "+itera+" iteraciones");
    }
    public static double f(double x) {
        return(Math.log(Math.pow(x, 2)+1)-Math.sin(x)); // Ejemplo: f(x) = x^2 - 2
    }
}
