package com.aliexpress.android.aeaicart.types.collectbill;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/collectbill/CollectBillState;", "Ljava/io/Serializable;", "()V", "Error", "Loading", "Success", "Lcom/aliexpress/android/aeaicart/types/collectbill/CollectBillState$Error;", "Lcom/aliexpress/android/aeaicart/types/collectbill/CollectBillState$Loading;", "Lcom/aliexpress/android/aeaicart/types/collectbill/CollectBillState$Success;", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class CollectBillState implements Serializable {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/collectbill/CollectBillState$Loading;", "Lcom/aliexpress/android/aeaicart/types/collectbill/CollectBillState;", "()V", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Loading extends CollectBillState {

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    public /* synthetic */ CollectBillState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/collectbill/CollectBillState$Error;", "Lcom/aliexpress/android/aeaicart/types/collectbill/CollectBillState;", "showRetry", InitSecurityBridge.BLANK_STRING, "errorMessage", InitSecurityBridge.BLANK_STRING, "(ZLjava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "getShowRetry", "()Z", "component1", "component2", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Error extends CollectBillState {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        private final String errorMessage;
        private final boolean showRetry;

        public /* synthetic */ Error(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? InitSecurityBridge.BLANK_STRING : str);
        }

        public static /* synthetic */ Error copy$default(Error error, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = error.showRetry;
            }
            if ((i & 2) != 0) {
                str = error.errorMessage;
            }
            return error.copy(z, str);
        }

        public final boolean component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-615248182") ? ((Boolean) iSurgeon.surgeon$dispatch("-615248182", new Object[]{this})).booleanValue() : this.showRetry;
        }

        @NotNull
        public final String component2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "271679515") ? (String) iSurgeon.surgeon$dispatch("271679515", new Object[]{this}) : this.errorMessage;
        }

        @NotNull
        public final Error copy(boolean showRetry, @NotNull String errorMessage) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "501656224")) {
                return (Error) iSurgeon.surgeon$dispatch("501656224", new Object[]{this, Boolean.valueOf(showRetry), errorMessage});
            }
            i.f(errorMessage, "errorMessage");
            return new Error(showRetry, errorMessage);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1353619557")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1353619557", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return this.showRetry == error.showRetry && i.a(this.errorMessage, error.errorMessage);
        }

        @NotNull
        public final String getErrorMessage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1531949445") ? (String) iSurgeon.surgeon$dispatch("1531949445", new Object[]{this}) : this.errorMessage;
        }

        public final boolean getShowRetry() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-519447095") ? ((Boolean) iSurgeon.surgeon$dispatch("-519447095", new Object[]{this})).booleanValue() : this.showRetry;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v3 */
        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-962727598")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-962727598", new Object[]{this})).intValue();
            }
            boolean z = this.showRetry;
            return this.errorMessage.hashCode() + ((z ? 1 : z) * 31);
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2099142898")) {
                return (String) iSurgeon.surgeon$dispatch("2099142898", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Error(showRetry=");
            sb.append(this.showRetry);
            sb.append(", errorMessage=");
            return z0.b(sb, this.errorMessage, ')');
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(boolean z, @NotNull String str) {
            super(null);
            i.f(str, "errorMessage");
            this.showRetry = z;
            this.errorMessage = str;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/collectbill/CollectBillState$Success;", "Lcom/aliexpress/android/aeaicart/types/collectbill/CollectBillState;", "items", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/aeaicart/types/collectbill/CollectBillItem;", "totalPrice", InitSecurityBridge.BLANK_STRING, "discountDesc", "marginPrice", "activityErrorMsg", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActivityErrorMsg", "()Ljava/lang/String;", "getDiscountDesc", "getItems", "()Ljava/util/List;", "getMarginPrice", "getTotalPrice", "component1", "component2", "component3", "component4", "component5", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Success extends CollectBillState {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        private final String activityErrorMsg;

        @NotNull
        private final String discountDesc;

        @NotNull
        private final List<CollectBillItem> items;

        @NotNull
        private final String marginPrice;

        @NotNull
        private final String totalPrice;

        public /* synthetic */ Success(List list, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, str, str2, str3, (i & 16) != 0 ? InitSecurityBridge.BLANK_STRING : str4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                list = success.items;
            }
            if ((i & 2) != 0) {
                str = success.totalPrice;
            }
            if ((i & 4) != 0) {
                str2 = success.discountDesc;
            }
            if ((i & 8) != 0) {
                str3 = success.marginPrice;
            }
            if ((i & 16) != 0) {
                str4 = success.activityErrorMsg;
            }
            String str5 = str4;
            String str6 = str2;
            return success.copy(list, str, str6, str3, str5);
        }

        @NotNull
        public final List<CollectBillItem> component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1835889924") ? (List) iSurgeon.surgeon$dispatch("-1835889924", new Object[]{this}) : this.items;
        }

        @NotNull
        public final String component2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1469335958") ? (String) iSurgeon.surgeon$dispatch("1469335958", new Object[]{this}) : this.totalPrice;
        }

        @NotNull
        public final String component3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1680686871") ? (String) iSurgeon.surgeon$dispatch("1680686871", new Object[]{this}) : this.discountDesc;
        }

        @NotNull
        public final String component4() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1892037784") ? (String) iSurgeon.surgeon$dispatch("1892037784", new Object[]{this}) : this.marginPrice;
        }

        @NotNull
        public final String component5() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2103388697") ? (String) iSurgeon.surgeon$dispatch("2103388697", new Object[]{this}) : this.activityErrorMsg;
        }

        @NotNull
        public final Success copy(@NotNull List<CollectBillItem> items, @NotNull String totalPrice, @NotNull String discountDesc, @NotNull String marginPrice, @NotNull String activityErrorMsg) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "175096443")) {
                return (Success) iSurgeon.surgeon$dispatch("175096443", new Object[]{this, items, totalPrice, discountDesc, marginPrice, activityErrorMsg});
            }
            i.f(items, "items");
            i.f(totalPrice, "totalPrice");
            i.f(discountDesc, "discountDesc");
            i.f(marginPrice, "marginPrice");
            i.f(activityErrorMsg, "activityErrorMsg");
            return new Success(items, totalPrice, discountDesc, marginPrice, activityErrorMsg);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1598588928")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1598588928", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return i.a(this.items, success.items) && i.a(this.totalPrice, success.totalPrice) && i.a(this.discountDesc, success.discountDesc) && i.a(this.marginPrice, success.marginPrice) && i.a(this.activityErrorMsg, success.activityErrorMsg);
        }

        @NotNull
        public final String getActivityErrorMsg() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1108998675") ? (String) iSurgeon.surgeon$dispatch("1108998675", new Object[]{this}) : this.activityErrorMsg;
        }

        @NotNull
        public final String getDiscountDesc() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-833550339") ? (String) iSurgeon.surgeon$dispatch("-833550339", new Object[]{this}) : this.discountDesc;
        }

        @NotNull
        public final List<CollectBillItem> getItems() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1542634034") ? (List) iSurgeon.surgeon$dispatch("1542634034", new Object[]{this}) : this.items;
        }

        @NotNull
        public final String getMarginPrice() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1566769862") ? (String) iSurgeon.surgeon$dispatch("1566769862", new Object[]{this}) : this.marginPrice;
        }

        @NotNull
        public final String getTotalPrice() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "237891952") ? (String) iSurgeon.surgeon$dispatch("237891952", new Object[]{this}) : this.totalPrice;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1575254967") ? ((Integer) iSurgeon.surgeon$dispatch("1575254967", new Object[]{this})).intValue() : this.activityErrorMsg.hashCode() + d1.a(d1.a(d1.a(this.items.hashCode() * 31, 31, this.totalPrice), 31, this.discountDesc), 31, this.marginPrice);
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-871674579")) {
                return (String) iSurgeon.surgeon$dispatch("-871674579", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Success(items=");
            sb.append(this.items);
            sb.append(", totalPrice=");
            sb.append(this.totalPrice);
            sb.append(", discountDesc=");
            sb.append(this.discountDesc);
            sb.append(", marginPrice=");
            sb.append(this.marginPrice);
            sb.append(", activityErrorMsg=");
            return z0.b(sb, this.activityErrorMsg, ')');
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull List<CollectBillItem> list, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            super(null);
            i.f(list, "items");
            i.f(str, "totalPrice");
            i.f(str2, "discountDesc");
            i.f(str3, "marginPrice");
            i.f(str4, "activityErrorMsg");
            this.items = list;
            this.totalPrice = str;
            this.discountDesc = str2;
            this.marginPrice = str3;
            this.activityErrorMsg = str4;
        }
    }

    private CollectBillState() {
    }
}
