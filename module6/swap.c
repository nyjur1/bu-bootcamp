#include <stdio.h>

void swap(int *a, int *b){
    int temp;

    temp= *a;
    *a = *b;
    *b = temp; 
}

//recieves copies of the values stored in x and y, not memory address 
//original value will stay the same 
void broken_swap(int a, int b){
    int temp;
    temp= a;
    a = b;
    b = temp;
}

int main(){
    int x = 10;
    int y = 20;
    
    printf("Before: x = %d, y=%d\n", x,y);
    swap(&x,&y);
    printf("After: x = %d, y=%d\n", x,y);

    printf("Before fail: x = %d, y=%d\n", x,y);
    broken_swap(x,y);
    printf("After fail: x = %d, y=%d\n", x,y);

    return 0;
}