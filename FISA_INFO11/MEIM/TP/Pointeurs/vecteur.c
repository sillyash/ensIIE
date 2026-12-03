#include <stdio.h>
#include <stdlib.h>
#include <math.h>
#include <string.h>

struct vector
{
  int n;     // Taille
  double *p; // Pointeur
};

typedef struct vector Vector;

Vector vector(double n)
{
  Vector v;
  v.n = n;
  v.p = calloc(n, sizeof(double));

  return v;
}

void augment(Vector *v, int n)
{
  if (v->n >= n)
  {
    return;
  }

  double *tmp = realloc(v->p, n * sizeof(double));

  if (tmp == NULL)
  {
    return;
  }

  memset(tmp + v->n, 0, (size_t)(n - v->n) * sizeof(double));

  v->p = tmp;
  v->n = n;
}

void set(Vector *v, int i, double val)
{
  if (v->n <= i)
  {
    augment(v, i + 1);
  }

  v->p[i] = val;

  return;
}

void print_vec(Vector *v)
{
  if (v->p == NULL || v->n <= 0)
  {
    printf("Vector (%d): { - }\n", v->n);
    return;
  }

  printf("Vector (%d): { %lf", v->n, v->p[0]);
  for (int i = 1; i < v->n; i++)
  {
    printf(", %lf", v->p[i]);
  }

  printf(" }\n");
  return;
}

double norm_vec(Vector *v)
{
  if (v->p == NULL || v->n <= 0)
  {
    return 0;
  }

  double sum = 0.0;

  for (int i = 0; i < v->n; i++)
  {
    sum = sum + pow(v->p[i], 2);
  }

  return sqrt(sum);
}

Vector copy_vec(Vector *v)
{
  Vector v2;
  v2.n = 0;
  v2.p = NULL;

  if (v->p == NULL || v->n == 0)
  {
    return v2;
  }

  v2.n = v->n;
  v2.p = malloc(v->n * sizeof(double));

  for (int i = 0; i < v->n; i++)
  {
    double val = v->p[i];
    v2.p[i] = val;
  }

  return v2;
}

int main(void)
{
  Vector v = vector(3);
  if (v.p == NULL)
  {
    fprintf(stderr, "Unable to allocate vector\n");
    return EXIT_FAILURE;
  }

  set(&v, 0, 3.0);
  set(&v, 1, 4.0);
  set(&v, 2, 5.0);
  printf("Initial vector:\n");
  print_vec(&v);
  printf("Norm: %lf\n", norm_vec(&v));

  set(&v, 3, 2.0); /* Verify that set grows the vector. */
  printf("After adding an element:\n");
  print_vec(&v);
  printf("Norm: %lf\n", norm_vec(&v));

  Vector v2 = copy_vec(&v);
  printf("Copied vector:\n");
  print_vec(&v2);

  free(v.p);
  free(v2.p);
  return EXIT_SUCCESS;
}
