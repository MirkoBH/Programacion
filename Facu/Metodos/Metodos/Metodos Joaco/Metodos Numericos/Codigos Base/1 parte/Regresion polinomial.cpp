#include <iostream>
#include <vector>
#include <cmath>
#include <cstdio>

using namespace std;

int main(int argc, char* argv[]) {
	FILE *fp;
	char c;
	fp = fopen("datos.txt", "r");
	if (fp == NULL) {
		printf("No se puede abrir el archivo");
		return 1; // Salir si no se puede abrir el archivo
	}
	
	// Contador de filas
	int filas = 0;
	while ((c = fgetc(fp)) != EOF) {
		if (c == '\n') {
			filas++;
		}
	}
	
	// Si el archivo tiene una sola fila, sumamos una fila más por el
	//último registro
	if (c != '\n' && filas > 0) {
		filas++;
	}
	
	printf("numero de filas = %i\n", filas);
	
	// Cerramos y reabrimos el archivo para resetear el puntero
	fclose(fp);
	fp = fopen("datos.txt", "r");
	if (fp == NULL) {
		puts("No se puede abrir el archivo");
		return 1; // Salir si no se puede abrir el archivo
	}
	
	// Uso de std::vector para manejar datos de longitud variable
	vector<vector<double>> datos(filas, vector<double>(2));
	
	// Cargo los datos leídos en el vector
	for (int i = 0; i < filas; i++) {
		fscanf(fp, "%lf %lf", &datos[i][0], &datos[i][1]);
	}
	
	fclose(fp);
	
	// Imprimo la matriz de datos para verificar que se leyeron correctamente
	printf("\nDatos leídos:\n");
	for (int i = 0; i < filas; i++) {
		printf("%lf %lf\n", datos[i][0], datos[i][1]);
	}
	
	// Se ingresan los datos y se definen variables
	int p;
	printf("\nIngrese el orden del polinomio:\n");
	scanf("%d", &p);
	
	// Se comprueba que haya suficientes datos
	if (filas < p + 1) {
		printf("No hay suficientes datos");
		return 1; // Salir si no hay suficientes datos
	}
	
	// Se arma la matriz A y el vector b
	vector<vector<double>> A(p + 1, vector<double>(p + 1));
	vector<double> b(p + 1);
	
	for (int l = 0; l < p + 1; l++) {
		double sumaxy = 0;
		for (int i = 0; i < filas; i++) {
			sumaxy += datos[i][1] * pow(datos[i][0], l);
		}
		b[l] = sumaxy;
		
		for (int m = 0; m < p + 1; m++) {
			double sumax = 0;
			for (int i = 0; i < filas; i++) {
				sumax += pow(datos[i][0], l + m);
			}
			A[l][m] = sumax;
		}
	}
	
	// Imprimo la matriz A y el vector b para verificar los cálculos
	printf("\nMatriz A:\n");
	for (int i = 0; i < p + 1; i++) {
		for (int j = 0; j < p + 1; j++) {
			printf("%lf ", A[i][j]);
		}
		printf("\n");
	}
	
	printf("\nVector b:\n");
	for (int i = 0; i < p + 1; i++) {
		printf("%lf\n", b[i]);
	}
	
	// Método de eliminación de Gauss con pivoteo parcial
	int filas_a = p + 1;
	for (int i = 0; i < filas_a; i++) {
		// Búsqueda del pivote máximo en la columna i
		int max_row = i;
		for (int k = i + 1; k < filas_a; k++) {
			if (fabs(A[k][i]) > fabs(A[max_row][i])) {
				max_row = k;
			}
		}
		
		// Intercambio de filas
		if (i != max_row) {
			for (int k = 0; k < filas_a; k++) {
				swap(A[i][k], A[max_row][k]);
			}
			swap(b[i], b[max_row]);
		}
		
		// Eliminación hacia adelante
		for (int j = i + 1; j < filas_a; j++) {
			if (fabs(A[i][i]) < 1e-9) {
				printf("Elemento muy pequeño en la diagonal. El sistema no tiene solución única.\n");
				return 1;
			}
			double factor = A[j][i] / A[i][i];
			for (int k = i; k < filas_a; k++) {
				A[j][k] -= factor * A[i][k];
			}
			b[j] -= factor * b[i];
		}
	}
	
	// Cálculo del determinante
	double prod = 1;
	for (int i = 0; i < filas_a; i++) {
		prod *= A[i][i];
	}
	if (prod == 0) {
		printf("El sistema no tiene solución única.\n");
		exit(2);
	}
	
	// Retro-sustitución
	vector<double> X(filas_a);
	for (int i = filas_a - 1; i >= 0; i--) {
		if (fabs(A[i][i]) < 1e-9) {
			printf("Elemento muy pequeño en la diagonal. El sistema no tiene solución única.\n");
			return 1;
		}
		X[i] = b[i];
		for (int j = i + 1; j < filas_a; j++) {
			X[i] -= A[i][j] * X[j];
		}
		X[i] /= A[i][i];
	}
	
	printf("\nSOLUCIONES:\n\n");
	for (int i = 0; i < filas_a; i++) {
		printf("x[%d] = %lf\n", i, X[i]);
	}
	
	return 0;
}
