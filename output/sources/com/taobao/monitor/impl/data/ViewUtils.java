package com.taobao.monitor.impl.data;

import android.app.Activity;
import android.content.Context;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import com.ahe.jscore.sdk.render.common.Constants;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.calculator.ViewInfo;
import com.taobao.monitor.impl.util.DeviceUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ViewUtils {
    private static int ACTION_STATUS_BAR_HEIGHT = -1;
    private static final String TAG = "ViewUtils";
    public static final int screenHeight;
    public static final int screenWidth;

    static {
        Display defaultDisplay = ((WindowManager) Global.instance().context().getSystemService(AKPopConfig.ATTACH_MODE_WINDOW)).getDefaultDisplay();
        screenHeight = defaultDisplay.getHeight();
        screenWidth = defaultDisplay.getWidth();
    }

    private static int actionBarHeight() {
        return DeviceUtils.dip2px(48);
    }

    public static int[] getAbsLocationInWindow(View view, View view2) {
        if (DynamicConstants.needLocationOnScroll) {
            return getAbsLocationInWindowFix(view, view2);
        }
        int[] iArr = {0, 0};
        while (view != view2) {
            iArr[1] = view.getTop() + iArr[1];
            iArr[0] = view.getLeft() + iArr[0];
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        return iArr;
    }

    private static int[] getAbsLocationInWindowFix(View view, View view2) {
        int[] iArr = {0, 0};
        if (view != view2) {
            iArr[0] = view.getLeft();
            iArr[1] = view.getTop() + iArr[1];
            for (ViewParent parent = view.getParent(); (parent instanceof View) && parent != view2; parent = parent.getParent()) {
                View view3 = (View) parent;
                iArr[1] = view3.getTop() + iArr[1];
                int left = view3.getLeft() + iArr[0];
                iArr[0] = left;
                iArr[0] = left - view3.getScrollX();
                iArr[1] = iArr[1] - view3.getScrollY();
            }
        }
        return iArr;
    }

    public static View[] getChildren(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        View[] viewArr = new View[childCount];
        for (int i12 = 0; i12 < childCount; i12++) {
            viewArr[i12] = viewGroup.getChildAt(i12);
        }
        return viewArr;
    }

    public static float getViewHeight(View view) {
        if (view == null) {
            return 0.0f;
        }
        return view.getHeight() != 0 ? Math.min(view.getHeight(), screenHeight) : screenHeight;
    }

    public static float getViewWidth(View view) {
        if (view == null) {
            return 0.0f;
        }
        return view.getWidth() != 0 ? Math.min(view.getWidth(), screenWidth) : screenWidth;
    }

    public static boolean inOneActivity(Activity activity, View view) {
        if (activity != null && view != null) {
            View decorView = (activity.getWindow() == null || activity.getWindow().getDecorView() == null) ? null : activity.getWindow().getDecorView();
            while (decorView != view) {
                view = (view.getParent() == null || !(view.getParent() instanceof View)) ? null : (View) view.getParent();
                if (view == null) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean isInContentArea(View view, View view2) {
        int[] absLocationInWindow = getAbsLocationInWindow(view, view2);
        int i12 = absLocationInWindow[1];
        int height = view.getHeight() + i12;
        int i13 = absLocationInWindow[0];
        int width = view.getWidth() + i13;
        if (ACTION_STATUS_BAR_HEIGHT < 0) {
            ACTION_STATUS_BAR_HEIGHT = actionBarHeight() + statusBarHeight(view2.getContext());
        }
        return i12 < screenHeight && height > ACTION_STATUS_BAR_HEIGHT && width > 0 && i13 < screenWidth && height - i12 > 0;
    }

    public static boolean isInVisibleArea(View view, View view2) {
        int[] absLocationInWindow = getAbsLocationInWindow(view, view2);
        int i12 = absLocationInWindow[1];
        int height = view.getHeight() + i12;
        int i13 = absLocationInWindow[0];
        return i12 < screenHeight && height > 0 && view.getWidth() + i13 > 0 && i13 < screenWidth && height - i12 > 0;
    }

    public static boolean isMasterView(View view, View view2, float f12) {
        ViewInfo viewInfoObtain = ViewInfo.obtain(view, view2);
        return ((float) ((viewInfoObtain.right - viewInfoObtain.left) * (viewInfoObtain.bottom - viewInfoObtain.top))) / ((float) (screenHeight * screenWidth)) > f12;
    }

    private static int statusBarHeight(Context context) {
        try {
            int identifier = context.getResources().getIdentifier("status_bar_height", Constants.DefType.DEF_TYPE_DIMEN, "android");
            if (identifier > 0) {
                return context.getResources().getDimensionPixelOffset(identifier);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        return DeviceUtils.dip2px(24);
    }
}
