package v00;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f71140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f71141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f71142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f71143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f71144e;

    public a(@NotNull String actionName, @NotNull String errorCode, @NotNull String errorMsg, @NotNull String traceId, @NotNull String str) {
        i.f(actionName, "actionName");
        i.f(errorCode, "errorCode");
        i.f(errorMsg, "errorMsg");
        i.f(traceId, "traceId");
        this.f71140a = actionName;
        this.f71141b = errorCode;
        this.f71142c = errorMsg;
        this.f71143d = traceId;
        this.f71144e = str;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1625925507") ? (String) iSurgeon.surgeon$dispatch("-1625925507", new Object[]{this}) : this.f71140a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1096640529") ? (String) iSurgeon.surgeon$dispatch("-1096640529", new Object[]{this}) : this.f71141b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-703042763") ? (String) iSurgeon.surgeon$dispatch("-703042763", new Object[]{this}) : this.f71142c;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1029606968") ? (String) iSurgeon.surgeon$dispatch("1029606968", new Object[]{this}) : this.f71144e;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1036755478") ? (String) iSurgeon.surgeon$dispatch("1036755478", new Object[]{this}) : "ProductList";
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "386315345")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("386315345", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                aVar.getClass();
                if (i.a(this.f71140a, aVar.f71140a) && i.a(this.f71141b, aVar.f71141b) && i.a(this.f71142c, aVar.f71142c) && i.a(this.f71143d, aVar.f71143d) && this.f71144e.equals(aVar.f71144e)) {
                }
            }
            return false;
        }
        return true;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "40417626") ? (String) iSurgeon.surgeon$dispatch("40417626", new Object[]{this}) : this.f71143d;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "394226184") ? ((Integer) iSurgeon.surgeon$dispatch("394226184", new Object[]{this})).intValue() : this.f71144e.hashCode() + d1.a(d1.a(d1.a(d1.a(1161017235, 31, this.f71140a), 31, this.f71141b), 31, this.f71142c), 31, this.f71143d);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "202550012")) {
            return (String) iSurgeon.surgeon$dispatch("202550012", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("FailureCommitParams(pageName=ProductList, actionName=");
        sb2.append(this.f71140a);
        sb2.append(", errorCode=");
        sb2.append(this.f71141b);
        sb2.append(", errorMsg=");
        sb2.append(this.f71142c);
        sb2.append(", traceId=");
        sb2.append(this.f71143d);
        sb2.append(", extraInfo=");
        return z0.b(sb2, this.f71144e, ')');
    }
}
