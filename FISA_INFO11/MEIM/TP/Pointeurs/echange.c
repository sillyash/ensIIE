#include <stdio.h>

void echange(int *a, int *b, int *c)
{
  int tmp = *b;
  *b = *a;
  *a = *c;
  *c = tmp;
}

int main()
{
  int a = 1, b = 2, c = 3;
  printf("a : %d\nb : %d\nc : %d\n", a, b, c);

  echange(&a, &b, &c);
  printf("\na : %d\nb : %d\nc : %d\n", a, b, c);
}
