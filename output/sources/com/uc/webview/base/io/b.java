package com.uc.webview.base.io;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileInputStream f49175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BufferedReader f49176b;

    public b(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        this.f49175a = fileInputStream;
        this.f49176b = new BufferedReader(new InputStreamReader(fileInputStream), 1024);
    }
}
