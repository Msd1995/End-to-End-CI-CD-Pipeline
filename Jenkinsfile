pipeline {
    agent any

    environment {
        JAVA_HOME = 'C:\\Users\\User\\AppData\\Local\\Programs\\Eclipse Adoptium\\jdk-21.0.12.101-hotspot'
        PATH = "${JAVA_HOME}\\bin;${env.PATH}"
    }

    stages {

        stage('Check Java') {
            steps {
                bat 'java -version'
                bat '"C:\\DevTools\\apache-maven-3.10.0\\bin\\mvn.cmd" -version'
            }
        }

        stage('Build') {
            steps {
                echo 'Starting Maven Build...'
                bat '"C:\\DevTools\\apache-maven-3.10.0\\bin\\mvn.cmd" clean package'
            }
        }

        stage('Application Test') {
            steps {
                echo 'Testing Java Application...'
                bat 'java -cp target\\ci-cd-demo-1.0.jar com.devops.App'
            }
        }
    }
}