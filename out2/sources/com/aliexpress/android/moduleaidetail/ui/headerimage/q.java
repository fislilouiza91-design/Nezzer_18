package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.view.View;
import com.aliexpress.android.order.types.OrderTimeTipModel;
import com.aliexpress.android.order.ui.OrderBottomActionHolder;
import com.aliexpress.module.placeorder.biz.components_half.pay_button.galaxy.PayButtonViewHolder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class q implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                HeaderImageProvider.HeaderImageHolder.a0(view, (b) this.c, (HeaderImageProvider.HeaderImageHolder) this.b);
                break;
            case 1:
                OrderBottomActionHolder.V((com.aliexpress.android.order.viewmodel.j) this.b, (OrderTimeTipModel) this.c, view);
                break;
            default:
                PayButtonViewHolder.create.1.X((tv0.a) this.b, (tv0.b) this.c, view);
                break;
        }
    }
}
