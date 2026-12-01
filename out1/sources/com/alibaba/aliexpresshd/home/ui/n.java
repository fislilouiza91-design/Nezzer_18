package com.alibaba.aliexpresshd.home.ui;

import android.app.Application;
import android.view.MenuItem;
import com.aliexpress.app.init.tasks.InitModules;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import com.aliexpress.module.global.payment.test.AEFrontPaymentSceneTestFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class n implements BottomNavigationView.b, d61.f.a, yu1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8532a;

    public boolean a(MenuItem menuItem) {
        return MainActivity.V((MainActivity) this.f8532a, menuItem);
    }

    public void accept(Object obj) {
        com.aliexpress.module.global.payment.test.b.M2((AEFrontPaymentSceneTestFragment.startMockTest.3) this.f8532a, obj);
    }

    public Object run(d61.f.b bVar) {
        return InitModules.a((Application) this.f8532a, (d61.f.e) bVar);
    }
}
