package xw;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.event.PopGravity;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @Nullable
    public final JSONObject d;

    @NotNull
    public final PopGravity e;

    public d(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable JSONObject jSONObject, @NotNull PopGravity popGravity) {
        i.f(popGravity, "gravity");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = jSONObject;
        this.e = popGravity;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "172611503") ? (JSONObject) iSurgeon.surgeon$dispatch("172611503", new Object[]{this}) : this.d;
    }

    @NotNull
    public final PopGravity b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "232545061") ? (PopGravity) iSurgeon.surgeon$dispatch("232545061", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1373973780") ? (String) iSurgeon.surgeon$dispatch("-1373973780", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1936664898") ? (String) iSurgeon.surgeon$dispatch("-1936664898", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1231471193") ? (String) iSurgeon.surgeon$dispatch("-1231471193", new Object[]{this}) : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1159239612")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1159239612", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return i.a(this.a, dVar.a) && i.a(this.b, dVar.b) && i.a(this.c, dVar.c) && i.a(this.d, dVar.d) && this.e == dVar.e;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1071874931")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1071874931", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        JSONObject jSONObject = this.d;
        return this.e.hashCode() + ((iA + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1606601487")) {
            return (String) iSurgeon.surgeon$dispatch("-1606601487", new Object[]{this});
        }
        return "PopWindowEvent(templateName=" + this.a + ", url=" + this.b + ", version=" + this.c + ", data=" + this.d + ", gravity=" + this.e + ')';
    }
}
