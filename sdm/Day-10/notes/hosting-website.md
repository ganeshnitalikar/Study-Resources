# hosting a website

## apache installation and configuration

```bash

# update the apt repositories
> sudo apt-get update

# install apache web server
> sudo apt-get install apache2

# check the status of apache2
> sudo systemctl status apache2

# start/restart the apache2 service
> sudo systemctl start apache2

# stop the apache2 service
> sudo systemctl stop apache2

# enable the service to start at the time of booting
> sudo systemctl enable apache2

```

## host a website

```bash

# apache uses /var/www/html as htdocs directory on ubuntu

# copy website contents to the apache htdocs directory
> sudo cp *.html /var/www/html

# check the ip address of the machine
# windows
> ipconfig

# linux
> ifconfig
> ip address show
> ip a

# macOS
> ifconfig

```
