package v00;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import kotlin.jvm.internal.i;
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
    public final String e;

    public a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        i.f(str, "actionName");
        i.f(str2, INoCaptchaComponent.errorCode);
        i.f(str3, "errorMsg");
        i.f(str4, "traceId");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1625925507") ? (String) iSurgeon.surgeon$dispatch("-1625925507", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1096640529") ? (String) iSurgeon.surgeon$dispatch("-1096640529", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-703042763") ? (String) iSurgeon.surgeon$dispatch("-703042763", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1029606968") ? (String) iSurgeon.surgeon$dispatch("1029606968", new Object[]{this}) : this.e;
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
                if (i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c) && i.a(this.d, aVar.d) && this.e.equals(aVar.e)) {
                }
            }
            return false;
        }
        return true;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "40417626") ? (String) iSurgeon.surgeon$dispatch("40417626", new Object[]{this}) : this.d;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "394226184") ? ((Integer) iSurgeon.surgeon$dispatch("394226184", new Object[]{this})).intValue() : this.e.hashCode() + d1.a(d1.a(d1.a(d1.a(1161017235, 31, this.a), 31, this.b), 31, this.c), 31, this.d);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "202550012")) {
            return (String) iSurgeon.surgeon$dispatch("202550012", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("FailureCommitParams(pageName=ProductList, actionName=");
        sb.append(this.a);
        sb.append(", errorCode=");
        sb.append(this.b);
        sb.append(", errorMsg=");
        sb.append(this.c);
        sb.append(", traceId=");
        sb.append(this.d);
        sb.append(", extraInfo=");
        return z0.b(sb, this.e, ')');
    }
}
