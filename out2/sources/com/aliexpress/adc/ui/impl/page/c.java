package com.aliexpress.adc.ui.impl.page;

import androidx.lifecycle.f0;
import com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider;
import com.aliexpress.module.myae.anc.ANCMyAEMixFragment;
import com.aliexpress.w.library.page.bonus.rep.BonusListRepository;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                PullRefreshDelegate.a((PullRefreshDelegate$bindViewModel$1$1) this.b, obj);
                break;
            case 1:
                ANCMyAEMixFragment.H2((ANCMyAEMixFragment.initModel.6) this.b, obj);
                break;
            case 2:
                BonusListRepository.a((BonusListRepository.queryBonusList.1.1) this.b, obj);
                break;
            default:
                BaseSkuProvider.BaseSkuHolder.Y((BaseSkuProvider.BaseSkuHolder) this.b, (List) obj);
                break;
        }
    }
}
