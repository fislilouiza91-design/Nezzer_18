package com.aliexpress.adc.prefetch.html;

import com.aliexpress.android.aeaicart.ui.recommend.AddOnGridAdapter;
import com.aliexpress.android.aeaicart.ui.recommend.AddOnRecommendListPage;
import com.aliexpress.app.AEApp;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                f.a((ArrayList) this.b, (f) this.c);
                break;
            case 1:
                AddOnRecommendListPage.a((AddOnRecommendListPage) this.b, (AddOnGridAdapter.a) this.c);
                break;
            case 2:
                dr0.a.a((AEApp) this.b, (androidx.credentials.playservices.i) this.c);
                break;
            case 3:
                ra.a.a((oa.a) this.b, (oa.e) this.c);
                break;
            default:
                ur.a.C0219a.a((ur.a.C0219a) this.b, (Map) this.c);
                break;
        }
    }
}
