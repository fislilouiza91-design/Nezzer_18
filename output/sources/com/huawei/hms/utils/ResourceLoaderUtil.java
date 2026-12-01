package com.huawei.hms.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.ahe.jscore.sdk.render.common.Constants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class ResourceLoaderUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f47744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f47745b;

    public static int getAnimId(String str) {
        return f47744a.getResources().getIdentifier(str, "anim", f47745b);
    }

    public static int getColorId(String str) {
        return f47744a.getResources().getIdentifier(str, "color", f47745b);
    }

    public static Drawable getDrawable(String str) {
        return f47744a.getResources().getDrawable(getDrawableId(str));
    }

    public static int getDrawableId(String str) {
        return f47744a.getResources().getIdentifier(str, "drawable", f47745b);
    }

    public static int getIdId(String str) {
        return f47744a.getResources().getIdentifier(str, "id", f47745b);
    }

    public static int getLayoutId(String str) {
        return f47744a.getResources().getIdentifier(str, "layout", f47745b);
    }

    public static String getString(String str) {
        return f47744a.getResources().getString(getStringId(str));
    }

    public static int getStringId(String str) {
        return f47744a.getResources().getIdentifier(str, Constants.DefType.DEF_TYPE_STRING, f47745b);
    }

    public static int getStyleId(String str) {
        return f47744a.getResources().getIdentifier(str, "style", f47745b);
    }

    public static Context getmContext() {
        return f47744a;
    }

    public static void setmContext(Context context) {
        f47744a = context;
        f47745b = context.getPackageName();
    }

    public static String getString(String str, Object... objArr) {
        return f47744a.getResources().getString(getStringId(str), objArr);
    }
}
