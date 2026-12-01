package com.aliexpress.android.aesearch.srp.module.brandzone;

import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import we.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements h<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ BrandZoneBackgroundModule a;

    public c(BrandZoneBackgroundModule brandZoneBackgroundModule) {
        this.a = brandZoneBackgroundModule;
    }

    public final boolean a(@NotNull ImageView imageView, @NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1437867886")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1437867886", new Object[]{this, imageView, obj})).booleanValue();
        }
        i.f(imageView, "view");
        BrandZoneBackgroundModule.s(this.a);
        return false;
    }

    public final boolean b(@NotNull ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1871599688")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1871599688", new Object[]{this, imageView})).booleanValue();
        }
        i.f(imageView, "view");
        BrandZoneBackgroundModule brandZoneBackgroundModule = this.a;
        FrameLayout frameLayout = brandZoneBackgroundModule.f;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        brandZoneBackgroundModule.k(Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT), "event_brandzone_bg_alpha");
        return false;
    }
}
