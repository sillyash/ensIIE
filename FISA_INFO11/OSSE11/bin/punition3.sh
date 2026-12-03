#!/bin/sh
#
#usage: punition3.sh n m word

if [ $# -ne 3 ] ; then
    echo >&2 "usage: $0 <int> <int> <str>"
    exit 1
fi

n="$1"
m="$2"
word="$3"

str=""; i=0

while [ $i -lt "$m" ] ; do
    str="$str $word"
    i=$((i+1));
done;

punition1.sh "$n" "$str"

