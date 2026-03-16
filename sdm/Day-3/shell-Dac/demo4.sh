#!/bin/bash

# Accept two num and print the values of number
# to accept value from end user use read command
# syntax
    # read var_name               # it will accept single value
    # read var1 var2 var3 ...     # it will accept multiple values
    # read -p "message" var_name  # it will print message and accept value
    # read -n num var_name        # it will accept only num characters


echo -n "Enter num1 : "
read n1     # accept value from end user

echo -n "Enter num2 : "
read n2

echo "num1 = $n1  num2 = $n2 "     
echo "num1 = ${n1}  num2 = ${n2} "

# read var1 var2 var3 ... # it will accept multiple values
echo -n "Enter 3 values : "
read v1 v2 v3
echo "v1 = $v1  v2 = $v2  v3 = $v3 "

# read -p "message" var_name # it will print message and accept value
read -p "Enter 3 values : " a1 a2 a3
echo "a1 = $a1  a2 = $a2  a3 = $a3 "

