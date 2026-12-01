package e80;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class c {

    public static final class a extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final f90.a a;

        public a(@NotNull f90.a aVar) {
            this.a = aVar;
        }

        @NotNull
        public final f90.a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1464581123") ? (f90.a) iSurgeon.surgeon$dispatch("1464581123", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1670845671")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1670845671", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.i.a(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "645411024") ? ((Integer) iSurgeon.surgeon$dispatch("645411024", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "855067956")) {
                return (String) iSurgeon.surgeon$dispatch("855067956", new Object[]{this});
            }
            return "AsyncRefresh(event=" + this.a + ')';
        }
    }

    public static final class b extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        public b(@NotNull String str, @NotNull String str2) {
            this.a = str;
            this.b = str2;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-380898948") ? (String) iSurgeon.surgeon$dispatch("-380898948", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "607335753") ? (String) iSurgeon.surgeon$dispatch("607335753", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "519199824")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("519199824", new Object[]{this, obj})).booleanValue();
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
            return InstrumentAPI.support(iSurgeon, "1742794759") ? ((Integer) iSurgeon.surgeon$dispatch("1742794759", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "27001565")) {
                return (String) iSurgeon.surgeon$dispatch("27001565", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("BindCardSelected(asyncCacheId=");
            sb.append(this.a);
            sb.append(", methodCode=");
            return z0.b(sb, this.b, ')');
        }
    }

    /* JADX INFO: renamed from: e80.c$c, reason: collision with other inner class name */
    public static final class C0107c extends c {

        @NotNull
        public static final C0107c a = new C0107c();
    }

    public static final class d extends c {

        @NotNull
        public static final d a = new d();
    }

    public static final class e extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @Nullable
        public final String b;

        @Nullable
        public final String c;

        public e(@NotNull String str, @Nullable String str2, @Nullable String str3) {
            kotlin.jvm.internal.i.f(str, "addressInfo");
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1635085372") ? (String) iSurgeon.surgeon$dispatch("-1635085372", new Object[]{this}) : this.a;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "623176022") ? (String) iSurgeon.surgeon$dispatch("623176022", new Object[]{this}) : this.b;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "873374666") ? (String) iSurgeon.surgeon$dispatch("873374666", new Object[]{this}) : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1413687273")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1413687273", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return kotlin.jvm.internal.i.a(this.a, eVar.a) && kotlin.jvm.internal.i.a(this.b, eVar.b) && kotlin.jvm.internal.i.a(this.c, eVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "327552416")) {
                return ((Integer) iSurgeon.surgeon$dispatch("327552416", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            String str = this.b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.c;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1986308708")) {
                return (String) iSurgeon.surgeon$dispatch("1986308708", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("FastPayAddressSaveRequested(addressInfo=");
            sb.append(this.a);
            sb.append(", fastPaymentData=");
            sb.append(this.b);
            sb.append(", paymentSdkSubmitData=");
            return z0.b(sb, this.c, ')');
        }
    }

    public static final class f extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        public f(@NotNull String str) {
            kotlin.jvm.internal.i.f(str, "addressId");
            this.a = str;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1530981383") ? (String) iSurgeon.surgeon$dispatch("1530981383", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-338268013")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-338268013", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && kotlin.jvm.internal.i.a(this.a, ((f) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1182537142") ? ((Integer) iSurgeon.surgeon$dispatch("-1182537142", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-784697606") ? (String) iSurgeon.surgeon$dispatch("-784697606", new Object[]{this}) : z0.b(new StringBuilder("FastPayAddressSaved(addressId="), this.a, ')');
        }
    }

    public static final class g extends c {

        @NotNull
        public static final g a = new g();
    }

    public static final class h extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a = InitSecurityBridge.BLANK_STRING;

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1450665679") ? (String) iSurgeon.surgeon$dispatch("-1450665679", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1002403709")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1002403709", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && kotlin.jvm.internal.i.a(this.a, ((h) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-612638150")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-612638150", new Object[]{this})).intValue();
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
            return InstrumentAPI.support(iSurgeon, "101932298") ? (String) iSurgeon.surgeon$dispatch("101932298", new Object[]{this}) : z0.b(new StringBuilder("PaymentSubmitted(orderId="), this.a, ')');
        }
    }

    public static final class i extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final IGalaxyComponent a;

        public i(@NotNull IGalaxyComponent iGalaxyComponent) {
            kotlin.jvm.internal.i.f(iGalaxyComponent, "model");
            this.a = iGalaxyComponent;
        }

        @NotNull
        public final Object a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-298209292") ? iSurgeon.surgeon$dispatch("-298209292", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1506459538")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1506459538", new Object[]{this, obj})).booleanValue();
            }
            return this == obj || ((obj instanceof i) && kotlin.jvm.internal.i.a(this.a, ((i) obj).a));
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-870574263") ? ((Integer) iSurgeon.surgeon$dispatch("-870574263", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "567281627")) {
                return (String) iSurgeon.surgeon$dispatch("567281627", new Object[]{this});
            }
            return "PlaceOrderClicked(model=" + this.a + ')';
        }
    }

    public static final class j extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final OrderTotalData.PriceReminder a;

        public j(@Nullable OrderTotalData.PriceReminder priceReminder) {
            this.a = priceReminder;
        }

        @Nullable
        public final OrderTotalData.PriceReminder a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1874949933") ? (OrderTotalData.PriceReminder) iSurgeon.surgeon$dispatch("1874949933", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1869353638")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1869353638", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof j) && kotlin.jvm.internal.i.a(this.a, ((j) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1982983587")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1982983587", new Object[]{this})).intValue();
            }
            OrderTotalData.PriceReminder priceReminder = this.a;
            if (priceReminder == null) {
                return 0;
            }
            return priceReminder.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1067903161")) {
                return (String) iSurgeon.surgeon$dispatch("-1067903161", new Object[]{this});
            }
            return "PriceReminderParsed(reminder=" + this.a + ')';
        }
    }

    public static final class k extends c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final IAncItemModel a;

        public k(@NotNull IAncItemModel iAncItemModel) {
            this.a = iAncItemModel;
        }

        @NotNull
        public final Object a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1913970431") ? iSurgeon.surgeon$dispatch("1913970431", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1885863129")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1885863129", new Object[]{this, obj})).booleanValue();
            }
            return this == obj || ((obj instanceof k) && kotlin.jvm.internal.i.a(this.a, ((k) obj).a));
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-523950882") ? ((Integer) iSurgeon.surgeon$dispatch("-523950882", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1515505946")) {
                return (String) iSurgeon.surgeon$dispatch("-1515505946", new Object[]{this});
            }
            return "RefreshFloor(model=" + this.a + ')';
        }
    }
}
