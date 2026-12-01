package com.ahe.android.hybridengine.util;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatTextView;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.jscore.sdk.module.timer.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.ranges.h;
import o6.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u5.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class DebugInfoHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/ahe/android/hybridengine/util/DebugInfoHelper$DebugBadgeView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/ahe/android/hybridengine/AHERootView;", "rootView", "Lkotlin/l;", "bind", "(Lcom/ahe/android/hybridengine/AHERootView;)V", "ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class DebugBadgeView extends AppCompatTextView {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public AHERootView f5349a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DebugBadgeView(@NotNull Context context) {
            super(context);
            i.f(context, "context");
        }

        public static void a(DebugBadgeView debugBadgeView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1761960385")) {
                iSurgeon.surgeon$dispatch("1761960385", new Object[]{debugBadgeView});
            } else {
                debugBadgeView.b();
            }
        }

        public final void b() {
            ViewGroup.LayoutParams layoutParams;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2039355825")) {
                iSurgeon.surgeon$dispatch("2039355825", new Object[]{this});
                return;
            }
            AHERootView aHERootView = this.f5349a;
            if (aHERootView == null || aHERootView.getWidth() == 0 || aHERootView.getHeight() == 0 || (layoutParams = getLayoutParams()) == null) {
                return;
            }
            measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824));
            boolean z10 = aHERootView.getLayoutDirection() == 1;
            int paddingLeft = aHERootView.getPaddingLeft();
            int width = z10 ? paddingLeft : (aHERootView.getWidth() - aHERootView.getPaddingRight()) - getMeasuredWidth();
            int width2 = aHERootView.getWidth() - getMeasuredWidth();
            if (width2 < paddingLeft) {
                width2 = paddingLeft;
            }
            int iB = h.b(width, paddingLeft, width2);
            int paddingTop = aHERootView.getPaddingTop();
            layout(iB, paddingTop, getMeasuredWidth() + iB, getMeasuredHeight() + paddingTop);
            if (aHERootView.getChildAt(aHERootView.getChildCount() - 1) != this) {
                bringToFront();
            }
        }

        public final void bind(@NotNull AHERootView rootView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "245460609")) {
                iSurgeon.surgeon$dispatch("245460609", new Object[]{this, rootView});
                return;
            }
            i.f(rootView, "rootView");
            if (this.f5349a == rootView) {
                b();
            } else {
                this.f5349a = rootView;
                rootView.post(new b(this, 2));
            }
        }
    }

    public static void a(DebugInfoHelper debugInfoHelper, AHERootView aHERootView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1923127301")) {
            iSurgeon.surgeon$dispatch("-1923127301", new Object[]{debugInfoHelper, aHERootView, view});
            return;
        }
        i.f(debugInfoHelper, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "426749429")) {
            iSurgeon2.surgeon$dispatch("426749429", new Object[]{debugInfoHelper, aHERootView});
            return;
        }
        if (AHEngine.y()) {
            AHEWidgetNode expandWidgetNode = aHERootView.getExpandWidgetNode();
            AHERuntimeContext aHERuntimeContext = expandWidgetNode == null ? null : expandWidgetNode.getAHERuntimeContext();
            AHETemplateItem aHETemplateItemK = aHERuntimeContext == null ? null : aHERuntimeContext.k();
            String strM = aHERuntimeContext != null ? aHERuntimeContext.m() : null;
            if (aHETemplateItemK == null || strM == null || strM.length() == 0) {
                Toast.makeText(aHERootView.getContext(), "AHE 调试信息暂不可用", 0).show();
                return;
            }
            e eVar = new e();
            Context context = aHERootView.getContext();
            i.e(context, "rootView.context");
            eVar.i(context, aHETemplateItemK, aHERuntimeContext.t(), strM);
        }
    }

    public final void b(@NotNull Context context, @NotNull AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "660839643")) {
            iSurgeon.surgeon$dispatch("660839643", new Object[]{this, context, aHERootView});
            return;
        }
        i.f(context, "context");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "620843172") ? ((Boolean) iSurgeon2.surgeon$dispatch("620843172", new Object[]{this, context})).booleanValue() : context.getSharedPreferences("com.alibaba.aliexpresshd", 0).getBoolean("switch_show_corner_mask", false)) {
            View viewFindViewWithTag = aHERootView.findViewWithTag("ahe_debug_corner_badge");
            if (viewFindViewWithTag != null) {
                if (viewFindViewWithTag instanceof DebugBadgeView) {
                    ((DebugBadgeView) viewFindViewWithTag).bind(aHERootView);
                    return;
                }
                return;
            }
            DebugBadgeView debugBadgeView = new DebugBadgeView(context);
            debugBadgeView.setLayoutParams(new FrameLayout.LayoutParams(c(context, 32), c(context, 16), 8388661));
            debugBadgeView.setTag("ahe_debug_corner_badge");
            debugBadgeView.setText("AHE");
            debugBadgeView.setTextColor(-65536);
            debugBadgeView.setTextSize(11.0f);
            debugBadgeView.setTypeface(Typeface.DEFAULT_BOLD);
            debugBadgeView.setGravity(17);
            debugBadgeView.setContentDescription("AHE 调试信息");
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.argb(80, 255, 255, 0));
            gradientDrawable.setCornerRadius(c(context, 4));
            l lVar = l.a;
            debugBadgeView.setBackground(gradientDrawable);
            debugBadgeView.setOnClickListener(new com.aliexpress.android.moduleaisku.ui.l(this, aHERootView, 3));
            aHERootView.addView(debugBadgeView);
            debugBadgeView.bind(aHERootView);
        }
    }

    public final int c(Context context, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1338807375") ? ((Integer) iSurgeon.surgeon$dispatch("1338807375", new Object[]{this, context, Integer.valueOf(i10)})).intValue() : d.c(context, i10);
    }
}
