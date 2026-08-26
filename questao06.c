#include <stdio.h>

void swap(char vet[], int menor, int i) {
    char temp = vet[i];
    vet[i] = vet[menor];
    vet[menor] = temp;
}

void ordenacaoSelecao(char vet[]) {
    int indice = 0;
    while(vet[indice] != '\0') {
        indice++;
    }
    int tamanhoVet = indice;

    for(int i = 0; i<(tamanhoVet); i++) {
        int menor = i;

        for(int j = (i+1); j<tamanhoVet; j++) {
            if(vet[menor] > vet[j]) {
                menor = j;
            }
        }

        swap(vet, menor, i);
    }
}

void transformaParaMinuscula(char vet[]) {
    for(int i = 0;vet[i] != '\0'; i++) {
        if (vet[i] >= 'A' && vet[i] <= 'Z') {
            vet[i] = vet[i] + 32; 
        }
    } 
}

void anagrama(char palavraUm[], char palavraDois[]) {
    int indice = 0;
    while(palavraUm[indice] != '\0') {
        indice++;
    }
    int tamanhoPalavraUm = indice;

    indice = 0;

    while(palavraDois[indice] != '\0') {
        indice++;
    }
    int tamanhoPalavraDois = indice;

    if(tamanhoPalavraUm != tamanhoPalavraDois) {
        printf("NAO");
        return;
    }

    int ehAnagrama = 1;
    

    for(int i = 0; i<tamanhoPalavraUm; i++) {
        if(palavraUm[i] != palavraDois[i]) {
            ehAnagrama = 0;
            break;;
        }
    }

    if(ehAnagrama) {
        printf("SIM");
    } else {
        printf("NAO");
    }

}

int main() {
    char palavraUm[50];
    char palavraDois[50];

    scanf("%s%s", palavraUm, palavraDois);

    transformaParaMinuscula(palavraUm);
    transformaParaMinuscula(palavraDois);
    ordenacaoSelecao(palavraUm); 
    ordenacaoSelecao(palavraDois);
    
    anagrama(palavraUm, palavraDois);

    /*int indice = 0;
    while(palavraUm[indice] != '\0') {
        indice++;
    }
    int tamanhoPalavraUm = indice;

    for(int i = 0; i<tamanhoPalavraUm;i++) {
        printf("%c", palavraUm[i]);
    }

    indice = 0;
    
    while(palavraDois[indice] != '\0') {
        indice++;
    }
    int tamanhoPalavraDois = indice;

    for(int i = 0; i<tamanhoPalavraDois;i++) {
        printf("%c", palavraDois[i]);
    }*/
    
    return 0;
}