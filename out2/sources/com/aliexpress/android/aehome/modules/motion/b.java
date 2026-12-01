package com.aliexpress.android.aehome.modules.motion;

import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.aliexpress.android.order.ui.OrderDetailFragment;
import com.aliexpress.component.ahe.jscore.uniapi.util.AHEUniAPIUtil;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                HomeMotionViewModel.a1((HomeMotionViewModel) this.b);
                break;
            case 1:
                OrderDetailFragment.G2((OrderDetailFragment) this.b);
                break;
            case 2:
                i40.c.a((Ref.ObjectRef) this.b);
                break;
            default:
                AHEUniAPIUtil.a.b((AHECallBackContext) this.b);
                break;
        }
    }
}
