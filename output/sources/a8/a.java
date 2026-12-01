package a8;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.aliexpress.module.addon.anc.biz.ui.AddOnActivity;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f285a;

    public static String a(String str, Exception exc) {
        return str + exc;
    }

    public static String b(StringBuilder sb2, boolean z12, StringBuilder sb3) {
        sb2.append(z12);
        sb3.append(sb2.toString());
        return sb3.toString();
    }

    public static String c(AtomicInteger atomicInteger, StringBuilder sb2) {
        sb2.append(atomicInteger.getAndIncrement());
        return sb2.toString();
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        switch (this.f285a) {
            case 1:
                return AddOnActivity.n(view, windowInsetsCompat);
            default:
                return ou.a.a(view, windowInsetsCompat);
        }
    }
}
