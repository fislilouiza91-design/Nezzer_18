package com.uc.webview.export.internal.setup;

import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
@Deprecated
public class UCSetupException extends UCKnownException {
    public UCSetupException(int i, String str, Throwable th) {
        super(i, str, th);
    }

    public UCSetupException(int i, String str) {
        this(i, str, null);
    }

    public UCSetupException(Throwable th) {
        this(-1, null, th);
    }
}
