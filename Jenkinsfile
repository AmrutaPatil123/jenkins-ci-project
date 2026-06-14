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
                sh 'mvn clean compile -DskipTests'
            }
        }

        stage('Run Selenium Tests') {
            steps {
                echo '===== Running Selenium Tests ====='
                sh 'mvn test'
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
                        sh 'mvn test -Dtest=LoginTest#testValidLogin || true'
                    }
                }
                stage('Invalid Login') {
                    steps {
                        sh 'mvn test -Dtest=LoginTest#testInvalidLogin || true'
                    }
                }
                stage('Empty Fields') {
                    steps {
                        sh 'mvn test -Dtest=LoginTest#testEmptyFieldsLogin || true'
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