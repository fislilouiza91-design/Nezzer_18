package com.aliexpress.android.aesearch.recommend.module.commonwaterfall.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import wt.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/commonwaterfall/ui/CommonRecommendTitleHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/aliexpress/android/aesearch/recommend/module/commonwaterfall/ui/c;", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CommonRecommendTitleHolder extends ANCHolder<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TextView a;

    public CommonRecommendTitleHolder(@NotNull TextView textView) {
        super(textView);
        this.a = textView;
        textView.setTextSize(15.0f);
        textView.setTextColor(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
        f.a aVar = f.a;
        Context context = textView.getContext();
        i.e(context, "context");
        int iA = aVar.a(context, 8.0f);
        textView.setPadding(iA, (iA * 3) / 2, iA, iA);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) {
        c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-439770563")) {
            iSurgeon.surgeon$dispatch("-439770563", new Object[]{this, cVar});
            return;
        }
        StaggeredGridLayoutManager.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = layoutParams instanceof StaggeredGridLayoutManager.LayoutParams ? layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setFullSpan(true);
        }
        String title = cVar != null ? cVar.getTitle() : null;
        if (title == null) {
            title = InitSecurityBridge.BLANK_STRING;
        }
        this.a.setText(title);
    }
}
