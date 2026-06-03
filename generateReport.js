const report = require('multiple-cucumber-html-reporter');
require('dotenv').config();
const someVersion = process.env.SOME_VERSION ?? '1.0.0';

const stamp = new Date().toISOString().slice(0, 10);

report.generate({
    jsonDir: './target/cucumber-reports/',
    reportPath: `./reports/${stamp}`,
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
    pageFooter: '<div></div>',
    customData: {
        title: 'Metadata',
        data: [
            { label: 'Project', value: 'Cucumber Test Automation' },
            { label: 'Release', value: '1.0.0' },
            { label: 'Some Version', value: someVersion },
            { label: 'Execution Start Time', value: new Date().toLocaleString() },
            { label: 'Execution End Time', value: new Date().toLocaleString() }
        ]
    }
});
