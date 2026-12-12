package dev.wavora.pipepipe.extractor.services.youtube.extractors;

import com.grack.nanojson.JsonObject;
import dev.wavora.pipepipe.extractor.exceptions.ParsingException;
import dev.wavora.pipepipe.extractor.localization.DateWrapper;
import dev.wavora.pipepipe.extractor.stream.StreamInfoItemExtractor;
import dev.wavora.pipepipe.extractor.stream.StreamType;
import dev.wavora.pipepipe.extractor.utils.Utils;

import javax.annotation.Nullable;

public class YoutubeShortsInfoItemExtractor implements StreamInfoItemExtractor {
    public JsonObject item;
    public YoutubeShortsInfoItemExtractor(JsonObject item) {
        this.item = item;
    }
    @Override
    public String getName() throws ParsingException {
        return item.getObject("overlayMetadata").getObject("primaryText").getString("content");
    }

    @Override
    public String getUrl() throws ParsingException {
        return "https://youtube.com" + item.getObject("onTap").getObject("innertubeCommand")
                .getObject("commandMetadata").getObject("webCommandMetadata").getString("url");
    }

    @Override
    public String getThumbnailUrl() throws ParsingException {
        if (item.has("thumbnail")) {
            return item.getObject("thumbnail").getArray("sources").getObject(0).getString("url");
        }
        return item.getObject("thumbnailViewModel")
                .getObject("thumbnailViewModel")
                .getObject("image")
                .getArray("sources")
                .getObject(0)
                .getString("url");
    }

    @Override
    public StreamType getStreamType() throws ParsingException {
        return StreamType.VIDEO_STREAM;
    }

    @Override
    public boolean isShortFormContent() throws ParsingException {
        return true;
    }

    @Override
    public long getDuration() throws ParsingException {
        return 0;
    }

    @Override
    public long getViewCount() throws ParsingException {
        try {
            return Utils.mixedNumberWordToLong(item.getObject("overlayMetadata").getObject("secondaryText").getString("content").split(" view")[0]);
        } catch (Exception e) {
            return -1;
        }
    }

    @Override
    public String getUploaderName() throws ParsingException {
        // The shorts lockup does not publish the channel name; extractors which know it from the
        // context they parse override this method with the real name.
        return "";
    }

    @Nullable
    @Override
    public String getTextualUploadDate() throws ParsingException {
        return null;
    }

    @Nullable
    @Override
    public DateWrapper getUploadDate() throws ParsingException {
        return null;
    }
}
