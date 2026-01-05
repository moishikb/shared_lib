def call(Map config = [:]) {
    pipeline {
        agent any
        stages {
            stage('Detect and Build') {
                steps {
                    script {
                        if (fileExists('requirements.txt')) {
                            echo "Detected Python - Running build..."
                            // Python build logic
                        } else if (fileExists('package.json')) {
                            echo "Detected NodeJS - Running build..."
                            // Node build logic
                        }
                    }
                }
            }
            stage('Containerize') {
                steps {
                    sh "docker build -t my-app:${env.BUILD_ID} ."
                }
            }
            stage('Security Scan (Trivy)') {
                steps {
                    // This is the "Shift Left" requirement
                    sh "trivy image --exit-code 1 --severity HIGH,CRITICAL my-app:${env.BUILD_ID}"
                }
            }
        }
    }
}