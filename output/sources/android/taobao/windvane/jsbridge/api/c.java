package android.taobao.windvane.jsbridge.api;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.aliexpress.module.myae.MyProfileFragment;
import dl1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c implements g0, f.a {
    public static Intent b(String str) {
        Intent intent = new Intent();
        intent.setAction(str);
        return intent;
    }

    @Override // dl1.f.a
    public String a(Context context) {
        int i12 = Build.VERSION.SDK_INT;
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
            return "tv";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "watch";
        }
        if (i12 < 23 || !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return (i12 < 26 || !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) ? "" : "embedded";
        }
        return "auto";
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return MyProfileFragment.E2(view, windowInsetsCompat);
    }
}
