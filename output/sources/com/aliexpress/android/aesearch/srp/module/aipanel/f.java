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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f19487a;

        public a(@Nullable String str) {
            this.f19487a = str;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "733166661") ? (String) iSurgeon.surgeon$dispatch("733166661", new Object[]{this}) : this.f19487a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "969496654")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("969496654", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && i.a(this.f19487a, ((a) obj).f19487a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2139379707")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-2139379707", new Object[]{this})).intValue();
            }
            String str = this.f19487a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1101301407") ? (String) iSurgeon.surgeon$dispatch("1101301407", new Object[]{this}) : z0.b(new StringBuilder("SyncKeyword(term="), this.f19487a, ')');
        }
    }

    public static final class b extends f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f19488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f19489b;

        public b(boolean z12, @Nullable String str) {
            this.f19488a = z12;
            this.f19489b = str;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1393693298") ? (String) iSurgeon.surgeon$dispatch("1393693298", new Object[]{this}) : this.f19489b;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "445825889") ? ((Boolean) iSurgeon.surgeon$dispatch("445825889", new Object[]{this})).booleanValue() : this.f19488a;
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
            return this.f19488a == bVar.f19488a && i.a(this.f19489b, bVar.f19489b);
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
            boolean z12 = this.f19488a;
            int i12 = (z12 ? 1 : z12) * 31;
            String str = this.f19489b;
            return i12 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2072572769")) {
                return (String) iSurgeon.surgeon$dispatch("2072572769", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("TogglePanel(willExpand=");
            sb2.append(this.f19488a);
            sb2.append(", source=");
            return z0.b(sb2, this.f19489b, ')');
        }
    }
}
