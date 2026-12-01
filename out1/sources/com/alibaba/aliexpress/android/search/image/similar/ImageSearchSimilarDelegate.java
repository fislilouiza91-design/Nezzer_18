package com.alibaba.aliexpress.android.search.image.similar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import ke.f;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ImageSearchSimilarDelegate extends st.a<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final f f7307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final com.alibaba.aliexpress.android.search.image.presenter.b f7308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final l8.a f7309c;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/similar/ImageSearchSimilarDelegate$ImageSearchSimilarHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/alibaba/aliexpress/android/search/image/similar/a;", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ImageSearchSimilarHolder extends ANCHolder<a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final ImageSearchHeaderView f7310a;

        public ImageSearchSimilarHolder(ImageSearchHeaderView imageSearchHeaderView) {
            super(imageSearchHeaderView);
            this.f7310a = imageSearchHeaderView;
        }

        public final void onBind(dt.a aVar) {
            ImageSearchSimilarBeanV3 imageSearchSimilarBeanV3N0;
            a aVar2 = (a) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1991259169")) {
                iSurgeon.surgeon$dispatch("1991259169", new Object[]{this, aVar2});
                return;
            }
            if (aVar2 == null || (imageSearchSimilarBeanV3N0 = aVar2.N0()) == null) {
                return;
            }
            ImageSearchSimilarDelegate imageSearchSimilarDelegate = ImageSearchSimilarDelegate.this;
            f fVar = imageSearchSimilarDelegate.f7307a;
            String page = fVar.getPage();
            String str = CodeInputView.EMPTY_TEXT;
            if (page == null) {
                page = CodeInputView.EMPTY_TEXT;
            }
            String spm_b = fVar.getSPM_B();
            if (spm_b != null) {
                str = spm_b;
            }
            ImageSearchHeaderView imageSearchHeaderView = this.f7310a;
            imageSearchHeaderView.initView(page, str);
            imageSearchHeaderView.showData(imageSearchSimilarBeanV3N0, null, imageSearchSimilarDelegate.f7308b, imageSearchSimilarDelegate.f7309c);
        }
    }

    public ImageSearchSimilarDelegate(@NotNull f fVar, @Nullable com.alibaba.aliexpress.android.search.image.presenter.b bVar, @NotNull l8.a aVar) {
        i.f(fVar, "pageTrack");
        i.f(aVar, "searchAdapter");
        this.f7307a = fVar;
        this.f7308b = bVar;
        this.f7309c = aVar;
    }

    @NotNull
    public final ANCHolder<a> create(@NotNull ViewGroup viewGroup) {
        int i10 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798491024")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("1798491024", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        Context context = viewGroup.getContext();
        i.e(context, "parent.context");
        AttributeSet attributeSet = null;
        ImageSearchHeaderView imageSearchHeaderView = new ImageSearchHeaderView(context, attributeSet, i10, attributeSet);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.bottomMargin = com.aliexpress.service.utils.a.a(imageSearchHeaderView.getContext(), 8.0f);
        marginLayoutParams.leftMargin = com.aliexpress.service.utils.a.a(imageSearchHeaderView.getContext(), 16.0f);
        marginLayoutParams.rightMargin = com.aliexpress.service.utils.a.a(imageSearchHeaderView.getContext(), 16.0f);
        imageSearchHeaderView.setLayoutParams(marginLayoutParams);
        return new ImageSearchSimilarHolder(imageSearchHeaderView);
    }
}
