# End-to-End CI/CD Pipeline with Jenkins, Docker and AWS

## Project Overview

This project demonstrates a Java web application build and deployment workflow using DevOps tools.

The application is built using Maven, integrated with Jenkins for Continuous Integration, containerized using Docker, published to Docker Hub, and deployed on an AWS EC2 Ubuntu server.

## Architecture

```text
Developer
   |
   v
GitHub Repository
   |
   v
Jenkins (Local)
   |
   v
Maven Build
   |
   v
Java Application
   |
   v
Docker Image
   |
   v
Docker Hub
   |
   v
AWS EC2 (Ubuntu)
   |
   v
Docker Container
   |
   v
Web Application
```

## Technologies Used

- Java 21
- Maven
- Git and GitHub
- Jenkins
- Docker
- Docker Hub
- AWS EC2
- Ubuntu Linux

## Project Implementation

### 1. Java Application

- Developed a Java-based web application.
- Configured the application to run on port 8081.
- Tested the application locally.

### 2. Jenkins CI Pipeline

- Configured a Jenkins pipeline using a Jenkinsfile.
- Connected Jenkins with the GitHub repository.
- Executed Maven build and application verification.
- Successfully tested the Jenkins build.

### 3. Docker Containerization

- Created a Dockerfile for the Java application.
- Used Eclipse Temurin Java 21 runtime image.
- Built and ran the Docker container.
- Exposed application port 8081.

### 4. Docker Hub

- Tagged the Docker image.
- Pushed the image to Docker Hub.

**Docker Hub Image:**

`sanjaydevops2027/ci-cd-demo:v1`

[View Docker Hub Repository](https://hub.docker.com/r/sanjaydevops2027/ci-cd-demo)

### 5. AWS EC2 Deployment

- Created an Ubuntu EC2 instance.
- Installed Docker on the EC2 server.
- Pulled the Docker image from Docker Hub.
- Ran the Java application inside a Docker container.
- Verified application access through a web browser.

**Cost Management:** The EC2 instance was terminated after successful testing to avoid ongoing AWS charges.

## Screenshots

### Jenkins Build

![Jenkins Build Success](screenshot/01-Jenkins-Build-Success.png)

### Java Application

![Java Server Running](screenshot/Java-Server-Running.png)

![Java Web Application](screenshot/Java-Web-Application.png)

### Docker

![Docker Container Running](screenshot/Docker-Container-Running.png)

![Docker Hub Push](screenshot/Docker-Hub-Push.png)

### AWS EC2 Deployment

![EC2 Instance](screenshot/EC2-Instance.png)

![EC2 Security Group](screenshot/EC2-Security-Group.png)

![Application Testing](screenshot/Application-Testing.png)

![Live Application](screenshot/Live-Application.png)

## Key Learnings

- Understanding CI/CD pipeline concepts.
- Integrating GitHub with Jenkins.
- Building Java applications using Maven.
- Creating and running Docker containers.
- Publishing Docker images to Docker Hub.
- Deploying containerized applications on AWS EC2.
- Performing application testing and verification.
- Managing AWS resources to avoid unnecessary costs.

## Future Improvements

- Automate Docker image building and pushing through Jenkins.
- Automate AWS EC2 deployment through the Jenkins pipeline.
- Integrate Terraform for infrastructure provisioning.
- Implement automated application health checks.

## Author

**Sanjay Deshmukh**

GitHub: https://github.com/Msd1995