package com.uflo.windowmanager;

import android.content.Context;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.ugc.aaf.base.net.error.NetError;
import eu0.i;
import java.lang.reflect.Field;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements com.uflo.windowmanager.a {
    public static WindowManager a = null;
    public static boolean b = true;
    public static int c = 2005;

    public class a implements View.OnKeyListener {
        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i, KeyEvent keyEvent) {
            return ((ViewGroup) view).getChildAt(0).dispatchKeyEvent(keyEvent);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ View a;

        public b(View view) {
            this.a = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.a;
            try {
                Field declaredField = view.getParent().getClass().getSuperclass().getSuperclass().getSuperclass().getDeclaredField("mPrivateFlags");
                declaredField.setAccessible(true);
                declaredField.set(view.getParent(), Integer.valueOf(((Integer) declaredField.get(view.getParent())).intValue() | 18));
            } catch (Exception e) {
                i.a("OtherMode_fixColorToastLayoutKeyEvent", e);
                e.printStackTrace();
            }
        }
    }

    public static void b(WindowManager.LayoutParams layoutParams) {
        if (b) {
            b = false;
            try {
                Field declaredField = layoutParams.getClass().getDeclaredField("TYPE_TOP_MOST");
                if (declaredField != null) {
                    c = ((Integer) declaredField.get(layoutParams)).intValue();
                }
            } catch (Exception e) {
                i.a("OtherMode_changeType", e);
                c = NetError.CODE_SERVER_REFRESHTOKEN;
            }
        }
        layoutParams.type = c;
    }

    public static View c(View view) {
        if (view.getParent() != null && view.getParent().getClass().getSimpleName().contains("ColorToastLayout")) {
            LinearLayout linearLayout = (LinearLayout) view.getParent();
            linearLayout.setPadding(0, 0, 0, 0);
            return linearLayout;
        }
        Toast toastMakeText = Toast.makeText(view.getContext().getApplicationContext(), "ColorOS", 1);
        if (toastMakeText.getView() == null || !toastMakeText.getView().getClass().getSimpleName().contains("ColorToastLayout")) {
            return view;
        }
        LinearLayout linearLayout2 = (LinearLayout) toastMakeText.getView();
        linearLayout2.setPadding(0, 0, 0, 0);
        linearLayout2.setBackgroundColor(0);
        linearLayout2.removeAllViews();
        linearLayout2.addView(view);
        return linearLayout2;
    }

    public static void d(WindowManager.LayoutParams layoutParams) {
        try {
            Field declaredField = layoutParams.getClass().getDeclaredField("meizuParams");
            if (declaredField == null) {
                return;
            }
            declaredField.setAccessible(true);
            Field declaredField2 = declaredField.get(layoutParams).getClass().getDeclaredField("flags");
            if (declaredField2 == null) {
                return;
            }
            declaredField2.setAccessible(true);
            declaredField2.set(declaredField.get(layoutParams), 64);
        } catch (Exception e) {
            i.a("OtherMode_fakeMeizuParams", e);
            e.printStackTrace();
        }
    }

    public static void e(View view, WindowManager.LayoutParams layoutParams) {
        if ((layoutParams.flags & 8) == 0 && view.getParent() != null && view.getParent().getClass().getSimpleName().contains("ColorToastLayout")) {
            ((ViewGroup) view.getParent()).setOnKeyListener(new a());
            view.postDelayed(new b(view), 100L);
        }
    }

    @Override // com.uflo.windowmanager.a
    public final d a(View view, WindowManager.LayoutParams layoutParams, String str) {
        try {
            String str2 = Build.MANUFACTURER;
            if ("Oppo".equalsIgnoreCase(str2) && Build.VERSION.SDK_INT == 22) {
                b(layoutParams);
            } else if (AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO.equalsIgnoreCase(str2)) {
                try {
                    Field declaredField = layoutParams.getClass().getDeclaredField("traditonToast");
                    declaredField.setAccessible(true);
                    declaredField.set(layoutParams, 1);
                } catch (Exception e) {
                    i.a("OtherMode_setTraditonToast", e);
                    e.printStackTrace();
                }
            } else if ("Meizu".equals(str2) && (ys1.a.a("YunOS") || ys1.a.a("FLYME"))) {
                if (Build.VERSION.SDK_INT == 24 && ys1.a.a("FLYME")) {
                    d(layoutParams);
                } else {
                    b(layoutParams);
                }
            } else if ("CMDC".equals(str2) && ys1.a.a("YunOS")) {
                b(layoutParams);
            }
            Context context = view.getContext();
            if (a == null) {
                a = (WindowManager) context.getApplicationContext().getSystemService("window");
            }
            a.addView(c(view), layoutParams);
            e(view, layoutParams);
            return new d(0, "OtherMode");
        } catch (Exception e2) {
            i.a("OtherMode_addView", e2);
            e2.printStackTrace();
            sf.a.a("push_flow_headsUp", "OtherMode addView exception: " + e2.getMessage());
            return new d(1, ah1.d.a(e2, new StringBuilder("OtherMode: ")));
        }
    }

    @Override // com.uflo.windowmanager.a
    public final void removeView(View view) {
        try {
            Context context = view.getContext();
            if (a == null) {
                a = (WindowManager) context.getApplicationContext().getSystemService("window");
            }
            WindowManager windowManager = a;
            View viewC = c(view);
            if (viewC.getClass().getSimpleName().contains("ColorToastLayout")) {
                ((LinearLayout) viewC).removeAllViews();
            }
            windowManager.removeViewImmediate(viewC);
        } catch (Exception e) {
            i.a("OtherMode_removeView", e);
            e.printStackTrace();
        }
    }
}
