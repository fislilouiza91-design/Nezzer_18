package nr0;

import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.aliexpress.module.message.dto.ConversationProfileInfo;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyCreateAccountFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f63255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f63256c;

    public /* synthetic */ c(Object obj, Object obj2, int i12) {
        this.f63254a = i12;
        this.f63255b = obj;
        this.f63256c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f63254a) {
            case 0:
                f.a((b61.b) this.f63256c, (ConversationProfileInfo) this.f63255b);
                break;
            default:
                SkyPasskeyCreateAccountFragment.X2((SkyPasskeyCreateAccountFragment) this.f63255b, (LoginConfigs) this.f63256c);
                break;
        }
    }
}
