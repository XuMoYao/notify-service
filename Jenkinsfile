@Library('my-shared-lib') _

standardPipeline(
        appName: 'notify-service',
        hostPort: '8091',
        appPort: '8091',
        nacosIp: '192.168.31.58',
        envFile: '/data/config/notify-service/.env',
        appModule: 'notify-application',
        installModules: 'notify-api'
        // installModules: 'notify-api,notify-client'
)