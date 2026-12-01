package aq0;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class x implements uu1.n, dm.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f5103a;

    public /* synthetic */ x(Object obj) {
        this.f5103a = obj;
    }

    @Override // dm.d
    public void a(Serializable serializable) {
        ((zl.l) this.f5103a).a((LoginInfo) serializable);
    }

    @Override // uu1.n
    public void subscribe(uu1.m mVar) {
        e0.e((e0) this.f5103a, mVar);
    }
}
