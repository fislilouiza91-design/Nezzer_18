package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginFrameFragment;
import com.aliexpress.sky.user.widgets.SkyFakeActionBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a implements d61.f.a, androidx.core.view.g0, SkyFakeActionBar.c {
    public final /* synthetic */ Object a;

    public /* synthetic */ a(Object obj) {
        this.a = obj;
    }

    @Override // com.aliexpress.sky.user.widgets.SkyFakeActionBar.c
    public void a() {
        SkyShellActivity skyShellActivity = ((SkyReloginFrameFragment) this.a).i;
        if (skyShellActivity != null) {
            skyShellActivity.onLoginFragmentCloseBtnClick();
        }
    }

    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return com.alibaba.global.payment.ui.edge.a.c((lk.j) this.a, view, windowInsetsCompat);
    }

    public Object run(d61.f.b bVar) {
        return SNSLoginView.b((String) this.a, (d61.f.e) bVar);
    }
}
