package com.alibaba.global.payment.ui.viewholder2;

import com.alibaba.global.payment.ui.widgets.CardDateLayout;
import com.alibaba.global.verifysdk.password.PasswordViewModel;
import com.alibaba.global.verifysdk.password.PasswordViewModel$submit$3;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d1 implements CardDateLayout.e, yu1.g, d61.f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f11585a;

    public /* synthetic */ d1(Object obj) {
        this.f11585a = obj;
    }

    @Override // com.alibaba.global.payment.ui.widgets.CardDateLayout.e
    public void a(String str) {
        PaymentVerifyCardViewHolder.W((PaymentVerifyCardViewHolder) this.f11585a, str);
    }

    public void accept(Object obj) {
        PasswordViewModel.O0((PasswordViewModel$submit$3) this.f11585a, obj);
    }

    public Object run(d61.f.b bVar) {
        return o40.l.a((List) this.f11585a, (d61.f.e) bVar);
    }
}
