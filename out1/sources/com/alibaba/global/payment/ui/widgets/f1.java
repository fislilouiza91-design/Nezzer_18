package com.alibaba.global.payment.ui.widgets;

import com.alibaba.global.payment.ui.pojo.IconTextData;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class f1 implements c0, zg0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f12339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12340b;

    public /* synthetic */ f1(Object obj, Object obj2) {
        this.f12339a = obj;
        this.f12340b = obj2;
    }

    @Override // com.alibaba.global.payment.ui.widgets.c0
    public boolean a(String str) {
        return RadioItemView.h((RadioItemView) this.f12339a, (IconTextData) this.f12340b, str);
    }

    public void onConfigUpdate(String str, Map map) {
        eq.c.a((eq.c) this.f12339a, (eq.a) this.f12340b, str, map);
    }
}
