package ec;

import aq0.a0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.ByteArrayOutputStream;
import mtopsdk.mtop.domain.MtopResponse;
import okhttp3.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f52071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f52072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f52073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f52074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteArrayOutputStream f52075f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f52076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f52077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f52078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f52079j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public JSONObject f52080k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public MtopResponse f52081l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f52082m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f52083n;

    public f(int i12, int i13, int i14, String str) {
        this.f52070a = i12;
        this.f52071b = str;
        this.f52073d = i13;
        this.f52074e = i14;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2042535966")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2042535966", new Object[]{this})).booleanValue();
        }
        return this.f52074e == 0;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930437583")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-930437583", new Object[]{this})).booleanValue();
        }
        int i12 = this.f52073d;
        return i12 >= 200 && i12 < 300;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1716197373")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1716197373", new Object[]{this})).booleanValue();
        }
        return a() && b();
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1905755511")) {
            return (String) iSurgeon.surgeon$dispatch("-1905755511", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("GundamResponse{fromEngine=");
        sb2.append(this.f52070a);
        sb2.append(", ip='");
        sb2.append(this.f52071b);
        sb2.append("', statisticData=");
        sb2.append(this.f52072c);
        sb2.append(", statusCode=");
        sb2.append(this.f52073d);
        sb2.append(", code=");
        sb2.append(this.f52074e);
        sb2.append(", writer=");
        sb2.append(this.f52075f);
        sb2.append(", errorMsg='");
        sb2.append(this.f52076g);
        sb2.append("', body='");
        return a0.b(sb2, this.f52077h, "'}");
    }

    public f(int i12, String str) {
        this.f52070a = i12;
        this.f52071b = str;
    }
}
