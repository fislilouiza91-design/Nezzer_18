package a41;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.update.service.pojo.UpdateInfo2;
import com.aliexpress.service.utils.x;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(Context context) {
        PackageManager packageManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1180555175")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1180555175", new Object[]{context})).booleanValue();
        }
        if (context != null && (packageManager = context.getPackageManager()) != null) {
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse("market://details?id=" + wa0.b.a())), 0);
            if (listQueryIntentActivities != null && listQueryIntentActivities.size() > 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(Context context) {
        PackageManager packageManager;
        ActivityInfo activityInfo;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-345359942")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-345359942", new Object[]{context})).booleanValue();
        }
        if (context != null && com.aliexpress.service.utils.a.o(context, "com.android.vending") && (packageManager = context.getPackageManager()) != null) {
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse("market://details?id=" + wa0.b.a())), 0);
            if (listQueryIntentActivities != null) {
                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                    if (resolveInfo != null && (activityInfo = resolveInfo.activityInfo) != null && (str = activityInfo.packageName) != null && x.a("com.android.vending", str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void c(Context context, UpdateInfo2 updateInfo2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "542870758")) {
            iSurgeon.surgeon$dispatch("542870758", new Object[]{context, updateInfo2});
            return;
        }
        String str = "market://details?id=" + wa0.b.a();
        if (updateInfo2 != null && x.f(updateInfo2.url)) {
            str = updateInfo2.url;
        }
        context.startActivity(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(str)));
    }
}
