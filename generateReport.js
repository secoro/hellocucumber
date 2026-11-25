import * as reportGenerator from 'multiple-cucumber-html-reporter';

// Hide Device & OS, Browsers and Top 10 Tags cards as they are not very useful
const customStyle = `
      div:has(> #device-os-chart),
      div:has(> #browser-chart),
      div:has(> #tag-distribution-chart) {
        display: none !important;
      }
    `;

const dashboardMetadata = {
    username: false,
    nodeVersion: false,
    reportVersion: "4.7.0", // multiple-cucumber-html-reporter version
    architecture: false,
    release: "3.8.0", // regressietest version
}

const options = {
    jsonDir: "./target/cucumber-reports",
    reportPath: "./report",
    reportName: "Regressietesten",
    logging: "info",
    pageFooter: "<div></div>", // Override default footer with empty div
    customStyle: customStyle,
    displayDuration: true,
    humanReadableDuration: true,
    durationInMS: true,
    dateFormat: "dd/MM/yyyy",
    timeFormat: "HH:mm:ss",
    displayChartPercentages: true,

    // Feature metadata
    // Left empty because we're not interested in default metadata
    customMetadata: true,
    metadata: [],

    // Dashboard metadata
    // Customize to only show relevant metadata
    customData: dashboardMetadata,
}

reportGenerator.generate(options);
