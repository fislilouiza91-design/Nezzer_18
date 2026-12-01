package com.aliexpress.component.ahe.view.widgets;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.aliexpress.android.moduleaisku.ui.component.desc.AISkuDescViewMoreCreator;
import com.aliexpress.module.account.MemberBirthdayEditActivity;
import com.aliexpress.module.home.debug.v;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class i implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ShopCounterView.f((ShopCounterView) this.b, view);
                break;
            case 1:
                v.l((AppCompatActivity) this.b, view);
                break;
            case 2:
                AISkuDescViewMoreCreator.AISkuDescViewMoreViewHolder.T((u70.e.a) this.b, view);
                break;
            case 3:
                SkyLoginRegisterGuideFragmentV3.W2((SkyLoginRegisterGuideFragmentV3) this.b, view);
                break;
            case 4:
                uc0.i iVar = (uc0.i) this.b;
                iVar.a.J2("GetMoreCoins", null);
                iVar.dispatch(new eg0.a<>("component.selectcoupon.getcoins"));
                break;
            default:
                MemberBirthdayEditActivity.o((MemberBirthdayEditActivity) this.b);
                break;
        }
    }
}
