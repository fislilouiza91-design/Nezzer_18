package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f18527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f18528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f18529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f18530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f18531e;

    public a(@NotNull String actionName, @NotNull String errorCode, @NotNull String str, @NotNull String actionTraceIdV2, @NotNull Map map) {
        kotlin.jvm.internal.i.f(actionName, "actionName");
        kotlin.jvm.internal.i.f(errorCode, "errorCode");
        kotlin.jvm.internal.i.f(actionTraceIdV2, "actionTraceIdV2");
        this.f18527a = actionName;
        this.f18528b = errorCode;
        this.f18529c = str;
        this.f18530d = actionTraceIdV2;
        this.f18531e = map;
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
                if (kotlin.jvm.internal.i.a(this.f18527a, aVar.f18527a) && kotlin.jvm.internal.i.a(this.f18528b, aVar.f18528b) && this.f18529c.equals(aVar.f18529c) && kotlin.jvm.internal.i.a(this.f18530d, aVar.f18530d) && this.f18531e.equals(aVar.f18531e)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1267449139") ? ((Integer) iSurgeon.surgeon$dispatch("1267449139", new Object[]{this})).intValue() : this.f18531e.hashCode() + androidx.credentials.d1.a(androidx.credentials.d1.a(androidx.credentials.d1.a(androidx.credentials.d1.a(-725155166, 31, this.f18527a), 31, this.f18528b), 31, this.f18529c), 31, this.f18530d);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1113043761")) {
            return (String) iSurgeon.surgeon$dispatch("1113043761", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CategoryActionFailureParams(pageName=Category, actionName=");
        sb2.append(this.f18527a);
        sb2.append(", errorCode=");
        sb2.append(this.f18528b);
        sb2.append(", errorMsg=");
        sb2.append(this.f18529c);
        sb2.append(", actionTraceIdV2=");
        sb2.append(this.f18530d);
        sb2.append(", extraInfo=");
        return android.taobao.windvane.extra.uc.m.b(sb2, this.f18531e, ')');
    }
}
