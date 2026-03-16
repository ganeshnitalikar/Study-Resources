#!/bin/bash
#!/bin/bash

# test command in bash script
	# to check if path exists         : test -e path
	# to check if path is of directory: test -d path
	# to check if path is of file     : test -f path
	# to check if file/dir is readable: test -r path
	# to check if file/dir is writable: test -w path
	# to check if file/dir is executable: test -x path

# stat command in bash script
# stat command is used to display file or file system status
	# syntax : stat path
	# to print all info of file: stat path
		# to print length of file  : stat -c %s path 
		# to print user of file    : stat -c %U path

#accept file path and check it is dir or regular file

echo "enter the path  :"
read path

if [ -e $path ]
then
	echo "Valid path"
	if [ -f $path ]
	then
		echo "Regular file.."
	elif [ -d $path ]
	then
		echo "Dir path"
	else
		echo "Other type of file.."
	fi
else
	echo "invalid path"
fi











