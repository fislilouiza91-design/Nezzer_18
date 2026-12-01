package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.framework.base.BaseTrafficActivity;
import com.aliexpress.module.placeorder.biz.ui.UseCoinsDialogFragment;
import com.aliexpress.sky.user.widgets.SkyEditTextForPassword;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class n0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                BottomBarView.l(view, (BottomBarView) this.b);
                break;
            case 1:
                AISkuNPANCBottomBarVHV2.c0((AISkuNPANCBottomBarVHV2) this.b, view);
                break;
            case 2:
                ((UseCoinsDialogFragment) this.b).J2(1);
                break;
            case 3:
                SkyEditTextForPassword.d((SkyEditTextForPassword) this.b, view);
                break;
            case 4:
                wu0.b bVar = (wu0.b) this.b;
                bVar.c("2");
                aj1.j.c(bVar.a(), "get_order_button_click", (Map) null);
                com.alibaba.aliexpresshd.push.permission.b bVar2 = com.alibaba.aliexpresshd.push.permission.b.a;
                BaseTrafficActivity baseTrafficActivity = bVar.a;
                if (!bVar2.b(baseTrafficActivity)) {
                    bVar.b();
                } else {
                    bVar2.d(baseTrafficActivity);
                }
                break;
            default:
                zg.b.c((zg.b) this.b, view);
                break;
        }
    }
}
