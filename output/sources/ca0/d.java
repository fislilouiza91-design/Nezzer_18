package ca0;

import android.app.Application;
import com.aliexpress.app.optimize.startup.tasks.SecurityCoreComponent;
import d61.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f6591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6592b;

    public /* synthetic */ d(Object obj, Object obj2) {
        this.f6591a = obj;
        this.f6592b = obj2;
    }

    @Override // d61.f.a
    public Object run(f.b bVar) {
        return SecurityCoreComponent.onExcute$lambda$0((SecurityCoreComponent) this.f6591a, (Application) this.f6592b, (f.e) bVar);
    }
}
