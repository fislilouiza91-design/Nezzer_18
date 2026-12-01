package com.facebook;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.facebook.internal.p0;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s extends AsyncTask<Void, Void, List<? extends GraphResponse>> {

    @NotNull
    public final t a;

    @Nullable
    public Exception b;

    public s(@NotNull t tVar) {
        kotlin.jvm.internal.i.f(tVar, "requests");
        this.a = tVar;
    }

    @Override // android.os.AsyncTask
    public final List<? extends GraphResponse> doInBackground(Void[] voidArr) {
        if (!dh1.a.b(this)) {
            try {
                Void[] voidArr2 = voidArr;
                if (!dh1.a.b(this)) {
                    try {
                        kotlin.jvm.internal.i.f(voidArr2, "params");
                        t tVar = this.a;
                        try {
                            tVar.getClass();
                            String str = GraphRequest.j;
                            return GraphRequest.c.c(tVar);
                        } catch (Exception e) {
                            this.b = e;
                        }
                    } catch (Throwable th) {
                        dh1.a.a(this, th);
                    }
                }
            } catch (Throwable th2) {
                dh1.a.a(this, th2);
                return null;
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(List<? extends GraphResponse> list) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            List<? extends GraphResponse> list2 = list;
            if (dh1.a.b(this)) {
                return;
            }
            try {
                kotlin.jvm.internal.i.f(list2, "result");
                super.onPostExecute(list2);
                Exception exc = this.b;
                if (exc != null) {
                    p0 p0Var = p0.a;
                    String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1));
                    p pVar = p.a;
                    return;
                }
                return;
            } catch (Throwable th) {
                dh1.a.a(this, th);
                return;
            }
            dh1.a.a(this, th);
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
        }
    }

    @Override // android.os.AsyncTask
    @VisibleForTesting(otherwise = 4)
    public final void onPreExecute() {
        t tVar = this.a;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            super.onPreExecute();
            p pVar = p.a;
            if (tVar.a == null) {
                tVar.a = Thread.currentThread() instanceof HandlerThread ? new Handler() : new Handler(Looper.getMainLooper());
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    @NotNull
    public final String toString() {
        String str = "{RequestAsyncTask:  connection: null, requests: " + this.a + "}";
        kotlin.jvm.internal.i.e(str, "StringBuilder()\n        .append(\"{RequestAsyncTask: \")\n        .append(\" connection: \")\n        .append(connection)\n        .append(\", requests: \")\n        .append(requests)\n        .append(\"}\")\n        .toString()");
        return str;
    }
}
