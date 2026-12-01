package androidx.credentials;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d1 implements yu1.g {
    public static int a(int i12, int i13, String str) {
        return (str.hashCode() + i12) * i13;
    }

    public static StringBuilder b(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        StringBuilder sb3 = new StringBuilder(str2);
        sb3.append(str3);
        sb3.append(str4);
        return sb3;
    }

    public static LinkedHashMap c(String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(str, str2);
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ void d() {
        throw null;
    }

    @Override // yu1.g
    public void accept(Object obj) {
        d20.f.g((Throwable) obj);
    }
}
