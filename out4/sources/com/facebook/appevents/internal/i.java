package com.facebook.appevents.internal;

import android.os.AsyncTask;
import androidx.annotation.VisibleForTesting;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i extends AsyncTask<String, Void, Boolean> {

    @NotNull
    public final String a;

    @NotNull
    public final File b;

    @NotNull
    public final a c;

    public interface a {
        void a(@NotNull File file);
    }

    public i(@NotNull String str, @NotNull File file, @NotNull a aVar) {
        kotlin.jvm.internal.i.f(str, "uriStr");
        this.a = str;
        this.b = file;
        this.c = aVar;
    }

    @VisibleForTesting(otherwise = 4)
    @NotNull
    public final Boolean a(@NotNull String... strArr) {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            kotlin.jvm.internal.i.f(strArr, "args");
            try {
                URL url = new URL(this.a);
                int contentLength = url.openConnection().getContentLength();
                DataInputStream dataInputStream = new DataInputStream(url.openStream());
                byte[] bArr = new byte[contentLength];
                dataInputStream.readFully(bArr);
                dataInputStream.close();
                DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(this.b));
                dataOutputStream.write(bArr);
                dataOutputStream.flush();
                dataOutputStream.close();
                return Boolean.TRUE;
            } catch (Exception unused) {
                return Boolean.FALSE;
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Boolean doInBackground(String[] strArr) {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            return a(strArr);
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Boolean bool) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            boolean zBooleanValue = bool.booleanValue();
            if (!dh1.a.b(this) && zBooleanValue) {
                try {
                    this.c.a(this.b);
                } catch (Throwable th) {
                    dh1.a.a(this, th);
                }
            }
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
        }
    }
}
