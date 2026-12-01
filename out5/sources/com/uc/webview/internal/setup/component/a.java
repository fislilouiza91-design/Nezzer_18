package com.uc.webview.internal.setup.component;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements FilenameFilter {
    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith("U4BaseCache0");
    }
}
