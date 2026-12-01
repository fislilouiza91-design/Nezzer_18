package u7;

import java.util.LinkedHashMap;
import ke.i;
import kotlin.Result;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f16440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f16441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f16442c;

    public d(long j10, boolean z10, boolean z11) {
        this.f16440a = j10;
        this.f16441b = z10;
        this.f16442c = z11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("costTime", String.valueOf(this.f16440a));
            linkedHashMap.put("fontDownload", String.valueOf(this.f16441b));
            if (this.f16442c) {
                linkedHashMap.put("replace", "1");
            }
            i.t("InitFontTak", "TypeFace_HOOK_SUCCESS", linkedHashMap);
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }
}
