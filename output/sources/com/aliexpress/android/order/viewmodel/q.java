package com.aliexpress.android.order.viewmodel;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.order.types.ConfirmReceiptGoodsInfo;
import com.aliexpress.android.order.types.OrderBottomActionButtonModel;
import com.aliexpress.android.order.types.OrderResponseAction;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class q {

    public static final class a extends q {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f24167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f24168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f24169c = true;

        public a(@NotNull String str, @NotNull String str2) {
            this.f24167a = str;
            this.f24168b = str2;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1883934283") ? (String) iSurgeon.surgeon$dispatch("-1883934283", new Object[]{this}) : this.f24168b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2049585201") ? (String) iSurgeon.surgeon$dispatch("2049585201", new Object[]{this}) : this.f24167a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "232673667")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("232673667", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (kotlin.jvm.internal.i.a(this.f24167a, aVar.f24167a) && kotlin.jvm.internal.i.a(this.f24168b, aVar.f24168b) && this.f24169c == aVar.f24169c) {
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
            int iA = d1.a(this.f24167a.hashCode() * 31, 31, this.f24168b);
            boolean z12 = this.f24169c;
            return iA + (z12 ? 1 : z12);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-265374710")) {
                return (String) iSurgeon.surgeon$dispatch("-265374710", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("AsyncOperationEvent(orderId=");
            sb2.append(this.f24167a);
            sb2.append(", optType=");
            sb2.append(this.f24168b);
            sb2.append(", useStrongRef=");
            return androidx.recyclerview.widget.c.c(sb2, this.f24169c, ')');
        }
    }

    public static final class b extends q {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final Object f24170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f24171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f24172c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final String f24173d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final IGalaxyComponent f24174e;

        public b(@Nullable Object obj, @NotNull String orderId, @NotNull String action, @Nullable IGalaxyComponent iGalaxyComponent) {
            kotlin.jvm.internal.i.f(orderId, "orderId");
            kotlin.jvm.internal.i.f(action, "action");
            this.f24170a = obj;
            this.f24171b = orderId;
            this.f24172c = true;
            this.f24173d = action;
            this.f24174e = iGalaxyComponent;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "70218476") ? (String) iSurgeon.surgeon$dispatch("70218476", new Object[]{this}) : this.f24173d;
        }

        @Nullable
        public final Object b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "31963080") ? iSurgeon.surgeon$dispatch("31963080", new Object[]{this}) : this.f24170a;
        }

        @Nullable
        public final IGalaxyComponent c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2048789174") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("2048789174", new Object[]{this}) : this.f24174e;
        }

        @NotNull
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1402686409") ? (String) iSurgeon.surgeon$dispatch("1402686409", new Object[]{this}) : this.f24171b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1225483029")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1225483029", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof b) {
                    b bVar = (b) obj;
                    if (kotlin.jvm.internal.i.a(this.f24170a, bVar.f24170a) && kotlin.jvm.internal.i.a(this.f24171b, bVar.f24171b) && this.f24172c == bVar.f24172c && kotlin.jvm.internal.i.a(this.f24173d, bVar.f24173d) && kotlin.jvm.internal.i.a(this.f24174e, bVar.f24174e)) {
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
            Object obj = this.f24170a;
            int iA = d1.a((obj == null ? 0 : obj.hashCode()) * 31, 31, this.f24171b);
            boolean z12 = this.f24172c;
            int iA2 = d1.a((iA + (z12 ? 1 : z12)) * 31, 31, this.f24173d);
            IGalaxyComponent iGalaxyComponent = this.f24174e;
            return iA2 + (iGalaxyComponent != null ? iGalaxyComponent.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1776407970")) {
                return (String) iSurgeon.surgeon$dispatch("1776407970", new Object[]{this});
            }
            return "AsyncRequestEvent(actionData=" + this.f24170a + ", orderId=" + this.f24171b + ", useStrongRef=" + this.f24172c + ", action=" + this.f24173d + ", component=" + this.f24174e + ')';
        }
    }

    public static final class c extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final c f24175a = new c();
    }

    public static final class d extends q {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f24176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final Map<String, Object> f24177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Map<String, String> f24178c;

        public d() {
            throw null;
        }

        public d(String href, Map map, Map map2, int i12) {
            map = (i12 & 2) != 0 ? null : map;
            map2 = (i12 & 4) != 0 ? null : map2;
            kotlin.jvm.internal.i.f(href, "href");
            this.f24176a = href;
            this.f24177b = map;
            this.f24178c = map2;
        }

        @Nullable
        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-134459847") ? (Map) iSurgeon.surgeon$dispatch("-134459847", new Object[]{this}) : this.f24178c;
        }

        @Nullable
        public final Map<String, Object> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-587686114") ? (Map) iSurgeon.surgeon$dispatch("-587686114", new Object[]{this}) : this.f24177b;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "576140831") ? (String) iSurgeon.surgeon$dispatch("576140831", new Object[]{this}) : this.f24176a;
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
            return kotlin.jvm.internal.i.a(this.f24176a, dVar.f24176a) && kotlin.jvm.internal.i.a(this.f24177b, dVar.f24177b) && kotlin.jvm.internal.i.a(this.f24178c, dVar.f24178c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1969312416")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1969312416", new Object[]{this})).intValue();
            }
            int iHashCode = this.f24176a.hashCode() * 31;
            Map<String, Object> map = this.f24177b;
            int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
            Map<String, String> map2 = this.f24178c;
            return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-136575644")) {
                return (String) iSurgeon.surgeon$dispatch("-136575644", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("NavigateEvent(href=");
            sb2.append(this.f24176a);
            sb2.append(", extras=");
            sb2.append(this.f24177b);
            sb2.append(", bundleParams=");
            return android.taobao.windvane.extra.uc.m.b(sb2, this.f24178c, ')');
        }
    }

    public static final class e extends q {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final ConfirmReceiptGoodsInfo f24179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f24180b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f24181c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final Object f24182d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final IGalaxyComponent f24183e;

        public e(@Nullable ConfirmReceiptGoodsInfo confirmReceiptGoodsInfo, @NotNull String str, boolean z12, @Nullable Object obj, @Nullable IGalaxyComponent iGalaxyComponent) {
            this.f24179a = confirmReceiptGoodsInfo;
            this.f24180b = str;
            this.f24181c = z12;
            this.f24182d = obj;
            this.f24183e = iGalaxyComponent;
        }

        @Nullable
        public final IGalaxyComponent a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1258824406") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("-1258824406", new Object[]{this}) : this.f24183e;
        }

        @Nullable
        public final ConfirmReceiptGoodsInfo b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-799073513") ? (ConfirmReceiptGoodsInfo) iSurgeon.surgeon$dispatch("-799073513", new Object[]{this}) : this.f24179a;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1046461653") ? (String) iSurgeon.surgeon$dispatch("1046461653", new Object[]{this}) : this.f24180b;
        }

        public final boolean d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1694108986") ? ((Boolean) iSurgeon.surgeon$dispatch("1694108986", new Object[]{this})).booleanValue() : this.f24181c;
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
            return kotlin.jvm.internal.i.a(this.f24179a, eVar.f24179a) && kotlin.jvm.internal.i.a(this.f24180b, eVar.f24180b) && this.f24181c == eVar.f24181c && kotlin.jvm.internal.i.a(this.f24182d, eVar.f24182d) && kotlin.jvm.internal.i.a(this.f24183e, eVar.f24183e);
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
            ConfirmReceiptGoodsInfo confirmReceiptGoodsInfo = this.f24179a;
            int iA = d1.a((confirmReceiptGoodsInfo == null ? 0 : confirmReceiptGoodsInfo.hashCode()) * 31, 31, this.f24180b);
            boolean z12 = this.f24181c;
            int i12 = (iA + (z12 ? 1 : z12)) * 31;
            Object obj = this.f24182d;
            int iHashCode = (i12 + (obj == null ? 0 : obj.hashCode())) * 31;
            IGalaxyComponent iGalaxyComponent = this.f24183e;
            return iHashCode + (iGalaxyComponent != null ? iGalaxyComponent.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "15145390")) {
                return (String) iSurgeon.surgeon$dispatch("15145390", new Object[]{this});
            }
            return "ShowConfirmReceiptGoodsEvent(info=" + this.f24179a + ", orderId=" + this.f24180b + ", isUs=" + this.f24181c + ", actionData=" + this.f24182d + ", component=" + this.f24183e + ')';
        }
    }

    public static final class g extends q {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f24189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f24190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f24191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final String f24192d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final IGalaxyComponent f24193e;

        public g(long j12, long j13, @NotNull String str, @NotNull String str2, @Nullable IGalaxyComponent iGalaxyComponent) {
            this.f24189a = j12;
            this.f24190b = j13;
            this.f24191c = str;
            this.f24192d = str2;
            this.f24193e = iGalaxyComponent;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1783685700") ? (String) iSurgeon.surgeon$dispatch("1783685700", new Object[]{this}) : this.f24192d;
        }

        @Nullable
        public final IGalaxyComponent b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1491967986") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("-1491967986", new Object[]{this}) : this.f24193e;
        }

        public final long c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "121641828") ? ((Long) iSurgeon.surgeon$dispatch("121641828", new Object[]{this})).longValue() : this.f24189a;
        }

        public final long d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "566484279") ? ((Long) iSurgeon.surgeon$dispatch("566484279", new Object[]{this})).longValue() : this.f24190b;
        }

        @NotNull
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1314404495") ? (String) iSurgeon.surgeon$dispatch("-1314404495", new Object[]{this}) : this.f24191c;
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
            return this.f24189a == gVar.f24189a && this.f24190b == gVar.f24190b && kotlin.jvm.internal.i.a(this.f24191c, gVar.f24191c) && kotlin.jvm.internal.i.a(this.f24192d, gVar.f24192d) && kotlin.jvm.internal.i.a(this.f24193e, gVar.f24193e);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1740692474")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1740692474", new Object[]{this})).intValue();
            }
            long j12 = this.f24189a;
            long j13 = this.f24190b;
            int iA = d1.a(d1.a(((((int) (j12 ^ (j12 >>> 32))) * 31) + ((int) (j13 ^ (j13 >>> 32)))) * 31, 31, this.f24191c), 31, this.f24192d);
            IGalaxyComponent iGalaxyComponent = this.f24193e;
            return iA + (iGalaxyComponent != null ? iGalaxyComponent.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1554586442")) {
                return (String) iSurgeon.surgeon$dispatch("1554586442", new Object[]{this});
            }
            return "ShowExtendDeliveryEvent(endTime=" + this.f24189a + ", maxExtendDays=" + this.f24190b + ", orderId=" + this.f24191c + ", action=" + this.f24192d + ", component=" + this.f24193e + ')';
        }
    }

    public static final class h extends q {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final OrderResponseAction.OmOrderToast f24194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f24195b;

        public h() {
            this(null, null, 3);
        }

        @Nullable
        public final OrderResponseAction.OmOrderToast a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "585478873") ? (OrderResponseAction.OmOrderToast) iSurgeon.surgeon$dispatch("585478873", new Object[]{this}) : this.f24194a;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-518593350") ? (String) iSurgeon.surgeon$dispatch("-518593350", new Object[]{this}) : this.f24195b;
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
            return kotlin.jvm.internal.i.a(this.f24194a, hVar.f24194a) && kotlin.jvm.internal.i.a(this.f24195b, hVar.f24195b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1678838431")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1678838431", new Object[]{this})).intValue();
            }
            OrderResponseAction.OmOrderToast omOrderToast = this.f24194a;
            int iHashCode = (omOrderToast == null ? 0 : omOrderToast.hashCode()) * 31;
            String str = this.f24195b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1929472837")) {
                return (String) iSurgeon.surgeon$dispatch("1929472837", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("ShowToastEvent(aheToast=");
            sb2.append(this.f24194a);
            sb2.append(", plainText=");
            return z0.b(sb2, this.f24195b, ')');
        }

        public h(OrderResponseAction.OmOrderToast omOrderToast, String str, int i12) {
            omOrderToast = (i12 & 1) != 0 ? null : omOrderToast;
            str = (i12 & 2) != 0 ? null : str;
            this.f24194a = omOrderToast;
            this.f24195b = str;
        }
    }

    public static final class f extends q {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final OrderBottomActionButtonModel.DialogData f24184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final Object f24185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f24186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final String f24187d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final IGalaxyComponent f24188e;

        public f(@Nullable OrderBottomActionButtonModel.DialogData dialogData, @Nullable Object obj, @NotNull String str, @NotNull String str2, @Nullable IGalaxyComponent iGalaxyComponent) {
            this.f24184a = dialogData;
            this.f24185b = obj;
            this.f24186c = str;
            this.f24187d = str2;
            this.f24188e = iGalaxyComponent;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "127688542") ? (String) iSurgeon.surgeon$dispatch("127688542", new Object[]{this}) : this.f24187d;
        }

        @Nullable
        public final Object b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1933908794") ? iSurgeon.surgeon$dispatch("1933908794", new Object[]{this}) : this.f24185b;
        }

        @Nullable
        public final IGalaxyComponent c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1278410664") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("1278410664", new Object[]{this}) : this.f24188e;
        }

        @Nullable
        public final OrderBottomActionButtonModel.DialogData d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2000202295") ? (OrderBottomActionButtonModel.DialogData) iSurgeon.surgeon$dispatch("2000202295", new Object[]{this}) : this.f24184a;
        }

        @NotNull
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1110708841") ? (String) iSurgeon.surgeon$dispatch("-1110708841", new Object[]{this}) : this.f24186c;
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
            return kotlin.jvm.internal.i.a(this.f24184a, fVar.f24184a) && kotlin.jvm.internal.i.a(this.f24185b, fVar.f24185b) && kotlin.jvm.internal.i.a(this.f24186c, fVar.f24186c) && kotlin.jvm.internal.i.a(this.f24187d, fVar.f24187d) && kotlin.jvm.internal.i.a(this.f24188e, fVar.f24188e);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1834267756")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1834267756", new Object[]{this})).intValue();
            }
            OrderBottomActionButtonModel.DialogData dialogData = this.f24184a;
            int iHashCode = (dialogData == null ? 0 : dialogData.hashCode()) * 31;
            Object obj = this.f24185b;
            int iA = d1.a(d1.a((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31, 31, this.f24186c), 31, this.f24187d);
            IGalaxyComponent iGalaxyComponent = this.f24188e;
            return iA + (iGalaxyComponent != null ? iGalaxyComponent.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1546874128")) {
                return (String) iSurgeon.surgeon$dispatch("-1546874128", new Object[]{this});
            }
            return "ShowDialogEvent(dialogData=" + this.f24184a + ", actionData=" + this.f24185b + ", orderId=" + this.f24186c + ", action=" + this.f24187d + ", component=" + this.f24188e + ')';
        }

        public /* synthetic */ f(OrderBottomActionButtonModel.DialogData dialogData) {
            this(dialogData, null, "", "", null);
        }
    }
}
