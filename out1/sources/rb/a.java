package rb;

import android.view.View;
import androidx.credentials.d1;
import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final AHERootView f15636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f15637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f15638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f15639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f15640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final JSONObject f15641f;

    public a(@Nullable AHERootView aHERootView, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull JSONObject jSONObject) {
        this.f15636a = aHERootView;
        this.f15637b = str;
        this.f15638c = str2;
        this.f15639d = str3;
        this.f15640e = str4;
        this.f15641f = jSONObject;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1612508743") ? (String) iSurgeon.surgeon$dispatch("-1612508743", new Object[]{this}) : this.f15638c;
    }

    @NotNull
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1141058286") ? (JSONObject) iSurgeon.surgeon$dispatch("-1141058286", new Object[]{this}) : this.f15641f;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-575074388") ? (String) iSurgeon.surgeon$dispatch("-575074388", new Object[]{this}) : this.f15640e;
    }

    @Nullable
    public final View d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "439849475") ? (View) iSurgeon.surgeon$dispatch("439849475", new Object[]{this}) : this.f15636a;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "616574890") ? (String) iSurgeon.surgeon$dispatch("616574890", new Object[]{this}) : this.f15637b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-113898867")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-113898867", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (i.a(this.f15636a, aVar.f15636a) && this.f15637b.equals(aVar.f15637b) && this.f15638c.equals(aVar.f15638c) && this.f15639d.equals(aVar.f15639d) && this.f15640e.equals(aVar.f15640e) && this.f15641f.equals(aVar.f15641f)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641382468")) {
            return ((Integer) iSurgeon.surgeon$dispatch("641382468", new Object[]{this})).intValue();
        }
        AHERootView aHERootView = this.f15636a;
        return this.f15641f.hashCode() + d1.a(d1.a(d1.a(d1.a((aHERootView != null ? aHERootView.hashCode() : 0) * 31, 31, this.f15637b), 31, this.f15638c), 31, this.f15639d), 31, this.f15640e);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1875778624")) {
            return (String) iSurgeon.surgeon$dispatch("1875778624", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("AHEEventParams(rootView=");
        sb2.append(this.f15636a);
        sb2.append(", scene=");
        sb2.append(this.f15637b);
        sb2.append(", actionName=");
        sb2.append(this.f15638c);
        sb2.append(", x=");
        sb2.append(this.f15639d);
        sb2.append(", bizId=");
        sb2.append(this.f15640e);
        sb2.append(", bizArgs=");
        return android.taobao.windvane.webview.c.b(sb2, this.f15641f, ')');
    }
}
