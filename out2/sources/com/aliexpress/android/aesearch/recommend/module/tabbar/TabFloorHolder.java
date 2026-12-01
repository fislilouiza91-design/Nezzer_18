package com.aliexpress.android.aesearch.recommend.module.tabbar;

import androidx.lifecycle.y;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.recommend.types.TabSelectSource;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.flow.p1;
import kotlinx.coroutines.flow.w1;
import kotlinx.coroutines.z;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/tabbar/TabFloorHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/aliexpress/android/aesearch/recommend/module/tabbar/h;", "a", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TabFloorHolder extends ANCHolder<h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a i = new a();

    @NotNull
    public final TabBarView a;

    @NotNull
    public final uy.a b;

    @NotNull
    public final com.aliexpress.android.aesearch.recommend.page.b c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;

    @NotNull
    public List<kz.b> f;
    public boolean g;
    public boolean h;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.tabbar.TabFloorHolder$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.tabbar.TabFloorHolder$3", f = "TabFloorHolder.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
    public final class AnonymousClass3 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        int label;

        /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.tabbar.TabFloorHolder$3$a */
        public static final class a<T> implements kotlinx.coroutines.flow.d {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ TabFloorHolder a;

            public a(TabFloorHolder tabFloorHolder) {
                this.a = tabFloorHolder;
            }

            public final Object emit(Object obj, kotlin.coroutines.e eVar) {
                kz.c cVar = (kz.c) obj;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "879441209")) {
                    return iSurgeon.surgeon$dispatch("879441209", new Object[]{this, cVar, eVar});
                }
                if (ky.b.a.b()) {
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("TabFloorHolder", ": ", "tabSelectEvent: index=", sb);
                    sbA.append(cVar.a());
                    sbA.append(", source=");
                    sbA.append(cVar.b());
                    sb.append(sbA.toString());
                    System.out.println((Object) sb.toString());
                }
                TabFloorHolder.S(this.a, cVar.a(), cVar.b());
                return l.a;
            }
        }

        public AnonymousClass3(kotlin.coroutines.e<? super AnonymousClass3> eVar) {
            super(2, eVar);
        }

        @NotNull
        public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2035101800") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-2035101800", new Object[]{this, obj, eVar}) : TabFloorHolder.this.new AnonymousClass3(eVar);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws KotlinNothingValueException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1731891022")) {
                return iSurgeon.surgeon$dispatch("1731891022", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                kotlin.g.b(obj);
                p1<kz.c> p1VarM1 = TabFloorHolder.this.c.m1();
                a aVar = new a(TabFloorHolder.this);
                this.label = 1;
                if (p1VarM1.d(aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.g.b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Nullable
        public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super l> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "782893405") ? iSurgeon.surgeon$dispatch("782893405", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.tabbar.TabFloorHolder$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.tabbar.TabFloorHolder$4", f = "TabFloorHolder.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    public final class AnonymousClass4 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        int label;

        /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.tabbar.TabFloorHolder$4$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {InitSecurityBridge.BLANK_STRING, "index", "Lkotlin/l;", "<anonymous>", "(I)V"}, k = 3, mv = {1, 7, 1})
        @DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.tabbar.TabFloorHolder$4$1", f = "TabFloorHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements p<Integer, kotlin.coroutines.e<? super l>, Object> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ TabFloorHolder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(TabFloorHolder tabFloorHolder, kotlin.coroutines.e<? super AnonymousClass1> eVar) {
                super(2, eVar);
                this.this$0 = tabFloorHolder;
            }

            @NotNull
            public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1476567706")) {
                    return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-1476567706", new Object[]{this, obj, eVar});
                }
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, eVar);
                anonymousClass1.I$0 = ((Number) obj).intValue();
                return anonymousClass1;
            }

            @Nullable
            public final Object invoke(int i, @Nullable kotlin.coroutines.e<? super l> eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                boolean zSupport = InstrumentAPI.support(iSurgeon, "-1439766635");
                Integer numValueOf = Integer.valueOf(i);
                return zSupport ? iSurgeon.surgeon$dispatch("-1439766635", new Object[]{this, numValueOf, eVar}) : create(numValueOf, eVar).invokeSuspend(l.a);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1552028992")) {
                    return iSurgeon.surgeon$dispatch("1552028992", new Object[]{this, obj});
                }
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.g.b(obj);
                this.this$0.a.setSelected(this.I$0);
                return l.a;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).intValue(), (kotlin.coroutines.e<? super l>) obj2);
            }
        }

        public AnonymousClass4(kotlin.coroutines.e<? super AnonymousClass4> eVar) {
            super(2, eVar);
        }

        @NotNull
        public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1818111001") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("1818111001", new Object[]{this, obj, eVar}) : TabFloorHolder.this.new AnonymousClass4(eVar);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2125066771")) {
                return iSurgeon.surgeon$dispatch("-2125066771", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                kotlin.g.b(obj);
                w1<Integer> w1VarF1 = TabFloorHolder.this.c.f1();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(TabFloorHolder.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.e.b(w1VarF1, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.g.b(obj);
            }
            return l.a;
        }

        @Nullable
        public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super l> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "254527804") ? iSurgeon.surgeon$dispatch("254527804", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final String a(AEBasicFragment aEBasicFragment) {
            ke.g spmTracker;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-231006582")) {
                return (String) iSurgeon.surgeon$dispatch("-231006582", new Object[]{TabFloorHolder.i, aEBasicFragment});
            }
            try {
                ke.f fVarA = ke.g.a(aEBasicFragment);
                if (fVarA != null && (spmTracker = fVarA.getSpmTracker()) != null) {
                    String strC = spmTracker.c();
                    if (strC == null) {
                        strC = InitSecurityBridge.BLANK_STRING;
                    }
                    List listM = w.M(strC, new String[]{"."}, 0, 6);
                    if (listM.size() >= 2) {
                        return ((String) listM.get(0)) + '.' + ((String) listM.get(1));
                    }
                }
            } catch (Exception unused) {
            }
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    public TabFloorHolder(TabBarView tabBarView, AEBasicFragment aEBasicFragment, boolean z) {
        uy.a aVar = new uy.a();
        i.f(aEBasicFragment, "hostFragment");
        super(tabBarView);
        this.a = tabBarView;
        this.b = aVar;
        this.c = (com.aliexpress.android.aesearch.recommend.page.b) new z0(aEBasicFragment).a(com.aliexpress.android.aesearch.recommend.page.b.class);
        String page = aEBasicFragment.getPage();
        this.d = page == null ? InitSecurityBridge.BLANK_STRING : page;
        this.e = a.a(aEBasicFragment);
        this.f = EmptyList.INSTANCE;
        tabBarView.setOnTabClick(new kv1.l<Integer, l>() { // from class: com.aliexpress.android.aesearch.recommend.module.tabbar.TabFloorHolder.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return l.a;
            }

            public final void invoke(int i2) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1906182427")) {
                    iSurgeon.surgeon$dispatch("1906182427", new Object[]{this, Integer.valueOf(i2)});
                    return;
                }
                if (ky.b.a.b()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ky.b.a("TabFloorHolder"));
                    sb.append(": ");
                    sb.append("onTabClick: pos=" + i2);
                    System.out.println((Object) sb.toString());
                }
                TabFloorHolder.this.c.A1(i2, TabSelectSource.TAB_CLICK);
            }
        });
        tabBarView.setOnTabExpose(new kv1.l<kz.b, l>() { // from class: com.aliexpress.android.aesearch.recommend.module.tabbar.TabFloorHolder.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((kz.b) obj);
                return l.a;
            }

            public final void invoke(@NotNull kz.b bVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "539184374")) {
                    iSurgeon.surgeon$dispatch("539184374", new Object[]{this, bVar});
                    return;
                }
                i.f(bVar, "tab");
                TabFloorHolder tabFloorHolder = TabFloorHolder.this;
                int iE = bVar.e();
                a aVar2 = TabFloorHolder.i;
                String strT = tabFloorHolder.T(iE);
                TabFloorHolder tabFloorHolder2 = TabFloorHolder.this;
                ke.i.e(TabFloorHolder.this.d, "category_tab_expose", strT, tabFloorHolder2.b.b(bVar, tabFloorHolder2.g, tabFloorHolder2.h));
            }
        });
        if (z) {
            kotlinx.coroutines.f.a(y.a(aEBasicFragment), (z) null, (CoroutineStart) null, new AnonymousClass3(null), 3);
        }
        kotlinx.coroutines.f.a(y.a(aEBasicFragment), (z) null, (CoroutineStart) null, new AnonymousClass4(null), 3);
    }

    public static final void S(TabFloorHolder tabFloorHolder, int i2, TabSelectSource tabSelectSource) {
        tabFloorHolder.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "738097110")) {
            iSurgeon.surgeon$dispatch("738097110", new Object[]{tabFloorHolder, Integer.valueOf(i2), tabSelectSource});
            return;
        }
        kz.b bVar = (kz.b) kotlin.collections.y.J(i2, tabFloorHolder.f);
        if (bVar == null) {
            return;
        }
        String strT = tabFloorHolder.T(i2);
        Map<String, String> mapA = tabFloorHolder.b.a(bVar, tabSelectSource, tabFloorHolder.g, tabFloorHolder.h);
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            sb.append(ky.b.a("TabFloorHolder"));
            sb.append(": ");
            StringBuilder sb2 = new StringBuilder("trackTabSelect: pos=");
            sb2.append(i2);
            sb2.append(", source=");
            sb2.append(tabSelectSource);
            sb2.append(", spmCnt=");
            sb2.append(strT);
            sb2.append(", isCache=");
            sb2.append(tabFloorHolder.g);
            sb2.append(", isFromSnapShot=");
            System.out.println((Object) a8.a.b(sb2, tabFloorHolder.h, sb));
        }
        ke.i.E(tabFloorHolder.d, "category_tab_click", strT, mapA);
    }

    public final String T(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-860389869")) {
            return (String) iSurgeon.surgeon$dispatch("-860389869", new Object[]{this, Integer.valueOf(i2)});
        }
        String str = this.e;
        if (str.length() == 0) {
            str = "a1z65.home";
        }
        return str + ".recommendtab." + i2;
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) {
        h hVar = (h) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1319965064")) {
            iSurgeon.surgeon$dispatch("-1319965064", new Object[]{this, hVar});
            return;
        }
        if (hVar == null) {
            return;
        }
        List<kz.b> listU0 = hVar.U0();
        this.f = listU0;
        this.g = hVar.V0();
        this.h = hVar.W0();
        this.c.L1(listU0);
        TabBarView tabBarView = this.a;
        tabBarView.setTabs(listU0);
        if (listU0.isEmpty()) {
            return;
        }
        Iterator<kz.b> it = listU0.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (i.a(it.next().d(), hVar.T0())) {
                break;
            } else {
                i2++;
            }
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 < 0) {
            numValueOf = null;
        }
        tabBarView.setSelected(numValueOf != null ? numValueOf.intValue() : 0);
    }
}
