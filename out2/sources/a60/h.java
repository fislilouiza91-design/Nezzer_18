package a60;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

    @Nullable
    public final Long b;

    @NotNull
    public final List<a> c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final long a;

        @Nullable
        public final String b;

        @Nullable
        public final String c;

        public a(long j, @Nullable String str, @Nullable String str2) {
            this.a = j;
            this.b = str;
            this.c = str2;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1630844671") ? (String) iSurgeon.surgeon$dispatch("-1630844671", new Object[]{this}) : this.c;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "654088192") ? (String) iSurgeon.surgeon$dispatch("654088192", new Object[]{this}) : this.b;
        }

        public final long c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "257133532") ? ((Long) iSurgeon.surgeon$dispatch("257133532", new Object[]{this})).longValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1262928746")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1262928746", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && i.a(this.b, aVar.b) && i.a(this.c, aVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2079667423")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-2079667423", new Object[]{this})).intValue();
            }
            long j = this.a;
            int i = ((int) (j ^ (j >>> 32))) * 31;
            String str = this.b;
            int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.c;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1607761667")) {
                return (String) iSurgeon.surgeon$dispatch("1607761667", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Value(propertyValueId=");
            sb.append(this.a);
            sb.append(", name=");
            sb.append(this.b);
            sb.append(", imagePath=");
            return z0.b(sb, this.c, ')');
        }
    }

    public h(@Nullable Long l, @NotNull List list) {
        i.f(list, "values");
        this.a = 1;
        this.b = l;
        this.c = list;
    }

    @Nullable
    public final Long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "874209381") ? (Long) iSurgeon.surgeon$dispatch("874209381", new Object[]{this}) : this.b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1106946106") ? ((Integer) iSurgeon.surgeon$dispatch("-1106946106", new Object[]{this})).intValue() : this.a;
    }

    @NotNull
    public final List<a> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "641918987") ? (List) iSurgeon.surgeon$dispatch("641918987", new Object[]{this}) : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "727471479")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("727471479", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof h) {
                h hVar = (h) obj;
                if (this.a == hVar.a && i.a(this.b, hVar.b) && i.a(this.c, hVar.c)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1751640274")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1751640274", new Object[]{this})).intValue();
        }
        int i = this.a * 31;
        Long l = this.b;
        return this.c.hashCode() + ((i + (l != null ? l.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2106511722")) {
            return (String) iSurgeon.surgeon$dispatch("-2106511722", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SkuPropertyBOMirror(supportTabImgSelect=");
        sb.append(this.a);
        sb.append(", selectedPropertyValueId=");
        sb.append(this.b);
        sb.append(", values=");
        return d20.c.a(sb, this.c, ')');
    }

    public h() {
        this(null, EmptyList.INSTANCE);
    }
}
