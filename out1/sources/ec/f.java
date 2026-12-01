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
    public int f13126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f13127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f13128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteArrayOutputStream f13131f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f13132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f13133h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f13134i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f13135j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public JSONObject f13136k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public MtopResponse f13137l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f13138m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f13139n;

    public f(int i10, int i11, int i12, String str) {
        this.f13126a = i10;
        this.f13127b = str;
        this.f13129d = i11;
        this.f13130e = i12;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2042535966")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2042535966", new Object[]{this})).booleanValue();
        }
        return this.f13130e == 0;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930437583")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-930437583", new Object[]{this})).booleanValue();
        }
        int i10 = this.f13129d;
        return i10 >= 200 && i10 < 300;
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
        sb2.append(this.f13126a);
        sb2.append(", ip='");
        sb2.append(this.f13127b);
        sb2.append("', statisticData=");
        sb2.append(this.f13128c);
        sb2.append(", statusCode=");
        sb2.append(this.f13129d);
        sb2.append(", code=");
        sb2.append(this.f13130e);
        sb2.append(", writer=");
        sb2.append(this.f13131f);
        sb2.append(", errorMsg='");
        sb2.append(this.f13132g);
        sb2.append("', body='");
        return a0.b(sb2, this.f13133h, "'}");
    }

    public f(int i10, String str) {
        this.f13126a = i10;
        this.f13127b = str;
    }
}
