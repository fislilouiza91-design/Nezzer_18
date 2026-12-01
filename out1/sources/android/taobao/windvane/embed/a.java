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
    public static int a(int i10, int i11, int i12, int i13) {
        return zzki.zzx(i10) + i11 + i12 + i13;
    }

    public static int b(int i10, int i11, List list) {
        return (list.hashCode() + i10) * i11;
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
