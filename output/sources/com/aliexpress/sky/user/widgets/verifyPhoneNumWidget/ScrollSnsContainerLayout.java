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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40357a;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f40358a;

        public a(List list) {
            this.f40358a = list;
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
            scrollSnsContainerLayout.f40357a = scrollSnsContainerLayout.getMeasuredWidth();
            int iApplyDimension = (int) TypedValue.applyDimension(1, 54.0f, scrollSnsContainerLayout.getResources().getDisplayMetrics());
            int iApplyDimension2 = (int) TypedValue.applyDimension(1, 54.0f, scrollSnsContainerLayout.getResources().getDisplayMetrics());
            List list = this.f40358a;
            if (list.size() < 4) {
                scrollSnsContainerLayout.removeAllViews();
                for (int i12 = 0; i12 < list.size(); i12++) {
                    ViewGroup.LayoutParams layoutParams2 = ((View) list.get(i12)).getLayoutParams();
                    if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                        layoutParams = (LinearLayout.LayoutParams) layoutParams2;
                        layoutParams.weight = 10.0f;
                    } else {
                        layoutParams = new LinearLayout.LayoutParams(iApplyDimension, iApplyDimension2, 10.0f);
                    }
                    scrollSnsContainerLayout.addView((View) list.get(i12), layoutParams);
                }
                return;
            }
            if (list.size() != 4) {
                scrollSnsContainerLayout.removeAllViews();
                int paddingLeft = ((int) (((double) (scrollSnsContainerLayout.f40357a - scrollSnsContainerLayout.getPaddingLeft())) - (((double) iApplyDimension) * 4.5d))) / 4;
                for (int i13 = 0; i13 < list.size(); i13++) {
                    ViewGroup.LayoutParams layoutParams3 = ((View) list.get(i13)).getLayoutParams();
                    LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : new LinearLayout.LayoutParams(iApplyDimension, iApplyDimension2);
                    if (i13 == 0) {
                        layoutParams4.setMargins(0, 0, 0, 0);
                    } else if (ScrollSnsContainerLayout.access$100(scrollSnsContainerLayout)) {
                        layoutParams4.setMargins(0, 0, paddingLeft, 0);
                    } else {
                        layoutParams4.setMargins(paddingLeft, 0, 0, 0);
                    }
                    scrollSnsContainerLayout.addView((View) list.get(i13), layoutParams4);
                }
                return;
            }
            scrollSnsContainerLayout.removeAllViews();
            int i14 = 0;
            for (int i15 = 0; i15 < list.size(); i15++) {
                ViewGroup.LayoutParams layoutParams5 = ((View) list.get(i15)).getLayoutParams();
                if (layoutParams5 instanceof LinearLayout.LayoutParams) {
                    int i16 = layoutParams5.width;
                    if (i16 > 0) {
                        i14 += i16;
                    }
                } else {
                    ((View) list.get(i15)).setLayoutParams(new LinearLayout.LayoutParams(iApplyDimension, iApplyDimension2));
                }
                i14 += iApplyDimension;
            }
            int iMax = Math.max((((scrollSnsContainerLayout.f40357a - scrollSnsContainerLayout.getPaddingLeft()) - scrollSnsContainerLayout.getPaddingRight()) - i14) / 3, (int) TypedValue.applyDimension(1, 12.0f, scrollSnsContainerLayout.getResources().getDisplayMetrics()));
            for (int i17 = 0; i17 < list.size(); i17++) {
                LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) ((View) list.get(i17)).getLayoutParams();
                if (i17 == 0) {
                    layoutParams6.setMargins(0, 0, 0, 0);
                } else if (ScrollSnsContainerLayout.access$100(scrollSnsContainerLayout)) {
                    layoutParams6.setMargins(0, 0, iMax, 0);
                } else {
                    layoutParams6.setMargins(iMax, 0, 0, 0);
                }
                scrollSnsContainerLayout.addView((View) list.get(i17));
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

    public ScrollSnsContainerLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
    }
}
