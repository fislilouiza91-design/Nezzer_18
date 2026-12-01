package bu0;

import com.aliexpress.module.traffic.service.ITrafficService;
import com.aliexpress.module.traffic.service.interf.IOnGetWrappedAdIDCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class f implements IOnGetWrappedAdIDCallback, d61.f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f6149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6150b;

    public /* synthetic */ f(Object obj, Object obj2) {
        this.f6149a = obj;
        this.f6150b = obj2;
    }

    @Override // com.aliexpress.module.traffic.service.interf.IOnGetWrappedAdIDCallback
    public void onResult(String str) {
        h.o((h) this.f6149a, (ITrafficService) this.f6150b, str);
    }

    @Override // d61.f.a
    public Object run(d61.f.b bVar) {
        return dx.c.c((dx.c) this.f6149a, (dx.c.a) this.f6150b, (d61.f.e) bVar);
    }
}
