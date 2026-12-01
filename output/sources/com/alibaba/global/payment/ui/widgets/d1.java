package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import android.widget.CheckBox;
import com.aliexpress.module.global.payment.test.AEFrontPaymentTestFragment;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyCreateAccountFragment;
import com.aliexpress.w.library.page.bonus.fragment.BaseBonusListFragment;
import com.facebook.login.widget.ToolTipPopup;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14449b;

    public /* synthetic */ d1(Object obj, int i12) {
        this.f14448a = i12;
        this.f14449b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f14448a) {
            case 0:
                RadioItemView.e((CheckBox) this.f14449b, view);
                break;
            case 1:
                AEFrontPaymentTestFragment.R2((AEFrontPaymentTestFragment) this.f14449b, view);
                break;
            case 2:
                ToolTipPopup this$0 = (ToolTipPopup) this.f14449b;
                if (!dh1.a.b(ToolTipPopup.class)) {
                    try {
                        kotlin.jvm.internal.i.f(this$0, "this$0");
                        this$0.a();
                    } catch (Throwable th2) {
                        dh1.a.a(ToolTipPopup.class, th2);
                        return;
                    }
                    break;
                }
                break;
            case 3:
                BaseBonusListFragment.M2((BaseBonusListFragment) this.f14449b, view);
                break;
            default:
                SkyPasskeyCreateAccountFragment.W2((SkyPasskeyCreateAccountFragment) this.f14449b, view);
                break;
        }
    }
}
