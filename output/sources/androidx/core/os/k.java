package androidx.core.os;

import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.taobao.ju.track.param.BaseParamBuilder;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f2380b = a(new Locale[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f2381a;

    @RequiresApi(21)
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Locale[] f2382a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        @DoNotInline
        public static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }

        @DoNotInline
        public static boolean b(@NonNull Locale locale, @NonNull Locale locale2) {
            if (locale.equals(locale2)) {
                return true;
            }
            if (locale.getLanguage().equals(locale2.getLanguage())) {
                Locale[] localeArr = f2382a;
                for (Locale locale3 : localeArr) {
                    if (locale3.equals(locale)) {
                        return false;
                    }
                }
                for (Locale locale4 : localeArr) {
                    if (locale4.equals(locale2)) {
                        return false;
                    }
                }
                String strA = u1.c.a(locale);
                if (!strA.isEmpty()) {
                    return strA.equals(u1.c.a(locale2));
                }
                String country = locale.getCountry();
                if (country.isEmpty() || country.equals(locale2.getCountry())) {
                    return true;
                }
            }
            return false;
        }
    }

    @RequiresApi(24)
    public static class b {
        @DoNotInline
        public static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        @DoNotInline
        public static LocaleList b() {
            return LocaleList.getAdjustedDefault();
        }

        @DoNotInline
        public static LocaleList c() {
            return LocaleList.getDefault();
        }
    }

    public k(n nVar) {
        this.f2381a = nVar;
    }

    @NonNull
    public static k a(@NonNull Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? d(b.a(localeArr)) : new k(new m(localeArr));
    }

    public static Locale b(String str) {
        if (str.contains("-")) {
            String[] strArrSplit = str.split("-", -1);
            if (strArrSplit.length > 2) {
                return new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
            }
            if (strArrSplit.length > 1) {
                return new Locale(strArrSplit[0], strArrSplit[1]);
            }
            if (strArrSplit.length == 1) {
                return new Locale(strArrSplit[0]);
            }
        } else {
            if (!str.contains(BaseParamBuilder.DIVIDER)) {
                return new Locale(str);
            }
            String[] strArrSplit2 = str.split(BaseParamBuilder.DIVIDER, -1);
            if (strArrSplit2.length > 2) {
                return new Locale(strArrSplit2[0], strArrSplit2[1], strArrSplit2[2]);
            }
            if (strArrSplit2.length > 1) {
                return new Locale(strArrSplit2[0], strArrSplit2[1]);
            }
            if (strArrSplit2.length == 1) {
                return new Locale(strArrSplit2[0]);
            }
        }
        throw new IllegalArgumentException(android.taobao.windvane.extra.uc.i.b("Can not parse language tag: [", str, "]"));
    }

    @NonNull
    public static k c(@Nullable String str) {
        if (str == null || str.isEmpty()) {
            return f2380b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i12 = 0; i12 < length; i12++) {
            localeArr[i12] = a.a(strArrSplit[i12]);
        }
        return a(localeArr);
    }

    @NonNull
    @RequiresApi(24)
    public static k d(@NonNull LocaleList localeList) {
        return new k(new u(localeList));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f2381a.equals(((k) obj).f2381a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2381a.hashCode();
    }

    @NonNull
    public final String toString() {
        return this.f2381a.toString();
    }
}
