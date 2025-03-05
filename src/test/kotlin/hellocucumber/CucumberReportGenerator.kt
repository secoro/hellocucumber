package hellocucumber

import net.masterthought.cucumber.Configuration
import net.masterthought.cucumber.ReportBuilder
import java.io.File

object CucumberReportGenerator {
    @JvmStatic
    fun main(args: Array<String>) {
        val jsonReports = listOf("target/cucumber-reports/cucumber.json")
        val outputDirectory = File("target/cucumber-html-reports")

        val config = Configuration(outputDirectory, "My Cucumber Project")

        val reportBuilder = ReportBuilder(jsonReports, config)
        reportBuilder.generateReports()

        println("✅ Cucumber HTML Report generated at: ${outputDirectory.absolutePath}")
    }
}