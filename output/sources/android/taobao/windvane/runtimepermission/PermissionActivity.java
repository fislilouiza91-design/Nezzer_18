package android.taobao.windvane.runtimepermission;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.core.app.b;
import com.alibaba.wireless.security.SecExceptionCode;
import x0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PermissionActivity extends Activity implements b.g {
    public static final String TAG = "PermissionActivity";

    @Override // android.app.Activity
    public void onActivityResult(int i12, int i13, Intent intent) {
        super.onActivityResult(i12, i13, intent);
        if (i12 == 123) {
            if (Build.VERSION.SDK_INT >= 23) {
                x0.b.a aVar = x0.b.f72617a;
                if (Settings.canDrawOverlays(aVar.f72618a)) {
                    Runnable runnable = aVar.f72620c;
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Runnable runnable2 = aVar.f72621d;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
                aVar.f72618a = null;
                aVar.f72620c = null;
                aVar.f72621d = null;
            }
            x0.b.f72617a = null;
        }
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FrameLayout frameLayout = new FrameLayout(this);
        try {
            frameLayout.setAlpha(0.0f);
        } catch (Throwable unused) {
        }
        setContentView(frameLayout);
        String[] stringArrayExtra = getIntent().getStringArrayExtra("permissions");
        String stringExtra = getIntent().getStringExtra("explain");
        if (stringArrayExtra != null && stringArrayExtra.length == 1 && stringArrayExtra[0].equals("android.permission.SYSTEM_ALERT_WINDOW")) {
            startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getPackageName())), SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE);
            return;
        }
        if (stringArrayExtra != null) {
            for (String str : stringArrayExtra) {
                if (b.f(this, str)) {
                    if (TextUtils.isEmpty(stringExtra)) {
                        break;
                    }
                    new AlertDialog.Builder(this).setPositiveButton("我知道了", new a(this, stringArrayExtra)).setMessage(stringExtra).setCancelable(false).show();
                    return;
                }
            }
        }
        if (stringArrayExtra == null || stringArrayExtra.length <= 0) {
            return;
        }
        b.e(this, stringArrayExtra, 0);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i12, KeyEvent keyEvent) {
        return true;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i12, KeyEvent keyEvent) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0025  */
    @Override // android.app.Activity, androidx.core.app.b.g
    public void onRequestPermissionsResult(int i12, String[] strArr, int[] iArr) {
        x0.b.a aVar;
        Runnable runnable;
        if (i12 == 0 && (aVar = x0.b.f72617a) != null) {
            if (iArr == null || iArr.length < 1) {
                runnable = aVar.f72621d;
                if (runnable != null) {
                    runnable.run();
                }
            } else {
                int length = iArr.length;
                int i13 = 0;
                while (true) {
                    if (i13 >= length) {
                        Runnable runnable2 = aVar.f72620c;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    } else if (iArr[i13] != 0) {
                        runnable = aVar.f72621d;
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        i13++;
                    }
                }
            }
            aVar.f72618a = null;
            aVar.f72620c = null;
            aVar.f72621d = null;
            x0.b.f72617a = null;
        }
        finish();
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
