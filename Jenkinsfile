pipeline {
    agent any

    tools {
        maven 'Maven'
        jdk 'JDK11'
    }

    stages {

        stage('Checkout') {
            steps {
                echo '===== Checking out source code ====='
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo '===== Building project ====='
                bat 'mvn clean compile -DskipTests'
            }
        }

        stage('Run Selenium Tests') {
            steps {
                echo '===== Running Selenium Tests ====='
                bat 'mvn test'
            }
            post {
                always {
                    junit testResults: 'target/surefire-reports/*.xml',
                          allowEmptyResults: true
                }
                success { echo '✅ All tests passed!' }
                failure { echo '❌ Some tests failed!' }
            }
        }

        stage('Archive Reports') {
            steps {
                archiveArtifacts artifacts: 'target/surefire-reports/**/*',
                                 allowEmptyArchive: true
            }
        }

        stage('Parallel Tests - BONUS') {
            parallel {
                stage('Valid Login') {
                    steps {
                        bat 'mvn test -Dtest=LoginTest#testValidLogin || exit 0'
                    }
                }
                stage('Invalid Login') {
                    steps {
                        bat 'mvn test -Dtest=LoginTest#testInvalidLogin || exit 0'
                    }
                }
                stage('Empty Fields') {
                    steps {
                        bat 'mvn test -Dtest=LoginTest#testEmptyFieldsLogin || exit 0'
                    }
                }
            }
        }
    }

    post {
        always {
            echo "Build: ${env.BUILD_NUMBER} | Status: ${currentBuild.currentResult}"
        }
        success {
            echo '✅ Pipeline PASSED!'
        }
        failure {
            echo '❌ Pipeline FAILED!'
        }
        cleanup {
            cleanWs()
        }
    }
}