package r70;

import aa0.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class c {

    public static final class a extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<String> a;

        @Nullable
        public final JSONObject b;

        @Nullable
        public final JSONObject c;

        @Nullable
        public final JSONObject d;

        @Nullable
        public final String e;

        @NotNull
        public final r70.b f;

        public a(@NotNull List<String> list, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable JSONObject jSONObject3, @Nullable String str, @NotNull r70.b bVar) {
            i.f(list, "progressTextList");
            i.f(bVar, "addCartStyle");
            this.a = list;
            this.b = jSONObject;
            this.c = jSONObject2;
            this.d = jSONObject3;
            this.e = str;
            this.f = bVar;
        }

        @Override // r70.c
        @NotNull
        public final r70.b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1235563863") ? (r70.b) iSurgeon.surgeon$dispatch("-1235563863", new Object[]{this}) : this.f;
        }

        @Nullable
        public final JSONObject b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "468424633") ? (JSONObject) iSurgeon.surgeon$dispatch("468424633", new Object[]{this}) : this.c;
        }

        @Nullable
        public final JSONObject c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-357960259") ? (JSONObject) iSurgeon.surgeon$dispatch("-357960259", new Object[]{this}) : this.b;
        }

        @NotNull
        public final List<String> d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "39811749") ? (List) iSurgeon.surgeon$dispatch("39811749", new Object[]{this}) : this.a;
        }

        @Nullable
        public final JSONObject e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1827055629") ? (JSONObject) iSurgeon.surgeon$dispatch("-1827055629", new Object[]{this}) : this.d;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-672127045")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-672127045", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c) && i.a(this.d, aVar.d) && i.a(this.e, aVar.e) && i.a(a(), aVar.a());
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "61810")) {
                return ((Integer) iSurgeon.surgeon$dispatch("61810", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            JSONObject jSONObject = this.b;
            int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
            JSONObject jSONObject2 = this.c;
            int iHashCode3 = (iHashCode2 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
            JSONObject jSONObject3 = this.d;
            int iHashCode4 = (iHashCode3 + (jSONObject3 == null ? 0 : jSONObject3.hashCode())) * 31;
            String str = this.e;
            return a().hashCode() + ((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1750574290")) {
                return (String) iSurgeon.surgeon$dispatch("1750574290", new Object[]{this});
            }
            return "HasPromotion(progressTextList=" + this.a + ", firstPromotionData=" + this.b + ", extraProgressAtmos=" + this.c + ", secondProgressAtmos=" + this.d + ", promotionId=" + this.e + ", addCartStyle=" + a() + ')';
        }
    }

    public static final class b extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final r70.b a;

        public b(@NotNull r70.b bVar) {
            i.f(bVar, "addCartStyle");
            this.a = bVar;
        }

        @Override // r70.c
        @NotNull
        public final r70.b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1330510734") ? (r70.b) iSurgeon.surgeon$dispatch("-1330510734", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "543212548")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("543212548", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && i.a(a(), ((b) obj).a());
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1101185093") ? ((Integer) iSurgeon.surgeon$dispatch("-1101185093", new Object[]{this})).intValue() : a().hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "771396009")) {
                return (String) iSurgeon.surgeon$dispatch("771396009", new Object[]{this});
            }
            return "NoPromotion(addCartStyle=" + a() + ')';
        }
    }

    /* JADX INFO: renamed from: r70.c$c, reason: collision with other inner class name */
    public static final class C0191c extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        @NotNull
        public final r70.b.C0190b b = r70.b.C0190b.a;

        public C0191c(@Nullable String str) {
            this.a = str;
        }

        @Override // r70.c
        @NotNull
        public final r70.b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "914505675") ? (r70.b) iSurgeon.surgeon$dispatch("914505675", new Object[]{this}) : this.b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "62315543") ? (String) iSurgeon.surgeon$dispatch("62315543", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-912717347")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-912717347", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0191c) && i.a(this.a, ((C0191c) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1990612884")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1990612884", new Object[]{this})).intValue();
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
            return InstrumentAPI.support(iSurgeon, "-1412757776") ? (String) iSurgeon.surgeon$dispatch("-1412757776", new Object[]{this}) : z0.b(new StringBuilder("NullCart(fallbackText="), this.a, ')');
        }
    }

    @NotNull
    public abstract r70.b a();
}
