package com.ahe.android.hybridengine;

import android.content.Context;
import android.view.View;
import com.ahe.android.hybridengine.view.AHERecyclerEmptyView;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHERecyclerEmptyLayout extends AHELayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "870984340") ? (View) iSurgeon.surgeon$dispatch("870984340", new Object[]{this, context}) : new AHERecyclerEmptyView(context);
    }
}
