package com.uc.webview.base.io;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public final FileInputStream a;
    public final BufferedReader b;

    public b(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        this.a = fileInputStream;
        this.b = new BufferedReader(new InputStreamReader(fileInputStream), 1024);
    }
}
