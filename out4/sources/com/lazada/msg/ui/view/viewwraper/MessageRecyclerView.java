package com.lazada.msg.ui.view.viewwraper;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.uikit.feature.view.TRecyclerView;
import xp1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MessageRecyclerView extends TRecyclerView implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public MessageRecyclerView(Context context) {
        this(context, null);
    }

    public void addMessageFooterView(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "714838769")) {
            iSurgeon.surgeon$dispatch("714838769", new Object[]{this, view});
        } else {
            super.addFooterView(view);
        }
    }

    public void addMessageHeaderView(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-881552029")) {
            iSurgeon.surgeon$dispatch("-881552029", new Object[]{this, view});
        } else {
            super.addHeaderView(view);
        }
    }

    public int getFooterViewsCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1042082564") ? ((Integer) iSurgeon.surgeon$dispatch("1042082564", new Object[]{this})).intValue() : super.getFooterViewsCount();
    }

    @Override // xp1.c
    public int getHeaderViewsCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1453926574") ? ((Integer) iSurgeon.surgeon$dispatch("-1453926574", new Object[]{this})).intValue() : super.getHeaderViewsCount();
    }

    @Override // xp1.c
    public RecyclerView.Adapter<? extends RecyclerView.ViewHolder> getRawAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1084526050") ? (RecyclerView.Adapter) iSurgeon.surgeon$dispatch("1084526050", new Object[]{this}) : super.getRawAdapter();
    }

    public boolean isHeaderOrFooter(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1903984021")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1903984021", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        return getAdapter() == null || i < getHeaderViewsCount() || i >= getAdapter().getItemCount() - getFooterViewsCount();
    }

    public boolean removeMessageFooterView(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-785672746") ? ((Boolean) iSurgeon.surgeon$dispatch("-785672746", new Object[]{this, view})).booleanValue() : removeFooterView(view);
    }

    public boolean removeMessageHeaderView(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1912903752") ? ((Boolean) iSurgeon.surgeon$dispatch("1912903752", new Object[]{this, view})).booleanValue() : removeHeaderView(view);
    }

    public MessageRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void addMessageFooterView(int i, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "783241904")) {
            iSurgeon.surgeon$dispatch("783241904", new Object[]{this, Integer.valueOf(i), view});
        } else {
            super.addFooterView(i, view);
        }
    }

    public void addMessageHeaderView(int i, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460232578")) {
            iSurgeon.surgeon$dispatch("-1460232578", new Object[]{this, Integer.valueOf(i), view});
        } else {
            super.addHeaderView(i, view);
        }
    }

    public MessageRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
