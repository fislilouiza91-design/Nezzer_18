package com.aliexpress.android.aesearch.category.page;

import android.os.Handler;
import com.aliexpress.android.aesearch.category.usecase.n0;
import com.taobao.mtop.IssrRequestCallback;
import com.taobao.mtop.SsrRequest;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ h(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                m.j((n0) this.b, (CategoryPageViewModel$startRequest$2) this.c, (hx.b) this.d, (m) this.e, (String) this.f, (Map) this.g);
                break;
            default:
                sr.k.b((sr.k) this.b, (SsrRequest) this.c, (IssrRequestCallback) this.d, (ur.b) this.e, (Handler) this.f, (ur.f) this.g);
                break;
        }
    }
}
