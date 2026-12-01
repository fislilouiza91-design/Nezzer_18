package com.aliexpress.common.apibase.exception;

import androidx.annotation.StringRes;
import com.aidc.immortal.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.module.launcher.BaseInitApplication;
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

    public static void setUnknownErrorResId(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "703247954")) {
            iSurgeon.surgeon$dispatch("703247954", new Object[]{Integer.valueOf(i)});
        } else {
            unknownErrorResId = i;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public String getMessage() {
        BaseInitApplication baseInitApplication;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1378725467")) {
            return (String) iSurgeon.surgeon$dispatch("-1378725467", new Object[]{this});
        }
        String message = super/*java.lang.Exception*/.getMessage();
        if (!x.e(message) || (baseInitApplication = a.a) == null) {
            return message;
        }
        int i = unknownErrorResId;
        return i > 0 ? baseInitApplication.getString(i) : UNKNOWN_ERROR;
    }

    private AeResultException(Throwable th) {
        super(th);
    }

    public AeResultException(String str, String str2) {
        super(str);
        this.code = "500";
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
