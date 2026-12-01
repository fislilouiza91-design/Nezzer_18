package com.alibaba.aliexpress.android.search.core.tab;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.android.search.core.p4p.ProductTag;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import ke.i;
import kv1.l;
import rb.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends RecyclerView.Adapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RcmdTabBean f7200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f7202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l<d, kotlin.l> f7203d;

    public static class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f7204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f7205b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final View f7206c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final RemoteImageView f7207d;

        public a(View view) {
            super(view);
            this.f7204a = (TextView) view.findViewById(2131365717);
            this.f7205b = view.findViewById(2131365716);
            this.f7206c = view.findViewById(2131365719);
            this.f7207d = (RemoteImageView) view.findViewById(2131365715);
        }
    }

    public static void p(b bVar, int i10, RcmdTabData.TabItems tabItems) {
        if (i10 != bVar.f7201b) {
            bVar.f7203d.invoke(new d(SearchEventType.SEARCH_TAB_CLICK, null, null, Integer.valueOf(i10), com.alibaba.aliexpress.android.search.core.tab.a.f7192d.a(i10, bVar.f7200a)));
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1080668933")) {
                iSurgeon.surgeon$dispatch("-1080668933", new Object[]{bVar, Integer.valueOf(i10)});
            } else {
                bVar.f7201b = i10;
                bVar.notifyDataSetChanged();
            }
            HashMap map = new HashMap();
            String str = bVar.f7202c;
            if (str != null) {
                map.put("pvid", str);
            }
            if (tabItems.getUtlogMap() != null) {
                map.put("utLogMap", tabItems.getUtlogMap() + CodeInputView.EMPTY_TEXT);
            }
            i.F(null, "XRcmd-TabClick", map);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-563045199")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-563045199", new Object[]{this})).intValue();
        }
        RcmdTabBean rcmdTabBean = this.f7200a;
        if (rcmdTabBean == null || rcmdTabBean.getData() == null) {
            return 0;
        }
        return this.f7200a.getData().items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1140185688")) {
            iSurgeon.surgeon$dispatch("-1140185688", new Object[]{this, viewHolder, Integer.valueOf(i10)});
            return;
        }
        if (this.f7200a.getData() == null) {
            return;
        }
        a aVar = (a) viewHolder;
        final RcmdTabData.TabItems tabItems = this.f7200a.getData().items.get(i10);
        aVar.f7204a.setText(tabItems.itemTitle);
        RcmdTabData.TabType tabType = tabItems.tabType;
        if (tabType == null) {
            t(aVar, i10);
        } else if (this.f7201b == i10) {
            ProductTag productTag = tabType.selected;
            if (productTag != null) {
                u(aVar, productTag);
            } else {
                t(aVar, i10);
            }
        } else {
            ProductTag productTag2 = tabType.unSelected;
            if (productTag2 != null) {
                u(aVar, productTag2);
            } else {
                t(aVar, i10);
            }
        }
        aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: ua.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.alibaba.aliexpress.android.search.core.tab.b.p(this.f16464a, i10, tabItems);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "874382158") ? (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("874382158", new Object[]{this, viewGroup, Integer.valueOf(i10)}) : new a(ag0.i.a(viewGroup, 2131560621, viewGroup, false));
    }

    public final Boolean q(RcmdTabBean rcmdTabBean, ua.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66679490")) {
            return (Boolean) iSurgeon.surgeon$dispatch("-66679490", new Object[]{this, rcmdTabBean, dVar});
        }
        if (this.f7200a == rcmdTabBean) {
            return Boolean.FALSE;
        }
        this.f7200a = rcmdTabBean;
        this.f7203d = dVar.getFormat();
        return Boolean.TRUE;
    }

    public final void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1551763251")) {
            iSurgeon.surgeon$dispatch("1551763251", new Object[]{this, 0});
        } else {
            this.f7201b = 0;
        }
    }

    public final void t(a aVar, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-863992703")) {
            iSurgeon.surgeon$dispatch("-863992703", new Object[]{this, aVar, Integer.valueOf(i10)});
            return;
        }
        if (this.f7201b == i10) {
            TextView textView = aVar.f7204a;
            textView.setTextColor(textView.getResources().getColor(2131100032));
            aVar.f7204a.setTextSize(15.0f);
            aVar.f7205b.setVisibility(0);
        } else {
            TextView textView2 = aVar.f7204a;
            textView2.setTextColor(textView2.getResources().getColor(2131100919));
            aVar.f7204a.setTextSize(13.0f);
            aVar.f7205b.setVisibility(8);
        }
        if (i10 == getItemCount() - 1) {
            aVar.f7206c.setVisibility(8);
        } else {
            aVar.f7206c.setVisibility(0);
        }
    }

    public final void u(a aVar, ProductTag productTag) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1993677032")) {
            iSurgeon.surgeon$dispatch("1993677032", new Object[]{this, aVar, productTag});
            return;
        }
        if (productTag.tagImgHeight <= 0 || productTag.tagImgWidth <= 0) {
            return;
        }
        int iA = com.aliexpress.service.utils.a.a(aVar.itemView.getContext(), 32.0f);
        int i10 = (productTag.tagImgWidth * iA) / productTag.tagImgHeight;
        RemoteImageView remoteImageView = aVar.f7207d;
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) remoteImageView.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).height = iA;
        ((ViewGroup.MarginLayoutParams) layoutParams).width = i10;
        if (aVar.itemView.getContext() != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = com.aliexpress.service.utils.a.a(aVar.itemView.getContext(), 12.0f);
        }
        remoteImageView.setLayoutParams(layoutParams);
        remoteImageView.load(productTag.tagImgUrl);
        remoteImageView.setVisibility(0);
        aVar.f7204a.setVisibility(8);
        aVar.f7205b.setVisibility(8);
        aVar.f7206c.setVisibility(8);
    }
}
