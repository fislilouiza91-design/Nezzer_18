package com.aliexpress.android.home.base.monitor;

import android.taobao.windvane.extra.uc.v;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d20.c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.e;
import kotlin.f;
import o40.h;
import o40.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class RenderFlowRecord {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e a = f.b(new kv1.a<b>() { // from class: com.aliexpress.android.home.base.monitor.RenderFlowRecord$keyFlowTimeStamp$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final RenderFlowRecord.b m615invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1628231735") ? (RenderFlowRecord.b) iSurgeon.surgeon$dispatch("-1628231735", new Object[]{this}) : new RenderFlowRecord.b();
        }
    });

    @NotNull
    public final a b = new a();

    @NotNull
    public final a c = new a();

    @NotNull
    public final a d = new a();

    @NotNull
    public final a e = new a();

    @NotNull
    public final a f = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final LinkedHashMap<String, Long> a = new LinkedHashMap<>();

        @NotNull
        public final LinkedHashMap<String, Long> b = new LinkedHashMap<>();
        public long c;
        public long d;
        public long e;

        @NotNull
        public final LinkedHashMap<String, Long> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1437166080") ? (LinkedHashMap) iSurgeon.surgeon$dispatch("1437166080", new Object[]{this}) : this.a;
        }

        @NotNull
        public final LinkedHashMap<String, Long> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "921976705") ? (LinkedHashMap) iSurgeon.surgeon$dispatch("921976705", new Object[]{this}) : this.b;
        }

        public final long c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2001155892") ? ((Long) iSurgeon.surgeon$dispatch("2001155892", new Object[]{this})).longValue() : this.c;
        }

        public final long d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "618738240") ? ((Long) iSurgeon.surgeon$dispatch("618738240", new Object[]{this})).longValue() : this.e;
        }

        public final long e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1288863173") ? ((Long) iSurgeon.surgeon$dispatch("-1288863173", new Object[]{this})).longValue() : this.d;
        }

        public final void f(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1322695280")) {
                iSurgeon.surgeon$dispatch("-1322695280", new Object[]{this, Long.valueOf(j)});
            } else {
                this.c = j;
            }
        }

        public final void g(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1843954177")) {
                iSurgeon.surgeon$dispatch("1843954177", new Object[]{this, Long.valueOf(j)});
            }
        }

        public final void h(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-341307399")) {
                iSurgeon.surgeon$dispatch("-341307399", new Object[]{this, Long.valueOf(j)});
            }
        }

        public final void i(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1921682580")) {
                iSurgeon.surgeon$dispatch("-1921682580", new Object[]{this, Long.valueOf(j)});
            } else {
                this.e = j;
            }
        }

        public final void j(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-234071191")) {
                iSurgeon.surgeon$dispatch("-234071191", new Object[]{this, Long.valueOf(j)});
            } else {
                this.d = j;
            }
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public long a;
        public long b;
        public long c;
        public long d;

        public final long a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "137244802") ? ((Long) iSurgeon.surgeon$dispatch("137244802", new Object[]{this})).longValue() : this.b;
        }

        public final long b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1924654529")) {
                return ((Long) iSurgeon.surgeon$dispatch("1924654529", new Object[]{this})).longValue();
            }
            return 0L;
        }

        public final long c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "212978546") ? ((Long) iSurgeon.surgeon$dispatch("212978546", new Object[]{this})).longValue() : this.d;
        }

        public final long d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-12187064") ? ((Long) iSurgeon.surgeon$dispatch("-12187064", new Object[]{this})).longValue() : this.a;
        }

        public final long e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-290797862") ? ((Long) iSurgeon.surgeon$dispatch("-290797862", new Object[]{this})).longValue() : this.c;
        }

        public final void f(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-619345558")) {
                iSurgeon.surgeon$dispatch("-619345558", new Object[]{this, Long.valueOf(j)});
            } else {
                this.b = j;
            }
        }

        public final void g(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-58802310")) {
                iSurgeon.surgeon$dispatch("-58802310", new Object[]{this, Long.valueOf(j)});
            } else {
                this.d = j;
            }
        }

        public final void h(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1467160580")) {
                iSurgeon.surgeon$dispatch("-1467160580", new Object[]{this, Long.valueOf(j)});
            } else {
                this.a = j;
            }
        }

        public final void i(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1503998226")) {
                iSurgeon.surgeon$dispatch("1503998226", new Object[]{this, Long.valueOf(j)});
            } else {
                this.c = j;
            }
        }
    }

    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-14205702")) {
            return (Map) iSurgeon.surgeon$dispatch("-14205702", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a aVar = this.b;
        long jC = c(aVar);
        a aVar2 = this.d;
        long jC2 = c(aVar2);
        a aVar3 = this.e;
        long jC3 = c(aVar3);
        a aVar4 = this.f;
        long jC4 = c(aVar4);
        long jC5 = c(this.c);
        long j = jC3 - jC2;
        linkedHashMap.put("snapshotToCacheTTITime", String.valueOf(jC2 - jC));
        linkedHashMap.put("cacheToNetTTITime", String.valueOf(j));
        linkedHashMap.put("snapShotTTI", String.valueOf(jC));
        linkedHashMap.put("snapShotInteractiveTTI", String.valueOf(jC5));
        linkedHashMap.put("cacheTTI", String.valueOf(jC2));
        linkedHashMap.put("netTTI", String.valueOf(jC3));
        linkedHashMap.put("otherTTI", String.valueOf(jC4));
        linkedHashMap.put("spHFOnCreateToCacheInteractive", String.valueOf(aVar.c()));
        linkedHashMap.put("cacheHFOnCreateToCacheInteractive", String.valueOf(aVar2.c()));
        linkedHashMap.put("netHFOnCreateToCacheInteractive", String.valueOf(aVar3.c()));
        linkedHashMap.put("snapShotTTIRenderFloorCount", String.valueOf(aVar.b().size()));
        linkedHashMap.put("cacheTTIRenderFloorCount", String.valueOf(aVar2.b().size()));
        linkedHashMap.put("netTTIRenderFloorCount", String.valueOf(aVar3.b().size()));
        linkedHashMap.put("otherRenderFloorCount", String.valueOf(aVar4.b().size()));
        if (aVar3.b().size() > 1) {
            linkedHashMap.put("netTTI", String.valueOf(jC3));
            linkedHashMap.put("cacheToNetTTITime", String.valueOf(j));
        }
        h hVar = h.a;
        String strC0 = j.a.c0();
        if (hVar.c()) {
            StringBuilder sbB = v.b(strC0, ": ");
            StringBuilder sbA = androidx.concurrent.futures.a.a(jC, "lifecycle--RenderFlowRecord result : snapShotTTI = ", ", cacheTTI = ");
            sbA.append(jC2);
            sbA.append(", netTTI = ");
            sbA.append(jC3);
            sbA.append(", snapShotInteractiveTTI = ");
            sbA.append(jC5);
            sbB.append(sbA.toString());
            System.out.println((Object) sbB.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                StringBuilder sbA2 = androidx.concurrent.futures.a.a(jC, "lifecycle--RenderFlowRecord result : snapShotTTI = ", ", cacheTTI = ");
                sbA2.append(jC2);
                sbA2.append(", netTTI = ");
                sbA2.append(jC3);
                sbA2.append(", snapShotInteractiveTTI = ");
                sbA2.append(jC5);
                arrayListA.add(sbA2.toString());
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "256686298")) {
            return (Map) iSurgeon.surgeon$dispatch("256686298", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a aVar = this.b;
        long jD = d(aVar);
        a aVar2 = this.d;
        long jD2 = d(aVar2);
        a aVar3 = this.e;
        long jD3 = d(aVar3);
        a aVar4 = this.f;
        long jD4 = d(aVar4);
        long jD5 = d(this.c);
        long j = jD3 - jD2;
        linkedHashMap.put("snapshotToCacheTTITime", String.valueOf(jD2 - jD));
        linkedHashMap.put("cacheToNetTTITime", String.valueOf(j));
        linkedHashMap.put("snapShotTTI", String.valueOf(jD));
        linkedHashMap.put("snapShotInteractiveTTI", String.valueOf(jD5));
        linkedHashMap.put("cacheTTI", String.valueOf(jD2));
        linkedHashMap.put("netTTI", String.valueOf(jD3));
        linkedHashMap.put("otherTTI", String.valueOf(jD4));
        linkedHashMap.put("spHFOnCreateToCacheInteractive", String.valueOf(aVar.c()));
        linkedHashMap.put("cacheHFOnCreateToCacheInteractive", String.valueOf(aVar2.c()));
        linkedHashMap.put("netHFOnCreateToCacheInteractive", String.valueOf(aVar3.c()));
        linkedHashMap.put("snapShotTTIRenderFloorCount", String.valueOf(aVar.b().size()));
        linkedHashMap.put("cacheTTIRenderFloorCount", String.valueOf(aVar2.b().size()));
        linkedHashMap.put("netTTIRenderFloorCount", String.valueOf(aVar3.b().size()));
        linkedHashMap.put("otherRenderFloorCount", String.valueOf(aVar4.b().size()));
        if (aVar3.b().size() > 1) {
            linkedHashMap.put("netTTI", String.valueOf(jD3));
            linkedHashMap.put("cacheToNetTTITime", String.valueOf(j));
        }
        h hVar = h.a;
        String strC0 = j.a.c0();
        if (hVar.c()) {
            StringBuilder sbB = v.b(strC0, ": ");
            StringBuilder sbA = androidx.concurrent.futures.a.a(jD, "lifecycle--RenderFlowRecord result : snapShotTTI = ", ", cacheTTI = ");
            sbA.append(jD2);
            sbA.append(", netTTI = ");
            sbA.append(jD3);
            sbA.append(", snapShotInteractiveTTI = ");
            sbA.append(jD5);
            sbB.append(sbA.toString());
            System.out.println((Object) sbB.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                StringBuilder sbA2 = androidx.concurrent.futures.a.a(jD, "lifecycle--RenderFlowRecord result : snapShotTTI = ", ", cacheTTI = ");
                sbA2.append(jD2);
                sbA2.append(", netTTI = ");
                sbA2.append(jD3);
                sbA2.append(", snapShotInteractiveTTI = ");
                sbA2.append(jD5);
                arrayListA.add(sbA2.toString());
            }
        }
        return linkedHashMap;
    }

    public final long c(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1331273446")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1331273446", new Object[]{this, aVar})).longValue();
        }
        return x40.e.a.O() ? aVar.e() + android.taobao.windvane.connect.b.d() : aVar.e();
    }

    public final long d(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1751030906") ? ((Long) iSurgeon.surgeon$dispatch("1751030906", new Object[]{this, aVar})).longValue() : aVar.e();
    }

    public final long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1748909984") ? ((Long) iSurgeon.surgeon$dispatch("1748909984", new Object[]{this})).longValue() : this.d.d();
    }

    @NotNull
    public final b f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1208200828") ? (b) iSurgeon.surgeon$dispatch("1208200828", new Object[]{this}) : (b) this.a.getValue();
    }

    public final long g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1990909923") ? ((Long) iSurgeon.surgeon$dispatch("-1990909923", new Object[]{this})).longValue() : this.e.d();
    }

    @NotNull
    public final a h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-153014574") ? (a) iSurgeon.surgeon$dispatch("-153014574", new Object[]{this}) : this.f;
    }

    public final long i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2080500606") ? ((Long) iSurgeon.surgeon$dispatch("2080500606", new Object[]{this})).longValue() : this.b.d();
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-886110398")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-886110398", new Object[]{this})).booleanValue();
        }
        return this.b.b().size() == 0 && this.d.b().size() == 0;
    }

    public final void k(@Nullable String str, @Nullable String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "596558408")) {
            iSurgeon.surgeon$dispatch("596558408", new Object[]{this, str, Boolean.valueOf(z), str2});
            return;
        }
        if ("AHE-SnapShot".equals(str2)) {
            a aVar = this.b;
            if (aVar.b().containsKey(str)) {
                return;
            }
            aVar.b().put(str, Long.valueOf(System.currentTimeMillis() - f().d()));
            aVar.a().put(str, Long.valueOf(System.currentTimeMillis() - f().a()));
            aVar.h(System.currentTimeMillis() - f().d());
            aVar.j(System.currentTimeMillis() - f().e());
            aVar.f(System.currentTimeMillis() - f().b());
            aVar.g(System.currentTimeMillis() - f().c());
            aVar.i(System.currentTimeMillis());
            h hVar = h.a;
            String strC0 = j.a.c0();
            if (hVar.c()) {
                StringBuilder sbB = v.b(strC0, ": ");
                StringBuilder sbB2 = c.b("lifecycle--SnapshotFlow bind floor : ", str, ", isCache = ", ", renderType = ", z);
                sbB2.append((Object) str2);
                sbB2.append(" , timeStamp = ");
                sbB2.append(aVar.d());
                sbB.append(sbB2.toString());
                System.out.println((Object) sbB.toString());
                if (hVar.d()) {
                    ArrayList<String> arrayListA = hVar.a();
                    StringBuilder sbB3 = c.b("lifecycle--SnapshotFlow bind floor : ", str, ", isCache = ", ", renderType = ", z);
                    sbB3.append((Object) str2);
                    sbB3.append(" , timeStamp = ");
                    sbB3.append(aVar.d());
                    arrayListA.add(sbB3.toString());
                    return;
                }
                return;
            }
            return;
        }
        if ("AHE-SnapShot-Finish".equals(str2)) {
            a aVar2 = this.c;
            if (aVar2.b().containsKey(str)) {
                return;
            }
            aVar2.b().put(str, Long.valueOf(System.currentTimeMillis() - f().d()));
            aVar2.a().put(str, Long.valueOf(System.currentTimeMillis() - f().a()));
            aVar2.h(System.currentTimeMillis() - f().d());
            aVar2.f(System.currentTimeMillis() - f().b());
            aVar2.j(System.currentTimeMillis() - f().e());
            aVar2.g(System.currentTimeMillis() - f().c());
            aVar2.i(System.currentTimeMillis());
            h hVar2 = h.a;
            String strC1 = j.a.c0();
            if (hVar2.c()) {
                StringBuilder sbB4 = v.b(strC1, ": ");
                StringBuilder sbB5 = c.b("lifecycle--SnapshotFlowInteractive bind floor : ", str, ", isCache = ", ", renderType = ", z);
                sbB5.append((Object) str2);
                sbB4.append(sbB5.toString());
                System.out.println((Object) sbB4.toString());
                if (hVar2.d()) {
                    ArrayList<String> arrayListA2 = hVar2.a();
                    StringBuilder sbB6 = c.b("lifecycle--SnapshotFlowInteractive bind floor : ", str, ", isCache = ", ", renderType = ", z);
                    sbB6.append((Object) str2);
                    arrayListA2.add(sbB6.toString());
                    return;
                }
                return;
            }
            return;
        }
        if (z && !"AHE-SnapShot".equals(str2)) {
            a aVar3 = this.d;
            if (aVar3.b().containsKey(str)) {
                return;
            }
            aVar3.b().put(str, Long.valueOf(System.currentTimeMillis() - f().d()));
            aVar3.a().put(str, Long.valueOf(System.currentTimeMillis() - f().a()));
            aVar3.h(System.currentTimeMillis() - f().d());
            aVar3.j(System.currentTimeMillis() - f().e());
            aVar3.f(System.currentTimeMillis() - f().b());
            aVar3.g(System.currentTimeMillis() - f().c());
            aVar3.i(System.currentTimeMillis());
            h hVar3 = h.a;
            String strC2 = j.a.c0();
            if (hVar3.c()) {
                StringBuilder sbB7 = v.b(strC2, ": ");
                StringBuilder sbB8 = c.b("lifecycle--CacheFlow  bind floor : ", str, ", isCache = ", ", renderType = ", z);
                sbB8.append((Object) str2);
                sbB7.append(sbB8.toString());
                System.out.println((Object) sbB7.toString());
                if (hVar3.d()) {
                    ArrayList<String> arrayListA3 = hVar3.a();
                    StringBuilder sbB9 = c.b("lifecycle--CacheFlow  bind floor : ", str, ", isCache = ", ", renderType = ", z);
                    sbB9.append((Object) str2);
                    arrayListA3.add(sbB9.toString());
                    return;
                }
                return;
            }
            return;
        }
        if (z || "AHE-SnapShot".equals(str2)) {
            a aVar4 = this.f;
            if (aVar4.b().containsKey(str)) {
                return;
            }
            aVar4.b().put(str, Long.valueOf(System.currentTimeMillis() - f().d()));
            aVar4.a().put(str, Long.valueOf(System.currentTimeMillis() - f().a()));
            aVar4.h(System.currentTimeMillis() - f().d());
            aVar4.j(System.currentTimeMillis() - f().e());
            aVar4.g(System.currentTimeMillis() - f().c());
            aVar4.i(System.currentTimeMillis());
            h hVar4 = h.a;
            String strC3 = j.a.c0();
            if (hVar4.c()) {
                StringBuilder sbB10 = v.b(strC3, ": ");
                StringBuilder sbB11 = c.b("lifecycle--NetFlow bind floor : ", str, ", isCache = ", ", renderType = ", z);
                sbB11.append((Object) str2);
                sbB10.append(sbB11.toString());
                System.out.println((Object) sbB10.toString());
                if (hVar4.d()) {
                    ArrayList<String> arrayListA4 = hVar4.a();
                    StringBuilder sbB12 = c.b("lifecycle--NetFlow bind floor : ", str, ", isCache = ", ", renderType = ", z);
                    sbB12.append((Object) str2);
                    arrayListA4.add(sbB12.toString());
                    return;
                }
                return;
            }
            return;
        }
        a aVar5 = this.e;
        if (aVar5.b().containsKey(str)) {
            return;
        }
        aVar5.b().put(str, Long.valueOf(System.currentTimeMillis() - f().d()));
        aVar5.a().put(str, Long.valueOf(System.currentTimeMillis() - f().a()));
        aVar5.h(System.currentTimeMillis() - f().d());
        aVar5.j(System.currentTimeMillis() - f().e());
        aVar5.f(System.currentTimeMillis() - f().b());
        aVar5.g(System.currentTimeMillis() - f().c());
        aVar5.i(System.currentTimeMillis());
        h hVar5 = h.a;
        String strC4 = j.a.c0();
        if (hVar5.c()) {
            StringBuilder sbB13 = v.b(strC4, ": ");
            StringBuilder sbB14 = c.b("lifecycle--NetFlow bind floor : ", str, ", isCache = ", ", renderType = ", z);
            sbB14.append((Object) str2);
            sbB13.append(sbB14.toString());
            System.out.println((Object) sbB13.toString());
            if (hVar5.d()) {
                ArrayList<String> arrayListA5 = hVar5.a();
                StringBuilder sbB15 = c.b("lifecycle--NetFlow bind floor : ", str, ", isCache = ", ", renderType = ", z);
                sbB15.append((Object) str2);
                arrayListA5.add(sbB15.toString());
            }
        }
    }
}
