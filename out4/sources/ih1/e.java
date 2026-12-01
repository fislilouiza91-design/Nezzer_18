package ih1;

import android.content.Intent;
import com.aliexpress.module.share.ui.AEFacebookActivity;
import com.facebook.internal.CallbackManagerImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class e implements CallbackManagerImpl.a {
    public final /* synthetic */ int a;
    public final /* synthetic */ AEFacebookActivity.a b;

    public /* synthetic */ e(int i, AEFacebookActivity.a aVar) {
        this.a = i;
        this.b = aVar;
    }

    @Override // com.facebook.internal.CallbackManagerImpl.a
    public final boolean a(int i, Intent intent) {
        return h.c(this.a, intent, new g(this.b));
    }
}
