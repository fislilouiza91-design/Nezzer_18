package androidx.recyclerview.widget;

import android.view.View;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a {
    public static StringBuilder a(int i12, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i12);
        sb2.append(str);
        return sb2;
    }

    public static void b(int i12, int i13, String str, String str2, HashMap map) {
        map.put(str, Integer.valueOf(i12));
        map.put(str2, Integer.valueOf(i13));
    }

    public static void c(View view, String str) {
        Nav.d(view.getContext()).z(str);
    }
}
