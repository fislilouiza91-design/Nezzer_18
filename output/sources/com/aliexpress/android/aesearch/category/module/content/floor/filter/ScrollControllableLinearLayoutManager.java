package com.aliexpress.android.aesearch.category.module.content.floor.filter;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/category/module/content/floor/filter/ScrollControllableLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ScrollControllableLinearLayoutManager extends LinearLayoutManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f18329a;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1987422133")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1987422133", new Object[]{this})).booleanValue();
        }
        return this.f18329a && super.canScrollHorizontally();
    }

    public final void k(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-840322918")) {
            iSurgeon.surgeon$dispatch("-840322918", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f18329a = z12;
        }
    }
}
