#include <stdio.h>
#include <stdlib.h>

int **list_2D(int n, int *l)
{
  int **p = malloc(2 * sizeof(int *));
  int *odd = malloc(sizeof(int));
  int *even = malloc(sizeof(int));
  size_t odd_t = sizeof(int), even_t = sizeof(int);

  if (p == NULL || odd == NULL || even == NULL)
  {
    free(p);
    free(odd);
    free(even);
    return NULL;
  }

  odd[0] = 0; even[0] = 0;

  for (int i = 0; i < n; i++)
  {
    int c = l[i];

    if (c % 2 == 0) // Even
    {
      even_t = even_t + sizeof(int);
      int *tmp = realloc(even, even_t);
      if (tmp == NULL)
      {
        free(odd);
        free(even);
        free(p);
        return NULL;
      }
      even = tmp;
      even[even[0] + 1] = c;
      even[0]++;
    }
    else // Odd
    {
      odd_t = odd_t + sizeof(int);
      int *tmp = realloc(odd, odd_t);
      if (tmp == NULL)
      {
        free(odd);
        free(even);
        free(p);
        return NULL;
      }
      odd = tmp;
      odd[odd[0] + 1] = c;
      odd[0]++;
    }
  }

  p[0] = odd;
  p[1] = even;
  return p;
}

int main() {
  int values[] = {1, 2, 3, 4, 5, 6};
  int **groups = list_2D(6, values);

  if (groups == NULL)
  {
    fprintf(stderr, "Could not allocate memory.\n");
    return 1;
  }

  printf("Odd numbers (%d):", groups[0][0]);
  for (int i = 1; i <= groups[0][0]; i++)
    printf(" %d", groups[0][i]);

  printf("\nEven numbers (%d):", groups[1][0]);
  for (int i = 1; i <= groups[1][0]; i++)
    printf(" %d", groups[1][i]);
  printf("\n");

  free(groups[0]);
  free(groups[1]);
  free(groups);
  return 0;
}
