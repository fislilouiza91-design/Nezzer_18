package com.taobao.monitor.impl.data.calculator;

import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.graphics.drawable.PictureDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aliexpress.android.aeflash.monitor.ui.a;
import com.aliexpress.android.aeflash.monitor.ui.b;
import com.aliexpress.android.aeflash.monitor.ui.c;
import com.taobao.monitor.impl.data.ViewUtils;
import com.taobao.monitor.impl.extension.ProcessExtensionManager;
import com.taobao.monitor.impl.extension.ViewProcessExtension;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.util.DeviceUtils;
import com.taobao.monitor.procedure.ViewToken;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CanvasCalculator implements ICalculator {
    private static final String TAG = "DrawCalculator2";
    private static final float TARGET_PERCENT = 0.8f;
    private final View container;
    private View masterView;
    private final Page page;
    private View rootView;
    private final HashSet<Drawable> drawableCache = new HashSet<>();
    private boolean editFocus = false;
    private boolean pageRootViewChanged = false;

    public CanvasCalculator(Page page, View view, View view2) {
        this.container = view;
        this.rootView = view2;
        this.page = page;
    }

    private float drawCalculate(View view, List<ViewInfo> list, View view2) {
        int viewCalculateType;
        View view3;
        if (ViewInfoCollector.checkBasicViewInfo(view, view2)) {
            if (view.getHeight() >= ViewUtils.screenHeight / 20) {
                if (view instanceof ViewStub) {
                    return 0.0f;
                }
                try {
                    if (ViewInfoCollector.isPageRootViewChange(view, view2)) {
                        this.rootView = view;
                        this.pageRootViewChanged = true;
                        return 0.0f;
                    }
                    if (ViewInfoCollector.isMasterView(view, view2)) {
                        this.masterView = view;
                        return 0.0f;
                    }
                    Object tag = view.getTag(ViewToken.APM_VIEW_TOKEN);
                    if (tag instanceof String) {
                        if (!ViewToken.APM_VIEW_VALID.equals(tag)) {
                            if (!ViewToken.APM_VIEW_IGNORE.equals(tag) && !ViewToken.APM_VIEW_INVALID.equals(tag)) {
                            }
                        }
                    }
                    ViewProcessExtension viewProcessExtension = ProcessExtensionManager.getInstance().getViewProcessExtension();
                    viewCalculateType = (viewProcessExtension == null || !viewProcessExtension.isValid()) ? 0 : viewProcessExtension.getViewCalculateType(this.page, view);
                    if (1 != viewCalculateType) {
                        if (3 != viewCalculateType && 2 != viewCalculateType) {
                            if (view instanceof ViewGroup) {
                                ViewGroup viewGroup = (ViewGroup) view;
                                if (ViewInfoCollector.isWebView(viewGroup)) {
                                    return ViewInfoCollector.isWebViewLoadFinish(viewGroup) ? 1.0f : 0.0f;
                                }
                                View[] children = ViewUtils.getChildren(viewGroup);
                                int length = children.length;
                                int i = 0;
                                int i2 = 0;
                                for (int i3 = 0; i3 < length && (view3 = children[i3]) != null; i3++) {
                                    if (3 != viewCalculateType) {
                                        i++;
                                        ArrayList arrayList = new ArrayList();
                                        if (drawCalculate(view3, arrayList, view2) > TARGET_PERCENT) {
                                            i2++;
                                            list.add(ViewInfo.obtain(view3, view2));
                                            Iterator it = arrayList.iterator();
                                            while (it.hasNext()) {
                                                ((ViewInfo) it.next()).recycle();
                                            }
                                        } else {
                                            list.addAll(arrayList);
                                        }
                                    }
                                }
                                if (view.getHeight() >= ViewUtils.screenHeight / 8 || ((!(viewGroup instanceof LinearLayout) && !(viewGroup instanceof RelativeLayout)) || i != i2 || i == 0)) {
                                    float fCalculate = new LineTreeCalculator(DeviceUtils.dip2px(30)).calculate(viewGroup, list, view2);
                                    if (fCalculate <= TARGET_PERCENT) {
                                        return fCalculate;
                                    }
                                }
                            } else if (!(view instanceof ImageView)) {
                                if (!(view instanceof TextView)) {
                                    boolean[] zArr = new boolean[1];
                                    float f = ViewInfoCollector.isViewLoadFinish(view, true, this.drawableCache, zArr) ? 1.0f : 0.0f;
                                    this.editFocus = zArr[0];
                                    return f;
                                }
                                if (3 != viewCalculateType) {
                                    if (view instanceof EditText) {
                                        this.editFocus = view.isFocusable();
                                        return 1.0f;
                                    }
                                    TextView textView = (TextView) view;
                                    if (!TextUtils.isEmpty(textView.getText()) || !TextUtils.isEmpty(textView.getHint())) {
                                    }
                                }
                            } else if (3 != viewCalculateType) {
                                Drawable drawable = ((ImageView) view).getDrawable();
                                int i4 = Build.VERSION.SDK_INT;
                                if (i4 >= 23 && a.a(drawable)) {
                                    drawable = c.a(b.a(drawable));
                                }
                                if (!isValidDrawable(drawable)) {
                                    Drawable background = view.getBackground();
                                    if (i4 >= 23 && a.a(background)) {
                                        background = c.a(b.a(drawable));
                                    }
                                    if (isValidDrawable(background)) {
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                    viewCalculateType = 0;
                }
            }
            return 1.0f;
        }
        return 0.0f;
    }

    private boolean isValidDrawable(Drawable drawable) {
        if (drawable != null) {
            boolean z = (drawable instanceof BitmapDrawable) || (drawable instanceof NinePatchDrawable) || (drawable instanceof AnimationDrawable) || (drawable instanceof ShapeDrawable) || (drawable instanceof PictureDrawable) || (drawable instanceof StateListDrawable) || (drawable instanceof ColorDrawable);
            int i = Build.VERSION.SDK_INT;
            boolean z2 = z || (drawable instanceof VectorDrawable);
            if (i < 28) {
                return z2;
            }
            if (z2 || a10.c.b(drawable)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.taobao.monitor.impl.data.calculator.ICalculator
    public CalculateResult calculate() {
        ArrayList arrayList = new ArrayList();
        float fDrawCalculate = drawCalculate(this.container, arrayList, this.rootView);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ViewInfo) it.next()).recycle();
        }
        this.drawableCache.clear();
        return new CalculateResult(CanvasCalculator.class, fDrawCalculate, this.editFocus, this.masterView, this.pageRootViewChanged ? this.rootView : null);
    }
}
