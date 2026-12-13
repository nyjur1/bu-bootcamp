#include <stdio.h>

void print_math(int a, int b) {
    printf("Sum: %d\n", a + b);
    printf("Product: %d\n", a * b);
}

int main(){
    int x;
    int y;

    printf("number 1:");
    scanf("%d", &x);

    printf("number 2:");
    scanf("%d", &y);

    print_math(x,y);

    return 0;
    


}
