package com.aliexpress.android.aeaicart.repo.requestqueue;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.service.AiCartServiceImpl$addToCartForIsland$1$2;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import java.util.Map;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public CartRequestItemType a = CartRequestItemType.Render;

    @NotNull
    public CartRequestItemStatus b = CartRequestItemStatus.Standby;

    @Nullable
    public CartScene c;

    @Nullable
    public CartScene d;

    @Nullable
    public IGalaxyComponent e;

    @Nullable
    public Map<String, ? extends Object> f;
    public boolean g;

    @Nullable
    public AiCartServiceImpl$addToCartForIsland$1$2 h;

    @Nullable
    public l<? super Map<String, ? extends Object>, kotlin.l> i;

    @Nullable
    public l<? super Throwable, kotlin.l> j;

    @Nullable
    public String k;

    @Nullable
    public JSONObject l;

    @Nullable
    public Exception m;

    @Nullable
    public b n;

    public final void A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "790010938")) {
            iSurgeon.surgeon$dispatch("790010938", new Object[]{this, Boolean.TRUE});
        } else {
            this.g = true;
        }
    }

    public final void B(@Nullable l<? super Map<String, ? extends Object>, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-198328519")) {
            iSurgeon.surgeon$dispatch("-198328519", new Object[]{this, lVar});
        } else {
            this.i = lVar;
        }
    }

    public final void C(@NotNull CartRequestItemType cartRequestItemType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "732312006")) {
            iSurgeon.surgeon$dispatch("732312006", new Object[]{this, cartRequestItemType});
        } else {
            i.f(cartRequestItemType, "<set-?>");
            this.a = cartRequestItemType;
        }
    }

    @Nullable
    public final IGalaxyComponent a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1453890320") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("1453890320", new Object[]{this}) : this.e;
    }

    @Nullable
    public final Throwable b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "64693822") ? (Throwable) iSurgeon.surgeon$dispatch("64693822", new Object[]{this}) : this.m;
    }

    @Nullable
    public final l<Throwable, kotlin.l> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1139836888") ? (l) iSurgeon.surgeon$dispatch("1139836888", new Object[]{this}) : this.j;
    }

    @Nullable
    public final CartScene d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1966729531") ? (CartScene) iSurgeon.surgeon$dispatch("-1966729531", new Object[]{this}) : this.d;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "215423474") ? (String) iSurgeon.surgeon$dispatch("215423474", new Object[]{this}) : this.k;
    }

    @Nullable
    public final Map<String, Object> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1777577784") ? (Map) iSurgeon.surgeon$dispatch("1777577784", new Object[]{this}) : this.f;
    }

    @Nullable
    public final l<Map<String, ? extends Object>, kotlin.l> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1574980509") ? (l) iSurgeon.surgeon$dispatch("1574980509", new Object[]{this}) : this.h;
    }

    @Nullable
    public final b h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1963307727") ? (b) iSurgeon.surgeon$dispatch("1963307727", new Object[]{this}) : this.n;
    }

    @Nullable
    public final Map<String, Object> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "882049409") ? (Map) iSurgeon.surgeon$dispatch("882049409", new Object[]{this}) : this.l;
    }

    @Nullable
    public final CartScene j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "753988871") ? (CartScene) iSurgeon.surgeon$dispatch("753988871", new Object[]{this}) : this.c;
    }

    @NotNull
    public final CartRequestItemStatus k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1687939064") ? (CartRequestItemStatus) iSurgeon.surgeon$dispatch("1687939064", new Object[]{this}) : this.b;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "748546922") ? ((Boolean) iSurgeon.surgeon$dispatch("748546922", new Object[]{this})).booleanValue() : this.g;
    }

    @Nullable
    public final l<Map<String, ? extends Object>, kotlin.l> m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-150013315") ? (l) iSurgeon.surgeon$dispatch("-150013315", new Object[]{this}) : this.i;
    }

    @NotNull
    public final CartRequestItemType n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-650475480") ? (CartRequestItemType) iSurgeon.surgeon$dispatch("-650475480", new Object[]{this}) : this.a;
    }

    public final void o(@Nullable IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "418622098")) {
            iSurgeon.surgeon$dispatch("418622098", new Object[]{this, iGalaxyComponent});
        } else {
            this.e = iGalaxyComponent;
        }
    }

    public final void p(@Nullable Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "224939056")) {
            iSurgeon.surgeon$dispatch("224939056", new Object[]{this, exc});
        } else {
            this.m = exc;
        }
    }

    public final void q(@Nullable l<? super Throwable, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1526093250")) {
            iSurgeon.surgeon$dispatch("-1526093250", new Object[]{this, lVar});
        } else {
            this.j = lVar;
        }
    }

    public final void r(@Nullable CartScene cartScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5119589")) {
            iSurgeon.surgeon$dispatch("-5119589", new Object[]{this, cartScene});
        } else {
            this.d = cartScene;
        }
    }

    public final void s(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "83209156")) {
            iSurgeon.surgeon$dispatch("83209156", new Object[]{this, str});
        } else {
            this.k = str;
        }
    }

    public final void t(@Nullable Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2081466350")) {
            iSurgeon.surgeon$dispatch("2081466350", new Object[]{this, map});
        } else {
            this.f = map;
        }
    }

    public final void u(@Nullable AiCartServiceImpl$addToCartForIsland$1$2 aiCartServiceImpl$addToCartForIsland$1$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1736872473")) {
            iSurgeon.surgeon$dispatch("1736872473", new Object[]{this, aiCartServiceImpl$addToCartForIsland$1$2});
        } else {
            this.h = aiCartServiceImpl$addToCartForIsland$1$2;
        }
    }

    public final void v(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2040849315")) {
            iSurgeon.surgeon$dispatch("-2040849315", new Object[]{this, bVar});
        } else {
            this.n = bVar;
        }
    }

    public final void w(double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1972664232")) {
            iSurgeon.surgeon$dispatch("1972664232", new Object[]{this, Double.valueOf(d)});
        }
    }

    public final void x(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "89890501")) {
            iSurgeon.surgeon$dispatch("89890501", new Object[]{this, jSONObject});
        } else {
            this.l = jSONObject;
        }
    }

    public final void y(@Nullable CartScene cartScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-149895679")) {
            iSurgeon.surgeon$dispatch("-149895679", new Object[]{this, cartScene});
        } else {
            this.c = cartScene;
        }
    }

    public final void z(@NotNull CartRequestItemStatus cartRequestItemStatus) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1653913914")) {
            iSurgeon.surgeon$dispatch("-1653913914", new Object[]{this, cartRequestItemStatus});
        } else {
            i.f(cartRequestItemStatus, "<set-?>");
            this.b = cartRequestItemStatus;
        }
    }
}
