package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @NotNull
    public final Map<String, String> e;

    public a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Map map) {
        kotlin.jvm.internal.i.f(str, "actionName");
        kotlin.jvm.internal.i.f(str2, INoCaptchaComponent.errorCode);
        kotlin.jvm.internal.i.f(str4, "actionTraceIdV2");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = map;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1385517436")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1385517436", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                aVar.getClass();
                if (kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b) && this.c.equals(aVar.c) && kotlin.jvm.internal.i.a(this.d, aVar.d) && this.e.equals(aVar.e)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1267449139") ? ((Integer) iSurgeon.surgeon$dispatch("1267449139", new Object[]{this})).intValue() : this.e.hashCode() + androidx.credentials.d1.a(androidx.credentials.d1.a(androidx.credentials.d1.a(androidx.credentials.d1.a(-725155166, 31, this.a), 31, this.b), 31, this.c), 31, this.d);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1113043761")) {
            return (String) iSurgeon.surgeon$dispatch("1113043761", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryActionFailureParams(pageName=Category, actionName=");
        sb.append(this.a);
        sb.append(", errorCode=");
        sb.append(this.b);
        sb.append(", errorMsg=");
        sb.append(this.c);
        sb.append(", actionTraceIdV2=");
        sb.append(this.d);
        sb.append(", extraInfo=");
        return android.taobao.windvane.extra.uc.m.b(sb, this.e, ')');
    }
}
