package com.aliexpress.android.order.ui.widget;

import android.view.View;
import com.aliexpress.w.library.page.bonus.bean.BonusItemDTO;
import java.io.Serializable;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class t implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23954a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f23956c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t(u uVar, kv1.l lVar) {
        this.f23955b = uVar;
        this.f23956c = (Lambda) lVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.internal.Lambda, kv1.l] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f23954a) {
            case 0:
                u.b((u) this.f23955b, (Lambda) this.f23956c, view);
                break;
            default:
                rd1.c.S((rd1.c) this.f23955b, (BonusItemDTO) this.f23956c, view);
                break;
        }
    }

    public /* synthetic */ t(rd1.c cVar, BonusItemDTO bonusItemDTO) {
        this.f23955b = cVar;
        this.f23956c = bonusItemDTO;
    }
}
