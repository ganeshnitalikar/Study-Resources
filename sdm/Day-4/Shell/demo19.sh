#!/bin/bash

# Here we will see about how to use grep command for pattern matching
# and also we will see about =~ operator

# accept 10 digit num from user
echo -n "enter Mob. digit num : "
read  num

#   ^..$     # beginning and end of line
#    {10}    # exactly 10 times
#    [0-9]   # digit from 0 to 9

# [[ ... ]]  # for conditional expression
# =~         # regex match operator



if [[ $num =~ ^[0-9]{10}$ ]]
then
	echo "Num is valid : $num"
else
	echo "Invalid num  : $num"
fi

#-------------------------------------------














