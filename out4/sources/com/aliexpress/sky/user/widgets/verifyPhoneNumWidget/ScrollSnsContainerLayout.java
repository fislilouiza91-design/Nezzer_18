package com.aliexpress.sky.user.widgets.verifyPhoneNumWidget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ScrollSnsContainerLayout extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ List a;

        public a(List list) {
            this.a = list;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            LinearLayout.LayoutParams layoutParams;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1452855400")) {
                iSurgeon.surgeon$dispatch("-1452855400", new Object[]{this});
                return;
            }
            ScrollSnsContainerLayout scrollSnsContainerLayout = ScrollSnsContainerLayout.this;
            scrollSnsContainerLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            scrollSnsContainerLayout.a = scrollSnsContainerLayout.getMeasuredWidth();
            int iApplyDimension = (int) TypedValue.applyDimension(1, 54.0f, scrollSnsContainerLayout.getResources().getDisplayMetrics());
            int iApplyDimension2 = (int) TypedValue.applyDimension(1, 54.0f, scrollSnsContainerLayout.getResources().getDisplayMetrics());
            List list = this.a;
            if (list.size() < 4) {
                scrollSnsContainerLayout.removeAllViews();
                for (int i = 0; i < list.size(); i++) {
                    ViewGroup.LayoutParams layoutParams2 = ((View) list.get(i)).getLayoutParams();
                    if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                        layoutParams = (LinearLayout.LayoutParams) layoutParams2;
                        layoutParams.weight = 10.0f;
                    } else {
                        layoutParams = new LinearLayout.LayoutParams(iApplyDimension, iApplyDimension2, 10.0f);
                    }
                    scrollSnsContainerLayout.addView((View) list.get(i), layoutParams);
                }
                return;
            }
            if (list.size() != 4) {
                scrollSnsContainerLayout.removeAllViews();
                int paddingLeft = ((int) (((double) (scrollSnsContainerLayout.a - scrollSnsContainerLayout.getPaddingLeft())) - (((double) iApplyDimension) * 4.5d))) / 4;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    ViewGroup.LayoutParams layoutParams3 = ((View) list.get(i2)).getLayoutParams();
                    LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : new LinearLayout.LayoutParams(iApplyDimension, iApplyDimension2);
                    if (i2 == 0) {
                        layoutParams4.setMargins(0, 0, 0, 0);
                    } else if (ScrollSnsContainerLayout.access$100(scrollSnsContainerLayout)) {
                        layoutParams4.setMargins(0, 0, paddingLeft, 0);
                    } else {
                        layoutParams4.setMargins(paddingLeft, 0, 0, 0);
                    }
                    scrollSnsContainerLayout.addView((View) list.get(i2), layoutParams4);
                }
                return;
            }
            scrollSnsContainerLayout.removeAllViews();
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ViewGroup.LayoutParams layoutParams5 = ((View) list.get(i4)).getLayoutParams();
                if (layoutParams5 instanceof LinearLayout.LayoutParams) {
                    int i5 = layoutParams5.width;
                    if (i5 > 0) {
                        i3 += i5;
                    }
                } else {
                    ((View) list.get(i4)).setLayoutParams(new LinearLayout.LayoutParams(iApplyDimension, iApplyDimension2));
                }
                i3 += iApplyDimension;
            }
            int iMax = Math.max((((scrollSnsContainerLayout.a - scrollSnsContainerLayout.getPaddingLeft()) - scrollSnsContainerLayout.getPaddingRight()) - i3) / 3, (int) TypedValue.applyDimension(1, 12.0f, scrollSnsContainerLayout.getResources().getDisplayMetrics()));
            for (int i6 = 0; i6 < list.size(); i6++) {
                LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) ((View) list.get(i6)).getLayoutParams();
                if (i6 == 0) {
                    layoutParams6.setMargins(0, 0, 0, 0);
                } else if (ScrollSnsContainerLayout.access$100(scrollSnsContainerLayout)) {
                    layoutParams6.setMargins(0, 0, iMax, 0);
                } else {
                    layoutParams6.setMargins(iMax, 0, 0, 0);
                }
                scrollSnsContainerLayout.addView((View) list.get(i6));
            }
        }
    }

    public ScrollSnsContainerLayout(Context context) {
        super(context);
    }

    public static boolean access$100(ScrollSnsContainerLayout scrollSnsContainerLayout) {
        scrollSnsContainerLayout.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-608179619")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-608179619", new Object[]{scrollSnsContainerLayout})).booleanValue();
        }
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }

    public synchronized void addSnsViews(List<View> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "391621171")) {
            iSurgeon.surgeon$dispatch("391621171", new Object[]{this, list});
            return;
        }
        if (list != null && list.size() > 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new a(list));
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2099132576")) {
            iSurgeon.surgeon$dispatch("2099132576", new Object[]{this});
        } else {
            super.removeAllViews();
        }
    }

    public ScrollSnsContainerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScrollSnsContainerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
