#include <iostream>
#include <math.h>
#include <stdio.h>
#include <stdlib.h>

using namespace std;

double  f(double);

int main(int argc, char *argv[]) {
	double a = 0.2;
	double b = 1.5;
	double error = 0;
	double c = 0; //Raiz
	double tol = 1e-5; //El ejercicio define la tolerancia
	int cont = 0;
	
	if(f(a) * f(b) > 0){
		printf("No cambio de signo \n");
		exit(0);
	} else {
		printf("Con metodo de biseccion: \n");
		do{
			cont++;
			c = (a+b)/2;
			if(f(a)*f(c) > 0){
				a = c;
			} else if(f(a)*f(c)<0){
				b = c;
			} else{
				printf("La raiz es: %.6lf \n\n", c);
				exit(1);
			}
			
			error = fabs((b-a)/2); //Puede cambiar dependiendo de lo que pida el ejercicio
			
		} while(error > tol);
		printf("La raiz es: %.6lf\n" , c);
		printf("El error es: %.6lf\n" , error);
		printf("Iteracion: %d\n\n", cont);
		
		cont = 0;
		a = 0.2;
		b = 1.5;
		c = 0;
		error = 0;
		printf("Con metodo de Regula-Falsi: \n");
		
		//Test1---------------------------
		printf("Test 1-----------------");
		printf("Valores antes del if-----------------");
		printf("La raiz es: %.6lf\n" , c);
		printf("La a es: %.6lf\n" , a);
		printf("La b es: %.6lf\n" , b);
		printf("La raiz es: %.6lf\n" ,error );
		c = (a*f(b) - b*f(a)) / (f(b) - f(a));
		if(f(a)*f(c) > 0){
			a = c;
		} else if(f(a)*f(c)<0){
			b = c;
		} else{
			printf("La raiz es: %.6lf \n", c);
			exit(1);
		}
		error = fabs((b-a)/2);
		printf("Valores Despues del if-----------------");
		printf("La raiz es: %.6lf\n" , c);
		printf("La a es: %.6lf\n" , a);
		printf("La b es: %.6lf\n" , b);
		printf("La raiz es: %.6lf\n" ,error );
		//Fin Test 1---------------------------
		//Test1---------------------------
		printf("Test 2-----------------");
		printf("Valores antes del if-----------------");
		printf("La raiz es: %.6lf\n" , c);
		printf("La a es: %.6lf\n" , a);
		printf("La b es: %.6lf\n" , b);
		printf("La raiz es: %.6lf\n" ,error );
		c = (a*f(b) - b*f(a)) / (f(b) - f(a));
		if(f(a)*f(c) > 0){
			a = c;
		} else if(f(a)*f(c)<0){
			b = c;
		} else{
			printf("La raiz es: %.6lf \n", c);
			exit(1);
		}
		error = fabs((b-a)/2);
		printf("Valores Despues del if-----------------");
		printf("La raiz es: %.6lf\n" , c);
		printf("La a es: %.6lf\n" , a);
		printf("La b es: %.6lf\n" , b);
		printf("La raiz es: %.6lf\n" ,error );
		//Fin Test 1---------------------------
		//Test1---------------------------
		printf("Test 3-----------------");
		printf("Valores antes del if-----------------");
		printf("La raiz es: %.6lf\n" , c);
		printf("La a es: %.6lf\n" , a);
		printf("La b es: %.6lf\n" , b);
		printf("La raiz es: %.6lf\n" ,error );
		c = (a*f(b) - b*f(a)) / (f(b) - f(a));
		if(f(a)*f(c) > 0){
			a = c;
		} else if(f(a)*f(c)<0){
			b = c;
		} else{
			printf("La raiz es: %.6lf \n", c);
			exit(1);
		}
		error = fabs((b-a)/2);
		printf("Valores Despues del if-----------------");
		printf("La raiz es: %.6lf\n" , c);
		printf("La a es: %.6lf\n" , a);
		printf("La b es: %.6lf\n" , b);
		printf("La raiz es: %.6lf\n" ,error );
		//Fin Test 1---------------------------
		
		/*
		do{
			cont++;
			c = (a*f(b) - b*f(a)) / (f(b) - f(a));
			if(f(a)*f(c) > 0){
				a = c;
			} else if(f(a)*f(c)<0){
				b = c;
			} else{
				printf("La raiz es: %.6lf \n", c);
				exit(1);
			}
			
			error = fabs((b-a)/2); //Puede cambiar dependiendo de lo que pida el ejercicio
			
		} while(error > tol);
		printf("La raiz es: %.6lf\n" , c);
		printf("El error es: %.6lf\n" , error);
		printf("Iteracion: %d\n\n", cont);*/
	}
	return 0;
}

//Funcion que cambia dependiendo del ejercicio
double f(double x){
	return (pow(x,10)-1);
}
	
	
