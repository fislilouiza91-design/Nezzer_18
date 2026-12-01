package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.ui.view.EndPointProgressBar;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.sky.user.widgets.SkyEditText;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a;
    public boolean b;
    public boolean c;

    public static final class a extends AnimatorListenerAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ View a;
        public final /* synthetic */ c0 b;

        public a(View view, c0 c0Var) {
            this.a = view;
            this.b = c0Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "393731043")) {
                iSurgeon.surgeon$dispatch("393731043", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animation");
                this.b.a = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1025991556")) {
                iSurgeon.surgeon$dispatch("-1025991556", new Object[]{this, animator});
                return;
            }
            kotlin.jvm.internal.i.f(animator, "animation");
            View view = this.a;
            if (view == null) {
                return;
            }
            view.setVisibility(0);
        }
    }

    public static void a(View view, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "241701343")) {
            iSurgeon.surgeon$dispatch("241701343", new Object[]{view, valueAnimator});
            return;
        }
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = iIntValue;
        }
        if (view == null) {
            return;
        }
        view.setLayoutParams(layoutParams);
    }

    public static void b(EndPointProgressBar endPointProgressBar, ValueAnimator valueAnimator) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1976639348")) {
            iSurgeon.surgeon$dispatch("1976639348", new Object[]{endPointProgressBar, valueAnimator});
            return;
        }
        if (endPointProgressBar != null) {
            try {
                Object animatedValue = valueAnimator.getAnimatedValue();
                kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                endPointProgressBar.setProgressNotNeedCallBack(((Integer) animatedValue).intValue());
                lVar = kotlin.l.a;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return;
            }
        } else {
            lVar = null;
        }
        Result.constructor-impl(lVar);
    }

    public final void c(int i, @Nullable final View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-600974739")) {
            iSurgeon.surgeon$dispatch("-600974739", new Object[]{this, view, Integer.valueOf(i)});
            return;
        }
        if (this.a) {
            return;
        }
        this.a = true;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.a0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                c0.a(view, valueAnimator);
            }
        });
        valueAnimatorOfInt.addListener(new a(view, this));
        valueAnimatorOfInt.start();
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1145221403") ? ((Boolean) iSurgeon.surgeon$dispatch("-1145221403", new Object[]{this})).booleanValue() : this.c;
    }

    public final void e(@NotNull JSONObject jSONObject, @Nullable EndPointProgressBar endPointProgressBar, @Nullable EndPointProgressBar endPointProgressBar2, @Nullable RemoteImageView remoteImageView, @Nullable AppCompatTextView appCompatTextView, @Nullable View view, @Nullable View view2, @Nullable View view3) {
        Integer integer;
        Object obj;
        Drawable background;
        Object obj2;
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "779788788")) {
            iSurgeon.surgeon$dispatch("779788788", new Object[]{this, jSONObject, endPointProgressBar, endPointProgressBar2, remoteImageView, appCompatTextView, view, view2, view3, null});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "cartData");
        JSONObject jSONObject2 = jSONObject.getJSONObject("extraProgressAtmos");
        if (jSONObject2 == null) {
            if (view == null) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        if (view2 != null) {
            view2.setVisibility(0);
        }
        if (view3 != null) {
            view3.setVisibility(8);
        }
        if (endPointProgressBar2 != null) {
            endPointProgressBar2.setProgressNotNeedCallBack(0);
        }
        String string = jSONObject2.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
        String string2 = jSONObject2.getString("textBgColor");
        if (string != null && appCompatTextView != null) {
            appCompatTextView.setText(Html.fromHtml(string));
        }
        if (string2 != null) {
            if (appCompatTextView != null) {
                try {
                    background = appCompatTextView.getBackground();
                } catch (Throwable th) {
                    obj2 = Result.constructor-impl(kotlin.g.a(th));
                }
            } else {
                background = null;
            }
            GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(Color.parseColor(string2));
                lVar = kotlin.l.a;
            } else {
                lVar = null;
            }
            obj2 = Result.constructor-impl(lVar);
            Result.box-impl(obj2);
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject("progressStyle");
        JSONArray jSONArray = jSONObject3 != null ? jSONObject3.getJSONArray("stageProgress") : null;
        if (jSONArray != null) {
            try {
                integer = jSONArray.getInteger(0);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
        } else {
            integer = null;
        }
        obj = Result.constructor-impl(integer);
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        int iIntValue = num != null ? num.intValue() : 0;
        JSONObject jSONObject4 = jSONObject3 != null ? jSONObject3.getJSONObject("ringProgressStyle") : null;
        if (endPointProgressBar != null) {
            String string3 = jSONObject4 != null ? jSONObject4.getString("startColor") : null;
            if (string3 == null) {
                string3 = "#FFDE52";
            }
            String string4 = jSONObject4 != null ? jSONObject4.getString("endColor") : null;
            if (string4 == null) {
                string4 = "#FFAA2B";
            }
            String string5 = jSONObject4 != null ? jSONObject4.getString("backgroundColor") : null;
            if (string5 == null) {
                string5 = "#F5F4EF";
            }
            endPointProgressBar.setProgressStyle(string3, string4, string5);
        }
        if (endPointProgressBar != null) {
            endPointProgressBar.setOnProgressChangeListener(new d0(endPointProgressBar, appCompatTextView, remoteImageView));
        }
        if (this.b || endPointProgressBar == null || iIntValue != endPointProgressBar.getProgress()) {
            this.b = false;
            this.c = false;
            if (endPointProgressBar != null) {
                endPointProgressBar.setProgress(iIntValue);
            }
            String string6 = jSONObject2.getString(AEDetailRichTextBannerItem.TYPE_ICON);
            if (remoteImageView != null) {
                remoteImageView.load(string6);
            }
            if (remoteImageView != null && com.aliexpress.service.utils.a.p(remoteImageView.getContext())) {
                remoteImageView.setScaleX(-1.0f);
            }
            if (view == null || view.getVisibility() != 8) {
                return;
            }
            c(com.aliexpress.service.utils.a.a(view.getContext(), 42.0f), view);
        }
    }

    public final void f(@Nullable JSONObject jSONObject, @Nullable final EndPointProgressBar endPointProgressBar, @Nullable EndPointProgressBar endPointProgressBar2, @Nullable AppCompatTextView appCompatTextView, @Nullable AppCompatTextView appCompatTextView2, @Nullable View view, @Nullable View view2, @Nullable View view3) {
        Integer integer;
        Object obj;
        Drawable background;
        Object obj2;
        Drawable background2;
        Object obj3;
        kotlin.l lVar;
        kotlin.l lVar2 = null;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-6240565")) {
            iSurgeon.surgeon$dispatch("-6240565", new Object[]{this, jSONObject, endPointProgressBar, endPointProgressBar2, appCompatTextView, appCompatTextView2, view, view2, view3, null});
            return;
        }
        if (jSONObject != null) {
            if (view2 != null) {
                view2.setVisibility(8);
            }
            if (view3 != null) {
                view3.setVisibility(0);
            }
            String string = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
            String string2 = jSONObject.getString("textBgColor");
            if (string != null && appCompatTextView2 != null) {
                appCompatTextView2.setText(Html.fromHtml(string));
            }
            if (string2 != null) {
                if (appCompatTextView2 != null) {
                    try {
                        background2 = appCompatTextView2.getBackground();
                    } catch (Throwable th) {
                        obj3 = Result.constructor-impl(kotlin.g.a(th));
                    }
                } else {
                    background2 = null;
                }
                GradientDrawable gradientDrawable = background2 instanceof GradientDrawable ? (GradientDrawable) background2 : null;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(Color.parseColor(string2));
                    lVar = kotlin.l.a;
                } else {
                    lVar = null;
                }
                obj3 = Result.constructor-impl(lVar);
                Result.box-impl(obj3);
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("progressStyle");
            JSONArray jSONArray = jSONObject2 != null ? jSONObject2.getJSONArray("stageProgress") : null;
            if (jSONArray != null) {
                try {
                    integer = jSONArray.getInteger(0);
                } catch (Throwable th2) {
                    obj = Result.constructor-impl(kotlin.g.a(th2));
                }
            } else {
                integer = null;
            }
            obj = Result.constructor-impl(integer);
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            int iIntValue = num != null ? num.intValue() : 0;
            JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("ringProgressStyle") : null;
            if (endPointProgressBar != null) {
                String string3 = jSONObject3 != null ? jSONObject3.getString("startColor") : null;
                if (string3 == null) {
                    string3 = "#FFDE52";
                }
                String string4 = jSONObject3 != null ? jSONObject3.getString("endColor") : null;
                if (string4 == null) {
                    string4 = "#FFAA2B";
                }
                String string5 = jSONObject3 != null ? jSONObject3.getString("backgroundColor") : null;
                if (string5 == null) {
                    string5 = "#F5F4EF";
                }
                endPointProgressBar.setProgressStyle(string3, string4, string5);
            }
            if (endPointProgressBar2 != null) {
                String string6 = jSONObject3 != null ? jSONObject3.getString("startColor") : null;
                if (string6 == null) {
                    string6 = "#FFDE52";
                }
                String string7 = jSONObject3 != null ? jSONObject3.getString("startColor") : null;
                if (string7 == null) {
                    string7 = "#FFDE52";
                }
                String string8 = jSONObject3 != null ? jSONObject3.getString("startColor") : null;
                endPointProgressBar2.setProgressStyle(string6, string7, string8 != null ? string8 : "#FFDE52");
            }
            if (this.b || endPointProgressBar == null || iIntValue != endPointProgressBar.getProgress()) {
                this.b = false;
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(endPointProgressBar != null ? endPointProgressBar.getProgress() : 0, iIntValue);
                kotlin.jvm.internal.i.e(valueAnimatorOfInt, "ofInt(pbFullDiscProgress?.progress ?: 0, progress)");
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.setInterpolator(new AccelerateInterpolator());
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.b0
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        switch (i) {
                            case 0:
                                c0.b((EndPointProgressBar) endPointProgressBar, valueAnimator);
                                break;
                            default:
                                SkyEditText.a(endPointProgressBar, valueAnimator);
                                break;
                        }
                    }
                });
                valueAnimatorOfInt.start();
                String string9 = jSONObject.getString("midText");
                String string10 = jSONObject.getString("midBgColor");
                if (string9 != null && appCompatTextView != null) {
                    appCompatTextView.setText(Html.fromHtml(string9));
                }
                if (string10 != null) {
                    if (appCompatTextView != null) {
                        try {
                            background = appCompatTextView.getBackground();
                        } catch (Throwable th3) {
                            obj2 = Result.constructor-impl(kotlin.g.a(th3));
                        }
                    } else {
                        background = null;
                    }
                    GradientDrawable gradientDrawable2 = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                    if (gradientDrawable2 != null) {
                        gradientDrawable2.setColor(Color.parseColor(string10));
                        lVar2 = kotlin.l.a;
                    }
                    obj2 = Result.constructor-impl(lVar2);
                    Result.box-impl(obj2);
                }
                if (view == null || view.getVisibility() != 8) {
                    return;
                }
                c(com.aliexpress.service.utils.a.a(view.getContext(), 42.0f), view);
            }
        }
    }
}
