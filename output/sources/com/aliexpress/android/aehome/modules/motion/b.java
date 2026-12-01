package com.aliexpress.android.aehome.modules.motion;

import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.aliexpress.android.order.ui.OrderDetailFragment;
import com.aliexpress.component.ahe.jscore.uniapi.util.AHEUniAPIUtil;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17785b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f17784a = i12;
        this.f17785b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17784a) {
            case 0:
                HomeMotionViewModel.a1((HomeMotionViewModel) this.f17785b);
                break;
            case 1:
                OrderDetailFragment.G2((OrderDetailFragment) this.f17785b);
                break;
            case 2:
                i40.c.a((Ref$ObjectRef) this.f17785b);
                break;
            default:
                AHEUniAPIUtil.a.b((AHECallBackContext) this.f17785b);
                break;
        }
    }
}
