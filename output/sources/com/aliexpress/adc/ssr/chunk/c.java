package com.aliexpress.adc.ssr.chunk;

import com.aliexpress.sky.user.ui.passkey.SkyPasskeyCreateAccountFragment;
import java.io.Serializable;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f15822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15823c;

    public /* synthetic */ c(int i12, Serializable serializable, Object obj) {
        this.f15821a = i12;
        this.f15822b = serializable;
        this.f15823c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15821a) {
            case 0:
                d.a((String) this.f15822b, (String) this.f15823c);
                break;
            case 1:
                eq.a.b((LinkedHashMap) this.f15822b, (eq.a) this.f15823c);
                break;
            default:
                SkyPasskeyCreateAccountFragment.a.a((SkyPasskeyCreateAccountFragment) this.f15823c, (String) this.f15822b);
                break;
        }
    }
}
