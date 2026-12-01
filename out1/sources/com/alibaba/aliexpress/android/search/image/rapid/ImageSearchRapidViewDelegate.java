package com.alibaba.aliexpress.android.search.image.rapid;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.anc.adapter.multitype.h;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ImageSearchRapidViewDelegate extends h<d, ImageSearchRapidHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final l8.a f7276a;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidViewDelegate$ImageSearchRapidHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ImageSearchRapidHolder extends BaseViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final ImageSearchRapidBarView f7277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f7278b;

        public ImageSearchRapidHolder(@NotNull ImageSearchRapidBarView imageSearchRapidBarView) {
            super(imageSearchRapidBarView);
            this.f7277a = imageSearchRapidBarView;
        }

        @NotNull
        public final ImageSearchRapidBarView S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1082823834") ? (ImageSearchRapidBarView) iSurgeon.surgeon$dispatch("-1082823834", new Object[]{this}) : this.f7277a;
        }

        public final boolean isStaggered() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1130512513") ? ((Boolean) iSurgeon.surgeon$dispatch("-1130512513", new Object[]{this})).booleanValue() : this.f7278b;
        }

        public final void setStaggered(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-63866863")) {
                iSurgeon.surgeon$dispatch("-63866863", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                this.f7278b = z10;
            }
        }
    }

    public ImageSearchRapidViewDelegate(@Nullable l8.a aVar) {
        this.f7276a = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i10) {
        ImageSearchRapidHolder imageSearchRapidHolder = (ImageSearchRapidHolder) viewHolder;
        d dVar = (d) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "777733955")) {
            iSurgeon.surgeon$dispatch("777733955", new Object[]{this, imageSearchRapidHolder, dVar, Integer.valueOf(i10)});
            return;
        }
        i.f(imageSearchRapidHolder, "holder");
        i.f(dVar, "item");
        imageSearchRapidHolder.S().bindData(dVar);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-726812607")) {
            return (ImageSearchRapidHolder) iSurgeon.surgeon$dispatch("-726812607", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i10)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        Context context2 = viewGroup.getContext();
        i.e(context2, "parent.context");
        return new ImageSearchRapidHolder(new ImageSearchRapidBarView(context2, this.f7276a));
    }
}
