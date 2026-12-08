#include <stdio.h>
#include <stdlib.h>
#include <string.h>

int main(int argc, char *argv[]) {
    FILE *fd;
    char str[1024];

    if (argc != 3) {
        printf("Compile: gcc mygrep.c -o mygrep\n");
        printf("Usage: ./mygrep <search_text> <filename>\n");
        return 1;
    }

    fd = fopen(argv[2], "r");
    if (fd == NULL) {
        printf("%s does not exist or cannot be opened\n", argv[2]);
        return 1;
    }

    while (fgets(str, sizeof(str), fd) != NULL) {
        str[strcspn(str, "\n")] = '\0';     // remove the newline

        if (strstr(str, argv[1]) != NULL)   // search for the text
            printf("%s\n", str);
    }

    fclose(fd);
    return 0;
}