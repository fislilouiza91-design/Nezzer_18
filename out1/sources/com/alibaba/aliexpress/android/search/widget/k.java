package com.alibaba.aliexpress.android.search.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.AeSearchBarActionPointDTO;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends vb.a<AeSearchBarActionPointDTO, a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final class a extends vb.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final View f7610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final TextView f7611b;

        public a(@NotNull View view) {
            super(view);
            this.f7610a = view;
            View viewFindViewById = view.findViewById(2131366252);
            this.f7611b = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        }

        @Nullable
        public final TextView S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "164533365") ? (TextView) iSurgeon.surgeon$dispatch("164533365", new Object[]{this}) : this.f7611b;
        }
    }

    @Override // vb.a
    public final a p(ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "230001988") ? (a) iSurgeon.surgeon$dispatch("230001988", new Object[]{this, viewGroup, Integer.valueOf(i10)}) : new a(j.a(2131559594, viewGroup, viewGroup, "from(parent.context).inf…_shadding, parent, false)", false));
    }

    @Override // vb.a
    public final void q(vb.b bVar, int i10) {
        a aVar = (a) bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1148317051")) {
            iSurgeon.surgeon$dispatch("-1148317051", new Object[]{this, aVar, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "holder");
        TextView textViewS = aVar.S();
        if (textViewS == null) {
            return;
        }
        AeSearchBarActionPointDTO item = getItem(i10);
        textViewS.setText(item != null ? item.query : null);
    }
}
