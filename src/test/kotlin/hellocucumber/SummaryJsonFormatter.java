package hellocucumber;

import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.Map;

public class SummaryJsonFormatter implements ConcurrentEventListener {

    private final File outputFile;
    private int passed = 0;
    private int failed = 0;

    public SummaryJsonFormatter(File outputFile) {
        this.outputFile = outputFile;
    }

    @Override
    public void setEventPublisher(EventPublisher publisher) {
        publisher.registerHandlerFor(TestCaseFinished.class, this::onTestCaseFinished);
        publisher.registerHandlerFor(TestRunFinished.class, this::onTestRunFinished);
    }

    private void onTestCaseFinished(TestCaseFinished event) {
        if (event.getResult().getStatus() == Status.PASSED) {
            passed++;
        } else {
            failed++;
        }
    }

    private void onTestRunFinished(TestRunFinished event) {
        int total = passed + failed;
        double percentage = total > 0 ? (passed * 100.0 / total) : 0;

        Map<String, Object> summary = Map.of(
                "total", total,
                "passed", passed,
                "failed", failed,
                "percentage_passed", String.format("%.1f%%", percentage)
        );

        try {
            outputFile.getParentFile().mkdirs();
            new ObjectMapper().writerWithDefaultPrettyPrinter().writeValue(outputFile, summary);
        } catch (Exception e) {
            throw new RuntimeException("Failed to write summary JSON", e);
        }
    }
}
