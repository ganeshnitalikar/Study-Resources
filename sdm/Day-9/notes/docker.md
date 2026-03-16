# docker

## system

```bash

# get the system information
> docker system info

```

## images

```bash

# get the list of images
> docker image ls

# download an image from docker registry (docker hub)
# visit the docker hub at https://hub.docker.com
> docker image pull <image name>

# get the details of selected image
> docker image inspect <image name>

# delete a selected image
> docker image rm <image name>

```

## custom images

- image created to host a custom application
- create a file named Dockerfile with required instructions to build a new docker image
- instructions / commands
  - FROM
    - used to set the base image
    - every image must set the base image as first command
    - e.g. FROM httpd
  - COPY
    - used to copy file(s) from local machine to image
    - syntax: COPY <local file(s)> <image path>
    - e.g. COPY index.html /usr/local/apache2/htdocs/
  - EXPOSE
    - used to expose a port which is used by the application
    - e.g. EXPOSE 4000
  - WORKDIR
    - used to set a working directory
    - e.g. WORKDIR /src
  - RUN
    - used to execute a command while building the image
    - e.g. RUN npm install
  - CMD
    - used to execute a command while starting a container
    - only one CMD is allowed per image
    - must be the last command of Dockerfile
    - e.g. CMD node server.js

```bash

# build an image
> docker image build -t <image name>:<tag> <context>
> docker image build -t mywebsite:v1 .

```

## containers

- a container can run only one application at a time
- if the only application running inside the container stops for any reason the container also stops

```bash
# get the list of running containers
> docker container ls

# get the list of all containers
# state: created, running (Up), stopped (Exited)
> docker container ls -a

# create a container from an image
> docker container create <image name>

# start a container
> docker container start <container id or name>

# get the details of selected container
> docker container inspect <container id or name>

# stop a selected container
> docker container stop <container id or name>

# remove a selected (stopped) container
> docker container rm <container id or name>

# remove a running container
> docker container rm --force <container id or name>

# remove all (stopped or running) containers
# NOTE: execute this command on your own risk
> docker container rm --force $(docker container ls -aq)

# run a container in attached mode
# attached mode:
# - the container gets attached to the terminal from where it gets started
# - if the terminal stops, the container also stopped
# run = create + start
> docker container run <image name>

# run a container in detached mode
# -d: starts the container in detached mode (background)
> docker container run -d <image name>

# run a container in detached mode with a selected name
> docker container run -d --name <container name> <image name>
> docker container run -d --name myhttpd httpd

# run a container in detached mode with port forwarding
# - port forwarding is used to send a request to an application running inside the container
> docker container run -d --name <container name> -p <os port>:<container port> <image name>
> docker container run -d --name myhttpd -p 8081:80 httpd
> docker container run -d --name mynginx -p 8082:80 nginx

# run a container in detached mode with an environment variable
> docker container run -d --name <container name> -e <env var name>=<value> <image name>
> docker container run -d --name mysql -e MYSQL_ROOT_PASSWORD=root mysql

# run a container in detached mode with volume attached
> docker container run -d --name <container name> -v <volume name>:<mount point> <image name>
> docker container run -d --name mysql -p 3306:3306 -v mysql-volume:/var/lib/mysql -e MYSQL_ROOT_PASSWORD=root mysql

# execute a command inside container
# -i: interactive session
# -t: get the terminal if required
> docker container exec -it <container name or id> <command>
> docker container exec -it myhttpd date

> docker container exec -it myhttpd cat /usr/local/apache2/htdocs/index.html
> docker container exec -it mynginx cat /usr/share/nginx/html/index.html

# get a console/terminal from the container so that we can execute multiple commands inside container
# shell:
# - program used to interact with OS
# - interface given to the user to interact with OS
# - parser which parses commands from user and get them executed using OS
# - e.g. sh (shell), bash (bourne again shell), ksh, csh, zsh
> docker container exec -it <container name> <bash or sh>

# to know which is the default / current shell
> echo $SHELL

# get the logs generated inside container
> docker container logs <container name or id>

```

## volumes

```bash

# get the list of volumes
> docker volume ls

# create a volume
> docker volume create <volume name>
> docker volume create mysql-volume

# get details of selected volume
> docker volume inspect <volume name>
> docker volume inspect mysql-volume

# delete the unused (dangling) volumes
> docker volume prune

# delete selected volume
> docker volume rm <volume name>
> docker volume rm mysql-volume

```
