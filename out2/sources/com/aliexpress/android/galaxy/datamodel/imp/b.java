package com.aliexpress.android.galaxy.datamodel.imp;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final c a = new c();
    public final e b = new e();
    public final boolean c;

    public b(boolean z) {
        this.c = z;
    }

    @NonNull
    public final String a(a aVar, IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "899084334")) {
            return (String) iSurgeon.surgeon$dispatch("899084334", new Object[]{this, aVar, iGalaxyComponent});
        }
        String jSONString = JSON.toJSONString(this.b.a(aVar, iGalaxyComponent));
        q20.b.e("GalaxyEngine", android.taobao.windvane.embed.a.c("asyncRequestData: ", jSONString));
        if (!this.c) {
            return jSONString;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1811096985")) {
            return (String) iSurgeon2.surgeon$dispatch("-1811096985", new Object[]{jSONString});
        }
        if (jSONString == null || jSONString.isEmpty()) {
            return InitSecurityBridge.BLANK_STRING;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(jSONString.length());
        GZIPOutputStream gZIPOutputStream = null;
        try {
            try {
                try {
                    GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream2.write(jSONString.getBytes("utf-8"));
                        gZIPOutputStream2.close();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException unused) {
                        }
                        return Base64.encodeToString(byteArray, 0);
                    } catch (IOException unused2) {
                        gZIPOutputStream = gZIPOutputStream2;
                        if (gZIPOutputStream != null) {
                            gZIPOutputStream.close();
                        }
                        try {
                            byteArrayOutputStream.close();
                            return InitSecurityBridge.BLANK_STRING;
                        } catch (IOException unused3) {
                            return InitSecurityBridge.BLANK_STRING;
                        }
                    } catch (Throwable th) {
                        th = th;
                        gZIPOutputStream = gZIPOutputStream2;
                        if (gZIPOutputStream != null) {
                            try {
                                gZIPOutputStream.close();
                            } catch (IOException unused4) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused5) {
                    }
                    throw th2;
                }
            } catch (IOException unused6) {
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException unused7) {
        }
    }

    @Nullable
    public final List b(String str, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "628935276") ? (List) iSurgeon.surgeon$dispatch("628935276", new Object[]{this, aVar, str}) : this.a.d(str, aVar);
    }

    @Nullable
    public final IGalaxyComponent c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-922127873") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("-922127873", new Object[]{this}) : this.a.f();
    }

    public final void d(a aVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1684142980")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1684142980", new Object[]{this, aVar, jSONObject})).getClass();
        } else {
            this.a.h(aVar, jSONObject);
        }
    }

    public final void e(a aVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-953633613")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-953633613", new Object[]{this, aVar, jSONObject})).getClass();
        } else {
            this.a.m(aVar, jSONObject);
        }
    }
}
