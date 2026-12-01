package e3;

import anet.channel.entity.ConnType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final anet.channel.strategy.d f13016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13019d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13020e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13021f = 0;

    public a(String str, String str2, anet.channel.strategy.d dVar) {
        this.f13016a = dVar;
        this.f13017b = str;
        this.f13018c = str2;
    }

    public final ConnType a() {
        anet.channel.strategy.d dVar = this.f13016a;
        return dVar != null ? ConnType.e(dVar.getProtocol()) : ConnType.f3826d;
    }

    public final String b() {
        anet.channel.strategy.d dVar = this.f13016a;
        if (dVar != null) {
            return dVar.getIp();
        }
        return null;
    }

    public final int c() {
        anet.channel.strategy.d dVar = this.f13016a;
        if (dVar != null) {
            return dVar.getPort();
        }
        return 0;
    }

    public final Object clone() throws CloneNotSupportedException {
        return (a) super.clone();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ConnInfo [ip=");
        sb2.append(b());
        sb2.append(",port=");
        sb2.append(c());
        sb2.append(",type=");
        sb2.append(a());
        sb2.append(",hb");
        anet.channel.strategy.d dVar = this.f13016a;
        return com.alibaba.fastjson.serializer.b.c(dVar != null ? dVar.getHeartbeat() : 45000, "]", sb2);
    }
}
