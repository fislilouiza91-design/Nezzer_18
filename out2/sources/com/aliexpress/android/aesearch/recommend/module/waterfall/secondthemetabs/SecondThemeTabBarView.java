package com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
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
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001&B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0013\u0010\u0014R0\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR6\u0010$\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/waterfall/secondthemetabs/SecondThemeTabBarView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/MotionEvent;", "ev", InitSecurityBridge.BLANK_STRING, "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", InitSecurityBridge.BLANK_STRING, "Lcz/a;", "tabs", "Lkotlin/l;", "setTabs", "(Ljava/util/List;)V", "Lkotlin/Function1;", "b", "Lkv1/l;", "getOnTabClick", "()Lkv1/l;", "setOnTabClick", "(Lkv1/l;)V", "onTabClick", "Lkotlin/Function2;", "c", "Lkv1/p;", "getOnTabExpose", "()Lkv1/p;", "setOnTabExpose", "(Lkv1/p;)V", "onTabExpose", "Companion", "a", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SecondThemeTabBarView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final a a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public l<? super Integer, kotlin.l> onTabClick;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public p<? super cz.a, ? super Integer, kotlin.l> onTabExpose;
    public float d;
    public float e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SecondThemeTabBarView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@NotNull MotionEvent ev2) {
        ViewParent parent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "410866243")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("410866243", new Object[]{this, ev2})).booleanValue();
        }
        i.f(ev2, "ev");
        int actionMasked = ev2.getActionMasked();
        if (actionMasked == 0) {
            this.d = ev2.getX();
            this.e = ev2.getY();
            ViewParent parent2 = getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(true);
            }
        } else if (actionMasked == 2 && Math.abs(ev2.getY() - this.e) > Math.abs(ev2.getX() - this.d) && (parent = getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Nullable
    public final l<Integer, kotlin.l> getOnTabClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1960255417") ? (l) iSurgeon.surgeon$dispatch("1960255417", new Object[]{this}) : this.onTabClick;
    }

    @Nullable
    public final p<cz.a, Integer, kotlin.l> getOnTabExpose() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "838405248") ? (p) iSurgeon.surgeon$dispatch("838405248", new Object[]{this}) : this.onTabExpose;
    }

    public final void setOnTabClick(@Nullable l<? super Integer, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1862922627")) {
            iSurgeon.surgeon$dispatch("-1862922627", new Object[]{this, lVar});
        } else {
            this.onTabClick = lVar;
        }
    }

    public final void setOnTabExpose(@Nullable p<? super cz.a, ? super Integer, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1123693364")) {
            iSurgeon.surgeon$dispatch("-1123693364", new Object[]{this, pVar});
        } else {
            this.onTabExpose = pVar;
        }
    }

    public final void setTabs(@NotNull List<cz.a> tabs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "678828444")) {
            iSurgeon.surgeon$dispatch("678828444", new Object[]{this, tabs});
        } else {
            i.f(tabs, "tabs");
            this.a.submitList(tabs);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SecondThemeTabBarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ SecondThemeTabBarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.SecondThemeTabBarView$1] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.SecondThemeTabBarView$adapter$1] */
    @JvmOverloads
    public SecondThemeTabBarView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        a aVar = new a(new l<Integer, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.SecondThemeTabBarView$adapter$1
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
                if (InstrumentAPI.support(iSurgeon, "344902420")) {
                    iSurgeon.surgeon$dispatch("344902420", new Object[]{this, Integer.valueOf(i2)});
                    return;
                }
                l<Integer, kotlin.l> onTabClick = this.this$0.getOnTabClick();
                if (onTabClick != null) {
                    onTabClick.invoke(Integer.valueOf(i2));
                }
            }
        });
        this.a = aVar;
        LayoutInflater.from(context).inflate(2131560591, (ViewGroup) this, true);
        RecyclerView recyclerViewB = new iy.a(this).b(2131366281);
        i.c(recyclerViewB);
        RecyclerView recyclerView = recyclerViewB;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        aVar.q(new p<cz.a, Integer, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.SecondThemeTabBarView.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((cz.a) obj, ((Number) obj2).intValue());
                return kotlin.l.a;
            }

            public final void invoke(@NotNull cz.a aVar2, int i2) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "875881850")) {
                    iSurgeon.surgeon$dispatch("875881850", new Object[]{this, aVar2, Integer.valueOf(i2)});
                    return;
                }
                i.f(aVar2, "item");
                p<cz.a, Integer, kotlin.l> onTabExpose = SecondThemeTabBarView.this.getOnTabExpose();
                if (onTabExpose != null) {
                    onTabExpose.invoke(aVar2, Integer.valueOf(i2));
                }
            }
        });
        recyclerView.setAdapter(aVar);
        recyclerView.addItemDecoration(new a.C0043a((int) (6 * context.getResources().getDisplayMetrics().density)));
        recyclerView.setNestedScrollingEnabled(false);
    }
}
