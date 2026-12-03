#include <stdio.h>
#include <stdlib.h>
#include <math.h>


double* loglist(int n) {
	double* p = malloc(sizeof(double) * n);

	for (int i=0; i<n; i++) {
		p[i] = log(i+1);
	}

	return p;
}


void printdbltab(double tab[], int size) {
	printf("{ %lf", tab[0]);

	for (int i=1; i<size; i++) {
		printf(", %lf", tab[i]);
	}

	printf("}");
}


int main(void) {
	const int N = 6;
	double* ptr = loglist(N);

	printdbltab(ptr, N);

	return 0;
}

