#include <stdio.h>

#define SIZE 10

struct Tableau
{
  int tab[SIZE];
};

void init(struct Tableau *t)
{
  for (int i = 0; i < SIZE; i++)
    t->tab[i] = i + 10;
}

double moyenne(struct Tableau t)
{
  double m = 0.0;
  for (int i = 0; i < SIZE; i++)
    m += t.tab[i];
  return (m / SIZE);
}

int main()
{
  struct Tableau tableau;
  init(&tableau);

  for (int i = 0; i < SIZE; i++)
    printf("%d\n", tableau.tab[i]);

  printf("%lf\n", moyenne(tableau));
  return 0;
}
