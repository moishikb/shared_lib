def call(Map config = [:]) {
    script {
        if (fileExists('requirements.txt')) {
            echo "Detected Python - Running build..."
            // Python build logic
        } else if (fileExists('package.json')) {
            echo "Detected NodeJS - Running build..."
            // Node build logic
        } else {
            echo "No build logic detected."
        }
    }
}