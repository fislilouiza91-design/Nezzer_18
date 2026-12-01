package d20;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements yu1.g {
    public static String a(StringBuilder sb, List list, char c) {
        sb.append(list);
        sb.append(c);
        return sb.toString();
    }

    public static StringBuilder b(String str, String str2, String str3, String str4, boolean z) {
        StringBuilder sb = new StringBuilder(str);
        sb.append((Object) str2);
        sb.append(str3);
        sb.append(z);
        sb.append(str4);
        return sb;
    }

    public void accept(Object obj) {
        f.i((String[]) obj);
    }
}
