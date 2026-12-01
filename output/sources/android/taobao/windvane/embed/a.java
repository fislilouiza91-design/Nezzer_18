package android.taobao.windvane.embed;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.aliexpress.module.addon.anc.biz.ui.AddOnPopupActivity;
import com.google.android.gms.internal.measurement.zzki;
import java.util.List;
import u.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements g0 {
    public static int a(int i12, int i13, int i14, int i15) {
        return zzki.zzx(i12) + i13 + i14 + i15;
    }

    public static int b(int i12, int i13, List list) {
        return (list.hashCode() + i12) * i13;
    }

    public static String c(String str, String str2) {
        return str + str2;
    }

    public static /* synthetic */ boolean d(h hVar) {
        return hVar != null;
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return AddOnPopupActivity.o(view, windowInsetsCompat);
    }
}
