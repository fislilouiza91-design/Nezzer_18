package com.alibaba.aliexpress.gundam.ocean.exception;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GdmRequestException extends GdmBaseException {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int CODE_IO_EXCEPTION = 1005;
    public static final int CODE_JSONPROCESS_EXCEPTION = 1004;
    public static final int CODE_NO_NETWORK = 65530;
    public static final int CODE_UNKOWN_ERROR = 1099;
    private static final long serialVersionUID = -2431196726844826744L;
    public String apiName;
    public int code;

    private GdmRequestException() {
        this.code = 0;
        this.apiName = CodeInputView.EMPTY_TEXT;
    }

    @Override // java.lang.Throwable
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-299007224")) {
            return (String) iSurgeon.surgeon$dispatch("-299007224", new Object[]{this});
        }
        return "[" + this.code + "] " + super.toString();
    }

    private GdmRequestException(Throwable th2) {
        super(th2);
        this.code = 0;
        this.apiName = CodeInputView.EMPTY_TEXT;
    }

    public GdmRequestException(int i10, String str, String str2) {
        super(str);
        this.code = i10;
        this.apiName = str2;
    }

    public GdmRequestException(int i10, String str, Throwable th2, String str2) {
        super(str, th2);
        this.code = i10;
        this.apiName = str2;
    }
}
