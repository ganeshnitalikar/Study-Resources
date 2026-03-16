#!/bin/bash


#2. until loop
# syntax
#	<init>
#	until [ condit ]   ...itrate till condition is false
#	do
#		...
#		<modif>
#	done

# print the table of given num

read -p "Enter the num : " num

i=1

until [ $i -gt 10 ] 
do
	res=`expr $i \* $num`
	echo "$res"
	i=`expr $i + 1`
done






