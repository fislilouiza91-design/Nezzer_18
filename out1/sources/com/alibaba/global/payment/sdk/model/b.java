package com.alibaba.global.payment.sdk.model;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final DMContext f11058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final d f11059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Map<String, String> f11060c;

    public b(@Nullable DMContext dMContext, @NotNull d dVar, @Nullable Map map) {
        i.f(dVar, "inputCacheManager");
        this.f11058a = dMContext;
        this.f11059b = dVar;
        this.f11060c = map;
    }

    @NotNull
    public final d a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1877694701") ? (d) iSurgeon.surgeon$dispatch("1877694701", new Object[]{this}) : this.f11059b;
    }

    @Nullable
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "853312708") ? (Map) iSurgeon.surgeon$dispatch("853312708", new Object[]{this}) : this.f11060c;
    }

    @Nullable
    public final IDMContext c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1188214460") ? (IDMContext) iSurgeon.surgeon$dispatch("1188214460", new Object[]{this}) : this.f11058a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1045817626")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1045817626", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f11058a.equals(bVar.f11058a) && i.a(this.f11059b, bVar.f11059b) && i.a(this.f11060c, bVar.f11060c)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1577365295")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1577365295", new Object[]{this})).intValue();
        }
        int iHashCode = (this.f11059b.hashCode() + (this.f11058a.hashCode() * 31)) * 31;
        Map<String, String> map = this.f11060c;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-827715757")) {
            return (String) iSurgeon.surgeon$dispatch("-827715757", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("DMDataContext(ultronContext=");
        sb2.append(this.f11058a);
        sb2.append(", inputCacheManager=");
        sb2.append(this.f11059b);
        sb2.append(", pageArgs=");
        return m.b(sb2, this.f11060c, ')');
    }
}
