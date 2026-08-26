#include <stdio.h>

void inversao(char texto[]) {
    int tamanho = 0;
    while(texto[tamanho] != '\0') {
        tamanho++;
    };

    char novoTexto[tamanho];
    int j = 0;

    for(int i = tamanho-1; i >= 0; i--) {
        novoTexto[j] += texto[i];
        j++; 
    }

    printf("%s", novoTexto);
}

int main() {

    char texto[200];
    scanf("%s", texto);
    
    inversao(texto);
    
    return 0;
}

