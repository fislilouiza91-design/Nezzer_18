package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.os.Build;
import android.util.Base64OutputStream;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.os.a0;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import tk1.d;
import tk1.e;
import tk1.g;
import xi1.b0;
import xi1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements g, HeartBeatInfo {
    public final d a;
    public final Context b;
    public final wk1.a<dl1.g> c;
    public final Set<e> d;
    public final Executor e;

    @VisibleForTesting
    public a() {
        throw null;
    }

    public a(Context context, String str, Set<e> set, wk1.a<dl1.g> aVar, Executor executor) {
        this.a = new d(context, str);
        this.d = set;
        this.e = executor;
        this.c = aVar;
        this.b = context;
    }

    @Override // tk1.g
    public final b0 a() {
        if (Build.VERSION.SDK_INT >= 24 ? a0.a(this.b) : true) {
            return j.c(this.e, new Callable() { // from class: tk1.c
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String string;
                    com.google.firebase.heartbeatinfo.a aVar = this.a;
                    synchronized (aVar) {
                        try {
                            j jVar = (j) aVar.a.get();
                            ArrayList arrayListC = jVar.c();
                            jVar.b();
                            JSONArray jSONArray = new JSONArray();
                            for (int i = 0; i < arrayListC.size(); i++) {
                                k kVar = (k) arrayListC.get(i);
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("agent", kVar.b());
                                jSONObject.put("dates", new JSONArray((Collection) kVar.a()));
                                jSONArray.put(jSONObject);
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("heartbeats", jSONArray);
                            jSONObject2.put("version", "2");
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                            try {
                                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                                try {
                                    gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                                    gZIPOutputStream.close();
                                    base64OutputStream.close();
                                    string = byteArrayOutputStream.toString("UTF-8");
                                } catch (Throwable th) {
                                    try {
                                        gZIPOutputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                try {
                                    base64OutputStream.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                                throw th3;
                            }
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                    return string;
                }
            });
        }
        return j.e("");
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatInfo
    @NonNull
    public final synchronized HeartBeatInfo.HeartBeat b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        tk1.j jVar = (tk1.j) this.a.get();
        if (!jVar.i(jCurrentTimeMillis)) {
            return HeartBeatInfo.HeartBeat.NONE;
        }
        jVar.g();
        return HeartBeatInfo.HeartBeat.GLOBAL;
    }

    public final void c() {
        if (this.d.size() <= 0) {
            j.e(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? a0.a(this.b) : true) {
            j.c(this.e, new Callable() { // from class: tk1.b
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    com.google.firebase.heartbeatinfo.a aVar = this.a;
                    synchronized (aVar) {
                        ((j) aVar.a.get()).k(System.currentTimeMillis(), aVar.c.get().a());
                    }
                    return null;
                }
            });
        } else {
            j.e(null);
        }
    }
}
