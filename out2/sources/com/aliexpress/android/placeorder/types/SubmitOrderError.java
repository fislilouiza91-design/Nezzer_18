package com.aliexpress.android.placeorder.types;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003:\u0004\t\n\u000b\fB\u001b\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/android/placeorder/types/SubmitOrderError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Ljava/io/Serializable;", "message", InitSecurityBridge.BLANK_STRING, "cause", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;Ljava/lang/Throwable;)V", "ComplianceError", "InterceptError", "LimitError", "NetworkError", "Lcom/aliexpress/android/placeorder/types/SubmitOrderError$ComplianceError;", "Lcom/aliexpress/android/placeorder/types/SubmitOrderError$InterceptError;", "Lcom/aliexpress/android/placeorder/types/SubmitOrderError$LimitError;", "Lcom/aliexpress/android/placeorder/types/SubmitOrderError$NetworkError;", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class SubmitOrderError extends Exception implements Serializable {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/placeorder/types/SubmitOrderError$ComplianceError;", "Lcom/aliexpress/android/placeorder/types/SubmitOrderError;", INoCaptchaComponent.errorCode, InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;)V", "getErrorCode", "()Ljava/lang/String;", "component1", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class ComplianceError extends SubmitOrderError {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        private final String errorCode;

        /* JADX WARN: Illegal instructions before constructor call */
        public ComplianceError(@NotNull String str) {
            i.f(str, INoCaptchaComponent.errorCode);
            Throwable th = null;
            super(str, th, 2, th);
            this.errorCode = str;
        }

        public static /* synthetic */ ComplianceError copy$default(ComplianceError complianceError, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = complianceError.errorCode;
            }
            return complianceError.copy(str);
        }

        @NotNull
        public final String component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "767222745") ? (String) iSurgeon.surgeon$dispatch("767222745", new Object[]{this}) : this.errorCode;
        }

        @NotNull
        public final ComplianceError copy(@NotNull String errorCode) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-720213813")) {
                return (ComplianceError) iSurgeon.surgeon$dispatch("-720213813", new Object[]{this, errorCode});
            }
            i.f(errorCode, INoCaptchaComponent.errorCode);
            return new ComplianceError(errorCode);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1062949188")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1062949188", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            return (other instanceof ComplianceError) && i.a(this.errorCode, ((ComplianceError) other).errorCode);
        }

        @NotNull
        public final String getErrorCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-515413916") ? (String) iSurgeon.surgeon$dispatch("-515413916", new Object[]{this}) : this.errorCode;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-327312781") ? ((Integer) iSurgeon.surgeon$dispatch("-327312781", new Object[]{this})).intValue() : this.errorCode.hashCode();
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1774977551") ? (String) iSurgeon.surgeon$dispatch("-1774977551", new Object[]{this}) : z0.b(new StringBuilder("ComplianceError(errorCode="), this.errorCode, ')');
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/placeorder/types/SubmitOrderError$InterceptError;", "Lcom/aliexpress/android/placeorder/types/SubmitOrderError;", "reason", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class InterceptError extends SubmitOrderError {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        private final String reason;

        /* JADX WARN: Illegal instructions before constructor call */
        public InterceptError(@NotNull String str) {
            i.f(str, "reason");
            Throwable th = null;
            super(str, th, 2, th);
            this.reason = str;
        }

        public static /* synthetic */ InterceptError copy$default(InterceptError interceptError, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = interceptError.reason;
            }
            return interceptError.copy(str);
        }

        @NotNull
        public final String component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1574192422") ? (String) iSurgeon.surgeon$dispatch("-1574192422", new Object[]{this}) : this.reason;
        }

        @NotNull
        public final InterceptError copy(@NotNull String reason) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1887593143")) {
                return (InterceptError) iSurgeon.surgeon$dispatch("1887593143", new Object[]{this, reason});
            }
            i.f(reason, "reason");
            return new InterceptError(reason);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "533077851")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("533077851", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            return (other instanceof InterceptError) && i.a(this.reason, ((InterceptError) other).reason);
        }

        @NotNull
        public final String getReason() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-666133910") ? (String) iSurgeon.surgeon$dispatch("-666133910", new Object[]{this}) : this.reason;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1895442706") ? ((Integer) iSurgeon.surgeon$dispatch("1895442706", new Object[]{this})).intValue() : this.reason.hashCode();
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "457220402") ? (String) iSurgeon.surgeon$dispatch("457220402", new Object[]{this}) : z0.b(new StringBuilder("InterceptError(reason="), this.reason, ')');
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/android/placeorder/types/SubmitOrderError$LimitError;", "Lcom/aliexpress/android/placeorder/types/SubmitOrderError;", "msg", InitSecurityBridge.BLANK_STRING, "dialogData", "Lcom/aliexpress/android/placeorder/types/DialogData;", "(Ljava/lang/String;Lcom/aliexpress/android/placeorder/types/DialogData;)V", "getDialogData", "()Lcom/aliexpress/android/placeorder/types/DialogData;", "getMsg", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class LimitError extends SubmitOrderError {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private final DialogData dialogData;

        @NotNull
        private final String msg;

        /* JADX WARN: Illegal instructions before constructor call */
        public LimitError(@NotNull String str, @Nullable DialogData dialogData) {
            i.f(str, "msg");
            Throwable th = null;
            super(str, th, 2, th);
            this.msg = str;
            this.dialogData = dialogData;
        }

        public static /* synthetic */ LimitError copy$default(LimitError limitError, String str, DialogData dialogData, int i, Object obj) {
            if ((i & 1) != 0) {
                str = limitError.msg;
            }
            if ((i & 2) != 0) {
                dialogData = limitError.dialogData;
            }
            return limitError.copy(str, dialogData);
        }

        @NotNull
        public final String component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-577586815") ? (String) iSurgeon.surgeon$dispatch("-577586815", new Object[]{this}) : this.msg;
        }

        @Nullable
        public final DialogData component2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-336847770") ? (DialogData) iSurgeon.surgeon$dispatch("-336847770", new Object[]{this}) : this.dialogData;
        }

        @NotNull
        public final LimitError copy(@NotNull String msg, @Nullable DialogData dialogData) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2125225175")) {
                return (LimitError) iSurgeon.surgeon$dispatch("2125225175", new Object[]{this, msg, dialogData});
            }
            i.f(msg, "msg");
            return new LimitError(msg, dialogData);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-636683756")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-636683756", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof LimitError)) {
                return false;
            }
            LimitError limitError = (LimitError) other;
            return i.a(this.msg, limitError.msg) && i.a(this.dialogData, limitError.dialogData);
        }

        @Nullable
        public final DialogData getDialogData() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1104992853") ? (DialogData) iSurgeon.surgeon$dispatch("1104992853", new Object[]{this}) : this.dialogData;
        }

        @NotNull
        public final String getMsg() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1993797240") ? (String) iSurgeon.surgeon$dispatch("1993797240", new Object[]{this}) : this.msg;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1864919605")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1864919605", new Object[]{this})).intValue();
            }
            int iHashCode = this.msg.hashCode() * 31;
            DialogData dialogData = this.dialogData;
            return iHashCode + (dialogData != null ? dialogData.hashCode() : 0);
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1445651047")) {
                return (String) iSurgeon.surgeon$dispatch("-1445651047", new Object[]{this});
            }
            return "LimitError(msg=" + this.msg + ", dialogData=" + this.dialogData + ')';
        }

        public /* synthetic */ LimitError(String str, DialogData dialogData, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : dialogData);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/aliexpress/android/placeorder/types/SubmitOrderError$NetworkError;", "Lcom/aliexpress/android/placeorder/types/SubmitOrderError;", "msg", InitSecurityBridge.BLANK_STRING, "dialogData", "Lcom/aliexpress/android/placeorder/types/DialogData;", "businessErrorCode", "rawException", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;Lcom/aliexpress/android/placeorder/types/DialogData;Ljava/lang/String;Ljava/lang/Throwable;)V", "getBusinessErrorCode", "()Ljava/lang/String;", "getDialogData", "()Lcom/aliexpress/android/placeorder/types/DialogData;", "getMsg", "getRawException", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "component4", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class NetworkError extends SubmitOrderError {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private final String businessErrorCode;

        @Nullable
        private final DialogData dialogData;

        @NotNull
        private final String msg;

        @Nullable
        private final Throwable rawException;

        public /* synthetic */ NetworkError(String str, DialogData dialogData, String str2, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : dialogData, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : th);
        }

        public static /* synthetic */ NetworkError copy$default(NetworkError networkError, String str, DialogData dialogData, String str2, Throwable th, int i, Object obj) {
            if ((i & 1) != 0) {
                str = networkError.msg;
            }
            if ((i & 2) != 0) {
                dialogData = networkError.dialogData;
            }
            if ((i & 4) != 0) {
                str2 = networkError.businessErrorCode;
            }
            if ((i & 8) != 0) {
                th = networkError.rawException;
            }
            return networkError.copy(str, dialogData, str2, th);
        }

        @NotNull
        public final String component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2088641042") ? (String) iSurgeon.surgeon$dispatch("-2088641042", new Object[]{this}) : this.msg;
        }

        @Nullable
        public final DialogData component2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1688476269") ? (DialogData) iSurgeon.surgeon$dispatch("-1688476269", new Object[]{this}) : this.dialogData;
        }

        @Nullable
        public final String component3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1665939216") ? (String) iSurgeon.surgeon$dispatch("-1665939216", new Object[]{this}) : this.businessErrorCode;
        }

        @Nullable
        public final Throwable component4() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-413536908") ? (Throwable) iSurgeon.surgeon$dispatch("-413536908", new Object[]{this}) : this.rawException;
        }

        @NotNull
        public final NetworkError copy(@NotNull String msg, @Nullable DialogData dialogData, @Nullable String businessErrorCode, @Nullable Throwable rawException) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "858951734")) {
                return (NetworkError) iSurgeon.surgeon$dispatch("858951734", new Object[]{this, msg, dialogData, businessErrorCode, rawException});
            }
            i.f(msg, "msg");
            return new NetworkError(msg, dialogData, businessErrorCode, rawException);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-793447225")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-793447225", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof NetworkError)) {
                return false;
            }
            NetworkError networkError = (NetworkError) other;
            return i.a(this.msg, networkError.msg) && i.a(this.dialogData, networkError.dialogData) && i.a(this.businessErrorCode, networkError.businessErrorCode) && i.a(this.rawException, networkError.rawException);
        }

        @Nullable
        public final String getBusinessErrorCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-433385383") ? (String) iSurgeon.surgeon$dispatch("-433385383", new Object[]{this}) : this.businessErrorCode;
        }

        @Nullable
        public final DialogData getDialogData() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "58779144") ? (DialogData) iSurgeon.surgeon$dispatch("58779144", new Object[]{this}) : this.dialogData;
        }

        @NotNull
        public final String getMsg() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1018909029") ? (String) iSurgeon.surgeon$dispatch("1018909029", new Object[]{this}) : this.msg;
        }

        @Nullable
        public final Throwable getRawException() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-257405940") ? (Throwable) iSurgeon.surgeon$dispatch("-257405940", new Object[]{this}) : this.rawException;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1673963906")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1673963906", new Object[]{this})).intValue();
            }
            int iHashCode = this.msg.hashCode() * 31;
            DialogData dialogData = this.dialogData;
            int iHashCode2 = (iHashCode + (dialogData == null ? 0 : dialogData.hashCode())) * 31;
            String str = this.businessErrorCode;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            Throwable th = this.rawException;
            return iHashCode3 + (th != null ? th.hashCode() : 0);
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2010351290")) {
                return (String) iSurgeon.surgeon$dispatch("-2010351290", new Object[]{this});
            }
            return "NetworkError(msg=" + this.msg + ", dialogData=" + this.dialogData + ", businessErrorCode=" + this.businessErrorCode + ", rawException=" + this.rawException + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NetworkError(@NotNull String str, @Nullable DialogData dialogData, @Nullable String str2, @Nullable Throwable th) {
            super(str, th, null);
            i.f(str, "msg");
            this.msg = str;
            this.dialogData = dialogData;
            this.businessErrorCode = str2;
            this.rawException = th;
        }
    }

    public /* synthetic */ SubmitOrderError(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }

    private SubmitOrderError(String str, Throwable th) {
        super(str, th);
    }

    public /* synthetic */ SubmitOrderError(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th, null);
    }
}
