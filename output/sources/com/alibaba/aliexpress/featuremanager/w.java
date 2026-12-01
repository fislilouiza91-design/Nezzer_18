package com.alibaba.aliexpress.featuremanager;

import android.widget.TextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class w extends PageInstallPresenter.a<Integer> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ PageInstallPresenter f9811j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(PageInstallPresenter pageInstallPresenter) {
        super(0);
        this.f9811j = pageInstallPresenter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.aliexpress.featuremanager.PageInstallPresenter.a
    public final Integer a(double d12) {
        Integer num = (Integer) this.f9748g;
        double dIntValue = (((double) 1) - d12) * ((double) (num == null ? 0 : num.intValue()));
        Integer num2 = this.f9749h;
        return Integer.valueOf((int) ((((double) ((num2 == null && (num2 = (Integer) this.f9748g) == null) ? 0 : num2.intValue())) * d12) + dIntValue + ((double) 0.5f)));
    }

    @Override // com.alibaba.aliexpress.featuremanager.PageInstallPresenter.a
    public final void b(Integer num, Integer num2) {
        Integer num3 = num2;
        TextView textView = this.f9811j.f9738j;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(num3 == null ? 0 : num3.intValue());
        sb2.append('%');
        textView.setText(sb2.toString());
    }
}
