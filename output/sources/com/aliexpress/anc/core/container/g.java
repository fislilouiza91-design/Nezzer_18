package com.aliexpress.anc.core.container;

import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.android.moduleaisku.util.DetailLayoutStateTracker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16186b;

    public /* synthetic */ g(Object obj, int i12) {
        this.f16185a = i12;
        this.f16186b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [kotlin.jvm.internal.Lambda, kv1.a] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16185a) {
            case 0:
                ANCContainerView.s((ANCContainerView) this.f16186b);
                break;
            case 1:
                AISkuNPANCBottomBarVHV2.W((AISkuNPANCBottomBarVHV2) this.f16186b);
                break;
            default:
                DetailLayoutStateTracker.d((Lambda) this.f16186b);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g(kv1.a aVar) {
        this.f16185a = 2;
        this.f16186b = (Lambda) aVar;
    }
}
