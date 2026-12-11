
pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    stages {

        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/kirubaw/StudentManagement-Maven-CI.git'
            }
        }

        stage('Check Java and Maven') {
            steps {
                sh '''
                    java -version
                    mvn -version
                    echo $JAVA_HOME
                '''
            }
        }

        stage('Clean') {
            steps {
                sh 'mvn clean'
            }
        }
        stage('Check Java Version') {
    steps {
        sh '''
            echo "Java Version:"
            java -version

            echo "Java Compiler:"
            javac -version

            echo "Maven Java Version:"
            mvn -version

            echo "JAVA_HOME:"
            echo $JAVA_HOME
        '''
    }
}

        stage('Compile') {
            steps {
                sh 'mvn compile'
            }
        }

        stage('Regression Testing') {
            steps {
                sh 'mvn test'
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package'
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true,
                  testResults: 'target/surefire-reports/*.xml'
        }

        success {
            echo 'Pipeline completed successfully!'
        }

        failure {
            echo 'Pipeline failed. Check the console output.'
        }
    }
}

