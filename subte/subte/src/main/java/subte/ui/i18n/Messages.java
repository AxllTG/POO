package subte.ui.i18n;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;
import subte.config.CargaParametros;
import subte.domain.exception.RutaNoEncontradaException;

/** Textos de presentación compartidos por CLI y JavaFX, sin cambiar el Locale global. */
public final class Messages {
    private static final Locale LOCALE = new Locale.Builder()
            .setLanguage(CargaParametros.getProperty("app.language", "es").trim())
            .setRegion(CargaParametros.getProperty("app.country", "ES").trim())
            .build();
    private static final ResourceBundle BUNDLE = ResourceBundle.getBundle(
            "ui.i18n.labels", LOCALE, ResourceBundle.Control.getNoFallbackControl(
                    ResourceBundle.Control.FORMAT_PROPERTIES));

    private Messages() { }

    public static ResourceBundle bundle() {
        return BUNDLE;
    }

    public static String text(String key, Object... arguments) {
        return new MessageFormat(BUNDLE.getString(key), LOCALE).format(arguments);
    }

    /** Traducir la explicación visible; las excepciones técnicas conservan su causa original. */
    public static String queryError(Exception error) {
        return text(error instanceof RutaNoEncontradaException ? "error.route" : "error.query");
    }
}
