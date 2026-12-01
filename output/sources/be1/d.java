package be1;

import android.view.View;
import com.alibaba.aliexpress.android.search.core.header.rapid.ai.AIFilterItemView;
import com.alibaba.global.payment.ui.widgets.VerifyOtpView;
import com.aliexpress.android.moduleaisku.ui.AISkuCardShippingVH;
import com.aliexpress.w.library.page.home.component.pad2.PADBillViewHolder;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5869b;

    public /* synthetic */ d(Object obj, int i12) {
        this.f5868a = i12;
        this.f5869b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5868a) {
            case 0:
                PADBillViewHolder.Y(view, (List) this.f5869b);
                break;
            case 1:
                VerifyOtpView.d((VerifyOtpView) this.f5869b, view);
                break;
            case 2:
                AISkuCardShippingVH.U((AISkuCardShippingVH) this.f5869b, view);
                break;
            case 3:
                AIFilterItemView.a((AIFilterItemView) this.f5869b, view);
                break;
            case 4:
                vl0.a.R2((vl0.a) this.f5869b, view);
                break;
            default:
                xk0.a.I2((xk0.a) this.f5869b, view);
                break;
        }
    }
}
