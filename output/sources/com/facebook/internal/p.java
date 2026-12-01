package com.facebook.internal;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class p implements FilenameFilter {
    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String filename) {
        kotlin.jvm.internal.i.e(filename, "filename");
        return !kotlin.text.t.t(filename, "buffer", false);
    }
}
