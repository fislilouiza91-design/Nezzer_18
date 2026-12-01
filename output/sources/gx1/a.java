package gx1;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f54087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f54088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f54089c;

    public a(b bVar, Context context, String str) {
        this.f54089c = bVar;
        this.f54087a = context;
        this.f54088b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f54088b;
        try {
            if (TextUtils.isEmpty(b.f54090c)) {
                b.f54090c = this.f54087a.getExternalFilesDir(null).getAbsoluteFile() + "/mtop";
            }
            mtopsdk.common.util.c.i(this.f54089c.f54092a, new File(b.f54090c), "apiCacheConf");
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.AppConfigManager", str, "[storeApiCacheDoMap] save apiCacheConf succeed.");
            }
        } catch (Exception e12) {
            TBSdkLog.e("mtopsdk.AppConfigManager", str, "[storeApiCacheDoMap] save apiCacheConf error.", e12);
        }
    }
}
