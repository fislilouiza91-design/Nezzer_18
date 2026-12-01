package com.aliexpress.module.home.kr.anc.tab;

import android.widget.TextView;
import com.aliexpress.module.global.payment.floor.widgets.BillAddressView;
import com.taobao.android.tcrash.config.TCrashEnv;
import com.taobao.android.tcrash.core.OnCompletedListener;
import com.taobao.android.tcrash.utils.Uc2TbUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class x implements r40.b.a, OnCompletedListener, mk.a.InterfaceC0771a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f31579a;

    public /* synthetic */ x(Object obj) {
        this.f31579a = obj;
    }

    @Override // mk.a.InterfaceC0771a
    public void c(TextView textView) {
        BillAddressView.c((BillAddressView) this.f31579a, textView);
    }

    @Override // com.taobao.android.tcrash.core.OnCompletedListener
    public void onCompleted(String str) {
        Uc2TbUtils.toTbFile((TCrashEnv) this.f31579a, str, "native");
    }

    @Override // r40.b.a
    public void onShake() {
        KRHomeFragmentV5.b3((KRHomeFragmentV5) this.f31579a);
    }
}
