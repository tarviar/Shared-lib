def call() {
    node('built-in') {
        checkout scm

        def nodeHome = tool name: 'node26', type: 'nodejs'

        withEnv(["PATH+NODE=${nodeHome}/bin"]) {
            stage('Install') {
                sh 'npm ci'
            }

            stage('Build') {
                sh 'npm run build'
            }

            stage('Test') {
                sh 'npm test'
                junit testResults: 'test-results.xml', allowEmptyResults: false
            }
        }
    }
}
