#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>     // unlink

int main(int argc, char *argv[]) {
    if (argc != 2) {
        printf("Compile: gcc del.c -o del\n");
        printf("Usage:   ./del <filename>\n");
        exit(1);
    }

    if (unlink(argv[1]) == -1) {
        perror(argv[1]);
        exit(1);
    }

    return 0;
}