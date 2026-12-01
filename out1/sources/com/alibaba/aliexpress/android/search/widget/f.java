package com.alibaba.aliexpress.android.search.widget;

import android.content.Context;
import com.alibaba.aliexpress.android.search.view.FloatingSearchView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements FloatingSearchView.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f7603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HomeSearchBar f7604b;

    public f(HomeSearchBar homeSearchBar, Context context) {
        this.f7604b = homeSearchBar;
        this.f7603a = context;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1153635312")) {
            iSurgeon.surgeon$dispatch("1153635312", new Object[]{this});
            return;
        }
        Context context = this.f7603a;
        if (context != null) {
            HomeSearchBar.a(this.f7604b, context);
        }
    }
}
