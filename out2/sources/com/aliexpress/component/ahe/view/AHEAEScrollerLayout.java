package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.widget.AHEScrollLayoutBase;
import com.ahe.android.hybridengine.widget.AHEScrollerLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEScrollerLayout extends AHEScrollerLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected boolean mDisableContentOffsetReset;

    public void onRenderView(Context context, View view) {
        AHEScrollerLayout aHEScrollerLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-674714329")) {
            iSurgeon.surgeon$dispatch("-674714329", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (!(view instanceof RecyclerView) || (aHEScrollerLayout = (AHEScrollerLayout) getAHERuntimeContext().b0()) == null) {
            return;
        }
        AHENativeRecyclerView aHENativeRecyclerView = (AHENativeRecyclerView) view;
        setLayoutManager(context, aHEScrollerLayout, aHENativeRecyclerView);
        int contentOffset = aHEScrollerLayout.getContentOffset();
        if (getOrientation() == 1) {
            aHENativeRecyclerView.needScrollAfterLayout(0, contentOffset, ((AHEScrollLayoutBase) this).contentHorizontalLength, ((AHEScrollLayoutBase) this).contentVerticalLength);
        } else {
            aHENativeRecyclerView.needScrollAfterLayout(contentOffset, 0, ((AHEScrollLayoutBase) this).contentHorizontalLength, ((AHEScrollLayoutBase) this).contentVerticalLength);
        }
        setAdapter(aHEScrollerLayout, aHENativeRecyclerView, context);
        setScrollListener(aHEScrollerLayout, aHENativeRecyclerView);
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1437578846")) {
            iSurgeon.surgeon$dispatch("-1437578846", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        super.onSetIntAttribute(j, i);
        if (j == -7541569833091285454L) {
            this.mDisableContentOffsetReset = i == 1;
        }
    }

    public void setAdapter(AHEScrollerLayout aHEScrollerLayout, RecyclerView recyclerView, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1371615329")) {
            iSurgeon.surgeon$dispatch("-1371615329", new Object[]{this, aHEScrollerLayout, recyclerView, context});
            return;
        }
        AHEScrollerLayout.b adapter = recyclerView.getAdapter();
        if (adapter == null) {
            AHEScrollerLayout.b bVar = new AHEScrollerLayout.b(context, aHEScrollerLayout);
            bVar.setHasStableIds(true);
            bVar.u(((AHEScrollLayoutBase) this).itemWidgetNodes);
            recyclerView.setAdapter(bVar);
            return;
        }
        adapter.u(((AHEScrollLayoutBase) this).itemWidgetNodes);
        adapter.x(aHEScrollerLayout);
        if (!this.mDisableContentOffsetReset && ((AHEScrollerLayout) this).contentOffset <= -1) {
            ((AHENativeRecyclerView) recyclerView).needScrollAfterLayout(0, 0, ((AHEScrollLayoutBase) this).contentHorizontalLength, ((AHEScrollLayoutBase) this).contentVerticalLength);
        }
        adapter.notifyDataSetChanged();
    }
}
