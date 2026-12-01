package com.aliexpress.android.aesearch.category.module.content.floor.lv3;

import android.app.Application;
import android.widget.EditText;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.app.init.tasks.InitWindVaneBeforeActivity;
import com.aliexpress.module.cart.anc.biz.ANCCartChoiceBarImpl;
import com.aliexpress.module.cart.anc.biz.ANCCartChoiceBarImpl$initChoiceBarView$4;
import com.aliexpress.w.library.page.base.AEWBaseActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18362b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f18361a = i12;
        this.f18362b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18361a) {
            case 0:
                CategoryLv3FloorHolder$bindFoldToggle$1.m32invoke$lambda0((CategoryLv3FloorHolder) this.f18362b);
                break;
            case 1:
                AEGlobalExperimentSDK.a((String) this.f18362b);
                break;
            case 2:
                InitWindVaneBeforeActivity.doInit$lambda$2((Application) this.f18362b);
                break;
            case 3:
                ANCCartChoiceBarImpl$initChoiceBarView$4.invoke$lambda$0((ANCCartChoiceBarImpl) this.f18362b);
                break;
            case 4:
                com.aliexpress.module.settings.d.a((com.aliexpress.module.settings.d) this.f18362b);
                break;
            case 5:
                AEWBaseActivity.n((AEWBaseActivity) this.f18362b);
                break;
            default:
                vi0.a.a((EditText) this.f18362b);
                break;
        }
    }
}
