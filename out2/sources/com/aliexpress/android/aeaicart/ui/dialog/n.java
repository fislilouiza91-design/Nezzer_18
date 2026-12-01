package com.aliexpress.android.aeaicart.ui.dialog;

import android.R;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelView;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment;
import com.aliexpress.android.placeorder.ui.popup.code_popup.CouponCodeDialogV3Fragment;
import com.aliexpress.module.share.ui.ShareDialogFragment4RealFarm;
import com.aliexpress.module.smart.sku.ui.view.QuantityModifyView;
import java.util.HashMap;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class n implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                o.a.S((o.a) this.b, view);
                break;
            case 1:
                AiGuidePanelView.b(view, (kv1.a) this.b);
                break;
            case 2:
                AISkuPanelFragment.S2((AISkuPanelFragment) this.b, view);
                break;
            case 3:
                UseCouponDialogFragment.K2((UseCouponDialogFragment) this.b, view);
                break;
            case 4:
                com.aliexpress.module.global.payment.front.ui.g.e((com.aliexpress.module.global.payment.front.ui.g) this.b, view);
                break;
            case 5:
                QuantityModifyView quantityModifyView = (QuantityModifyView) this.b;
                QuantityModifyView.b bVar = quantityModifyView.j;
                if (bVar == null || !bVar.b()) {
                    RelativeLayout relativeLayout = (RelativeLayout) View.inflate(quantityModifyView.f, 2131560598, null);
                    EditText editText = (EditText) relativeLayout.findViewById(2131363278);
                    editText.addTextChangedListener(new com.aliexpress.module.smart.sku.ui.view.j(quantityModifyView, editText));
                    com.alibaba.felin.optional.dialog.b bVar2 = new com.alibaba.felin.optional.dialog.b(quantityModifyView.f);
                    MaterialDialog.b bVar3 = bVar2.a;
                    bVar3.h(2131888819);
                    bVar3.I = new com.aliexpress.module.smart.sku.ui.view.l(quantityModifyView, editText);
                    bVar2.h(relativeLayout);
                    bVar2.f(R.string.ok, new com.aliexpress.module.smart.sku.ui.view.k(quantityModifyView, editText));
                    com.aliexpress.service.utils.a.w(bVar2.i());
                    String str = quantityModifyView.i;
                    if (str != null) {
                        ke.i.F(str, "QuantityDialog", new HashMap());
                    }
                }
                break;
            case 6:
                iy.a.a(view, (Lambda) this.b);
                break;
            case 7:
                ((ShareDialogFragment4RealFarm) this.b).dismissAllowingStateLoss();
                break;
            default:
                CouponCodeDialogV3Fragment.R2((CouponCodeDialogV3Fragment) this.b, view);
                break;
        }
    }

    public /* synthetic */ n(kv1.a aVar) {
        this.a = 6;
        this.b = (Lambda) aVar;
    }
}
