#include <iostream>
#include <stdlib.h>
#include <math.h>
#include <stdio.h>

#define n 3 //Dimencion de la matriz 

void Iniciator(double A[n][n], double B[n]);
void Resolver(double A[n][n], double B[n]);

using namespace std;

int main(int argc, char *argv[]) {
	double A[n][n], B[n];
	
	Iniciator(A, B);
	
	Resolver(A, B);
	
	return 0;
}

void Iniciator(double A[n][n], double B[n]){
	printf("Matriz A: \n\n");
	for(int i=0; i<n; i++){
		for(int j=0; j<n; j++){
			printf("Ingrese el valor de A[%d][%d]: \n", i+1, j+1);
			scanf("%lf", &A[i][j]);
		}
	}
	
	printf("\n");
	
	printf("Vector B: \n\n");
	for(int i=0; i<n;i++){
		printf("Ingrese el valor de B[%d]: \n", i+1);
		scanf("%lf", &B[i]);
	}
	
	for(int i=0; i<n; i++){
		for(int j=0; j<n; j++){
			printf("%lf \t", A[i][j]);
		}
		printf("| %lf \n", B[i]);
	}
	
	printf("\n\n");
}

void Resolver(double A[n][n], double B[n]){
	//Triangulacion
	int i, j, k;
	double factor;
	
	for(i=0; i<n; i++){
		for(j=i+1; j<n; j++){
			if(fabs(A[i][i])<1e-9){
				printf("El sistema no tiene solucion unica");
				exit(1);
			}
			
			factor = A[j][i] / A[i][i];
			for(k=i; k<n; k++){
				A[j][k] -= factor * A[i][k];
			}
			
			B[j] -= factor * B[i];
		}
	}
	
	//Calculo determinante
	double prod = 1;

	for(i=0;i<n;i++){
		prod = prod * A[i][i];
	}
	
	if(prod == 0){
		printf("El SEL no tiene solucion unica");
		exit(1);
	}

	//Retrosustitucion
	double x[n];
	
	for(i=n-1; i>=0; i--){
		x[i] = B[i];
		for(j=i+1; j<n; j++){
			x[i] -= A[i][j] * x[j];
		}
		
		x[i] /= A[i][i];
	}
	
	
	
	for(int i=0; i<n; i++){
		for(int j=0; j<n; j++){
			printf("%lf \t", A[i][j]);
		}
		printf("| %lf \n", B[i]);
	}
	
	printf("\n\n");
	
	for(i=0; i<n; i++){
		printf("x[%d]= %lf \n", i+1, x[i]);
	}
	
}

