package anetwork.channel.entity;

import android.text.TextUtils;
import anet.channel.request.BodyEntry;
import anet.channel.request.ByteArrayEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j implements anetwork.channel.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4346a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<anetwork.channel.a> f4348c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f4350e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4354i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4355j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f4356k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f4357l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashMap f4358m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4347b = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4349d = "GET";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4351f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f4352g = "utf-8";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BodyEntry f4353h = null;

    public j() {
    }

    @Override // anetwork.channel.k
    public final int a() {
        return this.f4354i;
    }

    @Override // anetwork.channel.k
    public final void addHeader(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        if (this.f4348c == null) {
            this.f4348c = new ArrayList();
        }
        this.f4348c.add(new a(str, str2));
    }

    @Override // anetwork.channel.k
    public final void b() {
        this.f4355j = 5000;
    }

    @Override // anetwork.channel.k
    public final void c(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f4358m == null) {
            this.f4358m = new HashMap();
        }
        this.f4358m.put(str, str2);
    }

    @Override // anetwork.channel.k
    public final void d(ArrayList arrayList) {
        this.f4350e = arrayList;
    }

    @Override // anetwork.channel.k
    public final boolean e() {
        return this.f4347b;
    }

    @Override // anetwork.channel.k
    public final int f() {
        return this.f4351f;
    }

    @Override // anetwork.channel.k
    public final void g(anetwork.channel.b bVar) {
        this.f4353h = new BodyHandlerEntry(bVar);
    }

    @Override // anetwork.channel.k
    public final String getBizId() {
        return this.f4356k;
    }

    @Override // anetwork.channel.k
    public final List<anetwork.channel.a> getHeaders() {
        return this.f4348c;
    }

    @Override // anetwork.channel.k
    public final String getMethod() {
        return this.f4349d;
    }

    @Override // anetwork.channel.k
    public final List<anetwork.channel.j> getParams() {
        return this.f4350e;
    }

    @Override // anetwork.channel.k
    public final int getReadTimeout() {
        return this.f4355j;
    }

    @Override // anetwork.channel.k
    public final void h(ByteArrayEntry byteArrayEntry) {
        this.f4353h = byteArrayEntry;
    }

    @Override // anetwork.channel.k
    public final void i() {
        this.f4354i = 5000;
    }

    @Override // anetwork.channel.k
    public final String j() {
        return this.f4346a;
    }

    @Override // anetwork.channel.k
    public final String k() {
        HashMap map = this.f4358m;
        if (map == null) {
            return null;
        }
        return (String) map.get("f-traceId");
    }

    @Override // anetwork.channel.k
    public final HashMap l() {
        return this.f4358m;
    }

    @Override // anetwork.channel.k
    public final String m() {
        return this.f4352g;
    }

    @Override // anetwork.channel.k
    public final BodyEntry n() {
        return this.f4353h;
    }

    @Override // anetwork.channel.k
    public final String o() {
        return this.f4357l;
    }

    @Override // anetwork.channel.k
    public final void setMethod(String str) {
        this.f4349d = str;
    }

    public j(String str) {
        this.f4346a = str;
    }
}
