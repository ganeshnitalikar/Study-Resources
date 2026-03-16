#include<stdio.h>
#include<unistd.h>
#include<sys/wait.h>

//Wait System Call Example
//Parent waits for child to terminate
//before continuing its execution

int main(void)
{
	int s;
	printf("program started !!!\n");
	int ret = fork();
	if(ret == 0)
	{
		// child
		for(int i = 0 ; i < 5 ; i++)
		{
			printf("child : i = %d\n", i);
			sleep(1);
		}
	}
	else
	{
		// parent
		for(int i = 20 ; i > 0 ; i--)
		{
			if(i == 10)
				wait(&s);

			printf("parent : i = %d\n", i);
			sleep(1);
		}
	}
	printf("program finished !!!\n");
	return 0;
}



