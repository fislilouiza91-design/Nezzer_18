package anetwork.channel.entity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k implements anetwork.channel.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4360b;

    public k(String str, String str2) {
        this.f4359a = str;
        this.f4360b = str2;
    }

    @Override // anetwork.channel.j
    public final String getKey() {
        return this.f4359a;
    }

    @Override // anetwork.channel.j
    public final String getValue() {
        return this.f4360b;
    }
}
