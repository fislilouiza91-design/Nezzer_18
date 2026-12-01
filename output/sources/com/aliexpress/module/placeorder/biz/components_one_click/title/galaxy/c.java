package com.aliexpress.module.placeorder.biz.components_one_click.title.galaxy;

import androidx.p004lifecycle.e0;
import bx0.e;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.module.placeorder.biz.components_one_click.title.TitleData;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c extends bx0.c implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public TitleData f33726l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f33727m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public String f33728n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public e0<Integer> f33729o;

    public static final class a extends e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // bx0.e
        @Nullable
        public final bx0.c f(@NotNull IGalaxyComponent iGalaxyComponent) {
            Object objM197constructorimpl;
            Object objM197constructorimpl2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-582776897")) {
                return (bx0.c) iSurgeon.surgeon$dispatch("-582776897", new Object[]{this, iGalaxyComponent});
            }
            try {
                c cVar = new c(iGalaxyComponent);
                cVar.f33728n = "";
                cVar.f33729o = new e0<>();
                try {
                    objM197constructorimpl2 = Result.m197constructorimpl((TitleData) JSON.toJavaObject(iGalaxyComponent.getFields(), TitleData.class));
                } catch (Throwable th2) {
                    objM197constructorimpl2 = Result.m197constructorimpl(g.a(th2));
                }
                if (Result.m203isFailureimpl(objM197constructorimpl2)) {
                    objM197constructorimpl2 = null;
                }
                cVar.m1((TitleData) objM197constructorimpl2);
                objM197constructorimpl = Result.m197constructorimpl(cVar);
            } catch (Throwable th3) {
                objM197constructorimpl = Result.m197constructorimpl(g.a(th3));
            }
            return (bx0.c) (Result.m203isFailureimpl(objM197constructorimpl) ? null : objM197constructorimpl);
        }
    }

    @Override // bx0.c
    public final void X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1021546421")) {
            iSurgeon.surgeon$dispatch("1021546421", new Object[]{this});
        } else {
            super.X0();
            EventCenter.b().f(this);
        }
    }

    @Override // bx0.c
    public final void Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1950109563")) {
            iSurgeon.surgeon$dispatch("1950109563", new Object[]{this});
        } else {
            super.Y0();
            EventCenter.b().e(this, EventType.build("PO_PAYMENT", 0));
        }
    }

    @NotNull
    public final e0<Integer> g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1136355669") ? (e0) iSurgeon.surgeon$dispatch("-1136355669", new Object[]{this}) : this.f33729o;
    }

    @Nullable
    public final String h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "864589383") ? (String) iSurgeon.surgeon$dispatch("864589383", new Object[]{this}) : this.f33728n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bx0.c, eg0.e
    public final boolean handleEvent(@NotNull eg0.a<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1083434673")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1083434673", new Object[]{this, event})).booleanValue();
        }
        i.f(event, "event");
        if (event instanceof zv0.a) {
            T t7 = ((zv0.a) event).object;
            this.f33727m = t7 != 0;
            this.f33728n = (String) t7;
            this.f33729o.m(1);
        }
        return false;
    }

    @Nullable
    public final TitleData i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-547096454") ? (TitleData) iSurgeon.surgeon$dispatch("-547096454", new Object[]{this}) : this.f33726l;
    }

    public final boolean j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-746319068") ? ((Boolean) iSurgeon.surgeon$dispatch("-746319068", new Object[]{this})).booleanValue() : this.f33727m;
    }

    public final void m1(@Nullable TitleData titleData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1653092328")) {
            iSurgeon.surgeon$dispatch("1653092328", new Object[]{this, titleData});
        } else {
            this.f33726l = titleData;
        }
    }

    @Override // com.aliexpress.service.eventcenter.a
    public void onEventHandler(@Nullable EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1865031238")) {
            iSurgeon.surgeon$dispatch("1865031238", new Object[]{this, eventBean});
            return;
        }
        if ("PO_PAYMENT".equals(eventBean != null ? eventBean.getEventName() : null) && !this.f33727m && i.a(eventBean.object, Integer.valueOf(T0().f().hashCode()))) {
            dispatch(new ax0.e("oneClickTitle", this));
        }
    }
}
