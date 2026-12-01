package tk1;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class d implements wk1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f69425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f69426b;

    public /* synthetic */ d(Context context, String str) {
        this.f69425a = context;
        this.f69426b = str;
    }

    @Override // wk1.a
    public final Object get() {
        return new j(this.f69425a, this.f69426b);
    }
}
