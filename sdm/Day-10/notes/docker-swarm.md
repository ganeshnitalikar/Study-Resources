# docker swarm

- a cluster of nodes (machines) having docker installed
- used to run an application with horizontal scaling
- a node can play one of the following roles
  - manager
    - has brain or apis
    - controls the entire cluster and workers (swarm)
  - worker
    - has more power
    - runs the container
- types
  - single node cluster
    - one machine playing the role of manager
    - the manager will control the cluster as well as run the containers
    - generally used while developing or testing the application
  - multi node cluster
    - multiple nodes playing worker and manager roles
    - preferred in production or pre-production environment
    - single manager cluster
      - used pre-prod env
    - multi manage cluster
      - used in prod env
      - also referred as HA cluster
      - only one manage is considered to be a leader
      - the leader's decision is final
      - if leader dies, an election gets conducted and one who gets more votes will be declared as a new leader
      - the algorithm which does this election is called as Raft census algorithm

## swarm

```bash

# check if your machine is part of a swarm
> docker system info
> docker system info | grep Swarm

# initialize a swarm
> docker swarm init

# initialize a swarm using ip address
> docker swarm init --advertise-addr <ip address>

# stop the swarm
> docker swarm leave --force

```

## nodes

```bash

# get list of nodes
> docker node ls

```

## service

```bash

# get list of services
> docker service ls

# create a service to run httpd
> docker service create --name httpd httpd

# create a service to run httpd with port forwarding
> docker service create --name httpd -p 8081:80 httpd


# get the list of containers manged by service
> docker service ps <service name>

# scale a service
> docker service scale <service name>=<replica count>

# delete a service
> docker service rm <service name>

```
