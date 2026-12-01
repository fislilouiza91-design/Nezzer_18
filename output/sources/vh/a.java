package vh;

import androidx.annotation.NonNull;
import com.taobao.alivfssdk.cache.IAVFSCache;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements IAVFSCache.OnObjectSetCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f71509a;

    public a(String str) {
        this.f71509a = str;
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache.OnObjectSetCallback
    public final void onObjectSetCallback(@NonNull String str, boolean z12) throws Throwable {
        if (z12) {
            return;
        }
        uh.a.b.c("putJSModuleToFile failed at key : " + this.f71509a, new Throwable[0]);
    }
}
