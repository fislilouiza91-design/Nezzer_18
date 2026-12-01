package com.aliexpress.common.io.net.akita.exception;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AkInvokeException extends AkException {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int CODE_FULFILL_INVOKE_EXCEPTION = 1006;
    public static final int CODE_IO_EXCEPTION = 1005;
    public static final int CODE_JSONPROCESS_EXCEPTION = 1004;
    public static final int CODE_NO_NETWORK = 65530;
    private static final long serialVersionUID = -2431196726844826744L;
    public String apiName;
    public int code;

    private AkInvokeException() {
        this.code = 0;
        this.apiName = InitSecurityBridge.BLANK_STRING;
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
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "773953807")) {
            return (String) iSurgeon.surgeon$dispatch("773953807", new Object[]{this});
        }
        return "[" + this.code + "] " + super/*java.lang.Exception*/.toString();
    }

    private AkInvokeException(Throwable th) {
        super(th);
        this.code = 0;
        this.apiName = InitSecurityBridge.BLANK_STRING;
    }

    public AkInvokeException(int i, String str, String str2) {
        super(str);
        this.code = i;
        this.apiName = str2;
    }

    public AkInvokeException(int i, String str, Throwable th, String str2) {
        super(str, th);
        this.code = i;
        this.apiName = str2;
    }
}
