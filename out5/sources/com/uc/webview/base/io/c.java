package com.uc.webview.base.io;

import android.text.TextUtils;
import com.uc.webview.base.Log;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    public long a;
    public final FileOutputStream b;
    public final BufferedWriter c;
    public final /* synthetic */ d d;

    public c(d dVar, File file, boolean z) {
        this.d = dVar;
        FileOutputStream fileOutputStream = new FileOutputStream(file, z);
        this.b = fileOutputStream;
        this.c = new BufferedWriter(new OutputStreamWriter(fileOutputStream), 1024);
        try {
            this.a = file.length();
        } catch (Throwable unused) {
        }
    }

    public final boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            this.c.write(str);
            this.c.newLine();
            long length = this.a + ((long) str.length());
            this.a = length;
            if (length < this.d.b) {
                return true;
            }
            Log.w("d", "write file reach max limit, length:" + this.a);
            return false;
        } catch (Throwable th) {
            Log.w("d", "writeLine failed", th);
            return false;
        }
    }
}
