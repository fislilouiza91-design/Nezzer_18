package com.aliexpress.module.cart.biz.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.monitor.requestmonitor.AERequestPerformanceModel;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class x {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f29171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public String f29172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f29173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public Long f29174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public String f29175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public String f29176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public String f29177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public Long f29178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public Long f29179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final ArrayList f29180j;

    public x() {
        throw null;
    }

    public x(String str) {
        this.f29171a = str;
        this.f29172b = null;
        this.f29173c = 0L;
        this.f29174d = null;
        this.f29175e = null;
        this.f29176f = null;
        this.f29177g = null;
        this.f29178h = null;
        this.f29179i = null;
        this.f29180j = new ArrayList();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "955896686")) {
            iSurgeon.surgeon$dispatch("955896686", new Object[]{this});
            return;
        }
        Long l12 = this.f29178h;
        if (l12 != null) {
            this.f29180j.add(Long.valueOf(System.currentTimeMillis() - l12.longValue()));
        }
    }

    @NotNull
    public final AERequestPerformanceModel b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-136614485")) {
            return (AERequestPerformanceModel) iSurgeon.surgeon$dispatch("-136614485", new Object[]{this});
        }
        String str = this.f29172b;
        if (str == null) {
            str = "";
        }
        AERequestPerformanceModel aERequestPerformanceModel = new AERequestPerformanceModel(this.f29171a, str, this.f29173c);
        aERequestPerformanceModel.setBizParseTime(this.f29174d);
        aERequestPerformanceModel.setCustomBizParams(null);
        aERequestPerformanceModel.setMtopName(this.f29175e);
        aERequestPerformanceModel.setRenderType(this.f29176f);
        aERequestPerformanceModel.setRequestToChunkTimeList(this.f29180j);
        aERequestPerformanceModel.setSubBiz(this.f29177g);
        return aERequestPerformanceModel;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "663184473") ? ((Long) iSurgeon.surgeon$dispatch("663184473", new Object[]{this})).longValue() : this.f29173c;
    }

    @Nullable
    public final Long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-471385515") ? (Long) iSurgeon.surgeon$dispatch("-471385515", new Object[]{this}) : this.f29174d;
    }

    @Nullable
    public final Long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "551592275") ? (Long) iSurgeon.surgeon$dispatch("551592275", new Object[]{this}) : this.f29179i;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-938291064")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-938291064", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof x) {
                x xVar = (x) obj;
                if (kotlin.jvm.internal.i.a(this.f29171a, xVar.f29171a) && kotlin.jvm.internal.i.a(this.f29172b, xVar.f29172b) && this.f29173c == xVar.f29173c && kotlin.jvm.internal.i.a(this.f29174d, xVar.f29174d) && kotlin.jvm.internal.i.a(this.f29175e, xVar.f29175e) && kotlin.jvm.internal.i.a(this.f29176f, xVar.f29176f) && kotlin.jvm.internal.i.a(this.f29177g, xVar.f29177g) && kotlin.jvm.internal.i.a(this.f29178h, xVar.f29178h) && kotlin.jvm.internal.i.a(this.f29179i, xVar.f29179i)) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1105189638") ? (String) iSurgeon.surgeon$dispatch("1105189638", new Object[]{this}) : this.f29175e;
    }

    @NotNull
    public final List<Long> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1582019512") ? (List) iSurgeon.surgeon$dispatch("-1582019512", new Object[]{this}) : this.f29180j;
    }

    @Nullable
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "496710470") ? (String) iSurgeon.surgeon$dispatch("496710470", new Object[]{this}) : this.f29177g;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2145332161")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2145332161", new Object[]{this})).intValue();
        }
        int iHashCode = this.f29171a.hashCode() * 31;
        String str = this.f29172b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        long j12 = this.f29173c;
        int i12 = (iHashCode2 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        Long l12 = this.f29174d;
        int iHashCode3 = (i12 + (l12 == null ? 0 : l12.hashCode())) * 31;
        String str2 = this.f29175e;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f29176f;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f29177g;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l13 = this.f29178h;
        int iHashCode7 = (iHashCode6 + (l13 == null ? 0 : l13.hashCode())) * 31;
        Long l14 = this.f29179i;
        return (iHashCode7 + (l14 != null ? l14.hashCode() : 0)) * 31;
    }

    @Nullable
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "850402755") ? (String) iSurgeon.surgeon$dispatch("850402755", new Object[]{this}) : this.f29172b;
    }

    public final void j(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "3946611")) {
            iSurgeon.surgeon$dispatch("3946611", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f29173c = j12;
        }
    }

    public final void k(@Nullable Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1749307507")) {
            iSurgeon.surgeon$dispatch("1749307507", new Object[]{this, l12});
        } else {
            this.f29174d = l12;
        }
    }

    public final void l(@Nullable Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-183327947")) {
            iSurgeon.surgeon$dispatch("-183327947", new Object[]{this, l12});
        } else {
            this.f29179i = l12;
        }
    }

    public final void m(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "18812568")) {
            iSurgeon.surgeon$dispatch("18812568", new Object[]{this, str});
        } else {
            this.f29175e = str;
        }
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "480264763")) {
            iSurgeon.surgeon$dispatch("480264763", new Object[]{this, MonitorCacheEvent.RESOURCE_STREAM});
        } else {
            this.f29176f = MonitorCacheEvent.RESOURCE_STREAM;
        }
    }

    public final void o(@Nullable Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-400169393")) {
            iSurgeon.surgeon$dispatch("-400169393", new Object[]{this, l12});
        } else {
            this.f29178h = l12;
        }
    }

    public final void p(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1118030680")) {
            iSurgeon.surgeon$dispatch("1118030680", new Object[]{this, str});
        } else {
            this.f29177g = str;
        }
    }

    public final void q(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1023571949")) {
            iSurgeon.surgeon$dispatch("-1023571949", new Object[]{this, str});
        } else {
            this.f29172b = str;
        }
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2089424293")) {
            return (String) iSurgeon.surgeon$dispatch("2089424293", new Object[]{this});
        }
        return "PerformanceDataModel(bizTag=" + this.f29171a + ", traceId=" + this.f29172b + ", allDataTime=" + this.f29173c + ", bizParseTime=" + this.f29174d + ", mtopName=" + this.f29175e + ", renderType=" + this.f29176f + ", subBiz=" + this.f29177g + ", streamReqStartTime=" + this.f29178h + ", dataSize=" + this.f29179i + ", customBizParams=null)";
    }
}
