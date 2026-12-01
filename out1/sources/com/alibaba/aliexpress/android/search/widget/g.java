package com.alibaba.aliexpress.android.search.widget;

import android.content.Context;
import com.alibaba.aliexpress.android.search.view.FloatingSearchView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements FloatingSearchView.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f7605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HomeSearchBar f7606b;

    public g(HomeSearchBar homeSearchBar, Context context) {
        this.f7606b = homeSearchBar;
        this.f7605a = context;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1078369046")) {
            iSurgeon.surgeon$dispatch("-1078369046", new Object[]{this});
        } else {
            HomeSearchBar.a(this.f7606b, this.f7605a);
        }
    }
}
