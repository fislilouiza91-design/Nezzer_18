package com.alibaba.aliexpress.android.search.activate.nav.activate;

import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.a1;
import androidx.p002lifecycle.d1;
import androidx.p002lifecycle.v0;
import androidx.p002lifecycle.z0;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.activate.bean.ActivateTppResult;
import com.alibaba.aliexpress.android.search.activate.nav.view.ActivateAHEAdapterDelegate;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSearchActivatePresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchActivatePresenter.kt\ncom/alibaba/aliexpress/android/search/activate/nav/activate/SearchActivatePresenter\n+ 2 ANCAdapterHelper.kt\ncom/aliexpress/anc/core/container/ANCAdapterHelper\n+ 3 MultiTypeAdapter.kt\ncom/aliexpress/anc/adapter/MultiTypeAdapter\n*L\n1#1,138:1\n70#2,2:139\n72#2:143\n150#3,2:141\n*S KotlinDebug\n*F\n+ 1 SearchActivatePresenter.kt\ncom/alibaba/aliexpress/android/search/activate/nav/activate/SearchActivatePresenter\n*L\n64#1:139,2\n64#1:143\n64#1:141,2\n*E\n"})
public final class SearchActivatePresenter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ANCContainerView f6650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final a9.a f6651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ActivateAHEAdapterDelegate f6652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f6653d;

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final h.a f6654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final x0 f6655b;

        public a(@NotNull h.a aVar, @Nullable x0 x0Var) {
            this.f6654a = aVar;
            this.f6655b = x0Var;
        }

        @Override // androidx.lifecycle.z0.b
        public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
            return a1.a(this, cls, cVar);
        }

        @Override // androidx.lifecycle.z0.b
        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-574705939")) {
                return (T) iSurgeon.surgeon$dispatch("-574705939", new Object[]{this, cls});
            }
            kotlin.jvm.internal.i.f(cls, "modelClass");
            if (cls.isAssignableFrom(h.class)) {
                return (T) new h(this.f6654a, this.f6655b);
            }
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
    }

    public static final class b implements View.OnTouchListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(@Nullable View view, @NotNull MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "253502490")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("253502490", new Object[]{this, view, motionEvent})).booleanValue();
            }
            kotlin.jvm.internal.i.f(motionEvent, "event");
            if (motionEvent.getAction() == 2) {
                Object systemService = com.aidc.immortal.a.f6247a.getSystemService("input_method");
                kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).hideSoftInputFromWindow(SearchActivatePresenter.this.f6650a.getWindowToken(), 0);
            }
            return false;
        }
    }

    static {
        new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchActivatePresenter(@NotNull FragmentActivity fragmentActivity, @NotNull ANCContainerView aNCContainerView, @NotNull a9.a aVar) {
        kotlin.jvm.internal.i.f(aVar, "eventCenter");
        this.f6650a = aNCContainerView;
        this.f6651b = aVar;
        io.reactivex.disposables.a aVar2 = new io.reactivex.disposables.a();
        x0 x0VarB = k8.b.a.b(k8.b.f14397a, false, 6);
        Lifecycle lifecycle = fragmentActivity.getLifecycle();
        kotlin.jvm.internal.i.e(lifecycle, "activity.lifecycle");
        aNCContainerView.bindObserver(lifecycle);
        aNCContainerView.setEnabled(true);
        RecyclerView recyclerView = aNCContainerView.getRecyclerView();
        if (recyclerView != null) {
            int iA = com.aliexpress.service.utils.a.a(fragmentActivity, 100.0f);
            com.alibaba.aliexpress.android.search.activate.nav.view.b bVar = new com.alibaba.aliexpress.android.search.activate.nav.view.b();
            bVar.f6738a = iA;
            recyclerView.addItemDecoration(bVar);
        }
        ActivateAHEAdapterDelegate activateAHEAdapterDelegate = new ActivateAHEAdapterDelegate(x0VarB);
        com.aliexpress.component.ahe.event.a aVar3 = new com.aliexpress.component.ahe.event.a();
        aVar3.e(fragmentActivity instanceof ke.f ? (ke.f) fragmentActivity : null);
        activateAHEAdapterDelegate.A(aVar3);
        this.f6652c = activateAHEAdapterDelegate;
        RecyclerView recyclerView2 = aNCContainerView.getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.setItemAnimator(null);
        }
        ANCAdapterHelper adapterHelper = aNCContainerView.getAdapterHelper();
        activateAHEAdapterDelegate.setLifecycleOwner(adapterHelper.h());
        adapterHelper.g().E().k(IAncItemModel.class, activateAHEAdapterDelegate);
        ANCAdapterHelper adapterHelper2 = aNCContainerView.getAdapterHelper();
        IAncItemModel.Companion companion = IAncItemModel.Companion;
        c8.b.a aVar4 = c8.b.f4685a;
        adapterHelper2.n(new c8.b(), companion.viewTypeId(aVar4.a(), "nt_activation_search_history", CodeInputView.EMPTY_TEXT));
        aNCContainerView.getAdapterHelper().n(new c8.b(), companion.viewTypeId(aVar4.a(), "nt_activation_search_discovery", CodeInputView.EMPTY_TEXT));
        b bVar2 = new b();
        RecyclerView recyclerView3 = aNCContainerView.getRecyclerView();
        if (recyclerView3 != null) {
            recyclerView3.setOnTouchListener(bVar2);
        }
        h.a aVar5 = new h.a();
        aVar5.y(false);
        aVar5.A(false);
        h hVar = (h) d1.b(fragmentActivity, new a(aVar5, x0VarB)).a(h.class);
        this.f6653d = hVar;
        h.u1(hVar, aVar2);
        aNCContainerView.setViewModel(hVar);
        hVar.s1().f(fragmentActivity, new j(new l<List<? extends AHETemplateItem>, kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.activate.nav.activate.SearchActivatePresenter.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends AHETemplateItem>) obj);
                return kotlin.l.a;
            }

            public final void invoke(List<? extends AHETemplateItem> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "497600641")) {
                    iSurgeon.surgeon$dispatch("497600641", new Object[]{this, list});
                    return;
                }
                if (list != null) {
                    ActivateAHEAdapterDelegate activateAHEAdapterDelegate2 = SearchActivatePresenter.this.f6652c;
                    if (activateAHEAdapterDelegate2 != null) {
                        activateAHEAdapterDelegate2.x(list);
                    } else {
                        kotlin.jvm.internal.i.o("aheAdapterDelegate");
                        throw null;
                    }
                }
            }
        }, 0));
        hVar.r1().f(fragmentActivity, new k(new l<ActivateTppResult, kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.activate.nav.activate.SearchActivatePresenter.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ActivateTppResult) obj);
                return kotlin.l.a;
            }

            public final void invoke(ActivateTppResult activateTppResult) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "240481154")) {
                    iSurgeon.surgeon$dispatch("240481154", new Object[]{this, activateTppResult});
                } else if (activateTppResult != null) {
                    SearchActivatePresenter.this.f6651b.c(new rb.d(SearchEventType.ACT_SEARCH_DOOR_REFRESH, new z7.a(activateTppResult), null, new Object[0], 4));
                }
            }
        }, 0));
        hVar.v1(fragmentActivity.getIntent());
    }

    public static void a(AnonymousClass3 anonymousClass3, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1760500780")) {
            iSurgeon.surgeon$dispatch("1760500780", new Object[]{anonymousClass3, obj});
        } else {
            anonymousClass3.invoke(obj);
        }
    }

    public static void b(AnonymousClass2 anonymousClass2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1322491277")) {
            iSurgeon.surgeon$dispatch("1322491277", new Object[]{anonymousClass2, obj});
        } else {
            anonymousClass2.invoke(obj);
        }
    }

    public final void c(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "903341806")) {
            iSurgeon.surgeon$dispatch("903341806", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        ANCContainerView aNCContainerView = this.f6650a;
        if (z10) {
            aNCContainerView.setVisibility(0);
        } else {
            aNCContainerView.setVisibility(8);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1211726828")) {
            iSurgeon.surgeon$dispatch("-1211726828", new Object[]{this});
            return;
        }
        h hVar = this.f6653d;
        if (hVar != null) {
            hVar.l0(null);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }
}
