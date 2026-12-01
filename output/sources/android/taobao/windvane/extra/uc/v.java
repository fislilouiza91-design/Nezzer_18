package android.taobao.windvane.extra.uc;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import androidx.p004lifecycle.e0;
import androidx.p004lifecycle.f0;
import com.aliexpress.module.myae.MyAEProfileActivity;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class v implements g0, com.google.firebase.components.d {
    public static Object a(e0 e0Var, f0 f0Var, f0 f0Var2) {
        e0Var.g(f0Var);
        T tD = e0Var.d();
        e0Var.k(f0Var2);
        return tD;
    }

    public static StringBuilder b(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str2);
        return sb2;
    }

    public static void c(String str, String str2) {
        TBSdkLog.c(str + str2);
    }

    @Override // com.google.firebase.components.d
    public Object create(com.google.firebase.components.b bVar) {
        return FirebaseMessagingRegistrar.lambda$getComponents$0((com.google.firebase.components.q) bVar);
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return MyAEProfileActivity.n(view, windowInsetsCompat);
    }
}
