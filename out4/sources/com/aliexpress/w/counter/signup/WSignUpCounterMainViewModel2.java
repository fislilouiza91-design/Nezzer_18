package com.aliexpress.w.counter.signup;

import android.content.Context;
import android.widget.Toast;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.w.counter.signup.model.AsyncRequestEvent;
import com.aliexpress.w.counter.signup.model.RedirectAndCloseEvent;
import com.aliexpress.w.counter.signup.model.SubmitEvent;
import com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/counter/signup/WSignUpCounterMainViewModel2;", "Lcom/aliexpress/w/library/page/home/vm2/BaseFloorContainerViewModel;", "", "", "module_counter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWSignUpCounterMainViewModel2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WSignUpCounterMainViewModel2.kt\ncom/aliexpress/w/counter/signup/WSignUpCounterMainViewModel2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1855#2:77\n1856#2:79\n288#2,2:80\n1#3:78\n*S KotlinDebug\n*F\n+ 1 WSignUpCounterMainViewModel2.kt\ncom/aliexpress/w/counter/signup/WSignUpCounterMainViewModel2\n*L\n73#1:77\n73#1:79\n30#1:80,2\n*E\n"})
public final class WSignUpCounterMainViewModel2 extends BaseFloorContainerViewModel<Map<String, ? extends String>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<Map<String, String>> s;

    @NotNull
    public final WSignUpCounterRepository t;

    @NotNull
    public final d0 u;

    public WSignUpCounterMainViewModel2() {
        this(null);
    }

    public static ed1.a g1(i iVar) {
        lt.d dVar;
        List listB;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1873061958")) {
            return (ed1.a) iSurgeon.surgeon$dispatch("-1873061958", new Object[]{iVar});
        }
        lt.c cVar = (lt.c) iVar.b;
        if (cVar == null || (listB = cVar.b()) == null) {
            dVar = null;
        } else {
            Iterator it = listB.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((lt.d) next) instanceof ed1.a));
            dVar = (lt.d) next;
        }
        if (dVar instanceof ed1.a) {
            return (ed1.a) dVar;
        }
        return null;
    }

    public static void h1(WSignUpCounterMainViewModel2$asyncRequest$1 wSignUpCounterMainViewModel2$asyncRequest$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2076083124")) {
            iSurgeon.surgeon$dispatch("2076083124", new Object[]{wSignUpCounterMainViewModel2$asyncRequest$1, obj});
        } else {
            wSignUpCounterMainViewModel2$asyncRequest$1.invoke(obj);
        }
    }

    @Override // com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel
    @NotNull
    public final lt.e c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1681801891") ? (lt.e) iSurgeon.surgeon$dispatch("1681801891", new Object[]{this}) : this.t.e();
    }

    @Override // com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel
    public final boolean handleEvent(@NotNull eg0.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "538919238")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("538919238", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if ((aVar instanceof SubmitEvent) || (aVar instanceof AsyncRequestEvent)) {
            i1((AsyncRequestEvent) aVar);
        } else if (aVar instanceof RedirectAndCloseEvent) {
            return true;
        }
        return super.handleEvent(aVar);
    }

    public final void i1(AsyncRequestEvent asyncRequestEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1925132514")) {
            iSurgeon.surgeon$dispatch("-1925132514", new Object[]{this, asyncRequestEvent});
        } else {
            d1().n(this.t.c(((zd1.a) ((eg0.a) asyncRequestEvent).object).getData()), new com.aliexpress.android.aesearch.category.module.content.i(new l<i<? extends lt.c>, kotlin.l>() { // from class: com.aliexpress.w.counter.signup.WSignUpCounterMainViewModel2$asyncRequest$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public final void invoke(i<lt.c> iVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1889355105")) {
                        iSurgeon2.surgeon$dispatch("1889355105", new Object[]{this, iVar});
                        return;
                    }
                    h hVar = iVar.a;
                    WSignUpCounterMainViewModel2 wSignUpCounterMainViewModel2 = this.this$0;
                    String string = null;
                    if (!hVar.a()) {
                        h hVar2 = h.e;
                        if (!hVar.equals(hVar2)) {
                            wSignUpCounterMainViewModel2.d1().m(iVar);
                            return;
                        }
                        d0<i<lt.c>> d0VarD1 = wSignUpCounterMainViewModel2.d1();
                        i iVar2 = (i) wSignUpCounterMainViewModel2.d1().d();
                        d0VarD1.m(new i(hVar2, iVar2 != null ? (lt.c) iVar2.b : null));
                        return;
                    }
                    d0<i<lt.c>> d0VarD2 = wSignUpCounterMainViewModel2.d1();
                    i iVar3 = (i) wSignUpCounterMainViewModel2.d1().d();
                    d0VarD2.m(new i(h.d, iVar3 != null ? (lt.c) iVar3.b : null));
                    String str = hVar.b;
                    if (str == null) {
                        Throwable th = hVar.c;
                        if (th != null) {
                            string = th.getMessage();
                        }
                    } else {
                        string = str;
                    }
                    AEApp aEApp = com.aidc.immortal.a.a;
                    if (string == null) {
                        string = aEApp.getString(2131891225);
                    }
                    Toast.makeText((Context) aEApp, (CharSequence) string, 0).show();
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((i<lt.c>) obj);
                    return kotlin.l.a;
                }
            }, 1));
        }
    }

    @NotNull
    public final e0<Map<String, String>> j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-42389352") ? (e0) iSurgeon.surgeon$dispatch("-42389352", new Object[]{this}) : this.s;
    }

    @NotNull
    public final LiveData<ed1.a> m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-494680645") ? (LiveData) iSurgeon.surgeon$dispatch("-494680645", new Object[]{this}) : this.u;
    }

    public final void n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1834465206")) {
            iSurgeon.surgeon$dispatch("-1834465206", new Object[]{this});
            return;
        }
        List list = (List) Z0().d();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((zd1.a) it.next()).O0();
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
        }
    }

    public WSignUpCounterMainViewModel2(Object obj) {
        e0<Map<String, String>> e0Var = new e0<>(new LinkedHashMap());
        final WSignUpCounterRepository wSignUpCounterRepository = new WSignUpCounterRepository();
        d0 d0VarB = com.aliexpress.android.ktx.arch.c.b(e0Var, new l<Map<String, ? extends String>, LiveData<i<? extends lt.c>>>() { // from class: com.aliexpress.w.counter.signup.WSignUpCounterMainViewModel2.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @NotNull
            public final LiveData<i<lt.c>> invoke(Map<String, String> map) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-979142328")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-979142328", new Object[]{this, map});
                }
                WSignUpCounterRepository wSignUpCounterRepository2 = wSignUpCounterRepository;
                kotlin.jvm.internal.i.e(map, "par");
                return wSignUpCounterRepository2.f(map);
            }
        });
        kotlin.jvm.internal.i.d(d0VarB, "null cannot be cast to non-null type androidx.lifecycle.MediatorLiveData<com.alibaba.arch.Resource<com.aliexpress.anc.core.container.protocol.ultron.UltronData>>");
        super(e0Var, d0VarB);
        this.s = e0Var;
        this.t = wSignUpCounterRepository;
        new e0();
        this.u = u0.b(d1(), new b());
    }
}
