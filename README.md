Start everything

docker compose up -d

2 images we should have :

    postgres 

    notification-service

# Stop containers

docker compose stop

# Stop and remove containers

docker compose down

# Rebuild and start

docker compose up -d --build

# Display container status

docker compose ps

# Follow logs

docker compose logs -f

