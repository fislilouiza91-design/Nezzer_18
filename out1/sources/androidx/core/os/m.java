package androidx.core.os;

import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.ActivityChooserView;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Locale[] f1855c = new Locale[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Locale f1856d = new Locale("en", "XA");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Locale f1857e = new Locale("ar", "XB");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Locale[] f1858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f1859b;

    @RequiresApi(JSONToken.SET)
    public static class a {
        @DoNotInline
        public static String a(Locale locale) {
            return locale.getScript();
        }
    }

    static {
        k.b("en-Latn");
    }

    public m(@NonNull Locale... localeArr) {
        if (localeArr.length == 0) {
            this.f1858a = f1855c;
            this.f1859b = CodeInputView.EMPTY_TEXT;
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < localeArr.length; i10++) {
            Locale locale = localeArr[i10];
            if (locale == null) {
                throw new NullPointerException(l.c(i10, "list[", "] is null"));
            }
            if (!hashSet.contains(locale)) {
                Locale locale2 = (Locale) locale.clone();
                arrayList.add(locale2);
                sb2.append(locale2.getLanguage());
                String country = locale2.getCountry();
                if (country != null && !country.isEmpty()) {
                    sb2.append('-');
                    sb2.append(locale2.getCountry());
                }
                if (i10 < localeArr.length - 1) {
                    sb2.append(',');
                }
                hashSet.add(locale2);
            }
        }
        this.f1858a = (Locale[]) arrayList.toArray(new Locale[0]);
        this.f1859b = sb2.toString();
    }

    @Override // androidx.core.os.n
    public final String a() {
        return this.f1859b;
    }

    @Override // androidx.core.os.n
    @Nullable
    public final Object b() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // androidx.core.os.n
    public final Locale c(@NonNull String[] strArr) {
        ?? Equals;
        List listAsList = Arrays.asList(strArr);
        Locale[] localeArr = this.f1858a;
        int i10 = 0;
        if (localeArr.length != 1) {
            if (localeArr.length == 0) {
                i10 = -1;
            } else {
                Iterator it = listAsList.iterator();
                int i11 = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
                while (it.hasNext()) {
                    Locale localeB = k.b((String) it.next());
                    int i12 = 0;
                    while (true) {
                        if (i12 >= localeArr.length) {
                            i12 = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
                            break;
                        }
                        Locale locale = localeArr[i12];
                        if (localeB.equals(locale)) {
                            Equals = 1;
                        } else if (localeB.getLanguage().equals(locale.getLanguage())) {
                            Locale locale2 = f1856d;
                            if (locale2.equals(localeB)) {
                                Equals = 0;
                            } else {
                                Locale locale3 = f1857e;
                                if (locale3.equals(localeB) || locale2.equals(locale) || locale3.equals(locale)) {
                                    Equals = 0;
                                } else {
                                    String strA = a.a(localeB);
                                    boolean zIsEmpty = strA.isEmpty();
                                    String str = CodeInputView.EMPTY_TEXT;
                                    if (zIsEmpty) {
                                        strA = CodeInputView.EMPTY_TEXT;
                                    }
                                    if (strA.isEmpty()) {
                                        String country = localeB.getCountry();
                                        if (country.isEmpty() || country.equals(locale.getCountry())) {
                                            Equals = 1;
                                        } else {
                                            Equals = 0;
                                        }
                                    } else {
                                        String strA2 = a.a(locale);
                                        if (!strA2.isEmpty()) {
                                            str = strA2;
                                        }
                                        Equals = strA.equals(str);
                                    }
                                }
                            }
                        } else {
                            Equals = 0;
                        }
                        if (Equals > 0) {
                            break;
                        }
                        i12++;
                    }
                    if (i12 != 0) {
                        if (i12 < i11) {
                            i11 = i12;
                        }
                    }
                }
                if (i11 != Integer.MAX_VALUE) {
                    i10 = i11;
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return localeArr[i10];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        Locale[] localeArr = ((m) obj).f1858a;
        Locale[] localeArr2 = this.f1858a;
        if (localeArr2.length != localeArr.length) {
            return false;
        }
        for (int i10 = 0; i10 < localeArr2.length; i10++) {
            if (!localeArr2[i10].equals(localeArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.core.os.n
    public final Locale get(int i10) {
        if (i10 < 0) {
            return null;
        }
        Locale[] localeArr = this.f1858a;
        if (i10 < localeArr.length) {
            return localeArr[i10];
        }
        return null;
    }

    public final int hashCode() {
        int iHashCode = 1;
        for (Locale locale : this.f1858a) {
            iHashCode = (iHashCode * 31) + locale.hashCode();
        }
        return iHashCode;
    }

    @Override // androidx.core.os.n
    public final boolean isEmpty() {
        return this.f1858a.length == 0;
    }

    @Override // androidx.core.os.n
    public final int size() {
        return this.f1858a.length;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        int i10 = 0;
        while (true) {
            Locale[] localeArr = this.f1858a;
            if (i10 >= localeArr.length) {
                sb2.append("]");
                return sb2.toString();
            }
            sb2.append(localeArr[i10]);
            if (i10 < localeArr.length - 1) {
                sb2.append(',');
            }
            i10++;
        }
    }
}
