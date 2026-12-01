package yl;

import android.content.Context;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class s implements d61.f.a {
    public final /* synthetic */ dm.c a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    public /* synthetic */ s(dm.c cVar, Context context, Serializable serializable, Object obj) {
        this.a = cVar;
        this.b = context;
        this.c = serializable;
        this.d = obj;
    }

    public final Object run(d61.f.b bVar) {
        dm.c cVar = this.a;
        Object obj = this.d;
        cVar.a(this.b, this.c, obj);
        return null;
    }
}
