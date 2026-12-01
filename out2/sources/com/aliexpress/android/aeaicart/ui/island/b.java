package com.aliexpress.android.aeaicart.ui.island;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements ke.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ c a;

    public b(c cVar) {
        this.a = cVar;
    }

    public final void generateNewPageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-130972739")) {
            iSurgeon.surgeon$dispatch("-130972739", new Object[]{this});
        }
    }

    @NotNull
    public final Activity getHostActivity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1895158973") ? (Activity) iSurgeon.surgeon$dispatch("-1895158973", new Object[]{this}) : this.a.d;
    }

    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "178092530") ? (Map) iSurgeon.surgeon$dispatch("178092530", new Object[]{this}) : new LinkedHashMap();
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "529769843") ? (String) iSurgeon.surgeon$dispatch("529769843", new Object[]{this}) : "Page_IslandCart";
    }

    @NotNull
    public final String getPageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2002814674") ? (String) iSurgeon.surgeon$dispatch("-2002814674", new Object[]{this}) : "Page_IslandCart";
    }

    @NotNull
    public final String getSPM_A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1816280380")) {
            return (String) iSurgeon.surgeon$dispatch("-1816280380", new Object[]{this});
        }
        String strA = ch0.a.a();
        kotlin.jvm.internal.i.e(strA, "getSPM_A()");
        return strA;
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1604929467") ? (String) iSurgeon.surgeon$dispatch("-1604929467", new Object[]{this}) : "islandcart";
    }

    @NotNull
    public final ke.g getSpmTracker() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1055700115") ? (ke.g) iSurgeon.surgeon$dispatch("1055700115", new Object[]{this}) : new ke.g(this);
    }

    public final /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "181951041")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("181951041", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void setPage(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1049760821")) {
            iSurgeon.surgeon$dispatch("-1049760821", new Object[]{this, str});
        }
    }

    public final boolean skipViewPagerTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-836556752")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-836556752", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
