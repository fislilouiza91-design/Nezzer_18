package com.aliexpress.android.aesearch.srp.module.aipanel;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class f {

    public static final class a extends f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        public a(@Nullable String str) {
            this.a = str;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "733166661") ? (String) iSurgeon.surgeon$dispatch("733166661", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "969496654")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("969496654", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && i.a(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2139379707")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-2139379707", new Object[]{this})).intValue();
            }
            String str = this.a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1101301407") ? (String) iSurgeon.surgeon$dispatch("1101301407", new Object[]{this}) : z0.b(new StringBuilder("SyncKeyword(term="), this.a, ')');
        }
    }

    public static final class b extends f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final boolean a;

        @Nullable
        public final String b;

        public b(boolean z, @Nullable String str) {
            this.a = z;
            this.b = str;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1393693298") ? (String) iSurgeon.surgeon$dispatch("1393693298", new Object[]{this}) : this.b;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "445825889") ? ((Boolean) iSurgeon.surgeon$dispatch("445825889", new Object[]{this})).booleanValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "723733324")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("723733324", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && i.a(this.b, bVar.b);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "711415555")) {
                return ((Integer) iSurgeon.surgeon$dispatch("711415555", new Object[]{this})).intValue();
            }
            boolean z = this.a;
            int i = (z ? 1 : z) * 31;
            String str = this.b;
            return i + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2072572769")) {
                return (String) iSurgeon.surgeon$dispatch("2072572769", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("TogglePanel(willExpand=");
            sb.append(this.a);
            sb.append(", source=");
            return z0.b(sb, this.b, ')');
        }
    }
}
