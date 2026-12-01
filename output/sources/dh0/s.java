package dh0;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import java.lang.reflect.Field;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f51350a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f51351b = new a();

    public class a implements View.OnLongClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1589300392")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1589300392", new Object[]{this, view})).booleanValue();
            }
            String string = ((TextView) view).getText().toString();
            Bundle bundleA = androidx.credentials.e.a("key", s.e(string), "content", string);
            bundleA.putString("activityName", s.d());
            Nav.d(com.aidc.immortal.a.f8351a).C(bundleA).z("https://m.aliexpress.com/app/mds_check.html");
            return false;
        }
    }

    public static void a(View view, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1325835217")) {
            iSurgeon.surgeon$dispatch("-1325835217", new Object[]{view, aVar});
            return;
        }
        String strD = d();
        if (strD.contains("MdsCheckActivity") || strD.contains("QRCodeImageSearchActivity")) {
            return;
        }
        if (!(view instanceof ViewGroup)) {
            if (view instanceof TextView) {
                view.setOnLongClickListener(aVar);
            }
        } else {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                    a(viewGroup.getChildAt(i12), aVar);
                }
            }
        }
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1949527890") ? ((Boolean) iSurgeon.surgeon$dispatch("-1949527890", new Object[0])).booleanValue() : ib0.a.c().a("isOpenMds", false);
    }

    public static View c(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1612789387") ? (View) iSurgeon.surgeon$dispatch("-1612789387", new Object[]{activity}) : ((ViewGroup) activity.findViewById(R.id.content)).getChildAt(0);
    }

    public static String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "967458391") ? (String) iSurgeon.surgeon$dispatch("967458391", new Object[0]) : ((ActivityManager) com.aidc.immortal.a.f8351a.getSystemService("activity")).getRunningTasks(1).get(0).topActivity.getClassName();
    }

    public static String e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-613393254")) {
            return (String) iSurgeon.surgeon$dispatch("-613393254", new Object[]{str});
        }
        HashMap map = f51350a;
        for (String str2 : map.keySet()) {
            if (((String) map.get(str2)).equals(str.toLowerCase())) {
                return str2;
            }
        }
        return "";
    }

    public static void f(Application application, Class cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1522709638")) {
            iSurgeon.surgeon$dispatch("-1522709638", new Object[]{application, cls});
            return;
        }
        try {
            for (Field field : cls.getDeclaredFields()) {
                field.setAccessible(true);
                f51350a.put(field.getName(), application.getString(((Integer) field.get(cls)).intValue()).toLowerCase());
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }
}
