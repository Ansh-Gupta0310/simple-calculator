pipeline {
    agent any

    environment {
        // Must match the ID you created in Jenkins credentials
        DOCKER_CRED_ID = 'dockerhub-creds' 
        DOCKER_IMAGE = 'your-dockerhub-username/simple-calculator-java'
    }

    tools {
        // Tells Jenkins to use the Maven version we configured in "Global Tool Configuration"
        // If you haven't named it "Maven3" in Jenkins, remove this 'tools' block and ensure 'mvn' is in PATH.
        maven 'Maven3' 
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Checking out code...'
                checkout scm
            }
        }
        
        stage('Build') {
            steps {
                echo 'Building...'
                // Clean previous builds and package the jar
                bat 'mvn clean package -DskipTests' 
            }
        }

        stage('Test') {
            steps {
                echo 'Testing...'
                // Run the JUnit tests
                bat 'mvn test'
            }
        }

        stage('Build Docker Image') {
            steps {
                echo 'Building Docker Image...'
                script {
                    // This command uses the Dockerfile to build the image
                    bat "docker build -t %DOCKER_IMAGE%:%BUILD_NUMBER% ."
                }
            }
        }

        stage('Push to DockerHub') {
            steps {
                echo 'Pushing to DockerHub...'
                script {
                    docker.withRegistry('', DOCKER_CRED_ID) {
                        bat "docker push %DOCKER_IMAGE%:%BUILD_NUMBER%"
                    }
                }
            }
        }
    }
}