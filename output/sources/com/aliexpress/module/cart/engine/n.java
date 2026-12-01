package com.aliexpress.module.cart.engine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f29367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CartFloorRecord f29368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final CartFloorRecord f29369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f29370d;

    public n(String floorId, CartFloorRecord cartFloorRecord, CartFloorRecord requestData) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        kotlin.jvm.internal.i.f(floorId, "floorId");
        kotlin.jvm.internal.i.f(requestData, "requestData");
        this.f29367a = floorId;
        this.f29368b = cartFloorRecord;
        this.f29369c = requestData;
        this.f29370d = jCurrentTimeMillis;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1444903938") ? (String) iSurgeon.surgeon$dispatch("1444903938", new Object[]{this}) : this.f29367a;
    }

    @NotNull
    public final CartFloorRecord b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1606954490") ? (CartFloorRecord) iSurgeon.surgeon$dispatch("1606954490", new Object[]{this}) : this.f29368b;
    }

    @NotNull
    public final CartFloorRecord c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "626563986") ? (CartFloorRecord) iSurgeon.surgeon$dispatch("626563986", new Object[]{this}) : this.f29369c;
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "895559459") ? ((Long) iSurgeon.surgeon$dispatch("895559459", new Object[]{this})).longValue() : this.f29370d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "826998992")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("826998992", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.i.a(this.f29367a, nVar.f29367a) && kotlin.jvm.internal.i.a(this.f29368b, nVar.f29368b) && kotlin.jvm.internal.i.a(this.f29369c, nVar.f29369c) && this.f29370d == nVar.f29370d;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720202617")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-720202617", new Object[]{this})).intValue();
        }
        int iHashCode = (this.f29369c.hashCode() + ((this.f29368b.hashCode() + (this.f29367a.hashCode() * 31)) * 31)) * 31;
        long j12 = this.f29370d;
        return iHashCode + ((int) (j12 ^ (j12 >>> 32)));
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "978841181")) {
            return (String) iSurgeon.surgeon$dispatch("978841181", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("Snapshot(floorId=");
        sb2.append(this.f29367a);
        sb2.append(", record=");
        sb2.append(this.f29368b);
        sb2.append(", requestData=");
        sb2.append(this.f29369c);
        sb2.append(", timestamp=");
        return androidx.appcompat.view.menu.a.b(sb2, this.f29370d, ')');
    }
}
