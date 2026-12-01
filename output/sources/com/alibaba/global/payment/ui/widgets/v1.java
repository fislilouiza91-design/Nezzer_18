package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import android.widget.EditText;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class v1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14603c;

    public /* synthetic */ v1(Object obj, Object obj2, int i12) {
        this.f14601a = i12;
        this.f14602b = obj;
        this.f14603c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14601a) {
            case 0:
                UpdateCardView.a((String) this.f14602b, (UpdateCardView) this.f14603c);
                break;
            default:
                View view = (View) this.f14602b;
                og1.e this$0 = (og1.e) this.f14603c;
                if (!dh1.a.b(og1.e.class)) {
                    try {
                        kotlin.jvm.internal.i.f(this$0, "this$0");
                        if (view instanceof EditText) {
                            this$0.b(view);
                        }
                    } catch (Throwable th2) {
                        dh1.a.a(og1.e.class, th2);
                    }
                    break;
                }
                break;
        }
    }
}
