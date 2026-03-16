# Jenkins

## installation

### docker

```bash

# docker
> docker image pull jenkins/jenkins:lts-jdk17
> docker container run -d --name jenkins -p 8080:8080 jenkins/jenkins:lts-jdk17

```

### linux (ubuntu)

```bash
# install Java 21
> sudo apt update
> sudo apt install fontconfig openjdk-21-jre
> java -version

# download the Jenkins repo key
> sudo wget -O /etc/apt/keyrings/jenkins-keyring.asc \
  https://pkg.jenkins.io/debian-stable/jenkins.io-2023.key

# add the apt repository for Jenkins
> echo "deb [signed-by=/etc/apt/keyrings/jenkins-keyring.asc]" \
  https://pkg.jenkins.io/debian-stable binary/ | sudo tee \
  /etc/apt/sources.list.d/jenkins.list > /dev/null

# update apt repo list and install Jenkins
> sudo apt update
> sudo apt install jenkins

```

### macOS

```bash

# install jenkins
> brew install jenkins-lts

# start the service
> brew services start jenkins-lts

# restart the service
> brew services restart jenkins-lts

# Update the Jenkins version
> brew upgrade jenkins-lts

```

## configuration

```bash

# check the jenkins service status
> sudo systemctl status jenkins

# start the jenkins service
> sudo systemctl start jenkins

# start the jenkins service automatically
> sudo systemctl enable jenkins

# once the service starts
# visit http://localhost:8080

```

## create docker access token

- login to the docker hub
- create access token
  - account settings -> personal access tokens
- create a new token with
  - Read, Write, Delete permissions

## steps to deploy a containerized application

- create a git repository and connect to the remote shared repository (GitHub)
- add the required feature
- commit the code and push the changes
- create a docker image
  - docker image build -t <docker hub account name>/<image name> .
  - docker image build -t amitksunbeam/dac-jenkins-demo .
- login to the docker hub
  - echo <docker hub access token> | docker login -u <docker hub account name> --password-stdin
  - echo dckr_pat_A3RPcQudWBJORnsSJ6iDEjK9ODw | docker login -u amitksunbeam --password-stdin
- push the image to docker hub
  - docker image push <image name>
  - docker image push amitksunbeam/dac-jenkins-demo
- create docker service to run the application in swarm
  - docker service create --name jenkins-demo -p 8081:80 amitksunbeam/dac-jenkins-demo

## jenkins shell commands

```bash

# update environment variable PATH
export PATH=$PATH:/usr/local/bin

# remove the existing service
/usr/local/bin/docker service rm jenkins-demo

# build the image
/usr/local/bin/docker image build -t amitksunbeam/dac-jenkins-demo .

# login with docker
echo dckr_pat_A3RPcQudWBJORnsSJ6iDEjK9ODw | /usr/local/bin/docker login -u amitksunbeam --password-stdin

# push the image to the docker hub
/usr/local/bin/docker image push amitksunbeam/dac-jenkins-demo

# restart the service
/usr/local/bin/docker service create --name jenkins-demo -p 8081:80 amitksunbeam/dac-jenkins-demo

```
