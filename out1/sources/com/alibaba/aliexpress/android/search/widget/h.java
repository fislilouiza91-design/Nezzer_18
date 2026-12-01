package com.alibaba.aliexpress.android.search.widget;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f7607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HomeSearchBar f7608b;

    public h(HomeSearchBar homeSearchBar, Context context) {
        this.f7608b = homeSearchBar;
        this.f7607a = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        HomeSearchBar homeSearchBar = this.f7608b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-498322983")) {
            iSurgeon.surgeon$dispatch("-498322983", new Object[]{this, view});
            return;
        }
        Uri.Builder builderBuildUpon = Uri.parse("https://m.aliexpress.com/app/search/imageSearch.html").buildUpon();
        builderBuildUpon.appendQueryParameter("cf", "home_top");
        Nav.d(this.f7607a).y(builderBuildUpon.build());
        try {
            ke.i.D(homeSearchBar.f7590f, "PhotoSearchClk");
        } catch (Exception unused) {
        }
        if (homeSearchBar.f7589e.getVisibility() == 0) {
            ib0.a.c().u("search.new.feature", false);
            homeSearchBar.f7589e.setVisibility(8);
        }
    }
}
