package com.taobao.phenix.loader.file;

import androidx.core.os.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UnSupportedSchemeException extends Exception {
    public UnSupportedSchemeException(int i12) {
        super(l.c(i12, "SchemeType(", ") cannot be supported now"));
    }
}
