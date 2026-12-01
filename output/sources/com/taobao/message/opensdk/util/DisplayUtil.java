package com.taobao.message.opensdk.util;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DisplayUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static int SCREEN_HEIGHT_OFFSET = 0;
    private static final String TAG = "msgcenter:DisplayUtil";
    public static int half_screen_width = 0;
    public static float screen_density = -1.0f;
    public static int screen_height = -1;
    public static int screen_width = -1;
    public static int screen_widthmul2;

    public static int dip2px(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "180789966") ? ((Integer) iSurgeon.surgeon$dispatch("180789966", new Object[]{Float.valueOf(f12)})).intValue() : (int) ((getScreenDensity() * f12) + 0.5f);
    }

    private static int getInternalDimensionSize(Resources resources, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "501123838")) {
            return ((Integer) iSurgeon.surgeon$dispatch("501123838", new Object[]{resources, str})).intValue();
        }
        int identifier = resources.getIdentifier(str, Constants.DefType.DEF_TYPE_DIMEN, "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static float getScreenDensity() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1365478782")) {
            return ((Float) iSurgeon.surgeon$dispatch("1365478782", new Object[0])).floatValue();
        }
        if (screen_density < 0.0f) {
            initScreenConfig();
        }
        return screen_density;
    }

    public static int getScreenHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "501420224")) {
            return ((Integer) iSurgeon.surgeon$dispatch("501420224", new Object[0])).intValue();
        }
        if (screen_height < 0) {
            initScreenConfig();
        }
        return screen_height;
    }

    public static int getScreenWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1036381219")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1036381219", new Object[0])).intValue();
        }
        if (screen_width < 0) {
            initScreenConfig();
        }
        return screen_width;
    }

    public static int getStatusBarHeight(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1159584359") ? ((Integer) iSurgeon.surgeon$dispatch("-1159584359", new Object[]{context})).intValue() : getInternalDimensionSize(context.getResources(), "status_bar_height");
    }

    public static void initScreenConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "903349686")) {
            iSurgeon.surgeon$dispatch("903349686", new Object[0]);
            return;
        }
        if (Env.isDebug()) {
            MessageLog.d(TAG, "initScreenConfig");
        }
        DisplayMetrics displayMetrics = Env.getApplication().getResources().getDisplayMetrics();
        String str = Build.DEVICE;
        if (str.equalsIgnoreCase("mx2")) {
            SCREEN_HEIGHT_OFFSET = 96;
        }
        Configuration configuration = Env.getApplication().getResources().getConfiguration();
        if (str.equalsIgnoreCase("mx2")) {
            SCREEN_HEIGHT_OFFSET = 96;
        }
        if (configuration.orientation == 2) {
            int i12 = displayMetrics.heightPixels;
            half_screen_width = i12 / 2;
            screen_density = displayMetrics.density;
            screen_width = i12;
            screen_height = displayMetrics.widthPixels - SCREEN_HEIGHT_OFFSET;
            screen_widthmul2 = i12 * 2;
            if (Env.isDebug()) {
                MessageLog.d(TAG, "config width:" + screen_width + " height:" + screen_height);
                return;
            }
            return;
        }
        int i13 = displayMetrics.widthPixels;
        half_screen_width = i13 / 2;
        screen_density = displayMetrics.density;
        screen_width = i13;
        screen_height = displayMetrics.heightPixels - SCREEN_HEIGHT_OFFSET;
        screen_widthmul2 = i13 * 2;
        if (Env.isDebug()) {
            MessageLog.d(TAG, "config width:" + screen_width + " height:" + screen_height);
        }
    }

    public static float measureTextWidth(String str, TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "436256337")) {
            return ((Float) iSurgeon.surgeon$dispatch("436256337", new Object[]{str, textView})).floatValue();
        }
        if (textView == null || str == null) {
            return 0.0f;
        }
        return textView.getPaint().measureText(str);
    }

    public static int px2dip(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1313242528") ? ((Integer) iSurgeon.surgeon$dispatch("1313242528", new Object[]{Float.valueOf(f12)})).intValue() : (int) ((f12 / getScreenDensity()) + 0.5f);
    }

    public static int px2sp(Context context, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1956320870") ? ((Integer) iSurgeon.surgeon$dispatch("-1956320870", new Object[]{context, Float.valueOf(f12)})).intValue() : (int) (f12 / context.getResources().getDisplayMetrics().scaledDensity);
    }

    public static void setListViewHeightBasedOnChildren(ListView listView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "754969924")) {
            iSurgeon.surgeon$dispatch("754969924", new Object[]{listView});
            return;
        }
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null) {
            return;
        }
        int count = adapter.getCount();
        int measuredHeight = 0;
        for (int i12 = 0; i12 < count; i12++) {
            View view = adapter.getView(i12, null, listView);
            view.measure(0, 0);
            measuredHeight += view.getMeasuredHeight();
        }
        ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
        layoutParams.height = ((adapter.getCount() - 1) * listView.getDividerHeight()) + measuredHeight;
        listView.setLayoutParams(layoutParams);
    }

    public static int sp2px(Context context, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "447830564") ? ((Integer) iSurgeon.surgeon$dispatch("447830564", new Object[]{context, Float.valueOf(f12)})).intValue() : (int) (f12 * context.getResources().getDisplayMetrics().scaledDensity);
    }

    public static int dip2px(Context context, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1691271632") ? ((Integer) iSurgeon.surgeon$dispatch("-1691271632", new Object[]{context, Float.valueOf(f12)})).intValue() : (int) (f12 * context.getResources().getDisplayMetrics().density);
    }

    public static int px2dip(Context context, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1985948770") ? ((Integer) iSurgeon.surgeon$dispatch("-1985948770", new Object[]{context, Float.valueOf(f12)})).intValue() : (int) (f12 / context.getResources().getDisplayMetrics().density);
    }
}
