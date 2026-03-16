#!/bin/bash

#perform arithmatical operation
# To perform arithmatical operation we can use either expr cmd or $((..))
# expr cmd is external cmd so it is slow
# $((..)) is inbuilt shell feature so it is fast
    # syntax   :res=$(( expression ))
    # expr cmd :res=`expr arg1 operator arg2`


echo -n "Enter num1 : "
read n1
echo -n "Enter num2 : "
read n2

sum=`expr $n1 + $n2`
echo "sum = $sum "

#or
sum=$(( $n1 + $n2 ))
echo "sum = $sum "

sub=`expr $n1 - $n2`
echo "sum = $sub "


mul=`expr $n1 \* $n2`
echo "sum = $mul "


# calculate area of rectangle
echo "Calculate area of rectangle "
echo -n "Enter len : "
read len
echo -n "Enter brdth :"
read br

area=`expr $len \* $br`
echo "Area of rectangel : $area"
