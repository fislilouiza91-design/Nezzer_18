package androidx.appcompat.app;

import android.os.LocaleList;
import androidx.annotation.RequiresApi;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(24)
final class LocaleOverlayHelper {
    private LocaleOverlayHelper() {
    }

    private static androidx.core.os.k combineLocales(androidx.core.os.k kVar, androidx.core.os.k kVar2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i12 = 0; i12 < kVar2.f2381a.size() + kVar.f2381a.size(); i12++) {
            androidx.core.os.n nVar = kVar.f2381a;
            Locale locale = i12 < nVar.size() ? nVar.get(i12) : kVar2.f2381a.get(i12 - nVar.size());
            if (locale != null) {
                linkedHashSet.add(locale);
            }
        }
        return androidx.core.os.k.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    public static androidx.core.os.k combineLocalesIfOverlayExists(LocaleList localeList, LocaleList localeList2) {
        return (localeList == null || localeList.isEmpty()) ? androidx.core.os.k.f2380b : combineLocales(androidx.core.os.k.d(localeList), androidx.core.os.k.d(localeList2));
    }

    public static androidx.core.os.k combineLocalesIfOverlayExists(androidx.core.os.k kVar, androidx.core.os.k kVar2) {
        if (kVar != null && !kVar.f2381a.isEmpty()) {
            return combineLocales(kVar, kVar2);
        }
        return androidx.core.os.k.f2380b;
    }
}
