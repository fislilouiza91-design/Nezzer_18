package d20;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements yu1.g {
    public static String a(StringBuilder sb2, List list, char c12) {
        sb2.append(list);
        sb2.append(c12);
        return sb2.toString();
    }

    public static StringBuilder b(String str, String str2, String str3, String str4, boolean z12) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append((Object) str2);
        sb2.append(str3);
        sb2.append(z12);
        sb2.append(str4);
        return sb2;
    }

    @Override // yu1.g
    public void accept(Object obj) {
        f.i((String[]) obj);
    }
}
