package gx1;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ b c;

    public a(b bVar, Context context, String str) {
        this.c = bVar;
        this.a = context;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.b;
        try {
            if (TextUtils.isEmpty(b.c)) {
                b.c = this.a.getExternalFilesDir(null).getAbsoluteFile() + "/mtop";
            }
            mtopsdk.common.util.c.i(this.c.a, new File(b.c), "apiCacheConf");
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.AppConfigManager", str, "[storeApiCacheDoMap] save apiCacheConf succeed.");
            }
        } catch (Exception e) {
            TBSdkLog.e("mtopsdk.AppConfigManager", str, "[storeApiCacheDoMap] save apiCacheConf error.", e);
        }
    }
}
