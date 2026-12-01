package com.alibaba.aliexpress.android.search.activate.nav.view.bar;

import android.text.TextUtils;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivateSearchBarLayout f8893a;

    public a(ActivateSearchBarLayout activateSearchBarLayout) {
        this.f8893a = activateSearchBarLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1442020594")) {
            iSurgeon.surgeon$dispatch("-1442020594", new Object[]{this, view});
            return;
        }
        ActivateSearchBarLayout activateSearchBarLayout = this.f8893a;
        if (TextUtils.isEmpty(activateSearchBarLayout.f8844b.getText())) {
            ActivateSearchBarLayout.access$100(activateSearchBarLayout);
        } else {
            activateSearchBarLayout.b();
        }
    }
}
