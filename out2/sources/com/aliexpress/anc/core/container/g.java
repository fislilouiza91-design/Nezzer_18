package com.aliexpress.anc.core.container;

import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.android.moduleaisku.util.DetailLayoutStateTracker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ANCContainerView.s((ANCContainerView) this.b);
                break;
            case 1:
                AISkuNPANCBottomBarVHV2.W((AISkuNPANCBottomBarVHV2) this.b);
                break;
            default:
                DetailLayoutStateTracker.d((Lambda) this.b);
                break;
        }
    }

    public /* synthetic */ g(kv1.a aVar) {
        this.a = 2;
        this.b = (Lambda) aVar;
    }
}
