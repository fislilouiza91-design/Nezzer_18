package com.alibaba.global.payment.ui.viewholder2;

import android.widget.CompoundButton;
import com.aliexpress.module.settings.GeneralSettingsFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class k implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13730b;

    public /* synthetic */ k(Object obj, int i12) {
        this.f13729a = i12;
        this.f13730b = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z12) {
        switch (this.f13729a) {
            case 0:
                PaymentBonusAreaViewHolder.V((com.alibaba.global.payment.ui.viewmodel.m) this.f13730b, compoundButton, z12);
                break;
            default:
                GeneralSettingsFragment.E2((GeneralSettingsFragment) this.f13730b, compoundButton, z12);
                break;
        }
    }
}
