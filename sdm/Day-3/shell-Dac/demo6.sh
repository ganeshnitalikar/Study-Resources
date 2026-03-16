#!/bin/bash

# perform arithmatical division operation with decimal points
# to perform division operation with decimal points we have to use bc cmd
    # syntax : echo "expression"|bc
# bc command is used for mathematical operation with decimal points
# to set scale (no of digits after decimal point) we have to use scale variable of bc
   # syntax : echo "scale=2; expression"|bc

#cal area of circle
echo -n "Enter rad : "
read rad

area=`echo "scale=4;3.14 * $rad * $rad"|bc`

echo "area of circle : $area "








