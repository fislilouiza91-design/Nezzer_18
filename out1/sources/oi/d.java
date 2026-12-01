package oi;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.ahe.jscore.sdk.render.common.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f15177a;

    public static void a(@IntRange(from = 0, to = 255) int i10, Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        View viewFindViewById = viewGroup.findViewById(2131366535);
        if (viewFindViewById != null) {
            if (viewFindViewById.getVisibility() == 8) {
                viewFindViewById.setVisibility(0);
            }
            viewFindViewById.setBackgroundColor(Color.argb(i10, 0, 0, 0));
        } else {
            View view = new View(activity);
            view.setLayoutParams(new LinearLayout.LayoutParams(-1, b(activity)));
            view.setBackgroundColor(Color.argb(i10, 0, 0, 0));
            view.setId(2131366535);
            viewGroup.addView(view);
        }
    }

    public static int b(Context context) {
        return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", Constants.DefType.DEF_TYPE_DIMEN, "android"));
    }

    public static boolean c() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th2;
        Boolean bool = f15177a;
        if (bool != null) {
            return bool.booleanValue();
        }
        BufferedReader bufferedReader2 = null;
        try {
            try {
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ro.miui.ui.version.name").getInputStream()), 1024);
                    try {
                        f15177a = Boolean.valueOf(!TextUtils.isEmpty(bufferedReader.readLine()));
                        bufferedReader.close();
                        bufferedReader.close();
                    } catch (IOException unused) {
                        bufferedReader2 = bufferedReader;
                        f15177a = Boolean.FALSE;
                        if (bufferedReader2 != null) {
                            bufferedReader2.close();
                        }
                        return f15177a.booleanValue();
                    } catch (Throwable th3) {
                        th2 = th3;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th2;
                    }
                } catch (IOException unused3) {
                }
                return f15177a.booleanValue();
            } catch (Throwable th4) {
                bufferedReader = bufferedReader2;
                th2 = th4;
            }
        } catch (IOException unused4) {
        }
    }

    public static void d(Activity activity, View view) {
        Object tag;
        activity.getWindow().setStatusBarColor(0);
        activity.getWindow().getDecorView().setSystemUiVisibility(1280);
        a(0, activity);
        if (view == null || (tag = view.getTag(-123)) == null || !((Boolean) tag).booleanValue()) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin - b(activity), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        view.setTag(-123, Boolean.FALSE);
    }

    public static void e(@ColorInt int i10, @IntRange(from = 0, to = 255) int i11, Activity activity) {
        activity.getWindow().addFlags(Integer.MIN_VALUE);
        activity.getWindow().clearFlags(67108864);
        Window window = activity.getWindow();
        if (i11 != 0) {
            float f10 = 1.0f - (i11 / 255.0f);
            i10 = ((int) (((double) ((i10 & 255) * f10)) + 0.5d)) | (((int) (((double) (((i10 >> 16) & 255) * f10)) + 0.5d)) << 16) | (-16777216) | (((int) (((double) (((i10 >> 8) & 255) * f10)) + 0.5d)) << 8);
        }
        window.setStatusBarColor(i10);
    }

    @TargetApi(23)
    public static void f(Activity activity) {
        h(activity, false);
        i(activity, false);
        if (Build.VERSION.SDK_INT >= 23) {
            activity.getWindow().getDecorView().setSystemUiVisibility(1024);
        }
    }

    @TargetApi(23)
    public static void g(Activity activity) {
        h(activity, true);
        i(activity, true);
        if (Build.VERSION.SDK_INT >= 23) {
            activity.getWindow().getDecorView().setSystemUiVisibility(9216);
        }
    }

    public static void h(@NonNull Activity activity, boolean z10) {
        Class<?> cls = activity.getWindow().getClass();
        try {
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i10 = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Class<?> cls3 = Integer.TYPE;
            cls.getMethod("setExtraFlags", cls3, cls3).invoke(activity.getWindow(), Integer.valueOf(z10 ? i10 : 0), Integer.valueOf(i10));
        } catch (Exception unused) {
        }
    }

    public static void i(@NonNull Activity activity, boolean z10) {
        try {
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
            Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            int i10 = declaredField.getInt(null);
            int i11 = declaredField2.getInt(attributes);
            declaredField2.setInt(attributes, z10 ? i11 | i10 : (~i10) & i11);
            activity.getWindow().setAttributes(attributes);
        } catch (Exception unused) {
        }
    }

    public static void j(Activity activity, View view) {
        activity.getWindow().setStatusBarColor(0);
        activity.getWindow().getDecorView().setSystemUiVisibility(1280);
        a(0, activity);
        if (view != null) {
            Object tag = view.getTag(-123);
            if (tag == null || !((Boolean) tag).booleanValue()) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, b(activity) + marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                view.setTag(-123, Boolean.TRUE);
            }
        }
    }
}
