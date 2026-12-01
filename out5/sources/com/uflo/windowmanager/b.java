package com.uflo.windowmanager;

import android.content.Context;
import android.taobao.windvane.extra.uc.v;
import android.view.View;
import android.view.WindowManager;
import eu0.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements a {
    public static WindowManager a;

    @Override // com.uflo.windowmanager.a
    public final d a(View view, WindowManager.LayoutParams layoutParams, String str) {
        try {
            Context context = view.getContext();
            if (a == null) {
                a = (WindowManager) context.getApplicationContext().getSystemService("window");
            }
            a.addView(view, layoutParams);
            return new d(0, str.concat(", NormalNode"));
        } catch (Exception e) {
            i.a("NormalMode_addView", e);
            f.a = false;
            if (layoutParams.type == 2037) {
                layoutParams.type = f.b;
            }
            StringBuilder sbA = jc.a.a("NormalMode addView exception: ", e);
            sbA.append(e.getMessage());
            sf.a.a("push_flow_headsUp", sbA.toString());
            return new d(1, ah1.d.a(e, v.b(str, ", NormalMode, ")));
        }
    }

    @Override // com.uflo.windowmanager.a
    public final void removeView(View view) {
        try {
            Context context = view.getContext();
            if (a == null) {
                a = (WindowManager) context.getApplicationContext().getSystemService("window");
            }
            a.removeViewImmediate(view);
        } catch (Exception e) {
            i.a("NormalMode_removeView", e);
            e.printStackTrace();
        }
    }
}
