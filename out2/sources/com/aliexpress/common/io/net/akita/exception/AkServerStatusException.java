package com.aliexpress.common.io.net.akita.exception;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AkServerStatusException extends AkException {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "AkServerStatusException";
    private static final long serialVersionUID = 8831634121316777078L;
    public String apiName;
    public int code;

    private AkServerStatusException() {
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
    public <T> T getServerError(Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1163869152")) {
            return (T) iSurgeon.surgeon$dispatch("1163869152", new Object[]{this, cls});
        }
        try {
            String message = getMessage();
            int i = ie.a.a;
            return (T) JSON.parseObject(message, cls);
        } catch (Exception e) {
            l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            l.c(TAG, "parse error:" + getMessage(), new Object[0]);
            return null;
        }
    }

    private AkServerStatusException(Throwable th) {
        super(th);
    }

    public AkServerStatusException(int i, String str, String str2) {
        super(str);
        this.code = i;
        this.apiName = str2;
    }

    public AkServerStatusException(int i, String str, Throwable th, String str2) {
        super(str, th);
        this.code = i;
        this.apiName = str2;
    }
}
