package anetwork.channel.entity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements anetwork.channel.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4832b;

    public a(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Name may not be null");
        }
        this.f4831a = str;
        this.f4832b = str2;
    }

    @Override // anetwork.channel.a
    public final String getName() {
        return this.f4831a;
    }

    @Override // anetwork.channel.a
    public final String getValue() {
        return this.f4832b;
    }
}
