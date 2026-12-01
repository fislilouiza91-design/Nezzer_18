package com.aliexpress.android.aesearch.category.module.content.floor.lv3;

import android.app.Application;
import android.widget.EditText;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.app.init.tasks.InitWindVaneBeforeActivity;
import com.aliexpress.module.cart.anc.biz.ANCCartChoiceBarImpl;
import com.aliexpress.w.library.page.base.AEWBaseActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                CategoryLv3FloorHolder$bindFoldToggle$1.m339invoke$lambda0((CategoryLv3FloorHolder) this.b);
                break;
            case 1:
                AEGlobalExperimentSDK.a((String) this.b);
                break;
            case 2:
                InitWindVaneBeforeActivity.doInit$lambda$2((Application) this.b);
                break;
            case 3:
                ANCCartChoiceBarImpl.initChoiceBarView.4.a((ANCCartChoiceBarImpl) this.b);
                break;
            case 4:
                com.aliexpress.module.settings.d.a((com.aliexpress.module.settings.d) this.b);
                break;
            case 5:
                AEWBaseActivity.n((AEWBaseActivity) this.b);
                break;
            default:
                vi0.a.a((EditText) this.b);
                break;
        }
    }
}
