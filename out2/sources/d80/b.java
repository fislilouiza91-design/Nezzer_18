package d80;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a f = new a();

    @NotNull
    public final String a;

    @Nullable
    public final String b;

    @Nullable
    public final String c;

    @Nullable
    public final String d;

    @NotNull
    public final String e;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Map<String, Object> a(@NotNull b bVar, @NotNull Map<String, ? extends Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "458655947")) {
                return (Map) iSurgeon.surgeon$dispatch("458655947", new Object[]{this, bVar, map});
            }
            kotlin.jvm.internal.i.f(bVar, "navParams");
            kotlin.jvm.internal.i.f(map, "originExtras");
            Map mapI = i0.i(new Pair[]{new Pair("shippingAddressId", bVar.a()), new Pair("fastPayFromContextID", bVar.c()), new Pair("fastPaymentData", bVar.b()), new Pair("paymentSdkSubmitData", bVar.d()), new Pair("fromFastPay", "1"), new Pair("totalFee", bVar.e())});
            Map mapJ = i0.j("checkoutMode", map);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapI.entrySet()) {
                if (((String) entry.getValue()) != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return i0.m(mapJ, linkedHashMap);
        }

        @NotNull
        public final Map<String, Object> b(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "862016569")) {
                return (Map) iSurgeon.surgeon$dispatch("862016569", new Object[]{this, str, str2, str3});
            }
            Map mapI = i0.i(new Pair[]{new Pair("fastPaymentData", str), new Pair("paymentSdkSubmitData", str2), new Pair("fromFastPay", "1"), new Pair("totalFee", str3)});
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapI.entrySet()) {
                if (((String) entry.getValue()) != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return linkedHashMap;
        }
    }

    public b(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull String str5) {
        kotlin.jvm.internal.i.f(str, "addressId");
        kotlin.jvm.internal.i.f(str5, "fromContextID");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "459601600") ? (String) iSurgeon.surgeon$dispatch("459601600", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2080256411") ? (String) iSurgeon.surgeon$dispatch("-2080256411", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1761726575") ? (String) iSurgeon.surgeon$dispatch("-1761726575", new Object[]{this}) : this.e;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1643016165") ? (String) iSurgeon.surgeon$dispatch("-1643016165", new Object[]{this}) : this.c;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "637760359") ? (String) iSurgeon.surgeon$dispatch("637760359", new Object[]{this}) : this.d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1638061626")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1638061626", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b) && kotlin.jvm.internal.i.a(this.c, bVar.c) && kotlin.jvm.internal.i.a(this.d, bVar.d) && kotlin.jvm.internal.i.a(this.e, bVar.e);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1241939441")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1241939441", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return this.e.hashCode() + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "351979059")) {
            return (String) iSurgeon.surgeon$dispatch("351979059", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("FastPayNavParams(addressId=");
        sb.append(this.a);
        sb.append(", fastPaymentData=");
        sb.append(this.b);
        sb.append(", paymentSdkSubmitData=");
        sb.append(this.c);
        sb.append(", totalFee=");
        sb.append(this.d);
        sb.append(", fromContextID=");
        return z0.b(sb, this.e, ')');
    }
}
