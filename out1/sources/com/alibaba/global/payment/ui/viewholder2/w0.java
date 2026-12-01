package com.alibaba.global.payment.ui.viewholder2;

import android.widget.TextView;
import com.taobao.android.riverlogger.RVLRemoteConnectCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class w0 implements mk.a.InterfaceC0164a, RVLRemoteConnectCallback, d61.f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f11657a;

    public /* synthetic */ w0(Object obj) {
        this.f11657a = obj;
    }

    @Override // mk.a.InterfaceC0164a
    public void c(TextView textView) {
        PaymentTextInputViewHolder.W((com.alibaba.global.payment.ui.viewmodel.r0) this.f11657a, textView);
    }

    public void finish(boolean z10, String str) {
        ip.a.b((lq.a.b.a) this.f11657a, z10, str);
    }

    public Object run(d61.f.b bVar) {
        ((ql.a) this.f11657a).p();
        return null;
    }
}
