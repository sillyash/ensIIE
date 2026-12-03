#include <stdio.h>
#include <stdbool.h>

struct date
{
	unsigned short int day;
	unsigned short int month;
	unsigned short int year;
};

typedef struct date Date;

void print_date(Date d)
{
	printf("%04u-%02u-%02u\n", d.year, d.month, d.day);
}

bool is_long_month(unsigned short int m)
{
	return (m == 12 || m == 10 || m == 8 || m == 7 || m == 5 || m == 3 || m == 1);
}

bool is_short_month(unsigned short int m)
{
	return (m == 11 || m == 9 || m == 6 || m == 4);
}

void increment_date(Date *d)
{
	if (d->month == 12 && d->day == 31)
	{
		d->day = 1;
		d->month = 1;
		d->year++;
		return;
	}

	if (d->month == 2 && d->day == 28)
	{
		d->day = 1;
		d->month = 3;
		return;
	}

	if (is_long_month(d->month) && d->day == 31)
	{
		d->day = 1;
		d->month++;
		return;
	}

	if (is_short_month(d->month) && d->day == 30)
	{
		d->day = 1;
		d->month++;
		return;
	}

	d->day++;
	return;
}

int main(void)
{
	Date d = {1, 1, 2026};
	print_date(d);

	for (int i = 0; i < 365; i++)
	{
		increment_date(&d);
		print_date(d);
	}

	return 0;
}
