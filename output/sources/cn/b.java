package cn;

import com.alibaba.taffy.core.util.i18n.LocaleInfo;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet f6824a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashSet f6825b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LocaleInfo f6826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LocaleInfo f6827d;

    static {
        new ThreadLocal();
        for (Locale locale : Locale.getAvailableLocales()) {
            f6824a.add(locale.getLanguage());
            f6825b.add(locale.getCountry());
        }
        LocaleInfo localeInfo = new LocaleInfo();
        f6826c = localeInfo;
        f6827d = localeInfo;
    }
}
