package com.aliexpress.common.apibase.exception;

import androidx.annotation.StringRes;
import com.aidc.immortal.a;
import com.alibaba.ability.result.ExecuteError;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.service.utils.x;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AeResultException extends AkException {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String CODE_99999 = "AddressList Empty";
    private static final String UNKNOWN_ERROR = "Unknown error.";
    private static int unknownErrorResId = -1;
    public String apiName;
    public String code;
    public String serverErrorCode;
    public String traceId;

    private AeResultException() {
    }

    public static void setUnknownErrorResId(@StringRes int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "703247954")) {
            iSurgeon.surgeon$dispatch("703247954", new Object[]{Integer.valueOf(i12)});
        } else {
            unknownErrorResId = i12;
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        AEApp aEApp;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1378725467")) {
            return (String) iSurgeon.surgeon$dispatch("-1378725467", new Object[]{this});
        }
        String message = super.getMessage();
        if (!x.e(message) || (aEApp = a.f8351a) == null) {
            return message;
        }
        int i12 = unknownErrorResId;
        return i12 > 0 ? aEApp.getString(i12) : UNKNOWN_ERROR;
    }

    private AeResultException(Throwable th2) {
        super(th2);
    }

    public AeResultException(String str, String str2) {
        super(str);
        this.code = ExecuteError.abilityInternalError;
        this.apiName = str2;
    }

    public AeResultException(String str, String str2, String str3) {
        super(str2);
        this.code = str;
        this.apiName = str3;
    }

    public AeResultException(String str, String str2, String str3, String str4) {
        super(str2);
        this.code = str;
        this.serverErrorCode = str3;
        this.apiName = str4;
    }

    public AeResultException(String str, String str2, String str3, String str4, String str5) {
        super(str2);
        this.code = str;
        this.serverErrorCode = str3;
        this.traceId = str4;
        this.apiName = str5;
    }
}
