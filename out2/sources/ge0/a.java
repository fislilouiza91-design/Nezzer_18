package ge0;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {

    @NotNull
    public static final C0120a a = new C0120a();

    /* JADX INFO: renamed from: ge0.a$a, reason: collision with other inner class name */
    public static final class C0120a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@NotNull Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "573219185")) {
                iSurgeon.surgeon$dispatch("573219185", new Object[]{this, intent, "android.permission-group.CAMERA"});
                return;
            }
            try {
                if (i.a(Build.BRAND, "OPPO") || i.a(Build.MANUFACTURER, "OPPO")) {
                    a.a.b(intent);
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }

        public final void b(Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "822305617")) {
                iSurgeon.surgeon$dispatch("822305617", new Object[]{this, intent, "android.permission-group.CAMERA"});
                return;
            }
            Bundle bundle = new Bundle();
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add("android.permission-group.CAMERA");
            bundle.putStringArrayList("permissionList", arrayList);
            intent.putExtras(bundle);
            intent.putExtra("isGetPermission", true);
        }

        public final void c(@NotNull Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-423807796")) {
                iSurgeon.surgeon$dispatch("-423807796", new Object[]{this, context});
                return;
            }
            i.f(context, "context");
            try {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", context.getPackageName(), null));
                a(intent);
                context.startActivity(intent);
            } catch (Exception e) {
                com.aliexpress.service.utils.l.c("AEPermissionSettingUtils", a8.a.a("openAppSettings error ", e), new Object[0]);
            }
        }
    }
}
