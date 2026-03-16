# Kubernetes

## minikube

### installation

```bash

# install minikube on macOS with Arm64
> curl -LO https://github.com/kubernetes/minikube/releases/latest/download/minikube-darwin-arm64
> sudo install minikube-darwin-arm64 /usr/local/bin/minikube

# install minikube on macOS with x64
> curl -LO https://github.com/kubernetes/minikube/releases/latest/download/minikube-darwin-amd64
> sudo install minikube-darwin-amd64 /usr/local/bin/minikube

# install minikube on windows
> choco install minikube

# install minikube on Linux (Ubuntu)
> curl -LO https://github.com/kubernetes/minikube/releases/latest/download/minikube-linux-amd64
> sudo install minikube-linux-amd64 /usr/local/bin/minikube && rm minikube-linux-amd64

```

### configuration of minikube cluster

```bash

# check the status of minikube
> minikube status

# start the cluster
# note: it takes time to download all the components
> minikube start

# stop the cluster
> minikube stop

# copy the following line in ~/.bashrc
# and either close the terminal and start again
> alias kubectl="minikube kubectl --"

# or reload the cache
> source ~/.bashrc

# start the minikube dashboard
> minikube dashboard

# ssh to the minikube node
# note: this command will give you the access to the virtual machine which is running the minikube cluster
> minikube ssh

# expose a service
> minikube service <service name>

```

## similar docker commands for k8s commands

```bash

# get the list of objects
> docker <object> ls
> kubectl get <object type>

# get details of selected object
> docker <object> inspect <object id or name>
> kubectl describe <object type> <object name>

# delete selected object
> docker <object> rm <object id or name>
> kubectl delete <object type> <object name>

```

## pod

```bash

# get the list of pods
> kubectl get pods
> kubectl get pod
> kubectl get po

# get the list of pods with more options
> kubectl get pods -o wide

# create a pod using yaml file
> kubectl create -f <yaml filename>

# get the details of selected pod
> kubectl describe pod <pod name>

# delete the pod
> kubectl delete pod <pod name>

```

## replica set

```bash

# get list of replica sets
> kubectl get replicasets
> kubectl get rs

# to get the list of all object continuously
> watch -n 1 kubectl get all

```

## service

```bash

# get the list of services
> kubectl get service

# create a new service
> kubectl create -f <service yaml file name>

# delete a service
> kubectl delete service <service name>

# expose a service from minikube vm
> minikube service <service name>

```
