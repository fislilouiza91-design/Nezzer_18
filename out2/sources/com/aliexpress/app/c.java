package com.aliexpress.app;

import android.database.Cursor;
import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.aliexpress.component.countrypickerv3.HalfScreenAddressCountrySelectActivity;
import com.aliexpress.module.cart.biz.data.e;
import com.aliexpress.module.shippingmethod.ShipTrackingActivity;
import d61.f;
import th1.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements f.a, g0, n.a {
    public final /* synthetic */ int a;

    public Object apply(Object obj) {
        return Boolean.valueOf(((Cursor) obj).getCount() > 0);
    }

    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        switch (this.a) {
            case 2:
                String str = HalfScreenAddressCountrySelectActivity.ARG_TYPE;
                WindowInsetsCompat.k kVar = windowInsetsCompat.a;
                view.setPadding(view.getPaddingLeft(), kVar.f(1).b, view.getPaddingRight(), kVar.f(2).d);
                return windowInsetsCompat;
            default:
                return ShipTrackingActivity.n(view, windowInsetsCompat);
        }
    }

    public Object run(f.b bVar) {
        f.e eVar = (f.e) bVar;
        switch (this.a) {
            case 0:
                return FirstActivity.n(eVar);
            default:
                return e.g(eVar);
        }
    }
}
