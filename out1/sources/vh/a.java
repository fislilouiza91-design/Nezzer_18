package vh;

import androidx.annotation.NonNull;
import com.taobao.alivfssdk.cache.IAVFSCache;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements IAVFSCache.OnObjectSetCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f16681a;

    public a(String str) {
        this.f16681a = str;
    }

    public final void onObjectSetCallback(@NonNull String str, boolean z10) throws Throwable {
        if (z10) {
            return;
        }
        uh.a.b.c("putJSModuleToFile failed at key : " + this.f16681a, new Throwable[0]);
    }
}
