package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.aliexpress.module.home.v4.source.HomeSourceV4;
import com.aliexpress.module.myae.floors.elitepopup.ANCElitePopupView;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class u0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21213b;

    public /* synthetic */ u0(Object obj, int i12) {
        this.f21212a = i12;
        this.f21213b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.internal.Lambda, kv1.a] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21212a) {
            case 0:
                v0.a((Lambda) this.f21213b);
                break;
            case 1:
                com.aliexpress.module.home.v4.source.i.a((HomeSourceV4) this.f21213b);
                break;
            default:
                ANCElitePopupView.b.d((ANCElitePopupView) this.f21213b);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ u0(kv1.a aVar) {
        this.f21212a = 0;
        this.f21213b = (Lambda) aVar;
    }
}
