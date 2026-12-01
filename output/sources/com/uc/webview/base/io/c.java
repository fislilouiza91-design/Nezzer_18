package com.uc.webview.base.io;

import android.text.TextUtils;
import com.uc.webview.base.Log;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f49177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FileOutputStream f49178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BufferedWriter f49179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f49180d;

    public c(d dVar, File file, boolean z12) {
        this.f49180d = dVar;
        FileOutputStream fileOutputStream = new FileOutputStream(file, z12);
        this.f49178b = fileOutputStream;
        this.f49179c = new BufferedWriter(new OutputStreamWriter(fileOutputStream), 1024);
        try {
            this.f49177a = file.length();
        } catch (Throwable unused) {
        }
    }

    public final boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            this.f49179c.write(str);
            this.f49179c.newLine();
            long length = this.f49177a + ((long) str.length());
            this.f49177a = length;
            if (length < this.f49180d.f49183b) {
                return true;
            }
            Log.w("d", "write file reach max limit, length:" + this.f49177a);
            return false;
        } catch (Throwable th2) {
            Log.w("d", "writeLine failed", th2);
            return false;
        }
    }
}
