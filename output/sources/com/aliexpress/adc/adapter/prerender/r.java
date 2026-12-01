package com.aliexpress.adc.adapter.prerender;

import android.net.Uri;
import com.facebook.internal.u0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15373c;

    public /* synthetic */ r(Object obj, Object obj2, int i12) {
        this.f15371a = i12;
        this.f15372b = obj;
        this.f15373c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15371a) {
            case 0:
                s.a((Uri) this.f15372b, (String) this.f15373c);
                return;
            default:
                u0.b node = (u0.b) this.f15372b;
                kotlin.jvm.internal.i.f(node, "$node");
                u0 this$0 = (u0) this.f15373c;
                kotlin.jvm.internal.i.f(this$0, "this$0");
                try {
                    node.f42701a.run();
                    return;
                } finally {
                    this$0.a(node);
                }
        }
    }
}
