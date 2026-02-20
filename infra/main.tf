terraform {
  required_version = ">= 1.0.0" # Ensure that the Terraform version is 1.0.0 or higher

  required_providers {
    google = {
      source  = "hashicorp/google"
      version = "5.34.0"
    }
  }
}

provider "google" {
  project = "project-e57da243-04ae-4eb7-b6f"  #ID-Project MANDATORY
  region = "us-east-1" # Set the AWS region to US East (N. Virginia)
}

variable "my_public_ip" {
  description = "direccion ip publica para acceso externo"
  type = string
  default = "0.0.0.0/0"
}

resource "google_sql_database_instance" "default" {
  name = "mi-instancia-minima"
  region = "us-central1"
  database_version = "POSTGRES_15"

  deletion_protection = false

  settings {
    tier = "db-f1-micro"

    ip_configuration {
      ipv4_enabled = true

      authorized_networks {
        name  = "my_ip_home"
        value = var.my_public_ip
      }
    }
    #Almacenamiento minimo 10 GB
    disk_size = 10
    disk_type = "PD_SSD"
  }
}

#base de datos

resource "google_sql_database" "database" {
  instance = google_sql_database_instance.default.name
  name     = "mitocodedb26"
}

resource "google_sql_user" "users" {
  instance = google_sql_database_instance.default.name
  name     = "mitocodequarkusdbuser"
  password = "Java360445"
}

resource "google_artifact_registry_repository" "my-repo" {
  location = "us-central1"
  repository_id = "quarkus-mitocode-repo"
  description = "Repositorio para mis imagenes quarkus"
  format        = "DOCKER"

  cleanup_policy_dry_run = false
}

output "db_public_ip" {
  value = google_sql_database_instance.default.public_ip_address
  description = "Usa esta IP en DBeaver"
}

output "registry_url" {
  value = "us-central1-docker.pkg.dev/project-e57da243-04ae-4eb7-b6f/quarkus-mitocode-repo"
}