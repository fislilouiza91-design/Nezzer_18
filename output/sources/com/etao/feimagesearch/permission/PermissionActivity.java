package com.etao.feimagesearch.permission;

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
import dg1.a;
import dg1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PermissionActivity extends Activity implements b.g {
    public static final String TAG = "PermissionActivity";

    @Override // android.app.Activity
    public void onActivityResult(int i12, int i13, Intent intent) throws Throwable {
        super.onActivityResult(i12, i13, intent);
        if (i12 == 123) {
            if (Build.VERSION.SDK_INT >= 23) {
                c.a aVar = c.f51273a;
                if (Settings.canDrawOverlays(aVar.f51274a)) {
                    com.etao.feimagesearch.result.c.b bVar = aVar.f51277d;
                    if (bVar != null) {
                        bVar.run();
                    }
                } else {
                    com.etao.feimagesearch.result.c.a aVar2 = aVar.f51278e;
                    if (aVar2 != null) {
                        aVar2.run();
                    }
                }
                aVar.f51274a = null;
                aVar.f51277d = null;
                aVar.f51278e = null;
            }
            c.f51273a = null;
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
        for (String str : stringArrayExtra) {
            if (b.f(this, str)) {
                if (TextUtils.isEmpty(stringExtra)) {
                    break;
                }
                new AlertDialog.Builder(this).setPositiveButton(2131887915, new a(this, stringArrayExtra)).setMessage(stringExtra).setCancelable(false).show();
                return;
            }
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

    /* JADX WARN: Code duplicated, block: B:14:0x0017  */
    @Override // android.app.Activity, androidx.core.app.b.g
    public void onRequestPermissionsResult(int i12, String[] strArr, int[] iArr) throws Throwable {
        c.a aVar;
        com.etao.feimagesearch.result.c.a aVar2;
        if (i12 == 0 && (aVar = c.f51273a) != null) {
            if (iArr.length < 1) {
                aVar2 = aVar.f51278e;
                if (aVar2 != null) {
                    aVar2.run();
                }
            } else {
                int length = iArr.length;
                int i13 = 0;
                while (true) {
                    if (i13 >= length) {
                        com.etao.feimagesearch.result.c.b bVar = aVar.f51277d;
                        if (bVar != null) {
                            bVar.run();
                        }
                    } else if (iArr[i13] != 0) {
                        aVar2 = aVar.f51278e;
                        if (aVar2 != null) {
                            aVar2.run();
                        }
                    } else {
                        i13++;
                    }
                }
            }
            aVar.f51274a = null;
            aVar.f51277d = null;
            aVar.f51278e = null;
            c.f51273a = null;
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
