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

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f51043f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f51044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f51045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f51046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f51047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f51048e;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Map<String, Object> a(@NotNull b navParams, @NotNull Map<String, ? extends Object> originExtras) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "458655947")) {
                return (Map) iSurgeon.surgeon$dispatch("458655947", new Object[]{this, navParams, originExtras});
            }
            kotlin.jvm.internal.i.f(navParams, "navParams");
            kotlin.jvm.internal.i.f(originExtras, "originExtras");
            Map mapI = i0.i(new Pair("shippingAddressId", navParams.a()), new Pair("fastPayFromContextID", navParams.c()), new Pair("fastPaymentData", navParams.b()), new Pair("paymentSdkSubmitData", navParams.d()), new Pair("fromFastPay", "1"), new Pair("totalFee", navParams.e()));
            Map mapJ = i0.j("checkoutMode", originExtras);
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
            Map mapI = i0.i(new Pair("fastPaymentData", str), new Pair("paymentSdkSubmitData", str2), new Pair("fromFastPay", "1"), new Pair("totalFee", str3));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapI.entrySet()) {
                if (((String) entry.getValue()) != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return linkedHashMap;
        }
    }

    public b(@NotNull String addressId, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String fromContextID) {
        kotlin.jvm.internal.i.f(addressId, "addressId");
        kotlin.jvm.internal.i.f(fromContextID, "fromContextID");
        this.f51044a = addressId;
        this.f51045b = str;
        this.f51046c = str2;
        this.f51047d = str3;
        this.f51048e = fromContextID;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "459601600") ? (String) iSurgeon.surgeon$dispatch("459601600", new Object[]{this}) : this.f51044a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2080256411") ? (String) iSurgeon.surgeon$dispatch("-2080256411", new Object[]{this}) : this.f51045b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1761726575") ? (String) iSurgeon.surgeon$dispatch("-1761726575", new Object[]{this}) : this.f51048e;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1643016165") ? (String) iSurgeon.surgeon$dispatch("-1643016165", new Object[]{this}) : this.f51046c;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "637760359") ? (String) iSurgeon.surgeon$dispatch("637760359", new Object[]{this}) : this.f51047d;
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
        return kotlin.jvm.internal.i.a(this.f51044a, bVar.f51044a) && kotlin.jvm.internal.i.a(this.f51045b, bVar.f51045b) && kotlin.jvm.internal.i.a(this.f51046c, bVar.f51046c) && kotlin.jvm.internal.i.a(this.f51047d, bVar.f51047d) && kotlin.jvm.internal.i.a(this.f51048e, bVar.f51048e);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1241939441")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1241939441", new Object[]{this})).intValue();
        }
        int iHashCode = this.f51044a.hashCode() * 31;
        String str = this.f51045b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f51046c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f51047d;
        return this.f51048e.hashCode() + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "351979059")) {
            return (String) iSurgeon.surgeon$dispatch("351979059", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("FastPayNavParams(addressId=");
        sb2.append(this.f51044a);
        sb2.append(", fastPaymentData=");
        sb2.append(this.f51045b);
        sb2.append(", paymentSdkSubmitData=");
        sb2.append(this.f51046c);
        sb2.append(", totalFee=");
        sb2.append(this.f51047d);
        sb2.append(", fromContextID=");
        return z0.b(sb2, this.f51048e, ')');
    }
}
