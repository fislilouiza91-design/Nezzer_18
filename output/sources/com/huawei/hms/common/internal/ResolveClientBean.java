package com.huawei.hms.common.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ResolveClientBean {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f47006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AnyClient f47007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f47008c;

    public ResolveClientBean(AnyClient anyClient, int i12) {
        this.f47007b = anyClient;
        this.f47006a = Objects.hashCode(anyClient);
        this.f47008c = i12;
    }

    public void clientReconnect() {
        this.f47007b.connect(this.f47008c, true);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ResolveClientBean)) {
            return false;
        }
        return this.f47007b.equals(((ResolveClientBean) obj).f47007b);
    }

    public AnyClient getClient() {
        return this.f47007b;
    }

    public int hashCode() {
        return this.f47006a;
    }
}
