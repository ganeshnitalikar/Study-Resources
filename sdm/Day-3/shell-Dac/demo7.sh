#!/bin/bash

# Operators in bash
	# Relational opr
		# ==  => -eq   # equal
		# !=  => -ne   # not equal
		#  <  => -lt   # less than
		# <=  => -le   # less than equal
		#  >  => -gt   # greater than
		# >=  => -ge   # greater than equal
		
		

	# logical opr
		# && => -a   # logical and
		# || => -o   # logical or
		# !  => !    # logical not


# Here logical opr and relational opr used in if condition
# In shell scripting condition slove using test command
   # syntax : test condition
	  	# e.g : test $num1 -gt $num2
   #OR
   # we can use [ ] instead of test command
	  	# syntax : [ condition ]
			# e.g : [ $num1 -gt $num2 ]
				 
# if else in bash script
	# syntax :                       or   # syntax :
		# if [ condition ]           # if test condition
		# then                       # then
		#	code					 #		code	
		# else           			 # else
		#	code                     #		code
		# fi                         # fi                      # fi is end of if condition

# if else - else if
	# syntax :
		# if [ condition1 ]
		# then
		#	code1
		# elif [ condition2 ]
		# then
		#	code2
		# elif [ condition ]
		# then
		#	code3  
		# else
		#	code4
		# fi

# nested if else
	# syntax :
		# if [ condition1 ]
		# then
		#		code1
		#		if [ condition2 ]
		#		then
		#			code2
		#		else
		#			code3
		#		fi
		# else
		#	code4
		# fi


#------------------------------------------------------------
# check give num is even or odd

echo "Enter the num : "
read num

#if(num % 2 == 0)
if [ `expr $num % 2` -eq 0 ]
then
	echo "$num is even"
else
	echo "$num is odd"
fi

#--------------------------------------------------------------
# check the given year 

echo "enter the year : "
read year

# if( year % 4 == 0 && year % 100 != 0 || year % 400 == 0 )

if [ `expr $year % 4` -eq 0 -a `expr $year % 100` -ne 0 -o `expr $year % 400` -eq 0 ]
then
	echo "$year leap year "
else
	echo "$year Not leap year"
fi

#-------------------------------------------------------------

# find maximum from two number

echo -n "Enter num1 : "
read num1
echo -n "Enter num2 : "
read num2

#     100    >   20
if [ $num1 -gt $num2 ]
then
	echo "num1 is greater "
else
	echo "num2 is greater "
fi

#Or
if test $num1 -gt $num2
then
	echo "num1 is greater "
else
	echo "num2 is greater "
fi

#--------------------------------------------------------------















































































