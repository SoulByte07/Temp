#include <stdio.h>
#include <string.h>

int main() {
    char str[256];
    printf("Enter message: ");
    fgets(str, sizeof(str), stdin);
    str[strcspn(str, "\n")] = 0;
    
    printf("XOR Output: ");
    for(int i = 0; i < strlen(str); i++) {
        printf("%c", str[i] ^ 0);
    }
    printf("\n");
    return 0;
}
