package com.aliexpress.module.myae.floors.ahewaterfall;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.module.myae.anc.ANCMyAEMixFragment$registerFloors$1;
import com.aliexpress.module.myae.floors.waterfall.ANCWaterfallFloorViewModel;
import com.aliexpress.module.myae.floors.waterfall.data.TabInfoItem;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/module/myae/floors/ahewaterfall/ANCAHEWaterfallViewHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/aliexpress/module/myae/floors/waterfall/ANCWaterfallFloorViewModel;", "module-account_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ANCAHEWaterfallViewHolder extends ANCHolder<ANCWaterfallFloorViewModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final x0 f32572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ANCMyAEMixFragment$registerFloors$1 f32573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Activity f32574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TabLayout f32575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewPager2 f32576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public a f32578g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ANCAHEWaterfallViewHolder(@NotNull View itemView, @NotNull x0 mEngine, @NotNull ANCMyAEMixFragment$registerFloors$1 refreshPage, @NotNull Activity hostActivity) {
        super(itemView);
        i.f(itemView, "itemView");
        i.f(mEngine, "mEngine");
        i.f(refreshPage, "refreshPage");
        i.f(hostActivity, "hostActivity");
        this.f32572a = mEngine;
        this.f32573b = refreshPage;
        this.f32574c = hostActivity;
        TabLayout tabLayout = (TabLayout) itemView.findViewById(2131365150);
        this.f32575d = tabLayout;
        this.f32576e = (ViewPager2) itemView.findViewById(2131368501);
        tabLayout.addOnTabSelectedListener((TabLayout.d) new e(this));
        tabLayout.setOnTouchListener(new c());
    }

    public static void S(List tabList, TabLayout.h tab, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1400219754")) {
            iSurgeon.surgeon$dispatch("-1400219754", new Object[]{tabList, tab, Integer.valueOf(i12)});
            return;
        }
        i.f(tabList, "$tabList");
        i.f(tab, "tab");
        if (i12 < tabList.size()) {
            tab.c(((TabInfoItem) tabList.get(i12)).getDisplayName());
            tab.f45906a = ((TabInfoItem) tabList.get(i12)).requestType;
        }
    }

    public static boolean T(View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-338060593")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-338060593", new Object[]{view, motionEvent})).booleanValue();
        }
        return true;
    }

    public static final void U(ANCAHEWaterfallViewHolder aNCAHEWaterfallViewHolder, TabLayout tabLayout, int i12, boolean z12) {
        Typeface typefaceB;
        aNCAHEWaterfallViewHolder.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432587604")) {
            iSurgeon.surgeon$dispatch("1432587604", new Object[]{aNCAHEWaterfallViewHolder, tabLayout, Integer.valueOf(i12), Boolean.valueOf(z12)});
            return;
        }
        if (tabLayout.getChildCount() < 1) {
            return;
        }
        View childAt = tabLayout.getChildAt(0);
        i.d(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) childAt;
        if (viewGroup.getChildCount() < i12 + 1) {
            return;
        }
        View childAt2 = viewGroup.getChildAt(i12);
        i.d(childAt2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) childAt2;
        int childCount = viewGroup2.getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt3 = viewGroup2.getChildAt(i13);
            if (childAt3 instanceof TextView) {
                if (z12) {
                    v7.a.C1013a c1013a = v7.a.f71345c;
                    Context context = tabLayout.getContext();
                    i.e(context, "tabLayout.context");
                    c1013a.getClass();
                    typefaceB = v7.a.C1013a.b(1, context);
                    if (typefaceB == null) {
                        typefaceB = Typeface.DEFAULT_BOLD;
                    }
                } else {
                    v7.a.C1013a c1013a2 = v7.a.f71345c;
                    Context context2 = tabLayout.getContext();
                    i.e(context2, "tabLayout.context");
                    c1013a2.getClass();
                    typefaceB = v7.a.C1013a.b(0, context2);
                    if (typefaceB == null) {
                        typefaceB = Typeface.DEFAULT;
                    }
                }
                ((TextView) childAt3).setTypeface(typefaceB);
                return;
            }
        }
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) {
        ANCWaterfallFloorViewModel aNCWaterfallFloorViewModel = (ANCWaterfallFloorViewModel) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "917650668")) {
            iSurgeon.surgeon$dispatch("917650668", new Object[]{this, aNCWaterfallFloorViewModel});
            return;
        }
        if (aNCWaterfallFloorViewModel != null) {
            boolean z12 = aNCWaterfallFloorViewModel.isScrollable() != this.f32577f;
            this.f32577f = aNCWaterfallFloorViewModel.isScrollable();
            if (this.f32578g == null || z12) {
                if (aNCWaterfallFloorViewModel.isScrollable()) {
                    this.itemView.getLayoutParams().height = -1;
                } else {
                    this.itemView.getLayoutParams().height = -2;
                }
                TabLayout tabLayout = this.f32575d;
                tabLayout.removeAllTabs();
                a aVar2 = new a(this.f32572a, aNCWaterfallFloorViewModel, aNCWaterfallFloorViewModel.T0(), this.f32573b, this.f32574c);
                this.f32578g = aVar2;
                ViewPager2 viewPager2 = this.f32576e;
                viewPager2.setAdapter(aVar2);
                viewPager2.setUserInputEnabled(false);
                final List<TabInfoItem> listU0 = aNCWaterfallFloorViewModel.U0();
                if (listU0 == null) {
                    listU0 = EmptyList.INSTANCE;
                }
                a aVar3 = this.f32578g;
                i.c(aVar3);
                aVar3.p(listU0);
                new com.google.android.material.tabs.d(tabLayout, viewPager2, true, new com.google.android.material.tabs.d.b() { // from class: com.aliexpress.module.myae.floors.ahewaterfall.d
                    @Override // com.google.android.material.tabs.d.b
                    public final void l(TabLayout.h hVar, int i12) {
                        ANCAHEWaterfallViewHolder.S(listU0, hVar, i12);
                    }
                }).a();
            }
        }
    }
}
