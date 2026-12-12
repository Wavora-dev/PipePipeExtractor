package dev.wavora.pipepipe.extractor;

import dev.wavora.pipepipe.extractor.exceptions.WebViewUnavailableException;

public interface WebViewAvailabilityChecker {
    void checkWebViewAvailable() throws WebViewUnavailableException;
}
