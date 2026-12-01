package com.aliexpress.android.aehome.modules.topBar.ui;

import androidx.lifecycle.f0;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import java.util.Map;
import kotlin.jvm.internal.Ref;
import lw.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                TopBarModule.q((TopBarContainerView) this.b, (TopBarModule) this.c, (i) obj);
                break;
            default:
                AIProductDetailFragment.N2((Ref.ObjectRef) this.b, (AIProductDetailFragment) this.c, (Map) obj);
                break;
        }
    }
}
