package vx;

import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tx.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: vx.a$a, reason: collision with other inner class name */
    public static final class C0224a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<wx.a> a;
        public final boolean b;

        /* JADX WARN: Multi-variable type inference failed */
        public C0224a(@NotNull List<? extends wx.a> list, boolean z) {
            i.f(list, "cells");
            this.a = list;
            this.b = z;
        }

        @NotNull
        public final List<wx.a> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1343604012") ? (List) iSurgeon.surgeon$dispatch("1343604012", new Object[]{this}) : this.a;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1331869049") ? ((Boolean) iSurgeon.surgeon$dispatch("1331869049", new Object[]{this})).booleanValue() : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1888941193")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1888941193", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof C0224a) {
                    C0224a c0224a = (C0224a) obj;
                    if (i.a(this.a, c0224a.a) && this.b == c0224a.b) {
                    }
                }
                return false;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1479488210")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1479488210", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            boolean z = this.b;
            return iHashCode + (z ? 1 : z);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1610925930")) {
                return (String) iSurgeon.surgeon$dispatch("-1610925930", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Result(cells=");
            sb.append(this.a);
            sb.append(", triggered=");
            return c.c(sb, this.b, ')');
        }
    }

    @NotNull
    public final C0224a a(@NotNull List<? extends wx.a> list, @Nullable ux.a aVar, int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1463246077")) {
            return (C0224a) iSurgeon.surgeon$dispatch("-1463246077", new Object[]{this, list, aVar, Integer.valueOf(i), Boolean.valueOf(z)});
        }
        i.f(list, "cells");
        if (aVar == null) {
            return new C0224a(list, false);
        }
        return (aVar.b() && i == aVar.a() && z) ? new C0224a(y.W(list, new b()), true) : new C0224a(list, false);
    }
}
