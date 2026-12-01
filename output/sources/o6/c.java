package o6;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static int a(Activity activity) {
        int visibility;
        int iB = 0;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1650372414")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1650372414", new Object[]{activity})).intValue();
        }
        if (activity == null) {
            return -1;
        }
        WindowManager windowManager = (WindowManager) activity.getSystemService(AKPopConfig.ATTACH_MODE_WINDOW);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        int i12 = displayMetrics.heightPixels;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "604065445")) {
            iB = ((Integer) iSurgeon2.surgeon$dispatch("604065445", new Object[]{activity})).intValue();
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-2854495")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-2854495", new Object[]{activity})).booleanValue();
            } else {
                View viewFindViewById = activity.findViewById(R.id.navigationBarBackground);
                if (viewFindViewById == null || (visibility = viewFindViewById.getVisibility()) == 8 || visibility == 4) {
                    zBooleanValue = false;
                }
            }
            if (zBooleanValue) {
                iB = b(activity);
            }
        }
        return i12 - iB;
    }

    public static int b(Activity activity) {
        int identifier;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1420541572")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1420541572", new Object[]{activity})).intValue();
        }
        if (activity != null && (identifier = activity.getResources().getIdentifier("navigation_bar_height", Constants.DefType.DEF_TYPE_DIMEN, "android")) > 0) {
            return activity.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static int c(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "837076838")) {
            return ((Integer) iSurgeon.surgeon$dispatch("837076838", new Object[]{context})).intValue();
        }
        if (context != null) {
            try {
                return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", Constants.DefType.DEF_TYPE_DIMEN, "android"));
            } catch (Exception unused) {
            }
        }
        return 0;
    }
}
