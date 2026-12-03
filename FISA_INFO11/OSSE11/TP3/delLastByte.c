#include <stdbool.h>
#include <stdlib.h>
#include <fcntl.h>
#include <stdio.h>
#include <unistd.h>
#include <stdint.h>

bool checkFilePath(char *f)
{
    return (access(f, F_OK) == 0);
}

bool checkReadable(char *f)
{
    return (access(f, R_OK) == 0);
}

bool checkWritable(char *f)
{
    return (access(f, W_OK) == 0);
}

bool checkFile(char *f)
{
    if (!checkFilePath(f))
    {
        fprintf(stderr, "File %s does not exist.\n", f);
        return false;
    }

    if (!checkReadable(f))
    {
        fprintf(stderr, "File %s is not readable.\n", f);
        return false;
    }

    if (!checkWritable(f))
    {
        fprintf(stderr, "File %s is not writable.\n", f);
        return false;
    }

    return true;
}

off_t getSize(int fd)
{
    off_t size = lseek(fd, 0, SEEK_END);
    lseek(fd, 0, SEEK_SET);
    return (off_t)size;
}

void readIntoBuffer(int fd, void *buffer, off_t size)
{
    int readOK = read(fd, buffer, size);

    if (readOK == -1)
    {
        fprintf(stderr, "Error while reading file in buffer.\n");
        exit(EXIT_FAILURE);
    }
}

void writeIntoFile(int fd, void *buffer, off_t size)
{
    int writeOK = write(fd, buffer, size);

    if (writeOK == -1)
    {
        fprintf(stderr, "Error while writing into file.\n");
        exit(EXIT_FAILURE);
    }
}

void printUsage() {
    fprintf(stderr, "Usage : delLastByte <filepath>\n");
}

int main(int argc, char* argv[])
{
    int fd, t;
    off_t fs;
    char *fp;
    void *buf;

    if (argc < 2) {
        fprintf(stderr, "Missing filename.\n");
        printUsage();
        return EXIT_FAILURE;
    }

    fp = argv[1];
    printf("Checking file %s...\n", fp);

    if (!checkFile(fp))
    {
        return EXIT_FAILURE;
    }

    fd = open(fp, O_RDONLY);
    fs = getSize(fd);

    if (fs <= 0) {
        fprintf(stderr, "File is empty (%d bytes).\n", (int)fs);
        exit(EXIT_FAILURE);
    }

    t = fs - 1;
    buf = malloc(t);

    readIntoBuffer(fd, buf, t);

    close(fd);
    fd = open(fp, O_WRONLY | O_TRUNC);

    writeIntoFile(fd, buf, t);

    close(fd);
    free(buf);

    return EXIT_SUCCESS;
}
