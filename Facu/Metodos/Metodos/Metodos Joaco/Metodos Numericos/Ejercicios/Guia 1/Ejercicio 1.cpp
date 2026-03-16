#include <iostream>
#include <math.h>
#include <stdio.h>
#include <stdlib.h>

using namespace std;

double  f(double);

int main(int argc, char *argv[]) {
	double a = 0;
	double b = 1;
	double error = 0;
	double c = 0; //Raiz
	double tol = 1e-4; //El ejercicio define la tolerancia
	
	
	if(f(a) * f(b) > 0){
		printf("No cambio de signo \n");
		exit(0);
	} else {
		do{
			c = (a+b)/2;
			if(f(a)*f(c) > 0){
				a = c;
			} else if(f(a)*f(c)<0){
				b = c;
			} else{
				printf("La raiz es: %.5lf \n", c);
				exit(1);
			}
			
			error = (b-a)/2; //Puede cambiar dependiendo de lo que pida el ejercicio
			
		} while(error > tol);
		printf("La raiz es: %.5lf\n" , c);
		printf("El error es: %.5lf\n" , error);
		
	}
	return 0;
}

//Funcion que cambia dependiendo del ejercicio
double f(double x){
	return (-2 + 7*x - 5*x*x + 6*x*x*x);
}
	
