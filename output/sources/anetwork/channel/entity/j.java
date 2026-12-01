package anetwork.channel.entity;

import android.text.TextUtils;
import anet.channel.request.BodyEntry;
import anet.channel.request.ByteArrayEntry;
import com.taobao.orange.OConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j implements anetwork.channel.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4888a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<anetwork.channel.a> f4890c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f4892e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4896i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4897j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f4898k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f4899l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashMap f4900m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4889b = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4891d = "GET";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4893f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f4894g = OConstant.UTF_8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BodyEntry f4895h = null;

    public j() {
    }

    @Override // anetwork.channel.k
    public final int a() {
        return this.f4896i;
    }

    @Override // anetwork.channel.k
    public final void addHeader(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        if (this.f4890c == null) {
            this.f4890c = new ArrayList();
        }
        this.f4890c.add(new a(str, str2));
    }

    @Override // anetwork.channel.k
    public final void b() {
        this.f4897j = 5000;
    }

    @Override // anetwork.channel.k
    public final void c(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f4900m == null) {
            this.f4900m = new HashMap();
        }
        this.f4900m.put(str, str2);
    }

    @Override // anetwork.channel.k
    public final void d(ArrayList arrayList) {
        this.f4892e = arrayList;
    }

    @Override // anetwork.channel.k
    public final boolean e() {
        return this.f4889b;
    }

    @Override // anetwork.channel.k
    public final int f() {
        return this.f4893f;
    }

    @Override // anetwork.channel.k
    public final void g(anetwork.channel.b bVar) {
        this.f4895h = new BodyHandlerEntry(bVar);
    }

    @Override // anetwork.channel.k
    public final String getBizId() {
        return this.f4898k;
    }

    @Override // anetwork.channel.k
    public final List<anetwork.channel.a> getHeaders() {
        return this.f4890c;
    }

    @Override // anetwork.channel.k
    public final String getMethod() {
        return this.f4891d;
    }

    @Override // anetwork.channel.k
    public final List<anetwork.channel.j> getParams() {
        return this.f4892e;
    }

    @Override // anetwork.channel.k
    public final int getReadTimeout() {
        return this.f4897j;
    }

    @Override // anetwork.channel.k
    public final void h(ByteArrayEntry byteArrayEntry) {
        this.f4895h = byteArrayEntry;
    }

    @Override // anetwork.channel.k
    public final void i() {
        this.f4896i = 5000;
    }

    @Override // anetwork.channel.k
    public final String j() {
        return this.f4888a;
    }

    @Override // anetwork.channel.k
    public final String k() {
        HashMap map = this.f4900m;
        if (map == null) {
            return null;
        }
        return (String) map.get("f-traceId");
    }

    @Override // anetwork.channel.k
    public final HashMap l() {
        return this.f4900m;
    }

    @Override // anetwork.channel.k
    public final String m() {
        return this.f4894g;
    }

    @Override // anetwork.channel.k
    public final BodyEntry n() {
        return this.f4895h;
    }

    @Override // anetwork.channel.k
    public final String o() {
        return this.f4899l;
    }

    @Override // anetwork.channel.k
    public final void setMethod(String str) {
        this.f4891d = str;
    }

    public j(String str) {
        this.f4888a = str;
    }
}
