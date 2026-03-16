#include <iostream>
#include <math.h>
#include <stdio.h>
#include <stdlib.h>

using namespace std;

double  g(double);

int main(int argc, char *argv[]) {
	double xv = 0;
	double xn = 0;
	double error = 0;
	double tol = 1e-10; //El ejercicio define la tolerancia
	
	do{
		xn = g(xv);
		
		if(abs((g(xv+0.001)-g(xv))/0.001)>1){
			printf("No se cumple el criterio de convergencia\n");
			exit(1);
		}
		
		error = abs(xn-xv);
		xv = xn;
		
	} while(error > tol);
	
	
	printf("La raiz es: %.10lf\n" , xn);
	printf("El error es: %.12lf\n" , error);
	return 0;
}

//Funcion que cambia dependiendo del ejercicio
double g(double x){
	return (exp(-x));
}
	
