package a60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final long a;

    public e(long j) {
        this.a = j;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1417721311") ? (String) iSurgeon.surgeon$dispatch("-1417721311", new Object[]{this}) : "galaxy_item_desc";
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "721849095") ? ((Long) iSurgeon.surgeon$dispatch("721849095", new Object[]{this})).longValue() : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-843808831")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-843808831", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                eVar.getClass();
                if (this.a != eVar.a) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1888621944")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1888621944", new Object[]{this})).intValue();
        }
        long j = this.a;
        return (-1505427470) + ((int) (j ^ (j >>> 32)));
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "723406220") ? (String) iSurgeon.surgeon$dispatch("723406220", new Object[]{this}) : androidx.appcompat.view.menu.a.b(new StringBuilder("ScrollToFloorTrigger(floorName=galaxy_item_desc, nanoTime="), this.a, ')');
    }
}
