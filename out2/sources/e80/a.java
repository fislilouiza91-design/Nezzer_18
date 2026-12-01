package e80;

import aa0.z0;
import android.content.Intent;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: e80.a$a, reason: collision with other inner class name */
    public static final class C0106a extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;
        public final int b;

        @Nullable
        public final Intent c;

        public C0106a(int i, int i2, @Nullable Intent intent) {
            this.a = i;
            this.b = i2;
            this.c = intent;
        }

        @Nullable
        public final Object a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-520380820") ? iSurgeon.surgeon$dispatch("-520380820", new Object[]{this}) : this.c;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1087635855") ? ((Integer) iSurgeon.surgeon$dispatch("-1087635855", new Object[]{this})).intValue() : this.a;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1136240953") ? ((Integer) iSurgeon.surgeon$dispatch("1136240953", new Object[]{this})).intValue() : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1423177637")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1423177637", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof C0106a) {
                    C0106a c0106a = (C0106a) obj;
                    if (this.a == c0106a.a && this.b == c0106a.b && kotlin.jvm.internal.i.a(this.c, c0106a.c)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "700831068")) {
                return ((Integer) iSurgeon.surgeon$dispatch("700831068", new Object[]{this})).intValue();
            }
            int i = ((this.a * 31) + this.b) * 31;
            Intent intent = this.c;
            return i + (intent != null ? intent.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2014457304")) {
                return (String) iSurgeon.surgeon$dispatch("-2014457304", new Object[]{this});
            }
            return "ActivityResult(requestCode=" + this.a + ", resultCode=" + this.b + ", data=" + this.c + ')';
        }
    }

    public static final class b extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b = InitSecurityBridge.BLANK_STRING;

        @NotNull
        public final String c = InitSecurityBridge.BLANK_STRING;

        public b(String str) {
            this.a = str;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1436904407") ? (String) iSurgeon.surgeon$dispatch("1436904407", new Object[]{this}) : this.c;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "572103518") ? (String) iSurgeon.surgeon$dispatch("572103518", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-104974892") ? (String) iSurgeon.surgeon$dispatch("-104974892", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1379436017")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1379436017", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b) && kotlin.jvm.internal.i.a(this.c, bVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-967873594") ? ((Integer) iSurgeon.surgeon$dispatch("-967873594", new Object[]{this})).intValue() : this.c.hashCode() + d1.a(this.a.hashCode() * 31, 31, this.b);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1298832638")) {
                return (String) iSurgeon.surgeon$dispatch("1298832638", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("AddressAction(type=");
            sb.append(this.a);
            sb.append(", fromScene=");
            sb.append(this.b);
            sb.append(", features=");
            return z0.b(sb, this.c, ')');
        }
    }

    public static final class c extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final boolean a;

        @Nullable
        public final String b;

        public c(boolean z, @Nullable String str) {
            this.a = z;
            this.b = str;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1804095600")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1804095600", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof c) {
                    c cVar = (c) obj;
                    if (this.a == cVar.a && kotlin.jvm.internal.i.a(this.b, cVar.b)) {
                    }
                }
                return false;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "922010439")) {
                return ((Integer) iSurgeon.surgeon$dispatch("922010439", new Object[]{this})).intValue();
            }
            boolean z = this.a;
            int i = (z ? 1 : z) * 31;
            String str = this.b;
            return i + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1019287453")) {
                return (String) iSurgeon.surgeon$dispatch("1019287453", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("BindPayMethodResult(success=");
            sb.append(this.a);
            sb.append(", errorMessage=");
            return z0.b(sb, this.b, ')');
        }
    }

    public static final class d extends a {

        @NotNull
        public static final d a = new d();
    }

    public static final class e extends a {

        @NotNull
        public static final e a = new e();
    }

    public static final class f extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;
        public final int b;

        @Nullable
        public final Object c;

        public f(@NotNull String str, int i, @Nullable Object obj) {
            this.a = str;
            this.b = i;
            this.c = obj;
        }

        @Nullable
        public final Object a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1483232232") ? iSurgeon.surgeon$dispatch("-1483232232", new Object[]{this}) : this.c;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-499600644") ? ((Integer) iSurgeon.surgeon$dispatch("-499600644", new Object[]{this})).intValue() : this.b;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-148514329") ? (String) iSurgeon.surgeon$dispatch("-148514329", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "110678409")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("110678409", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return kotlin.jvm.internal.i.a(this.a, fVar.a) && this.b == fVar.b && kotlin.jvm.internal.i.a(this.c, fVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2023946048")) {
                return ((Integer) iSurgeon.surgeon$dispatch("2023946048", new Object[]{this})).intValue();
            }
            int iHashCode = ((this.a.hashCode() * 31) + this.b) * 31;
            Object obj = this.c;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "247739588")) {
                return (String) iSurgeon.surgeon$dispatch("247739588", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("EventCenterReceived(eventName=");
            sb.append(this.a);
            sb.append(", eventId=");
            sb.append(this.b);
            sb.append(", eventData=");
            return anet.channel.session.h.c(sb, this.c, ')');
        }
    }

    public static final class g extends a {

        @NotNull
        public static final g a = new g();
    }

    public static final class h extends a {

        @NotNull
        public static final h a = new h();
    }

    public static final class i extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        public i(@Nullable String str) {
            this.a = str;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1551503292")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1551503292", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof i) && kotlin.jvm.internal.i.a(this.a, ((i) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2033515379")) {
                return ((Integer) iSurgeon.surgeon$dispatch("2033515379", new Object[]{this})).intValue();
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
            return InstrumentAPI.support(iSurgeon, "1963638001") ? (String) iSurgeon.surgeon$dispatch("1963638001", new Object[]{this}) : z0.b(new StringBuilder("PaymentSubmitted(orderId="), this.a, ')');
        }
    }

    public static final class j extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;
        public final int b;

        @Nullable
        public final Object c;

        public j(@NotNull String str, int i, @Nullable Object obj) {
            this.a = str;
            this.b = i;
            this.c = obj;
        }

        @Nullable
        public final Object a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1099924325") ? iSurgeon.surgeon$dispatch("-1099924325", new Object[]{this}) : this.c;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-549239161") ? ((Integer) iSurgeon.surgeon$dispatch("-549239161", new Object[]{this})).intValue() : this.b;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-321663876") ? (String) iSurgeon.surgeon$dispatch("-321663876", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "843634132")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("843634132", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return kotlin.jvm.internal.i.a(this.a, jVar.a) && this.b == jVar.b && kotlin.jvm.internal.i.a(this.c, jVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1036185995")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1036185995", new Object[]{this})).intValue();
            }
            int iHashCode = ((this.a.hashCode() * 31) + this.b) * 31;
            Object obj = this.c;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1494530521")) {
                return (String) iSurgeon.surgeon$dispatch("1494530521", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("PopupDispatched(eventName=");
            sb.append(this.a);
            sb.append(", eventId=");
            sb.append(this.b);
            sb.append(", data=");
            return anet.channel.session.h.c(sb, this.c, ')');
        }
    }

    public static final class k extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        public k(@NotNull String str, @NotNull String str2) {
            this.a = str;
            this.b = str2;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2029168848") ? (String) iSurgeon.surgeon$dispatch("2029168848", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1278634813") ? (String) iSurgeon.surgeon$dispatch("1278634813", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1239546077")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1239546077", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return kotlin.jvm.internal.i.a(this.a, kVar.a) && kotlin.jvm.internal.i.a(this.b, kVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-328556326") ? ((Integer) iSurgeon.surgeon$dispatch("-328556326", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1340453482")) {
                return (String) iSurgeon.surgeon$dispatch("1340453482", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ProductListUpdated(productListJson=");
            sb.append(this.a);
            sb.append(", componentKey=");
            return z0.b(sb, this.b, ')');
        }
    }

    public static final class l extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final DialogData a;

        public l(@NotNull DialogData dialogData) {
            kotlin.jvm.internal.i.f(dialogData, "dialogData");
            this.a = dialogData;
        }

        @NotNull
        public final DialogData a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1514174995") ? (DialogData) iSurgeon.surgeon$dispatch("-1514174995", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-520806996")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-520806996", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof l) && kotlin.jvm.internal.i.a(this.a, ((l) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "65661283") ? ((Integer) iSurgeon.surgeon$dispatch("65661283", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2146528513")) {
                return (String) iSurgeon.surgeon$dispatch("2146528513", new Object[]{this});
            }
            return "ShowDialog(dialogData=" + this.a + ')';
        }
    }

    public static final class m extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        public m(@NotNull String str) {
            kotlin.jvm.internal.i.f(str, "message");
            this.a = str;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "168588291") ? (String) iSurgeon.surgeon$dispatch("168588291", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1537778129")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1537778129", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof m) && kotlin.jvm.internal.i.a(this.a, ((m) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2087423974") ? ((Integer) iSurgeon.surgeon$dispatch("2087423974", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "685194462") ? (String) iSurgeon.surgeon$dispatch("685194462", new Object[]{this}) : z0.b(new StringBuilder("ShowToast(message="), this.a, ')');
        }
    }

    public static final class n extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final boolean a;

        public n(boolean z) {
            this.a = z;
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "80599485") ? ((Boolean) iSurgeon.surgeon$dispatch("80599485", new Object[]{this})).booleanValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-819466506")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-819466506", new Object[]{this, obj})).booleanValue();
            }
            return this == obj || ((obj instanceof n) && this.a == ((n) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1760333485")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1760333485", new Object[]{this})).intValue();
            }
            boolean z = this.a;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1478018295") ? (String) iSurgeon.surgeon$dispatch("1478018295", new Object[]{this}) : androidx.recyclerview.widget.c.c(new StringBuilder("SubmitStateChanged(submitting="), this.a, ')');
        }
    }

    public static final class o extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Map<String, Object> a;

        @NotNull
        public final String b;

        public o() {
            throw null;
        }

        public o(Map map) {
            this.a = map;
            this.b = "summary.selected";
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-750407852") ? (String) iSurgeon.surgeon$dispatch("-750407852", new Object[]{this}) : this.b;
        }

        @Nullable
        public final Map<String, Object> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "274862312") ? (Map) iSurgeon.surgeon$dispatch("274862312", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2135258116")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2135258116", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof o)) {
                return false;
            }
            o oVar = (o) obj;
            return kotlin.jvm.internal.i.a(this.a, oVar.a) && kotlin.jvm.internal.i.a(this.b, oVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1133119565")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1133119565", new Object[]{this})).intValue();
            }
            Map<String, Object> map = this.a;
            return this.b.hashCode() + ((map != null ? map.hashCode() : 0) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-656815951")) {
                return (String) iSurgeon.surgeon$dispatch("-656815951", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("SummaryRefresh(params=");
            sb.append(this.a);
            sb.append(", eventName=");
            return z0.b(sb, this.b, ')');
        }
    }

    public static final class p extends a {

        @NotNull
        public static final p a = new p();
    }
}
