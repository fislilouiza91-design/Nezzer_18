package com.aliexpress.sky.user.ui.fragments.cpf;

import com.alibaba.sky.auth.user.pojo.PasskeyVerifyAndLoginRequestBean;
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import o61.g0;
import um0.j;
import um0.n;
import um0.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                SkyCpfVerifyFragment.V2((Exception) this.b, (SkyCpfVerifyFragment) this.c);
                break;
            case 1:
                g0.f((PasskeyVerifyAndLoginRequestBean) this.c, (AEWVPasskey.b) this.b);
                break;
            default:
                n nVar = (n) this.b;
                if (!nVar.g) {
                    o oVar = nVar.c;
                    nVar.f = oVar.getAlpha();
                    nVar.g = true;
                    oVar.setAlpha(BitmapDescriptorFactory.HUE_RED);
                }
                ((j) this.c).run();
                break;
        }
    }
}
