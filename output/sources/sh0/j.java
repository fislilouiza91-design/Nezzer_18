package sh0;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class j implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f68253b = 70;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f68254c = 3072;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f68255a;

    @Override // sh0.a
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-588569150") ? (String) iSurgeon.surgeon$dispatch("-588569150", new Object[]{this}) : "ae_android_painter_small_cache";
    }

    @Override // sh0.a
    public final void b(String str, Map<String, String> map) {
        Long lValueOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-952967881")) {
            iSurgeon.surgeon$dispatch("-952967881", new Object[]{this, str, map});
            return;
        }
        if (map == null || this.f68255a == null) {
            return;
        }
        String str2 = map.get("threshold");
        String str3 = map.get("sizeLimit");
        Long lValueOf2 = null;
        try {
            lValueOf = !TextUtils.isEmpty(str2) ? Long.valueOf(Long.parseLong(str2)) : null;
            try {
                if (!TextUtils.isEmpty(str3)) {
                    lValueOf2 = Long.valueOf(Long.parseLong(str3));
                }
            } catch (NumberFormatException unused) {
            }
        } catch (NumberFormatException unused2) {
            lValueOf = null;
        }
        SharedPreferences.Editor editorEdit = this.f68255a.edit();
        editorEdit.putBoolean("screensAdd", !TextUtils.equals("false", map.get("screensAdd")));
        if (lValueOf != null) {
            editorEdit.putLong("threshold", lValueOf.longValue());
        }
        if (lValueOf2 != null) {
            editorEdit.putLong("sizeLimit", lValueOf2.longValue());
        }
        editorEdit.apply();
    }

    @Override // sh0.a
    public final void c(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1575415411")) {
            iSurgeon.surgeon$dispatch("-1575415411", new Object[]{this, application});
            return;
        }
        if (application != null) {
            this.f68255a = application.getSharedPreferences("Painter_Orange_init_Config", 0);
        }
        SharedPreferences sharedPreferences = this.f68255a;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.getBoolean("screensAdd", true);
        f68253b = this.f68255a.getLong("threshold", 70L);
        f68254c = this.f68255a.getLong("sizeLimit", 3072L);
    }
}
