#include <stdio.h>
#include <stdlib.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <unistd.h>     // read, write, close

#define SIZE 1024

int main(int argc, char *argv[]) {
    int src, dst;
    ssize_t nread;
    char buf[SIZE];

    if (argc != 3) {
        printf("Compile: gcc copy.c -o copy\n");
        printf("Usage: ./copy <filename> <newfile>\n");
        exit(1);
    }

    if ((src = open(argv[1], O_RDONLY)) == -1) {
        perror(argv[1]);
        exit(1);
    }

    if ((dst = creat(argv[2], 0644)) == -1) {
        perror(argv[2]);
        close(src);
        exit(1);
    }

    while ((nread = read(src, buf, SIZE)) > 0) {
        if (write(dst, buf, nread) != nread) {
            perror("write");
            exit(1);
        }
    }

    if (nread == -1) {
        perror("read");
        exit(1);
    }

    close(src);
    close(dst);
    return 0;
}