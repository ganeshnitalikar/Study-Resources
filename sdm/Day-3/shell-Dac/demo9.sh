#!bin/bash

# switch case in bash script
	# syntax :
		# case expression in
		#	pattern1)           => case 1
		#			   code     => code
		#		       ;;       => break
		#	pattern2)           => case 2
		#			   code     => code
		#		       ;;       => break
		#	*)		                => default case
		#			   default code => code
		#		       ;;           => break
		# esac                  => end of case



# accept month from user and print days
echo -n "Enter the month"
read month   # 1 / Jan / JAN / JaN / January

month=`echo $month | tr "A-Z" "a-z"`

case $month in
	1|jan|january) echo "Jan 31 days"
		;;
	2|feb|february) echo "Feb 28/29 days"
		;;
	# ...
	*) echo "Invalid monnth"
esac









