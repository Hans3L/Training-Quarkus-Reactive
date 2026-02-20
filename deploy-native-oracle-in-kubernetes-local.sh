#!/bin/bash

# 1. Variables de configuración
APP_NAME="api-shipment-platform-native-mandrel"
IMAGE_NAME="mitocode/api-shipment-platform-native-mandrel"
TAG="latest"
DOCKERFILE="docker/Dockerfile.native-mandrel"
DEPLOYMENT="k8s/deployment-app-k8s.yaml"

# --- NUEVA VARIABLE ---
URL_DATABASE="postgresql://mitocodedb26-postgres-service.database.svc.cluster.local:5432/mitocodedb26"

# --- IMPORTANTE: EXPORTAR VARIABLES ---
# Sin 'export', el comando envsubst NO verá las variables
export APP_NAME
export IMAGE_NAME
export TAG
export URL_DATABASE

# Colores
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m'

# 2. Construir la nueva imagen (entorno local)
echo -e "${GREEN}1. Construyendo imagen Docker...${NC}"
docker build -f $DOCKERFILE -t $IMAGE_NAME:$TAG .

# Verificamos si el build falló
if [ $? -ne 0 ]; then
    echo -e "${RED}Error: Docker build falló.${NC}"
    exit 1
fi

echo -e "${GREEN}--- Iniciando Despliegue en Docker Desktop Kubernetes ---${NC}"

# 3. Limpieza (Opcional)
# No hace falta "minikube image load", la imagen ya está en el motor de Docker Desktop
echo -e "${YELLOW} Aplicando configuraciones...${NC}"

# 4. Aplicar cambios en Kubernetes usando envsubst
# Esto inyecta las variables de entorno en tu archivo YAML
# envsubst reemplazará $URL_DATABASE y otras variables en el YAML antes de aplicar
envsubst < $DEPLOYMENT | kubectl apply -f -

# 6. Forzar reinicio para que tome la nueva imagen (Por seguridad)
echo -e "${GREEN} Reiniciando pods para actualizar imagen...${NC}"
kubectl rollout restart deployment $APP_NAME

echo -e "${GREEN}--- ¡Despliegue completado! ---${NC}"
kubectl get pods