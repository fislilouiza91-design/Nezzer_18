package com.aliexpress.android.aehome.modules.base;

import am1.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.event.HomeEventBus;
import com.aliexpress.android.aehome.modules.categoryTab.ui.HomeCategoryTabModule$onCreate$1;
import kotlin.coroutines.h;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.f;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class BaseHomeModule {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public c a;

    @Nullable
    public f b;

    public final void b(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "157050944")) {
            iSurgeon.surgeon$dispatch("157050944", new Object[]{this, cVar});
            return;
        }
        i.f(cVar, "context");
        this.a = cVar;
        a2 a2VarA = d.a();
        ax1.b bVar = q0.a;
        this.b = f0.a(h.a.a.b(u.a.m0(), a2VarA));
        g(cVar);
    }

    public final void c() {
        HomeEventBus homeEventBusC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-433304179")) {
            iSurgeon.surgeon$dispatch("-433304179", new Object[]{this});
            return;
        }
        h();
        c cVar = this.a;
        if (cVar != null && (homeEventBusC = cVar.c()) != null) {
            homeEventBusC.d(this);
        }
        f fVar = this.b;
        if (fVar != null) {
            f0.b(fVar);
        }
        this.b = null;
        this.a = null;
    }

    @Nullable
    public final c d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1671768313") ? (c) iSurgeon.surgeon$dispatch("1671768313", new Object[]{this}) : this.a;
    }

    @Nullable
    public final e0 e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "959468906") ? (e0) iSurgeon.surgeon$dispatch("959468906", new Object[]{this}) : this.b;
    }

    public void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "901556831")) {
            iSurgeon.surgeon$dispatch("901556831", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "863901197")) {
            iSurgeon2.surgeon$dispatch("863901197", new Object[]{this});
        }
    }

    public void g(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1446913305")) {
            iSurgeon.surgeon$dispatch("1446913305", new Object[]{this, cVar});
        } else {
            i.f(cVar, "context");
        }
    }

    public void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1784564704")) {
            iSurgeon.surgeon$dispatch("1784564704", new Object[]{this});
        }
    }

    public void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2026600344")) {
            iSurgeon.surgeon$dispatch("-2026600344", new Object[]{this});
        }
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1913797290")) {
            iSurgeon.surgeon$dispatch("-1913797290", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "983472548")) {
            iSurgeon2.surgeon$dispatch("983472548", new Object[]{this});
        }
    }

    public final void k(@Nullable Object obj, @NotNull String str) {
        HomeEventBus homeEventBusC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-632098286")) {
            iSurgeon.surgeon$dispatch("-632098286", new Object[]{this, str, obj});
            return;
        }
        c cVar = this.a;
        if (cVar == null || (homeEventBusC = cVar.c()) == null) {
            return;
        }
        homeEventBusC.a(obj, str);
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1959195469")) {
            iSurgeon.surgeon$dispatch("-1959195469", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2070664419")) {
            iSurgeon2.surgeon$dispatch("2070664419", new Object[]{this});
        }
    }

    public void m(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936038377")) {
            iSurgeon.surgeon$dispatch("936038377", new Object[]{this, bVar});
        }
    }

    public final void n(@NotNull final HomeCategoryTabModule$onCreate$1 homeCategoryTabModule$onCreate$1) {
        HomeEventBus homeEventBusC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1020005822")) {
            iSurgeon.surgeon$dispatch("-1020005822", new Object[]{this, "home.page.tab.activated", homeCategoryTabModule$onCreate$1});
            return;
        }
        c cVar = this.a;
        if (cVar == null || (homeEventBusC = cVar.c()) == null) {
            return;
        }
        homeEventBusC.c("home.page.tab.activated", this, new l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.base.BaseHomeModule$subscribe$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m223invoke(obj);
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m223invoke(@Nullable Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-740076097")) {
                    iSurgeon2.surgeon$dispatch("-740076097", new Object[]{this, obj});
                } else {
                    homeCategoryTabModule$onCreate$1.invoke();
                }
            }
        });
    }

    public final <T> void o(@NotNull String str, @NotNull final l<? super T, kotlin.l> lVar) {
        HomeEventBus homeEventBusC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1019976031")) {
            iSurgeon.surgeon$dispatch("-1019976031", new Object[]{this, str, lVar});
            return;
        }
        c cVar = this.a;
        if (cVar == null || (homeEventBusC = cVar.c()) == null) {
            return;
        }
        homeEventBusC.c(str, this, new l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.base.BaseHomeModule$subscribe$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m222invoke(obj);
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m222invoke(@Nullable Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-751392224")) {
                    iSurgeon2.surgeon$dispatch("-751392224", new Object[]{this, obj});
                    return;
                }
                l<T, kotlin.l> lVar2 = lVar;
                if (obj == null) {
                    obj = null;
                }
                lVar2.invoke(obj);
            }
        });
    }

    public void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "60279770")) {
            iSurgeon.surgeon$dispatch("60279770", new Object[]{this});
        } else {
            i();
        }
    }
}
