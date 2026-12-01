package td0;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Context a;

    public class a implements DialogInterface.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "971113352")) {
                iSurgeon.surgeon$dispatch("971113352", new Object[]{this, dialogInterface, Integer.valueOf(i)});
                return;
            }
            dialogInterface.dismiss();
            i iVar = i.this;
            if (this.a.equals(iVar.a.getString(2131890194))) {
                ((Activity) iVar.a).finish();
            }
        }
    }

    public class b implements DialogInterface.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1352914487")) {
                iSurgeon.surgeon$dispatch("-1352914487", new Object[]{this, dialogInterface, Integer.valueOf(i)});
            } else {
                dialogInterface.dismiss();
                i.this.c();
            }
        }
    }

    public static i a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "408334382")) {
            return (i) iSurgeon.surgeon$dispatch("408334382", new Object[]{context});
        }
        i iVar = new i();
        iVar.a = context;
        return iVar;
    }

    public static boolean d(FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1752654484")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1752654484", new Object[]{fragmentActivity})).booleanValue();
        }
        if (Build.VERSION.SDK_INT < 23 || ContextCompat.a(fragmentActivity, "android.permission.CAMERA") == 0) {
            return true;
        }
        lg.a.b(fragmentActivity, new String[]{"android.permission.CAMERA"});
        return false;
    }

    public static boolean e(FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "502095450")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("502095450", new Object[]{fragmentActivity})).booleanValue();
        }
        if (Build.VERSION.SDK_INT < 23 || ContextCompat.a(fragmentActivity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        fragmentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1432);
        return false;
    }

    public final Intent b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-770609828")) {
            return (Intent) iSurgeon.surgeon$dispatch("-770609828", new Object[]{this});
        }
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", this.a.getPackageName(), null));
        return intent;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "822512567")) {
            iSurgeon.surgeon$dispatch("822512567", new Object[]{this});
            return;
        }
        String str = Build.BRAND;
        boolean zEquals = TextUtils.equals(str.toLowerCase(), "redmi");
        Context context = this.a;
        if (zEquals || TextUtils.equals(str.toLowerCase(), "xiaomi")) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1053972127")) {
                iSurgeon2.surgeon$dispatch("-1053972127", new Object[]{this});
                return;
            }
            try {
                try {
                    Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                    intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
                    intent.putExtra("extra_pkgname", context.getPackageName());
                    context.startActivity(intent);
                    return;
                } catch (Exception unused) {
                    Intent intent2 = new Intent("miui.intent.action.APP_PERM_EDITOR");
                    intent2.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
                    intent2.putExtra("extra_pkgname", context.getPackageName());
                    context.startActivity(intent2);
                    return;
                }
            } catch (Exception unused2) {
                context.startActivity(b());
                return;
            }
        }
        if (TextUtils.equals(str.toLowerCase(), "meizu")) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "751104463")) {
                iSurgeon3.surgeon$dispatch("751104463", new Object[]{this});
                return;
            }
            try {
                Intent intent3 = new Intent("com.meizu.safe.security.SHOW_APPSEC");
                intent3.addCategory("android.intent.category.DEFAULT");
                intent3.putExtra("packageName", "com.aliexpress.component.photopickerv2");
                context.startActivity(intent3);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                context.startActivity(b());
                return;
            }
        }
        if (!TextUtils.equals(str.toLowerCase(), "huawei") && !TextUtils.equals(str.toLowerCase(), "honor")) {
            context.startActivity(b());
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-122937526")) {
            iSurgeon4.surgeon$dispatch("-122937526", new Object[]{this});
            return;
        }
        try {
            Intent intent4 = new Intent();
            intent4.setFlags(268435456);
            intent4.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity"));
            context.startActivity(intent4);
        } catch (Exception e2) {
            e2.printStackTrace();
            context.startActivity(b());
        }
    }

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-41647883")) {
            iSurgeon.surgeon$dispatch("-41647883", new Object[]{this, str});
            return;
        }
        Context context = this.a;
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(str);
        builder.setCancelable(false);
        builder.setNegativeButton(context.getString(2131890191), new a(str));
        builder.setPositiveButton(context.getString(2131890190), new b());
        builder.create().show();
    }
}
