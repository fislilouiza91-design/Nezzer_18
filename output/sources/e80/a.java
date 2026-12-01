package e80;

import aa0.z0;
import android.content.Intent;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: e80.a$a, reason: collision with other inner class name */
    public static final class C0508a extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f51967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f51968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Intent f51969c;

        public C0508a(int i12, int i13, @Nullable Intent intent) {
            this.f51967a = i12;
            this.f51968b = i13;
            this.f51969c = intent;
        }

        @Nullable
        public final Object a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-520380820") ? iSurgeon.surgeon$dispatch("-520380820", new Object[]{this}) : this.f51969c;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1087635855") ? ((Integer) iSurgeon.surgeon$dispatch("-1087635855", new Object[]{this})).intValue() : this.f51967a;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1136240953") ? ((Integer) iSurgeon.surgeon$dispatch("1136240953", new Object[]{this})).intValue() : this.f51968b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1423177637")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1423177637", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof C0508a) {
                    C0508a c0508a = (C0508a) obj;
                    if (this.f51967a == c0508a.f51967a && this.f51968b == c0508a.f51968b && kotlin.jvm.internal.i.a(this.f51969c, c0508a.f51969c)) {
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
            int i12 = ((this.f51967a * 31) + this.f51968b) * 31;
            Intent intent = this.f51969c;
            return i12 + (intent != null ? intent.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2014457304")) {
                return (String) iSurgeon.surgeon$dispatch("-2014457304", new Object[]{this});
            }
            return "ActivityResult(requestCode=" + this.f51967a + ", resultCode=" + this.f51968b + ", data=" + this.f51969c + ')';
        }
    }

    public static final class b extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f51970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f51971b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f51972c = "";

        public b(String str) {
            this.f51970a = str;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1436904407") ? (String) iSurgeon.surgeon$dispatch("1436904407", new Object[]{this}) : this.f51972c;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "572103518") ? (String) iSurgeon.surgeon$dispatch("572103518", new Object[]{this}) : this.f51971b;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-104974892") ? (String) iSurgeon.surgeon$dispatch("-104974892", new Object[]{this}) : this.f51970a;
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
            return kotlin.jvm.internal.i.a(this.f51970a, bVar.f51970a) && kotlin.jvm.internal.i.a(this.f51971b, bVar.f51971b) && kotlin.jvm.internal.i.a(this.f51972c, bVar.f51972c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-967873594") ? ((Integer) iSurgeon.surgeon$dispatch("-967873594", new Object[]{this})).intValue() : this.f51972c.hashCode() + d1.a(this.f51970a.hashCode() * 31, 31, this.f51971b);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1298832638")) {
                return (String) iSurgeon.surgeon$dispatch("1298832638", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("AddressAction(type=");
            sb2.append(this.f51970a);
            sb2.append(", fromScene=");
            sb2.append(this.f51971b);
            sb2.append(", features=");
            return z0.b(sb2, this.f51972c, ')');
        }
    }

    public static final class c extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f51973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f51974b;

        public c(boolean z12, @Nullable String str) {
            this.f51973a = z12;
            this.f51974b = str;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1804095600")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1804095600", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof c) {
                    c cVar = (c) obj;
                    if (this.f51973a == cVar.f51973a && kotlin.jvm.internal.i.a(this.f51974b, cVar.f51974b)) {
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
            boolean z12 = this.f51973a;
            int i12 = (z12 ? 1 : z12) * 31;
            String str = this.f51974b;
            return i12 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1019287453")) {
                return (String) iSurgeon.surgeon$dispatch("1019287453", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("BindPayMethodResult(success=");
            sb2.append(this.f51973a);
            sb2.append(", errorMessage=");
            return z0.b(sb2, this.f51974b, ')');
        }
    }

    public static final class d extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final d f51975a = new d();
    }

    public static final class e extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final e f51976a = new e();
    }

    public static final class f extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f51977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f51978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Object f51979c;

        public f(@NotNull String str, int i12, @Nullable Object obj) {
            this.f51977a = str;
            this.f51978b = i12;
            this.f51979c = obj;
        }

        @Nullable
        public final Object a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1483232232") ? iSurgeon.surgeon$dispatch("-1483232232", new Object[]{this}) : this.f51979c;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-499600644") ? ((Integer) iSurgeon.surgeon$dispatch("-499600644", new Object[]{this})).intValue() : this.f51978b;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-148514329") ? (String) iSurgeon.surgeon$dispatch("-148514329", new Object[]{this}) : this.f51977a;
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
            return kotlin.jvm.internal.i.a(this.f51977a, fVar.f51977a) && this.f51978b == fVar.f51978b && kotlin.jvm.internal.i.a(this.f51979c, fVar.f51979c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2023946048")) {
                return ((Integer) iSurgeon.surgeon$dispatch("2023946048", new Object[]{this})).intValue();
            }
            int iHashCode = ((this.f51977a.hashCode() * 31) + this.f51978b) * 31;
            Object obj = this.f51979c;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "247739588")) {
                return (String) iSurgeon.surgeon$dispatch("247739588", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("EventCenterReceived(eventName=");
            sb2.append(this.f51977a);
            sb2.append(", eventId=");
            sb2.append(this.f51978b);
            sb2.append(", eventData=");
            return anet.channel.session.h.c(sb2, this.f51979c, ')');
        }
    }

    public static final class g extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final g f51980a = new g();
    }

    public static final class h extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final h f51981a = new h();
    }

    public static final class i extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f51982a;

        public i(@Nullable String str) {
            this.f51982a = str;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1551503292")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1551503292", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof i) && kotlin.jvm.internal.i.a(this.f51982a, ((i) obj).f51982a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2033515379")) {
                return ((Integer) iSurgeon.surgeon$dispatch("2033515379", new Object[]{this})).intValue();
            }
            String str = this.f51982a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1963638001") ? (String) iSurgeon.surgeon$dispatch("1963638001", new Object[]{this}) : z0.b(new StringBuilder("PaymentSubmitted(orderId="), this.f51982a, ')');
        }
    }

    public static final class j extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f51983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f51984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Object f51985c;

        public j(@NotNull String str, int i12, @Nullable Object obj) {
            this.f51983a = str;
            this.f51984b = i12;
            this.f51985c = obj;
        }

        @Nullable
        public final Object a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1099924325") ? iSurgeon.surgeon$dispatch("-1099924325", new Object[]{this}) : this.f51985c;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-549239161") ? ((Integer) iSurgeon.surgeon$dispatch("-549239161", new Object[]{this})).intValue() : this.f51984b;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-321663876") ? (String) iSurgeon.surgeon$dispatch("-321663876", new Object[]{this}) : this.f51983a;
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
            return kotlin.jvm.internal.i.a(this.f51983a, jVar.f51983a) && this.f51984b == jVar.f51984b && kotlin.jvm.internal.i.a(this.f51985c, jVar.f51985c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1036185995")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1036185995", new Object[]{this})).intValue();
            }
            int iHashCode = ((this.f51983a.hashCode() * 31) + this.f51984b) * 31;
            Object obj = this.f51985c;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1494530521")) {
                return (String) iSurgeon.surgeon$dispatch("1494530521", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("PopupDispatched(eventName=");
            sb2.append(this.f51983a);
            sb2.append(", eventId=");
            sb2.append(this.f51984b);
            sb2.append(", data=");
            return anet.channel.session.h.c(sb2, this.f51985c, ')');
        }
    }

    public static final class k extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f51986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f51987b;

        public k(@NotNull String str, @NotNull String str2) {
            this.f51986a = str;
            this.f51987b = str2;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2029168848") ? (String) iSurgeon.surgeon$dispatch("2029168848", new Object[]{this}) : this.f51987b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1278634813") ? (String) iSurgeon.surgeon$dispatch("1278634813", new Object[]{this}) : this.f51986a;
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
            return kotlin.jvm.internal.i.a(this.f51986a, kVar.f51986a) && kotlin.jvm.internal.i.a(this.f51987b, kVar.f51987b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-328556326") ? ((Integer) iSurgeon.surgeon$dispatch("-328556326", new Object[]{this})).intValue() : this.f51987b.hashCode() + (this.f51986a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1340453482")) {
                return (String) iSurgeon.surgeon$dispatch("1340453482", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("ProductListUpdated(productListJson=");
            sb2.append(this.f51986a);
            sb2.append(", componentKey=");
            return z0.b(sb2, this.f51987b, ')');
        }
    }

    public static final class l extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final DialogData f51988a;

        public l(@NotNull DialogData dialogData) {
            kotlin.jvm.internal.i.f(dialogData, "dialogData");
            this.f51988a = dialogData;
        }

        @NotNull
        public final DialogData a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1514174995") ? (DialogData) iSurgeon.surgeon$dispatch("-1514174995", new Object[]{this}) : this.f51988a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-520806996")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-520806996", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof l) && kotlin.jvm.internal.i.a(this.f51988a, ((l) obj).f51988a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "65661283") ? ((Integer) iSurgeon.surgeon$dispatch("65661283", new Object[]{this})).intValue() : this.f51988a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2146528513")) {
                return (String) iSurgeon.surgeon$dispatch("2146528513", new Object[]{this});
            }
            return "ShowDialog(dialogData=" + this.f51988a + ')';
        }
    }

    public static final class m extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f51989a;

        public m(@NotNull String message) {
            kotlin.jvm.internal.i.f(message, "message");
            this.f51989a = message;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "168588291") ? (String) iSurgeon.surgeon$dispatch("168588291", new Object[]{this}) : this.f51989a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1537778129")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1537778129", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof m) && kotlin.jvm.internal.i.a(this.f51989a, ((m) obj).f51989a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2087423974") ? ((Integer) iSurgeon.surgeon$dispatch("2087423974", new Object[]{this})).intValue() : this.f51989a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "685194462") ? (String) iSurgeon.surgeon$dispatch("685194462", new Object[]{this}) : z0.b(new StringBuilder("ShowToast(message="), this.f51989a, ')');
        }
    }

    public static final class n extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f51990a;

        public n(boolean z12) {
            this.f51990a = z12;
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "80599485") ? ((Boolean) iSurgeon.surgeon$dispatch("80599485", new Object[]{this})).booleanValue() : this.f51990a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-819466506")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-819466506", new Object[]{this, obj})).booleanValue();
            }
            return this == obj || ((obj instanceof n) && this.f51990a == ((n) obj).f51990a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1760333485")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1760333485", new Object[]{this})).intValue();
            }
            boolean z12 = this.f51990a;
            if (z12) {
                return 1;
            }
            return z12 ? 1 : 0;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1478018295") ? (String) iSurgeon.surgeon$dispatch("1478018295", new Object[]{this}) : androidx.recyclerview.widget.c.c(new StringBuilder("SubmitStateChanged(submitting="), this.f51990a, ')');
        }
    }

    public static final class o extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final Map<String, Object> f51991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f51992b;

        public o() {
            throw null;
        }

        public o(Map map) {
            this.f51991a = map;
            this.f51992b = "summary.selected";
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-750407852") ? (String) iSurgeon.surgeon$dispatch("-750407852", new Object[]{this}) : this.f51992b;
        }

        @Nullable
        public final Map<String, Object> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "274862312") ? (Map) iSurgeon.surgeon$dispatch("274862312", new Object[]{this}) : this.f51991a;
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
            return kotlin.jvm.internal.i.a(this.f51991a, oVar.f51991a) && kotlin.jvm.internal.i.a(this.f51992b, oVar.f51992b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1133119565")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1133119565", new Object[]{this})).intValue();
            }
            Map<String, Object> map = this.f51991a;
            return this.f51992b.hashCode() + ((map != null ? map.hashCode() : 0) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-656815951")) {
                return (String) iSurgeon.surgeon$dispatch("-656815951", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("SummaryRefresh(params=");
            sb2.append(this.f51991a);
            sb2.append(", eventName=");
            return z0.b(sb2, this.f51992b, ')');
        }
    }

    public static final class p extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final p f51993a = new p();
    }
}
