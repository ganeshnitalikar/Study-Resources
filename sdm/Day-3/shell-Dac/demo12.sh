#!/bin/bash
# for loop in bash
# bash for loop is a foreach loop.
# It is used to access values one by one from collection of values.

	# syntax :
		# for var in collection
		# do
		#    code
		# done
# collection can be
# 1. list of values separated by space
# 2. range of values {start..end}
# 3. output of command


# print 1 to 5 using for loop
for var in 1 2 3 4 5
do
	echo "var : $var"
done
#---------------------------------------
# print 1 to 100 using range
for var in {1..100}
do
	echo "$var "
done
#--------------------------------------

# print sum of collection of values
sum=0
echo "Values in collection :"
for var in 1 2 3 4 5 6
do
	echo $var
	sum=`expr $sum + $var`
done
echo "sum of collection = $sum"
#-------------------------------------------

# print 0 to 5 using C style for loop
for (( i=0 ; i<=5 ; i++))
do
	echo "$i"
done
#---------------------------------------

# print all files and directories in current directory
echo "Files and directories in current directory :"
for var in `ls`
do
	echo "dir : $var"
done

#--------------------------------------------










