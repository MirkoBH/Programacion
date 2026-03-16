#include <iostream>
#include <stdlib.h>
#include <math.h>
#include <stdio.h>
#define n 3 


using namespace std;

void cargar(double A[n][n], double B[n]);
void imprimir(double A[n][n], double B[n]);
void jacobi(double A[n][n], double B[n]);

int main(int argc, char *argv[]) {
	double A [n][n], B[n];
	cargar(A, B);
	imprimir(A,B);
	jacobi(A, B);
	return 0;
}
//desarrollo de funciones
void cargar(double A[n][n], double B[n]){
	printf("\nMatriz A (matriz reducida):\n");
	for(int i=0; i<n; i++){
		for(int j=0; j<n; j++){
			printf("A[%d][%d]: ",i+1, j+1);
			scanf("%lf", &A[i][j]);
		}
		printf("\n");
	}
	printf("\nMatriz B:\n");
	for(int i=0; i<n; i++){
		printf("B[%d]: ",i+1);
		scanf("%lf", &B[i]);
	}
}
	void imprimir (double A[n][n], double B[n]){
		printf("\n\n");
		for(int i=0; i<n; i++){
			for(int j=0; j<n; j++){
				printf("%.2lf \t", A[i][j]);
			}
			printf("| %.2lf\n", B[i]);
		}
	}
void jacobi (double A[n][n], double B[n]){
//declaracion de variables
	double Xv[n] = {0}; //soluciones anteriores
	double Xn[n] = {0}; //solucoines nuevas
	double tol=10*exp(-10); //tolerancia
	double error=0, error_anterior=0, suma=0;
	int iter=0;
//inicio
	//inicializamos Xv 
	printf("\nIngrese los valores iniciales para el vector X:\n");
	for(int i=0; i<n; i++){
		printf("X[%d]:", i);
		scanf("%lf", &Xv[i]);
	}
	//verificamos si es diagonalmente dominante 
	for(int i=0; i<n; i++){
		suma=0;
		for(int j=0; j<n; j++){
			if(j != i){
				suma += fabs(A[i][j]);
			}
		}
		if(fabs(A[i][i]) <= suma){
			printf("\nLa matriz no es diagonalmene dominante, el método podría no converger\n");
		}
	}
	do{
		iter++;
	//calculo de la siguiente iteracion, la siguiente incógnita
		for(int i=0; i<n; i++){
			suma=0;
			for(int j=0; j<n; j++){
				if(j != i){
					suma += A[i][j] * Xv[j];
				}
			}
			Xn[i]=(B[i]-suma)/(A[i][i]);
		}
		suma=0;
	//calculo de error
		for(int i=0; i<n; i++){
			suma += pow((Xn[i]-Xv[i]), 2);//error cuadratico
		}
		error= sqrt(suma);//error total
	//Verificamos convergencia-> Si el error está aumentando en lugar de disminuir (es decir, error > errort), el código da por hecho que el método no está convergiendo
		if(iter >= 2 && error > error_anterior){
			printf("\nEl método no converge");
			exit(0);
		}
		error_anterior=error;
		for(int i=0; i<n; i++){
			Xv[i]=Xn[i];
		}
	} while(error>tol && iter <= 100000);
	
	printf("\nLas soluciones del sistema luego de %d iteraciones:\n\n", iter);
	for(int i=0; i<n; i++){
		printf("X[%d]: %.2lf\n", i, Xn[i]);
	}
	printf("\nEl error aproximado es %.10lf\n", error);
	
}





