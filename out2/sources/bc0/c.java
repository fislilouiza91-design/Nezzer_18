package bc0;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.aliexpress.module.onboard.ui.cookies.LandingCookieFragment;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements zg0.c, uu1.n, g0 {
    public static Object a(LiveData liveData, f0 f0Var, f0 f0Var2) {
        liveData.g(f0Var);
        Object objD = liveData.d();
        liveData.k(f0Var2);
        return objD;
    }

    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return LandingCookieFragment.E2(view, windowInsetsCompat);
    }

    public void onConfigUpdate(String str, Map map) {
        d.a(str, map);
    }

    public void subscribe(uu1.m mVar) {
        com.aliexpress.module.global.payment.test.p.H2(mVar);
    }
}
