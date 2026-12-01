package qa0;

import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.viewpager.widget.ViewPager;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.channel.hybrid.multitab.model.HybridMultiTabModel;
import com.aliexpress.channel.hybrid.multitab.model.HybridMultiTabs;
import com.aliexpress.channel.hybrid.multitab.view.TabLayoutV2;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.aliexpress.module.base.BaseChannelGopPresenter;
import java.util.List;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends ma0.a implements com.alibaba.aliexpress.masonry.track.visibility.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public HybridMultiTabs d;
    public ViewGroup e;
    public tj0.b f;

    public static final class a implements TabLayoutV2.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ e0 a;

        public a(e0 e0Var) {
            this.a = e0Var;
        }

        @Override // com.aliexpress.channel.hybrid.multitab.view.TabLayoutV2.b
        public final void a(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2133839108")) {
                iSurgeon.surgeon$dispatch("2133839108", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.a.m(Integer.valueOf(i));
            }
        }
    }

    /* JADX INFO: renamed from: qa0.b$b, reason: collision with other inner class name */
    public static final class C0187b implements TabLayoutV2.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ e0 a;

        public C0187b(e0 e0Var) {
            this.a = e0Var;
        }

        @Override // com.aliexpress.channel.hybrid.multitab.view.TabLayoutV2.c
        public final void a(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-752542255")) {
                iSurgeon.surgeon$dispatch("-752542255", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.a.m(Integer.valueOf(i));
            }
        }
    }

    public static final class c<T> implements f0<Integer> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void onChanged(Object obj) {
            Integer num = (Integer) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-658808438")) {
                iSurgeon.surgeon$dispatch("-658808438", new Object[]{this, num});
            } else {
                i.e(num, "selectIndex");
                b.k(b.this, num.intValue());
            }
        }
    }

    public static final class d<T> implements f0<HybridMultiTabs> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        public final void onChanged(Object obj) {
            HybridMultiTabs hybridMultiTabs = (HybridMultiTabs) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1551291613")) {
                iSurgeon.surgeon$dispatch("-1551291613", new Object[]{this, hybridMultiTabs});
            } else {
                i.e(hybridMultiTabs, "it");
                b.l(b.this, hybridMultiTabs);
            }
        }
    }

    public static final void k(b bVar, int i) {
        List<HybridMultiTabModel> items;
        HybridMultiTabModel hybridMultiTabModel;
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2144287840")) {
            iSurgeon.surgeon$dispatch("2144287840", new Object[]{bVar, Integer.valueOf(i)});
            return;
        }
        try {
            HybridMultiTabs hybridMultiTabs = bVar.d;
            l lVar = null;
            if (hybridMultiTabs != null && (items = hybridMultiTabs.getItems()) != null && (hybridMultiTabModel = items.get(i)) != null) {
                String backgroundImg = hybridMultiTabModel.getBackgroundImg();
                HybridMultiTabs hybridMultiTabs2 = bVar.d;
                if (hybridMultiTabs2 != null) {
                    hybridMultiTabs2.setSelectedIndex(i);
                }
                if (backgroundImg == null || TextUtils.isEmpty(backgroundImg)) {
                    tj0.b bVar2 = bVar.f;
                    if (bVar2 == null) {
                        i.o("dataBinder");
                        throw null;
                    }
                    bVar2.i(hybridMultiTabModel.getBackgroundColor());
                } else {
                    tj0.b bVar3 = bVar.f;
                    if (bVar3 == null) {
                        i.o("dataBinder");
                        throw null;
                    }
                    bVar3.h(backgroundImg);
                }
                pa0.a.a.a("changeNaviBackground, " + i + ", " + hybridMultiTabModel.getDarkMode());
                if (hybridMultiTabModel.isDarkIcon()) {
                    tj0.b bVar4 = bVar.f;
                    if (bVar4 == null) {
                        i.o("dataBinder");
                        throw null;
                    }
                    bVar4.r(2131364381, AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
                    tj0.b bVar5 = bVar.f;
                    if (bVar5 == null) {
                        i.o("dataBinder");
                        throw null;
                    }
                    bVar5.r(2131364108, AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
                } else {
                    tj0.b bVar6 = bVar.f;
                    if (bVar6 == null) {
                        i.o("dataBinder");
                        throw null;
                    }
                    bVar6.r(2131364381, -1);
                    tj0.b bVar7 = bVar.f;
                    if (bVar7 == null) {
                        i.o("dataBinder");
                        throw null;
                    }
                    bVar7.r(2131364108, -1);
                }
                tj0.b bVar8 = bVar.f;
                if (bVar8 == null) {
                    i.o("dataBinder");
                    throw null;
                }
                bVar8.m(true ^ com.aliexpress.service.utils.a.p(com.aidc.immortal.a.a));
                ViewGroup viewGroup = bVar.e;
                if (viewGroup == null) {
                    i.o("rootView");
                    throw null;
                }
                ((TabLayoutV2) viewGroup.findViewById(2131366676)).updateTabData(hybridMultiTabModel.getTextColor());
                lVar = l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static final void l(b bVar, HybridMultiTabs hybridMultiTabs) {
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1911017463")) {
            iSurgeon.surgeon$dispatch("1911017463", new Object[]{bVar, hybridMultiTabs});
            return;
        }
        pa0.a.C0181a c0181a = pa0.a.a;
        c0181a.a("renderPage");
        ViewGroup viewGroup = bVar.e;
        if (viewGroup == null) {
            i.o("rootView");
            throw null;
        }
        TabLayoutV2 tabLayoutV2 = (TabLayoutV2) viewGroup.findViewById(2131366676);
        ViewGroup viewGroup2 = bVar.e;
        if (viewGroup2 == null) {
            i.o("rootView");
            throw null;
        }
        ViewPager viewPager = (ViewPager) viewGroup2.findViewById(2131363833);
        tabLayoutV2.setData(hybridMultiTabs.getUITabLayoutData());
        i.e(viewPager, "mViewPager");
        tabLayoutV2.setupWithViewPager(viewPager);
        if (hybridMultiTabs.isSameData(bVar.d)) {
            c0181a.a("sameContent");
            return;
        }
        bVar.d = hybridMultiTabs;
        FragmentManager childFragmentManager = bVar.a().getChildFragmentManager();
        i.e(childFragmentManager, "fragment.childFragmentManager");
        List<HybridMultiTabModel> items = hybridMultiTabs.getItems();
        i.f(items, "tabList");
        pa0.c cVar = new pa0.c(childFragmentManager);
        cVar.g = items;
        viewPager.setAdapter(cVar);
        viewPager.setOffscreenPageLimit(2);
        BaseChannelGopPresenter baseChannelGopPresenterC = bVar.c();
        if (baseChannelGopPresenterC == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.channel.hybrid.multitab.MultiTabGopPresenter");
        }
        ((pa0.b) baseChannelGopPresenterC).w().m(Integer.valueOf(hybridMultiTabs.getSelectedIndex()));
        tj0.b bVar2 = bVar.f;
        if (bVar2 != null) {
            bVar2.s(2131364381, hybridMultiTabs.needShowSearchIcon());
        } else {
            i.o("dataBinder");
            throw null;
        }
    }

    @Override // ma0.a
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1338188958") ? (String) iSurgeon.surgeon$dispatch("1338188958", new Object[]{this}) : "HybridNaviBarDecoration";
    }

    @Override // ma0.a
    public final void g(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1264134394")) {
            iSurgeon.surgeon$dispatch("-1264134394", new Object[]{this, viewGroup});
            return;
        }
        super.g(viewGroup);
        a().getVisibilityLifecycle().b(this);
        this.e = viewGroup;
        this.f = new tj0.b(viewGroup);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1541467674")) {
            iSurgeon2.surgeon$dispatch("-1541467674", new Object[]{this});
            return;
        }
        tj0.b bVar = this.f;
        if (bVar == null) {
            i.o("dataBinder");
            throw null;
        }
        bVar.a(2131364381, new qa0.c(this));
        tj0.b bVar2 = this.f;
        if (bVar2 != null) {
            bVar2.a(2131364108, new qa0.d(this));
        } else {
            i.o("dataBinder");
            throw null;
        }
    }

    @Override // ma0.a
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-943928216")) {
            iSurgeon.surgeon$dispatch("-943928216", new Object[]{this});
        } else {
            super.h();
        }
    }

    @Override // ma0.a
    public final void j(@NotNull x0 x0Var, @NotNull lj0.c cVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "279837749")) {
            iSurgeon.surgeon$dispatch("279837749", new Object[]{this, x0Var, cVar});
            return;
        }
        i.f(x0Var, "router");
        i.f(cVar, "context");
        try {
            pa0.a.C0181a c0181a = pa0.a.a;
            c0181a.a("begin observeData");
            BaseChannelGopPresenter baseChannelGopPresenterC = c();
            if (baseChannelGopPresenterC == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.channel.hybrid.multitab.MultiTabGopPresenter");
            }
            pa0.b bVar = (pa0.b) baseChannelGopPresenterC;
            e0<Integer> e0VarW = bVar.w();
            e0<HybridMultiTabs> e0VarV = bVar.v();
            ViewGroup viewGroup = this.e;
            if (viewGroup == null) {
                i.o("rootView");
                throw null;
            }
            TabLayoutV2 tabLayoutV2 = (TabLayoutV2) viewGroup.findViewById(2131366676);
            if (tabLayoutV2 != null) {
                tabLayoutV2.setOnTabChangeListener(new a(e0VarW));
                tabLayoutV2.setOnTabClick(new C0187b(e0VarW));
            }
            e0VarW.f(a(), new c());
            e0VarV.f(a(), new d());
            c0181a.a("observeData");
            obj = Result.constructor-impl(l.a);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                com.aliexpress.service.utils.l.d("HybridNaviBarDecoration", th, new Object[0]);
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
    }

    public final void onInVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2037646026")) {
            iSurgeon.surgeon$dispatch("-2037646026", new Object[]{this, aVar});
        }
    }

    public final void onVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-921407567")) {
            iSurgeon.surgeon$dispatch("-921407567", new Object[]{this, aVar});
        }
    }

    public final void onVisibleChanged(@Nullable le.a aVar, @NotNull VisibilityLifecycle.VisibleState visibleState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-523875368")) {
            iSurgeon.surgeon$dispatch("-523875368", new Object[]{this, aVar, visibleState});
        } else {
            i.f(visibleState, "visibleState");
        }
    }
}
