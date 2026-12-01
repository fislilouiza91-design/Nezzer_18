package yl;

import android.content.Context;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class s implements d61.f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dm.c f74479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f74480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f74481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f74482d;

    public /* synthetic */ s(dm.c cVar, Context context, Serializable serializable, Object obj) {
        this.f74479a = cVar;
        this.f74480b = context;
        this.f74481c = serializable;
        this.f74482d = obj;
    }

    @Override // d61.f.a
    public final Object run(d61.f.b bVar) {
        dm.c cVar = this.f74479a;
        Object obj = this.f74482d;
        cVar.a(this.f74480b, this.f74481c, obj);
        return null;
    }
}
