package anetwork.channel.entity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k implements anetwork.channel.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4902b;

    public k(String str, String str2) {
        this.f4901a = str;
        this.f4902b = str2;
    }

    @Override // anetwork.channel.j
    public final String getKey() {
        return this.f4901a;
    }

    @Override // anetwork.channel.j
    public final String getValue() {
        return this.f4902b;
    }
}
