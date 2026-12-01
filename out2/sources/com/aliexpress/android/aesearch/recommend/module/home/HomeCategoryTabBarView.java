package com.aliexpress.android.aesearch.recommend.module.home;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R0\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/home/HomeCategoryTabBarView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "onAttachedToWindow", "()V", InitSecurityBridge.BLANK_STRING, "Lkz/b;", "tabs", "selectedIndex", "setTabs", "(Ljava/util/List;I)V", "position", "setSelected", "(I)V", "Lkotlin/Function1;", "c", "Lkv1/l;", "getOnTabClick", "()Lkv1/l;", "setOnTabClick", "(Lkv1/l;)V", "onTabClick", InitSecurityBridge.BLANK_STRING, "d", "Ljava/lang/String;", "getPageName", "()Ljava/lang/String;", "setPageName", "(Ljava/lang/String;)V", "pageName", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HomeCategoryTabBarView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RecyclerView a;

    @NotNull
    public final b b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public l<? super Integer, kotlin.l> onTabClick;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public String pageName;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HomeCategoryTabBarView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public static void a(HomeCategoryTabBarView homeCategoryTabBarView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1463824372")) {
            iSurgeon.surgeon$dispatch("1463824372", new Object[]{homeCategoryTabBarView});
        } else {
            homeCategoryTabBarView.requestLayout();
        }
    }

    @Nullable
    public final l<Integer, kotlin.l> getOnTabClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1098892981") ? (l) iSurgeon.surgeon$dispatch("-1098892981", new Object[]{this}) : this.onTabClick;
    }

    @NotNull
    public final String getPageName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2049735191") ? (String) iSurgeon.surgeon$dispatch("2049735191", new Object[]{this}) : this.pageName;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1834279741")) {
            iSurgeon.surgeon$dispatch("-1834279741", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        if (getMeasuredHeight() == 0) {
            post(new au0.b(this, 1));
        }
    }

    public final void setOnTabClick(@Nullable l<? super Integer, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2087724843")) {
            iSurgeon.surgeon$dispatch("2087724843", new Object[]{this, lVar});
        } else {
            this.onTabClick = lVar;
        }
    }

    public final void setPageName(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-765046361")) {
            iSurgeon.surgeon$dispatch("-765046361", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.pageName = str;
        }
    }

    public final void setSelected(int position) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1371739673")) {
            iSurgeon.surgeon$dispatch("-1371739673", new Object[]{this, Integer.valueOf(position)});
        } else {
            this.b.q(position);
            this.a.smoothScrollToPosition(position);
        }
    }

    public final void setTabs(@NotNull List<kz.b> tabs, int selectedIndex) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-845044871")) {
            iSurgeon.surgeon$dispatch("-845044871", new Object[]{this, tabs, Integer.valueOf(selectedIndex)});
        } else {
            i.f(tabs, "tabs");
            this.b.p(selectedIndex, tabs);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HomeCategoryTabBarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ HomeCategoryTabBarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.aliexpress.android.aesearch.recommend.module.home.HomeCategoryTabBarView$adapter$1] */
    @JvmOverloads
    public HomeCategoryTabBarView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        b bVar = new b(new l<Integer, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.home.HomeCategoryTabBarView$adapter$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return kotlin.l.a;
            }

            public final void invoke(int i2) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "294851778")) {
                    iSurgeon.surgeon$dispatch("294851778", new Object[]{this, Integer.valueOf(i2)});
                    return;
                }
                l<Integer, kotlin.l> onTabClick = this.this$0.getOnTabClick();
                if (onTabClick != null) {
                    onTabClick.invoke(Integer.valueOf(i2));
                }
            }
        });
        this.b = bVar;
        this.pageName = InitSecurityBridge.BLANK_STRING;
        LayoutInflater.from(context).inflate(2131560587, (ViewGroup) this, true);
        RecyclerView recyclerViewB = new iy.a(this).b(2131365732);
        i.c(recyclerViewB);
        RecyclerView recyclerView = recyclerViewB;
        this.a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        recyclerView.setAdapter(bVar);
    }
}
