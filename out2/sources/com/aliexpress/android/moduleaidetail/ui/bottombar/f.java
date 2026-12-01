package com.aliexpress.android.moduleaidetail.ui.bottombar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements androidx.lifecycle.f0 {
    public final /* synthetic */ AIDetailBottomBarHelper a;
    public final /* synthetic */ com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d b;

    public /* synthetic */ f(AIDetailBottomBarHelper aIDetailBottomBarHelper, com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar) {
        this.a = aIDetailBottomBarHelper;
        this.b = dVar;
    }

    public final void onChanged(Object obj) {
        AIDetailBottomBarHelper.l(this.a, this.b, (z50.d) obj);
    }
}
