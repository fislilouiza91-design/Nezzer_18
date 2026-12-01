package com.taobao.message.opensdk.util;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.Layout;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.core.content.res.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.SharedPreferencesUtil;
import com.taobao.message.opensdk.view.TextDrawable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UiUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String Preference_KeyBoardHeight = "Preference_KeyBoardHeight";
    private static final String TAG = "UiUtils";
    private static long lastClickTime;

    @ColorInt
    public static int getColor(@ColorRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "515650568") ? ((Integer) iSurgeon.surgeon$dispatch("515650568", new Object[]{Integer.valueOf(i)})).intValue() : a.b(Env.getApplication().getResources(), i, Env.getApplication().getTheme());
    }

    public static TextDrawable getIconFont(@NonNull Context context, int i, int i2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2139789623")) {
            return (TextDrawable) iSurgeon.surgeon$dispatch("-2139789623", new Object[]{context, Integer.valueOf(i), Integer.valueOf(i2), str});
        }
        TextDrawable textDrawable = new TextDrawable(context);
        textDrawable.setTextColor(i);
        textDrawable.setTextSize(i2);
        textDrawable.setText(str);
        textDrawable.setTextAlign(Layout.Alignment.ALIGN_CENTER);
        try {
            textDrawable.setTypeface(Typeface.createFromAsset(Env.getApplication().getAssets(), "uik_iconfont.ttf"));
            return textDrawable;
        } catch (Exception e) {
            e.printStackTrace();
            return textDrawable;
        }
    }

    public static int getKeyBoardHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1653279522") ? ((Integer) iSurgeon.surgeon$dispatch("-1653279522", new Object[0])).intValue() : SharedPreferencesUtil.getIntSharedPreference(Preference_KeyBoardHeight, DisplayUtil.dip2px(240.0f));
    }

    public static boolean isFastDoubleClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811911906")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("811911906", new Object[0])).booleanValue();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - lastClickTime;
        if (0 < j && j < 500) {
            return true;
        }
        lastClickTime = jCurrentTimeMillis;
        return false;
    }

    public static boolean isTouchOutOfRange(int i, int i2, int i3, int i4, int i5, int i6) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-854190042")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-854190042", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)})).booleanValue();
        }
        return i + i5 < 0 || i - i5 > i3 || i2 + i6 < 0 || i2 - i6 > i4;
    }

    public static TextDrawable setDrawableGradient(@ColorInt int i, @ColorInt int i2, TextDrawable textDrawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-567614953")) {
            return (TextDrawable) iSurgeon.surgeon$dispatch("-567614953", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), textDrawable});
        }
        textDrawable.setShader(new LinearGradient(0.0f, 0.0f, textDrawable.getIntrinsicWidth(), 0.0f, i, i2, Shader.TileMode.CLAMP));
        return textDrawable;
    }
}
