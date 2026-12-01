package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class c1 {

    public static final class a extends c1 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        public a(@Nullable String str) {
            this.a = str;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2009407547") ? (String) iSurgeon.surgeon$dispatch("-2009407547", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2025230156")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2025230156", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.i.a(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "706038891")) {
                return ((Integer) iSurgeon.surgeon$dispatch("706038891", new Object[]{this})).intValue();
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
            return InstrumentAPI.support(iSurgeon, "-1540916487") ? (String) iSurgeon.surgeon$dispatch("-1540916487", new Object[]{this}) : aa0.z0.b(new StringBuilder("AddCart(mainText="), this.a, ')');
        }
    }

    public static final class b extends c1 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        @Nullable
        public final String b;

        public b(@Nullable String str, @Nullable String str2) {
            this.a = str;
            this.b = str2;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "618892447") ? (String) iSurgeon.surgeon$dispatch("618892447", new Object[]{this}) : this.b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1826851905") ? (String) iSurgeon.surgeon$dispatch("-1826851905", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2130383406")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("2130383406", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1226645989")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1226645989", new Object[]{this})).intValue();
            }
            String str = this.a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.b;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1565914945")) {
                return (String) iSurgeon.surgeon$dispatch("-1565914945", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("GroupBuy(normalPrice=");
            sb.append(this.a);
            sb.append(", groupBuyPrice=");
            return aa0.z0.b(sb, this.b, ')');
        }
    }

    public static final class c extends c1 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        @Nullable
        public final String b;
        public final int c;

        public c(@Nullable String str, @Nullable String str2, int i) {
            this.a = str;
            this.b = str2;
            this.c = i;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "276925944") ? ((Integer) iSurgeon.surgeon$dispatch("276925944", new Object[]{this})).intValue() : this.c;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2117908228") ? (String) iSurgeon.surgeon$dispatch("2117908228", new Object[]{this}) : this.a;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "913632963") ? (String) iSurgeon.surgeon$dispatch("913632963", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1709260941")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1709260941", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return kotlin.jvm.internal.i.a(this.a, cVar.a) && kotlin.jvm.internal.i.a(this.b, cVar.b) && this.c == cVar.c;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-855246550")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-855246550", new Object[]{this})).intValue();
            }
            String str = this.a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.b;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.c;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-335805414")) {
                return (String) iSurgeon.surgeon$dispatch("-335805414", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Ladder(mainText=");
            sb.append(this.a);
            sb.append(", subTitleText=");
            sb.append(this.b);
            sb.append(", bulkQuantity=");
            return android.taobao.windvane.webview.c.a(sb, this.c, ')');
        }
    }

    public static final class d extends c1 {

        @NotNull
        public static final d a = new d();
    }
}
