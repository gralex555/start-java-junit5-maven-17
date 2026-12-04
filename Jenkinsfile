pipeline {
    agent any

    tools {
        jdk 'JDK 27'
        maven 'Maven1'
    }

    options {
        skipDefaultCheckout(true)
    }

    stages {
        stage('Checkout') {
            steps {
                deleteDir()
                checkout scm
            }
        }

        stage('Maven build and tests') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mvn -B -ntp clean verify'
                    } else {
                        bat 'mvn -B -ntp clean verify'
                    }
                }
            }

            post {
                always {
                    script {
                        if (fileExists('target/allure-results')) {
                            allure(
                                commandline: 'Allure-2',
                                jdk: 'JDK 27',
                                reportBuildPolicy: 'ALWAYS',
                                results: [[path: 'target/allure-results']]
                            )
                        } else if (currentBuild.currentResult == 'SUCCESS') {
                            error('Maven завершился, но результаты Allure отсутствуют.')
                        } else {
                            echo 'Результаты Allure отсутствуют.'
                        }
                    }
                }
            }
        }
    }
}