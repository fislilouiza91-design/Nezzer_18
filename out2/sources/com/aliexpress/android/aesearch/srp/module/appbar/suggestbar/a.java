package com.aliexpress.android.aesearch.srp.module.appbar.suggestbar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.h;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import kotlin.Pair;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends h<b, SuggestQueryHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SearchEventBus a;

    public a(@NotNull SearchEventBus searchEventBus) {
        i.f(searchEventBus, "eventBus");
        this.a = searchEventBus;
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i) {
        SuggestQueryHolder suggestQueryHolder = (SuggestQueryHolder) viewHolder;
        b bVar = (b) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2032183691")) {
            iSurgeon.surgeon$dispatch("-2032183691", new Object[]{this, suggestQueryHolder, bVar, Integer.valueOf(i)});
            return;
        }
        i.f(suggestQueryHolder, "holder");
        i.f(bVar, "item");
        suggestQueryHolder.U(bVar);
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [com.aliexpress.android.aesearch.srp.module.appbar.suggestbar.SuggestQueryDelegate$onCreateViewHolder$1] */
    @Override // com.aliexpress.anc.adapter.multitype.c
    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2097140292")) {
            return (SuggestQueryHolder) iSurgeon.surgeon$dispatch("-2097140292", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        View viewInflate = layoutInflater.inflate(2131559282, viewGroup, false);
        i.e(viewInflate, "view");
        return new SuggestQueryHolder(viewInflate, new p<String, String, l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.suggestbar.SuggestQueryDelegate$onCreateViewHolder$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, (String) obj2);
                return l.a;
            }

            public final void invoke(@NotNull String str, @NotNull String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "617656480")) {
                    iSurgeon2.surgeon$dispatch("617656480", new Object[]{this, str, str2});
                    return;
                }
                i.f(str, "key");
                i.f(str2, "value");
                this.this$0.a.c(new z10.i((Pair<String, String>[]) new Pair[]{new Pair(str, str2)}), "event_page_refresh");
            }
        });
    }
}
