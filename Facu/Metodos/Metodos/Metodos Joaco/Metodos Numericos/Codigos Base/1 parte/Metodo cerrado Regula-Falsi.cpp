#include <iostream>
#include <math.h>
#include <stdio.h>
#include <stdlib.h>

using namespace std;

double  f(double);

int main(int argc, char *argv[]) {
	double a = 0.1;
	double b = 4;
	double error = 0;
	double c = 0; //Raiz
	double tol = 1e-10; //El ejercicio define la tolerancia
	
	
	if(f(a) * f(b) > 0){
		printf("No cambio de signo \n");
		exit(1);
	} else {
		do{
			c = (a*f(b)-b*f(a))/(f(b)-f(a));
			if(f(a)*f(c) > 0){
				a = c;
			} else if(f(a)*f(c)<0){
				b = c;
			} else{
				printf("La raiz es: %.10lf \n", c);
				exit(1);
			}
			
			error = abs((b-a)/2); //Puede cambiar dependiendo de lo que pida el ejercicio
			
		} while(error > tol);
		printf("La raiz es: %.10lf\n" , c);
		printf("El error es: %.12lf\n" , error);
		
	}
	return 0;
}

//Funcion que cambia dependiendo del ejercicio
double f(double x){
	return (2*x-3);
}
	
