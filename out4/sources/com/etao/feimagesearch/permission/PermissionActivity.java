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
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import dg1.a;
import dg1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PermissionActivity extends Activity implements b.g {
    public static final String TAG = "PermissionActivity";

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 123) {
            if (Build.VERSION.SDK_INT >= 23) {
                c.a aVar = c.a;
                if (Settings.canDrawOverlays(aVar.a)) {
                    com.etao.feimagesearch.result.c.b bVar = aVar.d;
                    if (bVar != null) {
                        bVar.run();
                    }
                } else {
                    com.etao.feimagesearch.result.c.a aVar2 = aVar.e;
                    if (aVar2 != null) {
                        aVar2.run();
                    }
                }
                aVar.a = null;
                aVar.d = null;
                aVar.e = null;
            }
            c.a = null;
        }
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FrameLayout frameLayout = new FrameLayout(this);
        try {
            frameLayout.setAlpha(BitmapDescriptorFactory.HUE_RED);
        } catch (Throwable unused) {
        }
        setContentView(frameLayout);
        String[] stringArrayExtra = getIntent().getStringArrayExtra("permissions");
        String stringExtra = getIntent().getStringExtra("explain");
        if (stringArrayExtra != null && stringArrayExtra.length == 1 && stringArrayExtra[0].equals("android.permission.SYSTEM_ALERT_WINDOW")) {
            startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getPackageName())), 123);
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
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return true;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0017  */
    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        c.a aVar;
        com.etao.feimagesearch.result.c.a aVar2;
        if (i == 0 && (aVar = c.a) != null) {
            if (iArr.length < 1) {
                aVar2 = aVar.e;
                if (aVar2 != null) {
                    aVar2.run();
                }
            } else {
                int length = iArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        com.etao.feimagesearch.result.c.b bVar = aVar.d;
                        if (bVar != null) {
                            bVar.run();
                        }
                    } else if (iArr[i2] != 0) {
                        aVar2 = aVar.e;
                        if (aVar2 != null) {
                            aVar2.run();
                        }
                    } else {
                        i2++;
                    }
                }
            }
            aVar.a = null;
            aVar.d = null;
            aVar.e = null;
            c.a = null;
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
