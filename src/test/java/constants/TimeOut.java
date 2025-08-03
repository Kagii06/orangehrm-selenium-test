package constants;

import java.time.Duration;

public enum TimeOut {
    LOAD_SECOND(Duration.ofSeconds(10)),
    CLICK_SECOND(Duration.ofSeconds(5)),
    POLLINGEVERY(Duration.ofSeconds(1)),
    DOWNLOAD(Duration.ofSeconds(15));
    private final Duration seconds;

    TimeOut(Duration seconds) {
        this.seconds = seconds;
    }

    public Duration getSeconds() {
        return seconds;
    }
}
