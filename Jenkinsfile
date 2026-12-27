pipeline {
    agent any

    stages {

        stage('Build') {
            steps {
                echo 'Starting Maven Build...'

                bat '"C:/DevTools/apache-maven-3.10.0/bin/mvn.cmd" clean package'
            }
        }

        stage('Application Test') {
            steps {
                echo 'Testing Java Application...'
            }
        }
    }
}