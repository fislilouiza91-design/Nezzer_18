package com.alibaba.aliexpress.android.search.widget;

import android.content.Context;
import com.alibaba.aliexpress.android.search.view.FloatingSearchView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements FloatingSearchView.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f7601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HomeSearchBar f7602b;

    public e(HomeSearchBar homeSearchBar, Context context) {
        this.f7602b = homeSearchBar;
        this.f7601a = context;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-199674385")) {
            iSurgeon.surgeon$dispatch("-199674385", new Object[]{this});
            return;
        }
        Context context = this.f7601a;
        if (context != null) {
            HomeSearchBar.a(this.f7602b, context);
        }
    }
}
