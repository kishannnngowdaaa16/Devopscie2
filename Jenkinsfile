pipeline {
    agent any

    tools {
        jdk 'JDK17'
        maven 'Maven3'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Validate, Compile & Test') {
            steps {
                // Use 'sh' instead of 'bat' if Jenkins runs on Linux or macOS
                bat 'mvn clean verify'
            }
        }

        stage('SonarQube Analysis & Upload') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    bat 'mvn sonar:sonar -Dsonar.projectKey=Devopscie2 -Dsonar.projectName=Devopscie2'
                }
            }
        }
    }
}
