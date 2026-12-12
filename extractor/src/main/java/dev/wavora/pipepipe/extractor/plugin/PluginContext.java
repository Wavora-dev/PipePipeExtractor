package dev.wavora.pipepipe.extractor.plugin;

import javax.annotation.Nonnull;

/**
 * Host facilities exposed to a plugin. Network access goes through
 * {@link dev.wavora.pipepipe.extractor.NewPipe#getDownloader()} as for built-in services.
 */
public interface PluginContext {

    /**
     * @return the plugin id declared in {@code plugin.json}
     */
    @Nonnull
    String getPluginId();

    /**
     * @return key-value storage private to this plugin. Values of the settings declared in
     * {@code plugin.json} are stored here under their {@code key}.
     */
    @Nonnull
    PluginPreferences getPreferences();
}
