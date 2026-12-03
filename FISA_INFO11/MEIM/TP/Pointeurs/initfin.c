#include <stdio.h>
#include <stdlib.h>

int* zerointptr(void) {
	int* ptr = malloc(sizeof(int));
	*ptr = 0;

	return ptr;
}


void freeintptr(int* ptr) {
	free(ptr);
	return;
}


int main(void) {
	int* my_ptr = zerointptr();
	printf("Zero int pointer!\naddr : %p\nval  : %d\n", (void*)&my_ptr, *my_ptr);

	freeintptr(my_ptr);
	printf("\nPointer freed!\naddr : %p\nval  : %d\n", (void*)&my_ptr, *my_ptr);

    	return 0;
}

