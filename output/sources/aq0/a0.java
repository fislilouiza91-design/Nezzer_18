package aq0;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import com.aliexpress.module.cart.widget.CartHalfScreenDialogFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a0 implements yu1.g, androidx.core.view.g0 {
    public static Object a(androidx.p004lifecycle.d0 d0Var, androidx.p004lifecycle.f0 f0Var, androidx.p004lifecycle.f0 f0Var2) {
        d0Var.g(f0Var);
        T tD = d0Var.d();
        d0Var.k(f0Var2);
        return tD;
    }

    public static String b(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // yu1.g
    public void accept(Object obj) {
        e0.c((Throwable) obj);
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return CartHalfScreenDialogFragment.E2(view, windowInsetsCompat);
    }
}
