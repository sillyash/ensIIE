#include <stdio.h>

void minmax(int n, int tab[], int* min, int* max) {
	for (int i = 0; i < n; i++) {
		if (tab[i] < *min) {
			*min = tab[i];
		} else if (tab[i] > *max) {
			*max = tab[i];
		}
	}
}

int main(void) {
	int tab[5] = { 2, 4, 1, 8, 6 };
	int min = tab[0], max = tab[0];

	minmax(5, tab, &min, &max);
	printf("min : %d\nmax : %d\n", min, max);

	return 0;
}

