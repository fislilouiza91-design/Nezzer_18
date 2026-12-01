package com.alibaba.aliexpress.android.search.widget;

import android.content.Context;
import com.alibaba.aliexpress.android.search.view.FloatingSearchView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements FloatingSearchView.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f9706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HomeSearchBar f9707b;

    public e(HomeSearchBar homeSearchBar, Context context) {
        this.f9707b = homeSearchBar;
        this.f9706a = context;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-199674385")) {
            iSurgeon.surgeon$dispatch("-199674385", new Object[]{this});
            return;
        }
        Context context = this.f9706a;
        if (context != null) {
            HomeSearchBar.a(this.f9707b, context);
        }
    }
}
