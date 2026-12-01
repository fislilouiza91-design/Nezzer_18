package vs;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.pm.ShortcutInfoCompat;
import androidx.core.content.pm.ShortcutManagerCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.windvane.plugin.AEPagePlugin;
import java.io.Serializable;
import kotlin.jvm.internal.i;
import m1.k0;
import m1.l0;
import m1.m0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AEPagePlugin.b a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public e(AEPagePlugin.b bVar, String str, Activity activity, String str2, String str3) {
        this.a = bVar;
        this.b = str;
        this.c = activity;
        this.d = str2;
        this.e = str3;
    }

    public final void a(Serializable serializable) {
        IconCompat iconCompat = (IconCompat) serializable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-91926269")) {
            iSurgeon.surgeon$dispatch("-91926269", new Object[]{this, iconCompat});
        } else {
            this.a.a("shortUrlToIcon failed");
        }
    }

    public final void b(Object obj) {
        IconCompat iconCompat = (IconCompat) obj;
        Activity activity = this.c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1944856192")) {
            iSurgeon.surgeon$dispatch("-1944856192", new Object[]{this, iconCompat});
            return;
        }
        AEPagePlugin.b bVar = this.a;
        if (iconCompat == null) {
            bVar.a("shortUrlToIcon failed, icon error");
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.b));
            intent.addFlags(67108864);
            String str = this.d;
            i.c(str);
            ShortcutInfoCompat shortcutInfoCompat = new ShortcutInfoCompat();
            shortcutInfoCompat.a = activity;
            shortcutInfoCompat.b = str;
            String str2 = this.e;
            i.c(str2);
            shortcutInfoCompat.e = str2;
            shortcutInfoCompat.c = new Intent[]{intent};
            shortcutInfoCompat.h = iconCompat;
            if (TextUtils.isEmpty(str2)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            }
            Intent[] intentArr = shortcutInfoCompat.c;
            if (intentArr == null || intentArr.length == 0) {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            Intent intentA = Build.VERSION.SDK_INT >= 26 ? m0.a(l0.a(activity.getSystemService(k0.a())), shortcutInfoCompat.c()) : null;
            if (intentA == null) {
                intentA = new Intent();
            }
            shortcutInfoCompat.a(intentA);
            PendingIntent broadcast = PendingIntent.getBroadcast(activity, 0, intentA, 67108864);
            i.e(broadcast, "successCallback");
            ShortcutManagerCompat.b(activity, shortcutInfoCompat, broadcast.getIntentSender());
            bVar.b((Object) null);
        } catch (Exception e) {
            bVar.a(e.getMessage());
        }
    }
}
