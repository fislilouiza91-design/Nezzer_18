package com.aliexpress.android.moduleaisku.ui;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.component.desc.AISkuEUUSDescriptionTitleCreator;
import com.lazada.msg.ui.mtop.pojo.Action;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class w0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w0(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                AISkuNPAncScaleImageHeaderVH.W((com.aliexpress.android.moduleaisku.viewmodel.h2) this.b, (String) this.c, view);
                break;
            case 1:
                AISkuEUUSDescriptionTitleCreator.AISkuAncEUUSItemDescriptionViewHolder.V((AISkuEUUSDescriptionTitleCreator.AISkuAncEUUSItemDescriptionViewHolder) this.b, (u70.k) this.c, view);
                break;
            default:
                ym1.a.e((ym1.a) this.b, (Action) this.c, view);
                break;
        }
    }
}
