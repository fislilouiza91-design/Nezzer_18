package android.taobao.windvane.config;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WVConfigManager.WVConfigUpdateFromType f240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WVConfigManager f241e;

    public c(WVConfigManager wVConfigManager, String str, String str2, String str3, WVConfigManager.WVConfigUpdateFromType wVConfigUpdateFromType) {
        this.f241e = wVConfigManager;
        this.f237a = str;
        this.f238b = str2;
        this.f239c = str3;
        this.f240d = wVConfigUpdateFromType;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f241e.a(this.f237a, this.f238b, this.f239c, this.f240d);
    }
}
