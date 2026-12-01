package bk;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.utils.UnifyLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1598771026")) {
            iSurgeon.surgeon$dispatch("1598771026", new Object[]{context});
            return;
        }
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        context.startActivity(intent);
    }

    public static void b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1180804896")) {
            iSurgeon.surgeon$dispatch("1180804896", new Object[]{context, Boolean.FALSE});
            return;
        }
        try {
            new AlertDialog.Builder(context).setTitle(2131890132).setMessage(2131890130).setCancelable(false).setNegativeButton(2131890115, new d()).setPositiveButton(2131890137, new c(context)).show();
        } catch (Exception e10) {
            UnifyLog.e("Permissioin", new String[]{e10.getMessage()});
        }
    }
}
