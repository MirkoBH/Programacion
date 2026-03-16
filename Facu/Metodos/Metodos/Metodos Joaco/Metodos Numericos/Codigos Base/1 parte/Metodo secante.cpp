#include <iostream>
#include <math.h>
#include <stdio.h>
#include <stdlib.h>

using namespace std;

double  f(double);
double  fp(double);

int main(int argc, char *argv[]) {
	double xv = 2;
	double xvv = 1;
	double xn = 0;
	double error = 0;
	int iteracion = 0;
	double tol = 1e-10; //El ejercicio define la tolerancia
	
	do{
		iteracion++;
		xn = xv - (f(xv)*(xvv-xv))/(f(xvv)-f(xv));
		
		if(abs(fp(xn))<pow(10,-10)){
			printf("Derivada muy grande\n");
			exit(1);
		}
		
		error = abs(xn-xv);
		xvv = xv;
		xv = xn;
		
	} while((error > tol) && (iteracion <= 10000));
	
	
	printf("f(xn)= %.10lf\n" , f(xn));
	
	if(f(xn)<tol){
		printf("La raiz es: %.10lf\n", xn);
		printf("El error es: %.10lf\n", error);
		printf("Iteracion: %d\n", iteracion);
	}
	return 0;
}

//Funcion que cambia dependiendo del ejercicio
double f(double x){
	return (exp(-x)-x);
}
	
	double fp(double x){
		return (-exp(-x)-1);
	}	
		
