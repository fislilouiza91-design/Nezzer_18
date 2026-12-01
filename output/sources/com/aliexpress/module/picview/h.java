package com.aliexpress.module.picview;

import android.content.Intent;
import com.alibaba.felin.core.toolbar.FakeActionBar;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h implements FakeActionBar.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SkuPicViewFragment f33504a;

    public h(SkuPicViewFragment skuPicViewFragment) {
        this.f33504a = skuPicViewFragment;
    }

    public final void a() {
        ProductDetail.SkuPropertyValue skuPropertyValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404104152")) {
            iSurgeon.surgeon$dispatch("1404104152", new Object[]{this});
            return;
        }
        SkuPicViewFragment skuPicViewFragment = this.f33504a;
        if (skuPicViewFragment.isAdded()) {
            Intent intent = new Intent();
            androidx.viewpager.widget.a adapter = skuPicViewFragment.f33482a.getAdapter();
            if ((adapter instanceof com.alibaba.felin.core.adapter.b) && adapter.getCount() > skuPicViewFragment.f33482a.getCurrentItem() && (skuPropertyValue = (ProductDetail.SkuPropertyValue) ((SkuPicViewFragment.c) adapter).f11487a.get(skuPicViewFragment.f33482a.getCurrentItem())) != null) {
                intent.putExtra("result", skuPropertyValue.getPropertyValueId());
                skuPicViewFragment.getActivity().setResult(-1, intent);
                skuPicViewFragment.getActivity().finish();
            }
            i.F(skuPicViewFragment.getPage(), "SkuPic_PicSelectDone", skuPicViewFragment.getKvMap());
        }
    }
}
