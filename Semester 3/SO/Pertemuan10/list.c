#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <dirent.h>



int main(void) {
    struct dirent **namelist;
    int n, i;
    char pathname[4096];

    if (getcwd(pathname, sizeof(pathname)) == NULL) {
        perror("getcwd");
        return 1;
    }

    n = scandir(pathname, &namelist, NULL, alphasort);
    if (n < 0) {
        perror("scandir");
        return 1;
    }

    for (i = 0; i < n; i++) {
        if (namelist[i]->d_name[0] != '.')
            printf("%-20s", namelist[i]->d_name);
        free(namelist[i]);
    }
    printf("\n");
    free(namelist);

    return 0;
}