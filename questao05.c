#include <stdio.h>

void somaDosDigitos(int num) {
    char str[20];
    int indice = 0;
    int soma = 0;

    sprintf(str, "%d", num);

    while(str[indice] != '\0') {
        soma+= str[indice] - '0';
        indice++;
    }

    printf("%d", soma);

}

int main() {
    int num = 0;
    scanf("%d", &num);

    somaDosDigitos(num);

    return 0;
}