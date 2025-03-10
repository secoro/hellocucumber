const report = require('multiple-cucumber-html-reporter');

report.generate({
    jsonDir: './target/cucumber-reports/',
    reportPath: './reports/',
    metadata: {
        browser: {
            name: 'chrome',
            version: '100'
        },
        device: 'Local test machine',
        platform: {
            name: 'Windows',
            version: '10'
        }
    },
    customData: {
        title: 'Metadata',
        data: [
            { label: 'Project', value: 'Cucumber Test Automation' },
            { label: 'Release', value: '1.0.0' },
            { label: 'Execution Start Time', value: new Date().toLocaleString() },
            { label: 'Execution End Time', value: new Date().toLocaleString() }
        ]
    }
});