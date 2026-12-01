package com.aliexpress.android.placeorder.types;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003:\u0001\u0007B\u000f\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006\u0082\u0001\u0001\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/android/placeorder/types/RenderError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Ljava/io/Serializable;", "message", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;)V", "NetworkError", "Lcom/aliexpress/android/placeorder/types/RenderError$NetworkError;", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class RenderError extends Exception implements Serializable {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/android/placeorder/types/RenderError$NetworkError;", "Lcom/aliexpress/android/placeorder/types/RenderError;", "msg", InitSecurityBridge.BLANK_STRING, "dialogData", "Lcom/aliexpress/android/placeorder/types/DialogData;", "businessErrorCode", "(Ljava/lang/String;Lcom/aliexpress/android/placeorder/types/DialogData;Ljava/lang/String;)V", "getBusinessErrorCode", "()Ljava/lang/String;", "getDialogData", "()Lcom/aliexpress/android/placeorder/types/DialogData;", "getMsg", "component1", "component2", "component3", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class NetworkError extends RenderError {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private final String businessErrorCode;

        @Nullable
        private final DialogData dialogData;

        @NotNull
        private final String msg;

        public /* synthetic */ NetworkError(String str, DialogData dialogData, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : dialogData, (i & 4) != 0 ? null : str2);
        }

        public static /* synthetic */ NetworkError copy$default(NetworkError networkError, String str, DialogData dialogData, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = networkError.msg;
            }
            if ((i & 2) != 0) {
                dialogData = networkError.dialogData;
            }
            if ((i & 4) != 0) {
                str2 = networkError.businessErrorCode;
            }
            return networkError.copy(str, dialogData, str2);
        }

        @NotNull
        public final String component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1474696266") ? (String) iSurgeon.surgeon$dispatch("1474696266", new Object[]{this}) : this.msg;
        }

        @Nullable
        public final DialogData component2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "85427439") ? (DialogData) iSurgeon.surgeon$dispatch("85427439", new Object[]{this}) : this.dialogData;
        }

        @Nullable
        public final String component3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1897398092") ? (String) iSurgeon.surgeon$dispatch("1897398092", new Object[]{this}) : this.businessErrorCode;
        }

        @NotNull
        public final NetworkError copy(@NotNull String msg, @Nullable DialogData dialogData, @Nullable String businessErrorCode) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-885771021")) {
                return (NetworkError) iSurgeon.surgeon$dispatch("-885771021", new Object[]{this, msg, dialogData, businessErrorCode});
            }
            i.f(msg, "msg");
            return new NetworkError(msg, dialogData, businessErrorCode);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-745030677")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-745030677", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof NetworkError)) {
                return false;
            }
            NetworkError networkError = (NetworkError) other;
            return i.a(this.msg, networkError.msg) && i.a(this.dialogData, networkError.dialogData) && i.a(this.businessErrorCode, networkError.businessErrorCode);
        }

        @Nullable
        public final String getBusinessErrorCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1299448757") ? (String) iSurgeon.surgeon$dispatch("1299448757", new Object[]{this}) : this.businessErrorCode;
        }

        @Nullable
        public final DialogData getDialogData() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1146534188") ? (DialogData) iSurgeon.surgeon$dispatch("1146534188", new Object[]{this}) : this.dialogData;
        }

        @NotNull
        public final String getMsg() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "881923521") ? (String) iSurgeon.surgeon$dispatch("881923521", new Object[]{this}) : this.msg;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-29956702")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-29956702", new Object[]{this})).intValue();
            }
            int iHashCode = this.msg.hashCode() * 31;
            DialogData dialogData = this.dialogData;
            int iHashCode2 = (iHashCode + (dialogData == null ? 0 : dialogData.hashCode())) * 31;
            String str = this.businessErrorCode;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-509438302")) {
                return (String) iSurgeon.surgeon$dispatch("-509438302", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("NetworkError(msg=");
            sb.append(this.msg);
            sb.append(", dialogData=");
            sb.append(this.dialogData);
            sb.append(", businessErrorCode=");
            return z0.b(sb, this.businessErrorCode, ')');
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NetworkError(@NotNull String str, @Nullable DialogData dialogData, @Nullable String str2) {
            super(str, null);
            i.f(str, "msg");
            this.msg = str;
            this.dialogData = dialogData;
            this.businessErrorCode = str2;
        }
    }

    public /* synthetic */ RenderError(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private RenderError(String str) {
        super(str);
    }
}
