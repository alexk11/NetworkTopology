docker network create --driver bridge --subnet 172.18.0.0/24 --gateway 172.18.0.1 shakr_and_arm
docker system prune -a
docker run -d --name shakr --network shark_and_arm topology-app:v1.0
docker network ls
docker run -d --name shakr --network shakr_and_arm topology-app:v1.0
history
docker network rm shark_and_arm
docker run -d --name shakr --network shakr_and_arm --ip 172.18.0.1 topology-app:v1.0
docker stop shakr
docker rm shakr
docker run -d --name shakr --network shakr_and_arm --ip 172.18.0.1 topology-app:v1.0
docker run -d --name shakr --network shakr_and_arm --ip 172.18.0.2 topology-app:v1.0
docker run -d --name arm --network shakr_and_arm topology-app:v1.0
docker build -t topology-app:v1.1 .
docker run -d --name arm-1 --network shakr_and_arm topology-app:v1.1

# to get a response from other container run for example >curl 172.18.0.2:8091/node/hello  
