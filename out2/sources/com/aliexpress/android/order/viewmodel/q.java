package com.aliexpress.android.order.viewmodel;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.order.types.ConfirmReceiptGoodsInfo;
import com.aliexpress.android.order.types.OrderBottomActionButtonModel;
import com.aliexpress.android.order.types.OrderResponseAction;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class q {

    public static final class a extends q {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;
        public final boolean c = true;

        public a(@NotNull String str, @NotNull String str2) {
            this.a = str;
            this.b = str2;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1883934283") ? (String) iSurgeon.surgeon$dispatch("-1883934283", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2049585201") ? (String) iSurgeon.surgeon$dispatch("2049585201", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "232673667")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("232673667", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b) && this.c == aVar.c) {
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
        /* JADX WARN: Type inference failed for: r1v5, types: [int] */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1137421114")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1137421114", new Object[]{this})).intValue();
            }
            int iA = d1.a(this.a.hashCode() * 31, 31, this.b);
            boolean z = this.c;
            return iA + (z ? 1 : z);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-265374710")) {
                return (String) iSurgeon.surgeon$dispatch("-265374710", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("AsyncOperationEvent(orderId=");
            sb.append(this.a);
            sb.append(", optType=");
            sb.append(this.b);
            sb.append(", useStrongRef=");
            return androidx.recyclerview.widget.c.c(sb, this.c, ')');
        }
    }

    public static final class b extends q {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Object a;

        @NotNull
        public final String b;
        public final boolean c;

        @NotNull
        public final String d;

        @Nullable
        public final IGalaxyComponent e;

        public b(@Nullable Object obj, @NotNull String str, @NotNull String str2, @Nullable IGalaxyComponent iGalaxyComponent) {
            kotlin.jvm.internal.i.f(str, "orderId");
            kotlin.jvm.internal.i.f(str2, "action");
            this.a = obj;
            this.b = str;
            this.c = true;
            this.d = str2;
            this.e = iGalaxyComponent;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "70218476") ? (String) iSurgeon.surgeon$dispatch("70218476", new Object[]{this}) : this.d;
        }

        @Nullable
        public final Object b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "31963080") ? iSurgeon.surgeon$dispatch("31963080", new Object[]{this}) : this.a;
        }

        @Nullable
        public final IGalaxyComponent c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2048789174") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("2048789174", new Object[]{this}) : this.e;
        }

        @NotNull
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1402686409") ? (String) iSurgeon.surgeon$dispatch("1402686409", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1225483029")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1225483029", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof b) {
                    b bVar = (b) obj;
                    if (kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b) && this.c == bVar.c && kotlin.jvm.internal.i.a(this.d, bVar.d) && kotlin.jvm.internal.i.a(this.e, bVar.e)) {
                    }
                }
                return false;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r2v6, types: [int] */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-780810590")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-780810590", new Object[]{this})).intValue();
            }
            Object obj = this.a;
            int iA = d1.a((obj == null ? 0 : obj.hashCode()) * 31, 31, this.b);
            boolean z = this.c;
            int iA2 = d1.a((iA + (z ? 1 : z)) * 31, 31, this.d);
            IGalaxyComponent iGalaxyComponent = this.e;
            return iA2 + (iGalaxyComponent != null ? iGalaxyComponent.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1776407970")) {
                return (String) iSurgeon.surgeon$dispatch("1776407970", new Object[]{this});
            }
            return "AsyncRequestEvent(actionData=" + this.a + ", orderId=" + this.b + ", useStrongRef=" + this.c + ", action=" + this.d + ", component=" + this.e + ')';
        }
    }

    public static final class c extends q {

        @NotNull
        public static final c a = new c();
    }

    public static final class d extends q {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @Nullable
        public final Map<String, Object> b;

        @Nullable
        public final Map<String, String> c;

        public d() {
            throw null;
        }

        public d(String str, Map map, Map map2, int i) {
            map = (i & 2) != 0 ? null : map;
            map2 = (i & 4) != 0 ? null : map2;
            kotlin.jvm.internal.i.f(str, "href");
            this.a = str;
            this.b = map;
            this.c = map2;
        }

        @Nullable
        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-134459847") ? (Map) iSurgeon.surgeon$dispatch("-134459847", new Object[]{this}) : this.c;
        }

        @Nullable
        public final Map<String, Object> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-587686114") ? (Map) iSurgeon.surgeon$dispatch("-587686114", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "576140831") ? (String) iSurgeon.surgeon$dispatch("576140831", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1760849129")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1760849129", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return kotlin.jvm.internal.i.a(this.a, dVar.a) && kotlin.jvm.internal.i.a(this.b, dVar.b) && kotlin.jvm.internal.i.a(this.c, dVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1969312416")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1969312416", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            Map<String, Object> map = this.b;
            int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
            Map<String, String> map2 = this.c;
            return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-136575644")) {
                return (String) iSurgeon.surgeon$dispatch("-136575644", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("NavigateEvent(href=");
            sb.append(this.a);
            sb.append(", extras=");
            sb.append(this.b);
            sb.append(", bundleParams=");
            return android.taobao.windvane.extra.uc.m.b(sb, this.c, ')');
        }
    }

    public static final class e extends q {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final ConfirmReceiptGoodsInfo a;

        @NotNull
        public final String b;
        public final boolean c;

        @Nullable
        public final Object d;

        @Nullable
        public final IGalaxyComponent e;

        public e(@Nullable ConfirmReceiptGoodsInfo confirmReceiptGoodsInfo, @NotNull String str, boolean z, @Nullable Object obj, @Nullable IGalaxyComponent iGalaxyComponent) {
            this.a = confirmReceiptGoodsInfo;
            this.b = str;
            this.c = z;
            this.d = obj;
            this.e = iGalaxyComponent;
        }

        @Nullable
        public final IGalaxyComponent a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1258824406") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("-1258824406", new Object[]{this}) : this.e;
        }

        @Nullable
        public final ConfirmReceiptGoodsInfo b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-799073513") ? (ConfirmReceiptGoodsInfo) iSurgeon.surgeon$dispatch("-799073513", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1046461653") ? (String) iSurgeon.surgeon$dispatch("1046461653", new Object[]{this}) : this.b;
        }

        public final boolean d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1694108986") ? ((Boolean) iSurgeon.surgeon$dispatch("1694108986", new Object[]{this})).booleanValue() : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "795912031")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("795912031", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return kotlin.jvm.internal.i.a(this.a, eVar.a) && kotlin.jvm.internal.i.a(this.b, eVar.b) && this.c == eVar.c && kotlin.jvm.internal.i.a(this.d, eVar.d) && kotlin.jvm.internal.i.a(this.e, eVar.e);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v7 */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1176320278")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1176320278", new Object[]{this})).intValue();
            }
            ConfirmReceiptGoodsInfo confirmReceiptGoodsInfo = this.a;
            int iA = d1.a((confirmReceiptGoodsInfo == null ? 0 : confirmReceiptGoodsInfo.hashCode()) * 31, 31, this.b);
            boolean z = this.c;
            int i = (iA + (z ? 1 : z)) * 31;
            Object obj = this.d;
            int iHashCode = (i + (obj == null ? 0 : obj.hashCode())) * 31;
            IGalaxyComponent iGalaxyComponent = this.e;
            return iHashCode + (iGalaxyComponent != null ? iGalaxyComponent.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "15145390")) {
                return (String) iSurgeon.surgeon$dispatch("15145390", new Object[]{this});
            }
            return "ShowConfirmReceiptGoodsEvent(info=" + this.a + ", orderId=" + this.b + ", isUs=" + this.c + ", actionData=" + this.d + ", component=" + this.e + ')';
        }
    }

    public static final class g extends q {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final long a;
        public final long b;

        @NotNull
        public final String c;

        @NotNull
        public final String d;

        @Nullable
        public final IGalaxyComponent e;

        public g(long j, long j2, @NotNull String str, @NotNull String str2, @Nullable IGalaxyComponent iGalaxyComponent) {
            this.a = j;
            this.b = j2;
            this.c = str;
            this.d = str2;
            this.e = iGalaxyComponent;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1783685700") ? (String) iSurgeon.surgeon$dispatch("1783685700", new Object[]{this}) : this.d;
        }

        @Nullable
        public final IGalaxyComponent b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1491967986") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("-1491967986", new Object[]{this}) : this.e;
        }

        public final long c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "121641828") ? ((Long) iSurgeon.surgeon$dispatch("121641828", new Object[]{this})).longValue() : this.a;
        }

        public final long d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "566484279") ? ((Long) iSurgeon.surgeon$dispatch("566484279", new Object[]{this})).longValue() : this.b;
        }

        @NotNull
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1314404495") ? (String) iSurgeon.surgeon$dispatch("-1314404495", new Object[]{this}) : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "14287427")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("14287427", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.a == gVar.a && this.b == gVar.b && kotlin.jvm.internal.i.a(this.c, gVar.c) && kotlin.jvm.internal.i.a(this.d, gVar.d) && kotlin.jvm.internal.i.a(this.e, gVar.e);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1740692474")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1740692474", new Object[]{this})).intValue();
            }
            long j = this.a;
            long j2 = this.b;
            int iA = d1.a(d1.a(((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31, 31, this.c), 31, this.d);
            IGalaxyComponent iGalaxyComponent = this.e;
            return iA + (iGalaxyComponent != null ? iGalaxyComponent.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1554586442")) {
                return (String) iSurgeon.surgeon$dispatch("1554586442", new Object[]{this});
            }
            return "ShowExtendDeliveryEvent(endTime=" + this.a + ", maxExtendDays=" + this.b + ", orderId=" + this.c + ", action=" + this.d + ", component=" + this.e + ')';
        }
    }

    public static final class h extends q {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final OrderResponseAction.OmOrderToast a;

        @Nullable
        public final String b;

        public h() {
            this(null, null, 3);
        }

        @Nullable
        public final OrderResponseAction.OmOrderToast a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "585478873") ? (OrderResponseAction.OmOrderToast) iSurgeon.surgeon$dispatch("585478873", new Object[]{this}) : this.a;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-518593350") ? (String) iSurgeon.surgeon$dispatch("-518593350", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-527808792")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-527808792", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return kotlin.jvm.internal.i.a(this.a, hVar.a) && kotlin.jvm.internal.i.a(this.b, hVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1678838431")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1678838431", new Object[]{this})).intValue();
            }
            OrderResponseAction.OmOrderToast omOrderToast = this.a;
            int iHashCode = (omOrderToast == null ? 0 : omOrderToast.hashCode()) * 31;
            String str = this.b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1929472837")) {
                return (String) iSurgeon.surgeon$dispatch("1929472837", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ShowToastEvent(aheToast=");
            sb.append(this.a);
            sb.append(", plainText=");
            return z0.b(sb, this.b, ')');
        }

        public h(OrderResponseAction.OmOrderToast omOrderToast, String str, int i) {
            omOrderToast = (i & 1) != 0 ? null : omOrderToast;
            str = (i & 2) != 0 ? null : str;
            this.a = omOrderToast;
            this.b = str;
        }
    }

    public static final class f extends q {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final OrderBottomActionButtonModel.DialogData a;

        @Nullable
        public final Object b;

        @NotNull
        public final String c;

        @NotNull
        public final String d;

        @Nullable
        public final IGalaxyComponent e;

        public f(@Nullable OrderBottomActionButtonModel.DialogData dialogData, @Nullable Object obj, @NotNull String str, @NotNull String str2, @Nullable IGalaxyComponent iGalaxyComponent) {
            this.a = dialogData;
            this.b = obj;
            this.c = str;
            this.d = str2;
            this.e = iGalaxyComponent;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "127688542") ? (String) iSurgeon.surgeon$dispatch("127688542", new Object[]{this}) : this.d;
        }

        @Nullable
        public final Object b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1933908794") ? iSurgeon.surgeon$dispatch("1933908794", new Object[]{this}) : this.b;
        }

        @Nullable
        public final IGalaxyComponent c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1278410664") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("1278410664", new Object[]{this}) : this.e;
        }

        @Nullable
        public final OrderBottomActionButtonModel.DialogData d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2000202295") ? (OrderBottomActionButtonModel.DialogData) iSurgeon.surgeon$dispatch("2000202295", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1110708841") ? (String) iSurgeon.surgeon$dispatch("-1110708841", new Object[]{this}) : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1161166301")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1161166301", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return kotlin.jvm.internal.i.a(this.a, fVar.a) && kotlin.jvm.internal.i.a(this.b, fVar.b) && kotlin.jvm.internal.i.a(this.c, fVar.c) && kotlin.jvm.internal.i.a(this.d, fVar.d) && kotlin.jvm.internal.i.a(this.e, fVar.e);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1834267756")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1834267756", new Object[]{this})).intValue();
            }
            OrderBottomActionButtonModel.DialogData dialogData = this.a;
            int iHashCode = (dialogData == null ? 0 : dialogData.hashCode()) * 31;
            Object obj = this.b;
            int iA = d1.a(d1.a((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31, 31, this.c), 31, this.d);
            IGalaxyComponent iGalaxyComponent = this.e;
            return iA + (iGalaxyComponent != null ? iGalaxyComponent.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1546874128")) {
                return (String) iSurgeon.surgeon$dispatch("-1546874128", new Object[]{this});
            }
            return "ShowDialogEvent(dialogData=" + this.a + ", actionData=" + this.b + ", orderId=" + this.c + ", action=" + this.d + ", component=" + this.e + ')';
        }

        public /* synthetic */ f(OrderBottomActionButtonModel.DialogData dialogData) {
            this(dialogData, null, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, null);
        }
    }
}
