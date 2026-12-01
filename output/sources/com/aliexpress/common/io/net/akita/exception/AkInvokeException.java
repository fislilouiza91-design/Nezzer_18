package com.aliexpress.common.io.net.akita.exception;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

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
        this.apiName = "";
    }

    @Override // java.lang.Throwable
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "773953807")) {
            return (String) iSurgeon.surgeon$dispatch("773953807", new Object[]{this});
        }
        return "[" + this.code + "] " + super.toString();
    }

    private AkInvokeException(Throwable th2) {
        super(th2);
        this.code = 0;
        this.apiName = "";
    }

    public AkInvokeException(int i12, String str, String str2) {
        super(str);
        this.code = i12;
        this.apiName = str2;
    }

    public AkInvokeException(int i12, String str, Throwable th2, String str2) {
        super(str, th2);
        this.code = i12;
        this.apiName = str2;
    }
}
