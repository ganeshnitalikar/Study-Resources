#!/bin/bash

# Positional parameters in shell scripting

# positional parameters (like command line args in C)
# while executing shell script on command line, we can pass additional information.
# it is called as "positional parameters".
# terminal> ./demo13.sh one two three four

# To access positional params in the script: $1 $2 $3 $4 ... $9
	# List of all positional params: $*
	# Shell script name            : $0
	# Number of positional params  : $#


# To run this script:
	# $ bash demo22.sh 10 20 30 40
	# $ bash demo22.sh one two three four five six seven eight nine ten


# print script name
echo "running shell script: $0"

# print number of positional params
echo "number of pos params: $#"

# print all positional params
echo "all pos params: $*"

# print count of args
echo "Count arg : $#"


# print individual positional params
echo "positional parm."
echo "Name : $0 "
echo "arg1 : $1 "
echo "arg2 : $2 "
echo "arg3 : $3 "
echo "arg4 : $4 "
echo "arg5 : $5 "
echo "arg6 : $6 "
echo "arg7 : $7 "
echo "arg8 : $8 "
echo "arg9 : $9 "
shift 4     # shift n => shift all positional params n times to left
echo "arg1 : $1"  # $1
echo "arg2 : $2"  # $2
echo "arg3 : $3"  # $3
echo "arg4 : $4 " # $4
echo "arg5 : $5 "
echo "arg6 : $6 "
echo "arg7 : $7 "
echo "arg8 : $8 "
echo "arg9 : $9 "

#--------------------------------------------------------
# print all positional params using for loop
for parm in $*
do
	echo "pos param = $parm"
done

#--------------------------------------------------------








