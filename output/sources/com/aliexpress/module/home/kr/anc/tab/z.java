package com.aliexpress.module.home.kr.anc.tab;

import com.aliexpress.sky.user.ui.passkey.SkyPasskeySettingActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31581b;

    public /* synthetic */ z(Object obj, int i12) {
        this.f31580a = i12;
        this.f31581b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f31580a) {
            case 0:
                KRHomeFragmentV5.T2((KRHomeFragmentV5) this.f31581b);
                break;
            default:
                SkyPasskeySettingActivity.o((SkyPasskeySettingActivity) this.f31581b);
                break;
        }
    }
}
