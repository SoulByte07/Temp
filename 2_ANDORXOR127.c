#include <stdio.h>
#include <string.h>

int main() {
    char str[256];
    printf("Enter message: ");
    fgets(str, sizeof(str), stdin);
    str[strcspn(str, "\n")] = 0;
    
    printf("AND Output: ");
    for(int i = 0; i < strlen(str); i++) printf("%c", str[i] & 127);
    
    printf("\nOR Output: ");
    for(int i = 0; i < strlen(str); i++) printf("%c", str[i] | 127);
    
    printf("\nXOR Output: ");
    for(int i = 0; i < strlen(str); i++) printf("%c", str[i] ^ 127);
    
    printf("\n");
    return 0;
}
