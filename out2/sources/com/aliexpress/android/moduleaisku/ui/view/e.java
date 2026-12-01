package com.aliexpress.android.moduleaisku.ui.view;

import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.aliexpress.module.windvane.plugin.AEDetailWishListPdpCache;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AISkuFoldableTextView.a((AISkuFoldableTextView) this.b, (CharSequence) this.c);
                break;
            case 1:
                AEDetailWishListPdpCache.a((WVCallBackContext) this.b, (String) this.c);
                break;
            case 2:
                ((oa.a) this.b).b(((oa.e) this.c).b());
                break;
            default:
                tr.c.b((String) this.b, (String) this.c);
                break;
        }
    }
}
