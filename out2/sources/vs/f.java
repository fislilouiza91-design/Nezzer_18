package vs;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.core.content.pm.ShortcutManagerCompat;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.alg.uniapi.shortcut.ShortcutUtil;
import com.aliexpress.module.windvane.plugin.AEPagePlugin;
import java.util.HashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    public final void a(Activity activity, String str, String str2, String str3, String str4, AEPagePlugin.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1818019617")) {
            iSurgeon.surgeon$dispatch("1818019617", new Object[]{this, activity, str, str2, str3, str4, bVar});
            return;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str2)) {
            bVar.a("shortUrlToIcon failed, params error");
            return;
        }
        ShortcutUtil shortcutUtil = ShortcutUtil.b;
        i.c(str);
        shortcutUtil.c(str, new e(bVar, str4, activity, str2, str3));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    public final void b(@NotNull Activity activity, @NotNull String str, @Nullable AEPagePlugin.b bVar) {
        AEPagePlugin.b bVar2;
        Throwable th;
        Object obj;
        Throwable th2;
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-22245399")) {
            iSurgeon.surgeon$dispatch("-22245399", new Object[]{this, activity, str, bVar});
            return;
        }
        i.f(str, "params");
        try {
            JSONObject object = JSON.parseObject(str);
            String string = object.getString("shortcutIcon");
            String string2 = object.getString("shortcutName");
            String string3 = object.getString("shortcutUrl");
            String string4 = object.getString("shortcutId");
            try {
                ShortcutUtil shortcutUtil = ShortcutUtil.b;
                try {
                    if (shortcutUtil.b(activity, string4)) {
                        bVar.a("Shortcut has existed");
                        return;
                    }
                    try {
                        if (!ShortcutManagerCompat.a(activity)) {
                            bVar2 = bVar;
                            HashMap map = new HashMap();
                            map.put("addShortcut", "RequestPinShortcut not Supported");
                            ke.i.u("addShortcutToHomeScreen", map);
                            bVar2.a("RequestPinShortcut is not supported");
                            lVar = l.a;
                        } else if (shortcutUtil.a(activity) == -1) {
                            shortcutUtil.d(activity);
                            lVar = l.a;
                            bVar2 = bVar;
                        } else {
                            bVar2 = bVar;
                            a.a(activity, string, string4, string2, string3, bVar2);
                            lVar = l.a;
                        }
                        obj = Result.constructor-impl(lVar);
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        obj = Result.constructor-impl(g.a(th));
                    }
                    th2 = Result.exceptionOrNull-impl(obj);
                    if (th2 != null) {
                        bVar2.a(th2.getMessage());
                    }
                } catch (Throwable th4) {
                    th = th4;
                    bVar2 = bVar;
                    obj = Result.constructor-impl(g.a(th));
                }
            } catch (Throwable th5) {
                th = th5;
                bVar2 = bVar;
            }
            th = th;
            obj = Result.constructor-impl(g.a(th));
            th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                bVar2.a(th2.getMessage());
            }
        } catch (Exception unused) {
            bVar.a("params parse error");
        }
    }

    public final boolean c(@NotNull Context context, @NotNull String str, @Nullable AEPagePlugin.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2083863847")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2083863847", new Object[]{this, context, str, dVar})).booleanValue();
        }
        i.f(context, "context");
        try {
            JSONObject object = JSON.parseObject(str);
            if (ShortcutUtil.b.b(context, object != null ? object.getString("shortcutId") : null)) {
                dVar.b((Object) null);
                return true;
            }
            dVar.a("shortcut not exist");
            return false;
        } catch (Exception unused) {
            dVar.a("params parse error");
            return false;
        }
    }
}
