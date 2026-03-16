# select node as base image as the application requires
# node to be available
FROM node

# create a new directory to hold the application source code
# and set as working directory
WORKDIR /src

# copy all the contents from current directory of local machine
# to working directory of image
# COPY . /src

# first .: current working directory of local machine
# second .: current working directory of image (line no 7)
COPY . .

# expose the port number
EXPOSE 4000

# install the node modules while building the image
RUN npm install

# start the server while staring a new container
CMD node server.js
