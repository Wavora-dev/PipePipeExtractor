package dev.wavora.pipepipe.extractor.feed;

import dev.wavora.pipepipe.extractor.ListExtractor;
import dev.wavora.pipepipe.extractor.StreamingService;
import dev.wavora.pipepipe.extractor.linkhandler.ListLinkHandler;
import dev.wavora.pipepipe.extractor.stream.StreamInfoItem;

/**
 * This class helps to extract items from lightweight feeds that the services may provide.
 * <p>
 * YouTube is an example of a service that has this alternative available.
 */
public abstract class FeedExtractor extends ListExtractor<StreamInfoItem> {
    public FeedExtractor(final StreamingService service, final ListLinkHandler listLinkHandler) {
        super(service, listLinkHandler);
    }
}
