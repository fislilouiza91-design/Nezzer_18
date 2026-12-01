package com.aliexpress.android.aesearch.common.searchbar.service;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.aesearch.common.searchbar.ui.e;
import com.aliexpress.android.aesearch.common.searchbar.viewmodel.CommonSearchBarViewModel;
import com.aliexpress.android.aesearch.service.searchbar.SearchBarOptions;
import gy.h;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchBarViewImpl implements mz.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final CommonSearchBarViewModel a;

    @NotNull
    public final FrameLayout b;

    @NotNull
    public final CommonSearchBar c;
    public boolean d;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.common.searchbar.service.SearchBarViewImpl$4, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements kv1.a<l> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AnonymousClass4(Object obj) {
            super(0, obj, SearchBarViewImpl.class, "resumeCarousel", "resumeCarousel()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m396invoke();
            return l.a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m396invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1956771575")) {
                iSurgeon.surgeon$dispatch("1956771575", new Object[]{this});
            } else {
                SearchBarViewImpl.d((SearchBarViewImpl) ((CallableReference) this).receiver);
            }
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.common.searchbar.service.SearchBarViewImpl$5, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements kv1.a<l> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AnonymousClass5(Object obj) {
            super(0, obj, SearchBarViewImpl.class, "pauseCarousel", "pauseCarousel()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m397invoke();
            return l.a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m397invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2085854294")) {
                iSurgeon.surgeon$dispatch("2085854294", new Object[]{this});
            } else {
                SearchBarViewImpl.c((SearchBarViewImpl) ((CallableReference) this).receiver);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [com.aliexpress.android.aesearch.common.searchbar.service.SearchBarViewImpl$2] */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.aliexpress.android.aesearch.common.searchbar.service.SearchBarViewImpl$3] */
    public SearchBarViewImpl(@NotNull Context context, @NotNull SearchBarOptions searchBarOptions, @Nullable mz.b bVar) {
        CommonSearchBarViewModel commonSearchBarViewModel = new CommonSearchBarViewModel(searchBarOptions, new com.aliexpress.android.aesearch.common.searchbar.repo.b(), new com.aliexpress.android.aesearch.common.searchbar.ui.a(context), new com.aliexpress.android.aesearch.common.searchbar.ui.b(), new e());
        this.a = commonSearchBarViewModel;
        FrameLayout frameLayout = new FrameLayout(context);
        Integer numN = searchBarOptions.n();
        frameLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(numN != null ? (int) (numN.intValue() * frameLayout.getResources().getDisplayMetrics().density) : -1, -2));
        this.b = frameLayout;
        CommonSearchBar commonSearchBarA = new CommonSearchBar.a(context, frameLayout).b(searchBarOptions).a();
        this.c = commonSearchBarA;
        commonSearchBarViewModel.u(bVar != null ? new a(bVar) : null);
        commonSearchBarViewModel.w(new p<h, Boolean, l>() { // from class: com.aliexpress.android.aesearch.common.searchbar.service.SearchBarViewImpl.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((h) obj, ((Boolean) obj2).booleanValue());
                return l.a;
            }

            public final void invoke(@NotNull h hVar, boolean z) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-171479730")) {
                    iSurgeon.surgeon$dispatch("-171479730", new Object[]{this, hVar, Boolean.valueOf(z)});
                } else {
                    i.f(hVar, "display");
                    SearchBarViewImpl.this.c.updateShading(hVar, z);
                }
            }
        });
        commonSearchBarViewModel.v(new kv1.l<gy.b, l>() { // from class: com.aliexpress.android.aesearch.common.searchbar.service.SearchBarViewImpl.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((gy.b) obj);
                return l.a;
            }

            public final void invoke(@NotNull gy.b bVar2) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-486751491")) {
                    iSurgeon.surgeon$dispatch("-486751491", new Object[]{this, bVar2});
                    return;
                }
                i.f(bVar2, "state");
                SearchBarViewImpl.this.c.updateAppearance(bVar2.b(), bVar2.c());
                SearchBarViewImpl.this.c.updateBackArrowColor(bVar2.a(), bVar2.c());
            }
        });
        commonSearchBarA.setListener(new b(commonSearchBarViewModel));
        commonSearchBarA.setLifecycleCallbacks$harness_ae_search_common_release(new AnonymousClass4(this), new AnonymousClass5(this));
        commonSearchBarViewModel.y();
    }

    public static final void c(SearchBarViewImpl searchBarViewImpl) {
        searchBarViewImpl.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-199973195")) {
            iSurgeon.surgeon$dispatch("-199973195", new Object[]{searchBarViewImpl});
        } else {
            if (searchBarViewImpl.d) {
                return;
            }
            searchBarViewImpl.a.o();
        }
    }

    public static final void d(SearchBarViewImpl searchBarViewImpl) {
        searchBarViewImpl.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1662362098")) {
            iSurgeon.surgeon$dispatch("1662362098", new Object[]{searchBarViewImpl});
        } else {
            if (searchBarViewImpl.d) {
                return;
            }
            searchBarViewImpl.a.n();
        }
    }

    @Override // mz.a
    public final void a(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1440189859")) {
            iSurgeon.surgeon$dispatch("-1440189859", new Object[]{this, Float.valueOf(f), Boolean.TRUE});
        } else {
            if (this.d) {
                return;
            }
            this.c.applyStyleVariant(f, true);
        }
    }

    @Override // mz.a
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1092991760")) {
            iSurgeon.surgeon$dispatch("1092991760", new Object[]{this});
        } else {
            if (this.d) {
                return;
            }
            this.a.l();
        }
    }

    @Override // mz.a
    public final void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-173445583")) {
            iSurgeon.surgeon$dispatch("-173445583", new Object[]{this});
            return;
        }
        if (this.d) {
            return;
        }
        this.d = true;
        CommonSearchBar commonSearchBar = this.c;
        commonSearchBar.clearLifecycleCallbacks$harness_ae_search_common_release();
        this.a.f();
        commonSearchBar.cancelKeywordTextAnimation$harness_ae_search_common_release();
        commonSearchBar.setListener(null);
    }

    @Override // mz.a
    @NotNull
    public final View getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "18818994") ? (View) iSurgeon.surgeon$dispatch("18818994", new Object[]{this}) : this.b;
    }

    @Override // mz.a
    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1884849740")) {
            iSurgeon.surgeon$dispatch("-1884849740", new Object[]{this});
        } else {
            if (this.d) {
                return;
            }
            CommonSearchBar commonSearchBar = this.c;
            commonSearchBar.pauseForHostVisibility$harness_ae_search_common_release();
            commonSearchBar.cancelKeywordTextAnimation$harness_ae_search_common_release();
        }
    }

    @Override // mz.a
    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-947980589")) {
            iSurgeon.surgeon$dispatch("-947980589", new Object[]{this});
        } else {
            if (this.d) {
                return;
            }
            this.c.resumeForHostVisibility$harness_ae_search_common_release();
        }
    }
}
