package com.alibaba.aliexpress.android.search.image.presenter;

import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.android.search.core.pop.feedback.FeedbackContainer;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageSearchV3Presenter f7265a;

    public k(ImageSearchV3Presenter imageSearchV3Presenter) {
        this.f7265a = imageSearchV3Presenter;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i10) {
        FeedbackContainer feedbackContainer;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "833712438")) {
            iSurgeon.surgeon$dispatch("833712438", new Object[]{this, recyclerView, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i10);
        ImageSearchV3Presenter imageSearchV3Presenter = this.f7265a;
        if (i10 != 0) {
            if (i10 == 1 && (feedbackContainer = imageSearchV3Presenter.f7217i) != null) {
                feedbackContainer.handleScrollStart(false);
                return;
            }
            return;
        }
        FeedbackContainer feedbackContainer2 = imageSearchV3Presenter.f7217i;
        if (feedbackContainer2 != null) {
            feedbackContainer2.handleScrollEnd();
        }
    }
}
