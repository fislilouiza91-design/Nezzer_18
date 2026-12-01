package com.aliexpress.android.order.ui.widget;

import android.view.View;
import com.aliexpress.w.library.page.bonus.bean.BonusItemDTO;
import java.io.Serializable;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class t implements View.OnClickListener {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Serializable c;

    public /* synthetic */ t(u uVar, kv1.l lVar) {
        this.b = uVar;
        this.c = (Lambda) lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                u.b((u) this.b, this.c, view);
                break;
            default:
                rd1.c.S((rd1.c) this.b, this.c, view);
                break;
        }
    }

    public /* synthetic */ t(rd1.c cVar, BonusItemDTO bonusItemDTO) {
        this.b = cVar;
        this.c = bonusItemDTO;
    }
}
