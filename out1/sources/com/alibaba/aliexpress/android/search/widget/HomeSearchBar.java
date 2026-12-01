package com.alibaba.aliexpress.android.search.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.OnLifecycleEvent;
import androidx.p002lifecycle.w;
import androidx.p002lifecycle.x;
import com.alibaba.aliexpress.android.search.nav.SearchActivity;
import com.alibaba.aliexpress.android.search.view.FloatingSearchView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.search.service.ISearchService;
import com.aliexpress.module.search.service.widget.ISearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class HomeSearchBar implements ISearchBar, w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f7585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FloatingSearchView f7586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f7587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f7588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f7589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f7590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f7591g;

    public HomeSearchBar(String str, Context context, ViewGroup viewGroup, boolean z10) {
        this.f7590f = str;
        ViewGroup viewGroup2 = (ViewGroup) LayoutInflater.from(context).inflate(2131560625, viewGroup, z10).findViewById(2131366232);
        this.f7585a = viewGroup2;
        FloatingSearchView floatingSearchView = (FloatingSearchView) viewGroup2.findViewById(2131363589);
        this.f7586b = floatingSearchView;
        this.f7587c = (ViewGroup) viewGroup2.findViewById(2131366232);
        View viewFindViewById = viewGroup2.findViewById(2131365025);
        this.f7588d = viewFindViewById;
        this.f7589e = viewGroup2.findViewById(2131368239);
        this.f7591g = (ImageView) viewGroup2.findViewById(2131365024);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "954215532")) {
            iSurgeon.surgeon$dispatch("954215532", new Object[]{this, context});
        } else {
            if (floatingSearchView != null) {
                floatingSearchView.setLeftClickListener(new e(this, context));
                floatingSearchView.setRighClickListener(new f(this, context));
                floatingSearchView.setSearchHintClickListener(new g(this, context));
            }
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new h(this, context));
            }
        }
        if (context instanceof x) {
            ((x) context).getLifecycle().a(this);
        }
    }

    public static void a(HomeSearchBar homeSearchBar, Context context) {
        homeSearchBar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1288011127")) {
            iSurgeon.surgeon$dispatch("-1288011127", new Object[]{homeSearchBar, context});
            return;
        }
        if (context != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(SearchActivity.KEY_BACK_RELOAD_HINT, false);
            a9.f.a(context, bundle, "https://m.aliexpress.com/app/search.htm");
        }
        try {
            ke.i.D(homeSearchBar.f7590f, "ClickSearch");
        } catch (Exception unused) {
        }
    }

    public final void attatchParent(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "376299246")) {
            iSurgeon.surgeon$dispatch("376299246", new Object[]{this, viewGroup});
        } else {
            viewGroup.addView(this.f7585a);
        }
    }

    public final ViewGroup getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-345110306") ? (ViewGroup) iSurgeon.surgeon$dispatch("-345110306", new Object[]{this}) : this.f7585a;
    }

    public final void offsetHeight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1903077403")) {
            iSurgeon.surgeon$dispatch("-1903077403", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        ViewGroup viewGroup = this.f7587c;
        if (viewGroup.getLayoutParams() == null || i10 <= 0) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).setMargins(0, i10, 0, 0);
    }

    public final void onDestroy(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1858108015")) {
            iSurgeon.surgeon$dispatch("-1858108015", new Object[]{this, context});
            return;
        }
        try {
            if (context instanceof x) {
                ((x) context).getLifecycle().c(this);
            }
        } catch (Exception e10) {
            ph.e.i("HomeSearchBar", a8.a.a(CodeInputView.EMPTY_TEXT, e10));
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1567403419")) {
            iSurgeon.surgeon$dispatch("1567403419", new Object[]{this});
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1302315060")) {
            iSurgeon.surgeon$dispatch("-1302315060", new Object[]{this});
            return;
        }
        FloatingSearchView floatingSearchView = this.f7586b;
        if (floatingSearchView != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "455163174")) {
                iSurgeon2.surgeon$dispatch("455163174", new Object[]{this});
            } else {
                floatingSearchView.setHintVisible(true);
                floatingSearchView.setMarqueenVisible(false);
                ISearchService iSearchService = (ISearchService) li.a.f14610b.a(ISearchService.class);
                if (iSearchService != null) {
                    iSearchService.asycGetSearchBoxHintData(new i(this), true);
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1664139271")) {
            iSurgeon3.surgeon$dispatch("-1664139271", new Object[]{this});
            return;
        }
        boolean zA = ib0.a.c().a("search.new.feature", true);
        View view = this.f7589e;
        if (view != null) {
            if (zA) {
                view.setVisibility(0);
            } else {
                view.setVisibility(8);
            }
        }
    }

    public final void removeFromParent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1917081504")) {
            iSurgeon.surgeon$dispatch("1917081504", new Object[]{this});
            return;
        }
        ViewGroup viewGroup = this.f7585a;
        if (viewGroup.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewGroup.getParent()).removeView(viewGroup);
        }
    }

    public final void showNewHomeSearchBar(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1459549733")) {
            iSurgeon.surgeon$dispatch("1459549733", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        FloatingSearchView floatingSearchView = this.f7586b;
        floatingSearchView.showBackgroundResource(2131231254);
        floatingSearchView.setLeftActionIcon(2131233920);
        floatingSearchView.setLeftActionIconVisible(false);
        floatingSearchView.setRightActionIconVisible(true);
        ImageView imageView = this.f7591g;
        if (z10) {
            imageView.setImageResource(2131233922);
        } else {
            imageView.setImageResource(2131233921);
        }
        imageView.getLayoutParams().width = com.aliexpress.service.utils.a.a(imageView.getContext(), 30.0f);
        imageView.getLayoutParams().height = com.aliexpress.service.utils.a.a(imageView.getContext(), 30.0f);
        imageView.requestLayout();
        View view = this.f7589e;
        ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).setMarginEnd(com.aliexpress.service.utils.a.a(imageView.getContext(), 0.0f));
        ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = com.aliexpress.service.utils.a.a(imageView.getContext(), 2.0f);
    }

    public final void showNewHomeSearchBar() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1754034545")) {
            iSurgeon.surgeon$dispatch("-1754034545", new Object[]{this});
        } else {
            showNewHomeSearchBar(false);
        }
    }
}
