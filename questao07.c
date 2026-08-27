#include <stdio.h>

void substring(char str[]) {
    int tamanhoString = 0;
    while(str[tamanhoString] != '\0') {
        tamanhoString++;
    }

    char substring[100];
    int tamanhoSubstring = 0;
    while(str[tamanhoSubstring] != '\0') {
        tamanhoSubstring++;
    }

    for(int i = 0; i<tamanhoString; i++) {
        for(int j = 0; j<tamanhoSubstring; j++) {
            if(str[i] == substring[j]) {
                break;
            } else {
                substring[i] = str[i];
            }
        }
    }

    int indice = 0;
    while(substring[indice] != '\0') {
        printf("%c", substring[indice]);

        indice++;
    }
}

int main() {
    char str[100];
    scanf("%s", str);

    substring(str);

    return 0;
}