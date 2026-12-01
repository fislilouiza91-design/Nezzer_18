package cn;

import com.alibaba.taffy.core.util.i18n.LocaleInfo;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    public static final HashSet a = new HashSet();
    public static final HashSet b = new HashSet();
    public static final LocaleInfo c;
    public static final LocaleInfo d;

    static {
        new ThreadLocal();
        for (Locale locale : Locale.getAvailableLocales()) {
            a.add(locale.getLanguage());
            b.add(locale.getCountry());
        }
        LocaleInfo localeInfo = new LocaleInfo();
        c = localeInfo;
        d = localeInfo;
    }
}
