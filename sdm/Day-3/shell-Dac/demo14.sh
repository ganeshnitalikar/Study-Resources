#!/bin/bash

# function in bash shell script
# function is a block of code which can be reused multiple times

	# syntax :
		# function defination
			# function fun_name()
			# {
			#	 	function body
			# }
		# function call
			# fun_name   



# fun defination
function print_msg()
{
	echo "Inside fun block"
}

#function call
print_msg

#-------------------------------------

# Passing arguments to function
	# function defination
			# function fun_name()
			# {
			#		$1 => $1 is first argument
			#   	$2 => $2 is second argument
			# }
	#function call
			# fun_name arg1 arg2


function sum()
{
	n1=$1
	n2=$2
	echo "sum $n1 + $n2 = `expr $n1 + $n2` "
}

sum 10 20   # here 10 and 20 are arguments to function sum

#------------------------------------------

# Returning value from function
# function defination
	# function fun_name()
	#{
	#	$1 => arg1
	#   $2 => arg2
	#   $3 => arg3
	#   echo 0 => return value
	#}
#function call
	# fun_name arg1 arg2

function sub()
{
	k=`expr $1 - $2`
	echo $k  # here echo return the value
}
res=$(sub 10 20)
echo "res = $res "
#------------------------------------------




