package ca0;

import android.app.Activity;
import android.app.Application;
import android.content.ContextWrapper;
import com.aliexpress.app.optimize.startup.tasks.InitWindVaneNoUcCoreAsync;
import com.aliexpress.module.push.service.NotificationServiceImpl;
import d61.f;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ContextWrapper f6589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6590c;

    public /* synthetic */ c(ContextWrapper contextWrapper, Object obj, int i12) {
        this.f6588a = i12;
        this.f6589b = contextWrapper;
        this.f6590c = obj;
    }

    @Override // d61.f.a
    public final Object run(f.b bVar) {
        switch (this.f6588a) {
            case 0:
                return InitWindVaneNoUcCoreAsync.onExcute$lambda$0((Application) this.f6589b, (HashMap) this.f6590c, (f.e) bVar);
            default:
                return NotificationServiceImpl.AnonymousClass1.m122onActivityResumed$lambda3$lambda2$lambda1((Activity) this.f6589b, (NotificationServiceImpl) this.f6590c, (f.e) bVar);
        }
    }
}
