package dev.wavora.pipepipe.extractor.services.youtube.sabr.exception;

import dev.wavora.pipepipe.extractor.exceptions.ExtractionException;

public class SabrProtocolException extends ExtractionException {
    public SabrProtocolException(final String message) {
        super(message);
    }

    public SabrProtocolException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
