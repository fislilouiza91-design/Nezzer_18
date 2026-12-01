package com.uc.webview.export.internal.setup;

import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
@Deprecated
public class UCSetupException extends UCKnownException {
    public UCSetupException(int i12, String str, Throwable th2) {
        super(i12, str, th2);
    }

    public UCSetupException(int i12, String str) {
        this(i12, str, null);
    }

    public UCSetupException(Throwable th2) {
        this(-1, null, th2);
    }
}
