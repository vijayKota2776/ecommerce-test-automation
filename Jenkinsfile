pipeline {
    agent any

    parameters {
        string(name: 'BASE_URL', defaultValue: 'https://demo.nopcommerce.com/', description: 'Target nopCommerce URL')
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Browser for Selenium tests')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run Selenium tests in headless mode')
        booleanParam(name: 'RUN_PERFORMANCE_TESTS', defaultValue: false, description: 'Run JMeter performance tests (enable only against an authorized environment)')
        string(name: 'JMETER_PROTOCOL', defaultValue: 'http', description: 'Target protocol for JMeter')
        string(name: 'JMETER_HOST', defaultValue: 'localhost', description: 'Authorized target host for JMeter')
        string(name: 'JMETER_PORT', defaultValue: '8080', description: 'Target port for JMeter')
    }

    tools {
        maven 'Maven'
        jdk 'JDK17'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                dir('selenium-automation') {
                    sh 'mvn clean test-compile'
                }
            }
        }

        stage('Selenium Tests') {
            steps {
                dir('selenium-automation') {
                    sh "mvn test -Dbase.url=${params.BASE_URL} -Dbrowser=${params.BROWSER} -Dheadless=${params.HEADLESS}"
                }
            }
        }

        stage('Cypress Tests') {
            steps {
                dir('cypress-automation') {
                    sh 'npm ci'
                    sh "unset ELECTRON_RUN_AS_NODE && npx cypress run --config baseUrl=${params.BASE_URL}"
                }
            }
        }

        stage('Performance Tests') {
            when {
                expression { return params.RUN_PERFORMANCE_TESTS }
            }
            steps {
                sh """
                    rm -rf performance-testing/reports/normal-load-html performance-testing/reports/moderate-load-html performance-testing/reports/stress-test-html
                    rm -f performance-testing/reports/*.jtl
                    jmeter -n -t performance-testing/test-plans/normal-load.jmx \
                        -Jprotocol=${params.JMETER_PROTOCOL} -Jhost=${params.JMETER_HOST} -Jport=${params.JMETER_PORT} \
                        -l performance-testing/reports/normal-load-results.jtl \
                        -e -o performance-testing/reports/normal-load-html
                    jmeter -n -t performance-testing/test-plans/moderate-load.jmx \
                        -Jprotocol=${params.JMETER_PROTOCOL} -Jhost=${params.JMETER_HOST} -Jport=${params.JMETER_PORT} \
                        -l performance-testing/reports/moderate-load-results.jtl \
                        -e -o performance-testing/reports/moderate-load-html
                    jmeter -n -t performance-testing/test-plans/stress-test.jmx \
                        -Jprotocol=${params.JMETER_PROTOCOL} -Jhost=${params.JMETER_HOST} -Jport=${params.JMETER_PORT} \
                        -l performance-testing/reports/stress-test-results.jtl \
                        -e -o performance-testing/reports/stress-test-html
                """
            }
        }

        stage('Reporting') {
            steps {
                junit allowEmptyResults: true, testResults: 'selenium-automation/target/surefire-reports/junitreports/*.xml'
                echo 'Extent Reports and JMeter HTML dashboards generated under selenium-automation/reports/ and performance-testing/reports/.'
            }
        }

        stage('Artifacts') {
            steps {
                archiveArtifacts artifacts: 'selenium-automation/reports/**, selenium-automation/logs/**, selenium-automation/screenshots/**, performance-testing/reports/**', allowEmptyArchive: true
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'selenium-automation/reports/**, selenium-automation/logs/**, selenium-automation/screenshots/**, cypress-automation/cypress/screenshots/**', allowEmptyArchive: true
        }
    }
}
