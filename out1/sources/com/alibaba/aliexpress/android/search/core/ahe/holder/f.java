package com.alibaba.aliexpress.android.search.core.ahe.holder;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.g0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ahe.jscore.sdk.util.ScreenUtil;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.net.datasource.ListStyle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f6870a = new f();

    public final int a(@Nullable Context context, @Nullable w9.b bVar, @Nullable RecyclerView recyclerView, @Nullable View view, boolean z10, @Nullable AHEListBean aHEListBean) {
        String bizType;
        int spanCount;
        int spanCount2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124541001")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-124541001", new Object[]{this, context, bVar, recyclerView, view, Boolean.valueOf(z10), aHEListBean})).intValue();
        }
        if (context == null) {
            return 0;
        }
        wt.f.a aVar = wt.f.a;
        if (view == null) {
            return !z10 ? (ScreenUtil.getScreenWidth(context) - (aVar.a(context, 6.0f) * 3)) / 2 : ScreenUtil.getScreenWidth(context);
        }
        if (recyclerView == null) {
            return !z10 ? (ScreenUtil.getScreenWidth(context) - (aVar.a(context, 6.0f) * 3)) / 2 : ScreenUtil.getScreenWidth(context);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-837194876")) {
            return ((Integer) iSurgeon2.surgeon$dispatch("-837194876", new Object[]{this, context, bVar, recyclerView, Boolean.valueOf(z10), aHEListBean})).intValue();
        }
        if (z10) {
            if ((aHEListBean != null ? aHEListBean.getDisplayStyle() : null) == ListStyle.LIST) {
                int iA = n8.a.f14870a.a();
                if (recyclerView.getItemDecorationCount() > 0) {
                    RecyclerView.ItemDecoration itemDecorationAt = recyclerView.getItemDecorationAt(0);
                    kotlin.jvm.internal.i.e(itemDecorationAt, "recyclerView.getItemDecorationAt(0)");
                    if (itemDecorationAt instanceof tt.a) {
                        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                        if (layoutManager == null) {
                            return c(iA, context);
                        }
                        if ((layoutManager instanceof StaggeredGridLayoutManager) && (spanCount2 = ((StaggeredGridLayoutManager) layoutManager).getSpanCount()) > 0) {
                            return (recyclerView.getMeasuredWidth() - (iA * spanCount2)) - (recyclerView.getPaddingLeft() + recyclerView.getPaddingRight());
                        }
                    }
                }
            }
            return recyclerView.getPaddingLeft() + (recyclerView.getMeasuredWidth() - recyclerView.getPaddingRight());
        }
        int iA2 = n8.a.f14870a.a();
        if (recyclerView.getItemDecorationCount() > 0) {
            RecyclerView.ItemDecoration itemDecorationAt2 = recyclerView.getItemDecorationAt(0);
            kotlin.jvm.internal.i.e(itemDecorationAt2, "recyclerView.getItemDecorationAt(0)");
            if (itemDecorationAt2 instanceof tt.a) {
                RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
                if (layoutManager2 == null) {
                    return c(iA2, context);
                }
                if ((layoutManager2 instanceof StaggeredGridLayoutManager) && (spanCount = ((StaggeredGridLayoutManager) layoutManager2).getSpanCount()) > 0) {
                    return ((recyclerView.getMeasuredWidth() - ((1 + spanCount) * iA2)) - (recyclerView.getPaddingLeft() + recyclerView.getPaddingRight())) / spanCount;
                }
            }
        } else {
            String pageName = bVar != null ? bVar.getPageName() : null;
            StringBuilder sb2 = new StringBuilder("result is null : ");
            sb2.append(bVar == null);
            String string = sb2.toString();
            if (bVar == null || (bizType = bVar.getBizType()) == null) {
                bizType = "productList";
            }
            sb.a.C0186a.b(30004, 2, pageName, string, i0.g(new Pair[]{new Pair("scenario", bizType)}));
        }
        return c(iA2, context);
    }

    public final int b(@Nullable Context context, @Nullable w9.b bVar, @Nullable RecyclerView recyclerView, @Nullable View view, boolean z10) {
        int spanCount;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "899088081")) {
            return ((Integer) iSurgeon.surgeon$dispatch("899088081", new Object[]{this, context, bVar, recyclerView, view, Boolean.valueOf(z10)})).intValue();
        }
        if (context == null) {
            return 0;
        }
        wt.f.a aVar = wt.f.a;
        if (view == null) {
            return !z10 ? (ScreenUtil.getScreenWidth(context) - (aVar.a(context, 6.0f) * 3)) / 2 : ScreenUtil.getScreenWidth(context);
        }
        if (recyclerView == null) {
            return !z10 ? (ScreenUtil.getScreenWidth(context) - (aVar.a(context, 6.0f) * 3)) / 2 : ScreenUtil.getScreenWidth(context);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "707821530")) {
            return ((Integer) iSurgeon2.surgeon$dispatch("707821530", new Object[]{this, context, bVar, recyclerView, Boolean.valueOf(z10)})).intValue();
        }
        if (z10) {
            return recyclerView.getPaddingLeft() + (recyclerView.getMeasuredWidth() - recyclerView.getPaddingRight());
        }
        int iA = n8.a.f14870a.a();
        if (recyclerView.getItemDecorationCount() > 0) {
            RecyclerView.ItemDecoration itemDecorationAt = recyclerView.getItemDecorationAt(0);
            kotlin.jvm.internal.i.e(itemDecorationAt, "recyclerView.getItemDecorationAt(0)");
            if (itemDecorationAt instanceof tt.a) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager == null) {
                    return c(iA, context);
                }
                if ((layoutManager instanceof StaggeredGridLayoutManager) && (spanCount = ((StaggeredGridLayoutManager) layoutManager).getSpanCount()) > 0) {
                    return g0.a(iA, 2, recyclerView.getMeasuredWidth() - ((spanCount - 1) * iA), spanCount);
                }
            }
        } else {
            sb.a.C0186a.b(30004, 10, bVar != null ? bVar.getPageName() : null, null, i0.g(new Pair[]{new Pair("scenario", bVar != null ? bVar.getBizType() : null)}));
        }
        return c(iA, context);
    }

    public final int c(int i10, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1258026003")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1258026003", new Object[]{this, context, Integer.valueOf(i10)})).intValue();
        }
        if (context == null) {
            return 0;
        }
        return g0.a(i10, 3, ScreenUtil.getScreenWidth(context), 2);
    }
}
