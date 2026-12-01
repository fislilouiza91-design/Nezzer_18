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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f42416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final File f42417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f42418c;

    public interface a {
        void a(@NotNull File file);
    }

    public i(@NotNull String uriStr, @NotNull File file, @NotNull a aVar) {
        kotlin.jvm.internal.i.f(uriStr, "uriStr");
        this.f42416a = uriStr;
        this.f42417b = file;
        this.f42418c = aVar;
    }

    @VisibleForTesting(otherwise = 4)
    @NotNull
    public final Boolean a(@NotNull String... args) {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            kotlin.jvm.internal.i.f(args, "args");
            try {
                URL url = new URL(this.f42416a);
                int contentLength = url.openConnection().getContentLength();
                DataInputStream dataInputStream = new DataInputStream(url.openStream());
                byte[] bArr = new byte[contentLength];
                dataInputStream.readFully(bArr);
                dataInputStream.close();
                DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(this.f42417b));
                dataOutputStream.write(bArr);
                dataOutputStream.flush();
                dataOutputStream.close();
                return Boolean.TRUE;
            } catch (Exception unused) {
                return Boolean.FALSE;
            }
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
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
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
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
                    this.f42418c.a(this.f42417b);
                } catch (Throwable th2) {
                    dh1.a.a(this, th2);
                }
            }
        } catch (Throwable th3) {
            dh1.a.a(this, th3);
        }
    }
}
