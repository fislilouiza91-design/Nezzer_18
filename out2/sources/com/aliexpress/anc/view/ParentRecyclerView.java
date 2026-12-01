package com.aliexpress.anc.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.core.view.d0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import au0.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.view.ParentRecyclerView;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.lang.reflect.Field;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wt.d;
import wt.f;
import wt.i;
import xt.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\\B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010 \u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b \u0010!J/\u0010%\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b%\u0010&J;\u0010(\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010'\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010)J9\u0010*\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b*\u0010+J/\u0010.\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010/J?\u0010 \u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u00100J/\u00101\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u000b2\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\u000b2\b\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\u000b2\b\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u000b¢\u0006\u0004\bA\u0010\rJ\u0015\u0010C\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020\u0013¢\u0006\u0004\bC\u0010DJ/\u0010I\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\u00072\u0006\u0010H\u001a\u00020\u0007H\u0014¢\u0006\u0004\bI\u0010JJ'\u0010K\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0016¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020\u000b¢\u0006\u0004\bM\u0010\rR$\u0010T\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010[\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010Z¨\u0006]"}, d2 = {"Lcom/aliexpress/anc/view/ParentRecyclerView;", "Lcom/aliexpress/anc/view/BaseAncRecyclerView;", "Landroidx/core/view/d0;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "onAttachedToWindow", "()V", "Landroid/view/MotionEvent;", "event", InitSecurityBridge.BLANK_STRING, "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/view/View;", "target", "dx", "dy", InitSecurityBridge.BLANK_STRING, "consumed", "type", "onNestedPreScroll", "(Landroid/view/View;II[II)V", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "onNestedScroll", "(Landroid/view/View;IIIII[I)V", InitSecurityBridge.BLANK_STRING, "velocityX", "velocityY", "onNestedFling", "(Landroid/view/View;FFZ)Z", "offsetInWindow", "dispatchNestedPreScroll", "(II[I[II)Z", "dispatchNestedScroll", "(IIII[I)Z", "child", "axes", "onStartNestedScroll", "(Landroid/view/View;Landroid/view/View;II)Z", "(Landroid/view/View;IIIII)V", "onNestedScrollAccepted", "(Landroid/view/View;Landroid/view/View;II)V", "onStopNestedScroll", "(Landroid/view/View;I)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "setInnerRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroidx/viewpager/widget/ViewPager;", "viewPager", "setInnerViewPager", "(Landroidx/viewpager/widget/ViewPager;)V", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager2", "setInnerViewPager2", "(Landroidx/viewpager2/widget/ViewPager2;)V", "resetInnerScroll", "childPagerContainer", "setChildPagerContainer", "(Landroid/view/View;)V", "l", "t", "oldl", "oldt", "onScrollChanged", "(IIII)V", "onNestedPreFling", "(Landroid/view/View;FF)Z", "scrollInnerRVToTop", "Lxt/b;", "Lxt/b;", "getAdjustHeight", "()Lxt/b;", "setAdjustHeight", "(Lxt/b;)V", "adjustHeight", "x", "Z", "getCloseGapStrategy", "()Z", "setCloseGapStrategy", "(Z)V", "closeGapStrategy", "a", "anc-recyclerview_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class ParentRecyclerView extends BaseAncRecyclerView implements d0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public View m;

    @Nullable
    public RecyclerView n;

    @Nullable
    public ViewPager o;

    @Nullable
    public ViewPager2 p;
    public boolean q;
    public boolean r;

    @NotNull
    public final int[] s;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    public xt.b adjustHeight;
    public boolean u;

    @NotNull
    public final i v;

    @NotNull
    public final b w;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public boolean closeGapStrategy;

    public final class a extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1119224642")) {
                iSurgeon.surgeon$dispatch("1119224642", new Object[]{this, recyclerView, Integer.valueOf(i)});
                return;
            }
            kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i);
            ParentRecyclerView parentRecyclerView = ParentRecyclerView.this;
            if (parentRecyclerView.getCloseGapStrategy() && parentRecyclerView.u && i == 0) {
                parentRecyclerView.u = false;
                RecyclerView recyclerViewH = parentRecyclerView.h();
                RecyclerView.LayoutManager layoutManager = recyclerViewH == null ? null : recyclerViewH.getLayoutManager();
                StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager instanceof StaggeredGridLayoutManager ? (StaggeredGridLayoutManager) layoutManager : null;
                if (staggeredGridLayoutManager == null) {
                    return;
                }
                staggeredGridLayoutManager.invalidateSpanAssignments();
            }
        }
    }

    public static final class b implements View.OnAttachStateChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1692100454")) {
                iSurgeon.surgeon$dispatch("1692100454", new Object[]{this, view});
            } else {
                ParentRecyclerView.this.e();
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1560565149")) {
                iSurgeon.surgeon$dispatch("-1560565149", new Object[]{this, view});
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ParentRecyclerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void d(ParentRecyclerView parentRecyclerView, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "129231118")) {
            iSurgeon.surgeon$dispatch("129231118", new Object[]{parentRecyclerView, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
        } else {
            parentRecyclerView.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setChildPagerContainer$lambda-4, reason: not valid java name */
    public static final void m98setChildPagerContainer$lambda4(ParentRecyclerView parentRecyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-402803397")) {
            iSurgeon.surgeon$dispatch("-402803397", new Object[]{parentRecyclerView});
        } else {
            kotlin.jvm.internal.i.f(parentRecyclerView, "this$0");
            parentRecyclerView.e();
        }
    }

    public boolean dispatchNestedPreScroll(int dx2, int dy2, @Nullable int[] consumed, @Nullable int[] offsetInWindow, int type) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2007565812") ? ((Boolean) iSurgeon.surgeon$dispatch("2007565812", new Object[]{this, Integer.valueOf(dx2), Integer.valueOf(dy2), consumed, offsetInWindow, Integer.valueOf(type)})).booleanValue() : g(dx2, dy2, consumed, offsetInWindow, type, true);
    }

    public boolean dispatchNestedScroll(int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, @Nullable int[] offsetInWindow) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-191544696") ? ((Boolean) iSurgeon.surgeon$dispatch("-191544696", new Object[]{this, Integer.valueOf(dxConsumed), Integer.valueOf(dyConsumed), Integer.valueOf(dxUnconsumed), Integer.valueOf(dyUnconsumed), offsetInWindow})).booleanValue() : super.dispatchNestedScroll(dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, offsetInWindow);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e() {
        ViewGroup.LayoutParams layoutParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1470222052")) {
            iSurgeon.surgeon$dispatch("1470222052", new Object[]{this});
            return;
        }
        View view = this.m;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        xt.b bVar = this.adjustHeight;
        Integer numValueOf = bVar == null ? null : Integer.valueOf(bVar.a(getHeight(), view));
        int height = numValueOf == null ? getHeight() : numValueOf.intValue();
        if (height != layoutParams.height) {
            layoutParams.height = height;
            view.setLayoutParams(layoutParams);
        }
    }

    public final RecyclerView f(View view) {
        ViewGroup viewGroup;
        int childCount;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "264855502")) {
            return (RecyclerView) iSurgeon.surgeon$dispatch("264855502", new Object[]{this, view});
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        if (!(view instanceof ViewGroup) || (childCount = (viewGroup = (ViewGroup) view).getChildCount()) <= 0) {
            return null;
        }
        while (true) {
            int i2 = i + 1;
            RecyclerView recyclerViewF = f(viewGroup.getChildAt(i));
            if (recyclerViewF != null) {
                return recyclerViewF;
            }
            if (i2 >= childCount) {
                return null;
            }
            i = i2;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean g(int i, int i2, int[] iArr, int[] iArr2, int i3, boolean z) {
        RecyclerView recyclerViewH;
        RecyclerView recyclerViewH2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2105043688")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2105043688", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), iArr, iArr2, Integer.valueOf(i3), Boolean.valueOf(z)})).booleanValue();
        }
        boolean zDispatchNestedPreScroll = super.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
        View view = this.m;
        if (view != null && view.getParent() != null) {
            int i4 = iArr != null ? iArr[1] : 0;
            i iVar = this.v;
            if (i2 > 0) {
                int height = getHeight();
                View view2 = this.m;
                kotlin.jvm.internal.i.c(view2);
                int height2 = height - view2.getHeight();
                View view3 = this.m;
                kotlin.jvm.internal.i.c(view3);
                if (view3.getTop() >= height2 && z) {
                    View view4 = this.m;
                    kotlin.jvm.internal.i.c(view4);
                    int top = (i2 - (view4.getTop() - height2)) - i4;
                    if (top > 0 && (recyclerViewH2 = h()) != null && recyclerViewH2.canScrollVertically(1)) {
                        RecyclerView recyclerViewH3 = h();
                        if (recyclerViewH3 != null) {
                            recyclerViewH3.scrollBy(i, top);
                        }
                        iVar.j(top);
                        kotlin.jvm.internal.i.c(iArr);
                        iArr[1] = top + i4;
                        return true;
                    }
                    if (height2 > 0) {
                        View view5 = this.m;
                        kotlin.jvm.internal.i.c(view5);
                        int top2 = (i2 - (view5.getTop() - height2)) - i4;
                        if (top2 > 0) {
                            RecyclerView recyclerViewH4 = h();
                            if (recyclerViewH4 != null) {
                                recyclerViewH4.scrollBy(i, top2);
                            }
                            iVar.j(top2);
                            kotlin.jvm.internal.i.c(iArr);
                            iArr[1] = top2 + i4;
                            return true;
                        }
                    }
                }
            } else if (i2 - i4 < 0 && (recyclerViewH = h()) != null && recyclerViewH.canScrollVertically(-1)) {
                recyclerViewH.scrollBy(i, i2);
                iVar.j(i2);
                kotlin.jvm.internal.i.c(iArr);
                iArr[1] = i2;
                return true;
            }
        }
        return zDispatchNestedPreScroll;
    }

    @Nullable
    public final xt.b getAdjustHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1421888999") ? (xt.b) iSurgeon.surgeon$dispatch("-1421888999", new Object[]{this}) : this.adjustHeight;
    }

    public final boolean getCloseGapStrategy() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-103328077") ? ((Boolean) iSurgeon.surgeon$dispatch("-103328077", new Object[]{this})).booleanValue() : this.closeGapStrategy;
    }

    public final RecyclerView h() {
        RecyclerView.LayoutManager layoutManager;
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-632092357")) {
            return (RecyclerView) iSurgeon.surgeon$dispatch("-632092357", new Object[]{this});
        }
        try {
            RecyclerView recyclerView = this.n;
            if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && layoutManager.canScrollHorizontally() && (view = this.m) != null) {
                i(view);
            }
            ViewPager viewPager = this.o;
            ViewPager2 viewPager2 = this.p;
            if (viewPager == null) {
                if (viewPager2 == null) {
                    RecyclerView recyclerView2 = this.n;
                    if (recyclerView2 != null) {
                        return recyclerView2;
                    }
                    return null;
                }
                Field declaredField = ViewPager2.class.getDeclaredField("mLayoutManager");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(viewPager2);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                }
                RecyclerView recyclerViewFindViewByPosition = ((LinearLayoutManager) obj).findViewByPosition(viewPager2.getCurrentItem());
                return recyclerViewFindViewByPosition instanceof RecyclerView ? recyclerViewFindViewByPosition : f(recyclerViewFindViewByPosition);
            }
            int currentItem = viewPager.getCurrentItem();
            int childCount = viewPager.getChildCount();
            if (childCount > 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    RecyclerView childAt = viewPager.getChildAt(i);
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.viewpager.widget.ViewPager.LayoutParams");
                    }
                    ViewPager.LayoutParams layoutParams2 = (ViewPager.LayoutParams) layoutParams;
                    Field declaredField2 = layoutParams2.getClass().getDeclaredField("position");
                    declaredField2.setAccessible(true);
                    Object obj2 = declaredField2.get(layoutParams2);
                    if (obj2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                    }
                    int iIntValue = ((Integer) obj2).intValue();
                    if (!layoutParams2.isDecor && currentItem == iIntValue) {
                        return childAt instanceof RecyclerView ? childAt : f(childAt);
                    }
                    if (i2 >= childCount) {
                        break;
                    }
                    i = i2;
                }
            }
            int childCount2 = viewPager.getChildCount();
            if (childCount2 <= 0) {
                return null;
            }
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                View childAt2 = viewPager.getChildAt(i3);
                int[] iArr = new int[2];
                childAt2.getLocationInWindow(iArr);
                f.a aVar = f.a;
                Context context = childAt2.getContext();
                kotlin.jvm.internal.i.e(context, "itemChildView.context");
                int iB = aVar.b(context);
                int i5 = iArr[0];
                if (i5 >= 0 && i5 < iB) {
                    return f(childAt2);
                }
                if (i4 >= childCount2) {
                    return null;
                }
                i3 = i4;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public final boolean i(View view) {
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1580434620")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1580434620", new Object[]{this, view})).booleanValue();
        }
        if ((view instanceof RecyclerView) && (layoutManager = (recyclerView = (RecyclerView) view).getLayoutManager()) != null && layoutManager.canScrollVertically()) {
            setInnerRecyclerView(recyclerView);
            return true;
        }
        if (view instanceof ViewPager2) {
            setInnerViewPager2((ViewPager2) view);
            return true;
        }
        if (view instanceof ViewPager) {
            setInnerViewPager((ViewPager) view);
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount() - 1;
            if (childCount >= 0) {
                while (true) {
                    int i = childCount - 1;
                    View childAt = viewGroup.getChildAt(childCount);
                    kotlin.jvm.internal.i.e(childAt, "tempView.getChildAt(i)");
                    if (i(childAt)) {
                        return true;
                    }
                    if (i >= 0) {
                        childCount = i;
                    }
                }
            }
        }
        return false;
    }

    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1855085862")) {
            iSurgeon.surgeon$dispatch("1855085862", new Object[]{this});
        } else {
            super.onAttachedToWindow();
            this.v.i();
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d3  */
    public boolean onInterceptTouchEvent(@Nullable MotionEvent event) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1510804817")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1510804817", new Object[]{this, event})).booleanValue();
        }
        if (event == null) {
            return super.onInterceptTouchEvent(event);
        }
        if (event.getAction() == 0) {
            RecyclerView recyclerViewH = h();
            if (recyclerViewH == null) {
                recyclerViewH = null;
            } else {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1624789639")) {
                    iSurgeon2.surgeon$dispatch("1624789639", new Object[]{this, recyclerViewH});
                } else if (this.closeGapStrategy) {
                    RecyclerView.LayoutManager layoutManager = recyclerViewH.getLayoutManager();
                    StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager instanceof StaggeredGridLayoutManager ? (StaggeredGridLayoutManager) layoutManager : null;
                    if (staggeredGridLayoutManager != null && staggeredGridLayoutManager.getGapStrategy() != 0) {
                        staggeredGridLayoutManager.setGapStrategy(0);
                        if (!kotlin.jvm.internal.i.a(recyclerViewH.getTag(387537191), "AncCloseGapStrategy")) {
                            recyclerViewH.addOnScrollListener(new e(this, staggeredGridLayoutManager));
                            recyclerViewH.setTag(387537191, "AncCloseGapStrategy");
                        }
                    }
                }
                if (d.a.h()) {
                    i iVar = this.v;
                    recyclerViewH.removeOnScrollListener(iVar.f());
                    recyclerViewH.addOnScrollListener(iVar.f());
                }
            }
            int[] iArr = this.s;
            iArr[0] = 0;
            iArr[1] = 0;
            float rawY = event.getRawY();
            View view = this.m;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1458010297")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-1458010297", new Object[]{this, Float.valueOf(rawY), view})).booleanValue();
            } else if ((!d.a.i() || getScrollState() == 0) && view != null) {
                WeakHashMap weakHashMap = ViewCompat.a;
                if (ViewCompat.g.b(view)) {
                    int[] iArr2 = new int[2];
                    view.getLocationOnScreen(iArr2);
                    if (rawY <= iArr2[1]) {
                        zBooleanValue = false;
                    }
                } else {
                    zBooleanValue = false;
                }
            } else {
                zBooleanValue = false;
            }
            this.q = zBooleanValue;
            if (!d.a.i()) {
                stopScroll();
                if (recyclerViewH != null) {
                    recyclerViewH.stopScroll();
                }
            }
        }
        if (this.q) {
            return false;
        }
        return super.onInterceptTouchEvent(event);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean onNestedFling(@NotNull View target, float velocityX, float velocityY, boolean consumed) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1285946198")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1285946198", new Object[]{this, target, Float.valueOf(velocityX), Float.valueOf(velocityY), Boolean.valueOf(consumed)})).booleanValue();
        }
        kotlin.jvm.internal.i.f(target, "target");
        return super/*android.view.ViewGroup*/.onNestedFling(target, velocityX, velocityY, consumed);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean onNestedPreFling(@NotNull View target, float velocityX, float velocityY) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1125111183")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1125111183", new Object[]{this, target, Float.valueOf(velocityX), Float.valueOf(velocityY)})).booleanValue();
        }
        kotlin.jvm.internal.i.f(target, "target");
        if (!target.equals(h())) {
            return super/*android.view.ViewGroup*/.onNestedPreFling(target, velocityX, velocityY);
        }
        try {
            if (velocityY > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                return super/*android.view.ViewGroup*/.onNestedPreFling(target, velocityX, velocityY);
            }
            this.u = true;
            Result.constructor-impl(Boolean.valueOf(fling((int) velocityX, (int) velocityY)));
            return true;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x007b  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onNestedPreScroll(@NotNull View target, int dx2, int dy2, @NotNull int[] consumed, int type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1157856161")) {
            iSurgeon.surgeon$dispatch("-1157856161", new Object[]{this, target, Integer.valueOf(dx2), Integer.valueOf(dy2), consumed, Integer.valueOf(type)});
            return;
        }
        kotlin.jvm.internal.i.f(target, "target");
        kotlin.jvm.internal.i.f(consumed, "consumed");
        g(dx2, dy2, this.s, null, type, false);
        int[] iArr = this.s;
        int i = iArr[1];
        int i2 = dy2 - i;
        consumed[1] = i;
        if (this.m != null && (target instanceof RecyclerView) && i2 != 0) {
            int iComputeVerticalScrollOffset = ((RecyclerView) target).computeVerticalScrollOffset();
            int height = getHeight();
            View view = this.m;
            kotlin.jvm.internal.i.c(view);
            int height2 = height - view.getHeight();
            View view2 = this.m;
            kotlin.jvm.internal.i.c(view2);
            int top = view2.getTop();
            if (top > height2) {
                if (iComputeVerticalScrollOffset > 0 && dy2 < 0) {
                    i2 = 0;
                } else if (top - dy2 < height2) {
                    i2 = top - height2;
                }
            } else if (top == height2) {
                if ((-dy2) < iComputeVerticalScrollOffset) {
                    i2 = 0;
                } else {
                    i2 = dy2 + iComputeVerticalScrollOffset;
                }
            } else if (dy2 > 0) {
                View view3 = this.m;
                kotlin.jvm.internal.i.c(view3);
                if (view3.getBottom() == getBottom()) {
                    i2 = 0;
                }
            }
            if (i2 != 0) {
                scrollBy(0, i2);
                consumed[1] = i2 + iArr[1];
                consumed[0] = dx2;
            }
        }
        iArr[0] = 0;
        iArr[1] = 0;
    }

    public void onNestedScroll(@NotNull View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dy2, int type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-178081758")) {
            iSurgeon.surgeon$dispatch("-178081758", new Object[]{this, target, Integer.valueOf(dxConsumed), Integer.valueOf(dyConsumed), Integer.valueOf(dxUnconsumed), Integer.valueOf(dy2), Integer.valueOf(type)});
        } else {
            kotlin.jvm.internal.i.f(target, "target");
        }
    }

    public void onNestedScrollAccepted(@NotNull View child, @NotNull View target, int axes, int type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2035033706")) {
            iSurgeon.surgeon$dispatch("2035033706", new Object[]{this, child, target, Integer.valueOf(axes), Integer.valueOf(type)});
            return;
        }
        kotlin.jvm.internal.i.f(child, "child");
        kotlin.jvm.internal.i.f(target, "target");
        startNestedScroll(axes, type);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onScrollChanged(int l, int t, int oldl, int oldt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5669746")) {
            iSurgeon.surgeon$dispatch("-5669746", new Object[]{this, Integer.valueOf(l), Integer.valueOf(t), Integer.valueOf(oldl), Integer.valueOf(oldt)});
            return;
        }
        super/*android.view.ViewGroup*/.onScrollChanged(l, t, oldl, oldt);
        View view = this.m;
        boolean z = (view == null || view == null || view.getTop() != 0) ? false : true;
        if (z != this.r) {
            this.r = z;
        }
    }

    public boolean onStartNestedScroll(@NotNull View child, @NotNull View target, int axes, int type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-991763053")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-991763053", new Object[]{this, child, target, Integer.valueOf(axes), Integer.valueOf(type)})).booleanValue();
        }
        kotlin.jvm.internal.i.f(child, "child");
        kotlin.jvm.internal.i.f(target, "target");
        return target instanceof RecyclerView;
    }

    public void onStopNestedScroll(@NotNull View target, int type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1483478784")) {
            iSurgeon.surgeon$dispatch("-1483478784", new Object[]{this, target, Integer.valueOf(type)});
        } else {
            kotlin.jvm.internal.i.f(target, "target");
            stopNestedScroll(type);
        }
    }

    public final void resetInnerScroll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-790256832")) {
            iSurgeon.surgeon$dispatch("-790256832", new Object[]{this});
            return;
        }
        this.o = null;
        this.p = null;
        this.n = null;
    }

    public final void scrollInnerRVToTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1153091705")) {
            iSurgeon.surgeon$dispatch("-1153091705", new Object[]{this});
            return;
        }
        RecyclerView recyclerViewH = h();
        if (recyclerViewH == null) {
            return;
        }
        recyclerViewH.scrollToPosition(0);
    }

    public final void setAdjustHeight(@Nullable xt.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "835079521")) {
            iSurgeon.surgeon$dispatch("835079521", new Object[]{this, bVar});
        } else {
            this.adjustHeight = bVar;
        }
    }

    public final void setChildPagerContainer(@NotNull View childPagerContainer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1420250710")) {
            iSurgeon.surgeon$dispatch("1420250710", new Object[]{this, childPagerContainer});
            return;
        }
        kotlin.jvm.internal.i.f(childPagerContainer, "childPagerContainer");
        if (kotlin.jvm.internal.i.a(this.m, childPagerContainer)) {
            return;
        }
        View view = this.m;
        b bVar = this.w;
        if (view != null) {
            view.removeOnAttachStateChangeListener(bVar);
        }
        this.m = childPagerContainer;
        childPagerContainer.post(new c(this, 2));
        childPagerContainer.addOnAttachStateChangeListener(bVar);
    }

    public final void setCloseGapStrategy(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1150852847")) {
            iSurgeon.surgeon$dispatch("-1150852847", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.closeGapStrategy = z;
        }
    }

    public final void setInnerRecyclerView(@Nullable RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1898542469")) {
            iSurgeon.surgeon$dispatch("-1898542469", new Object[]{this, recyclerView});
        } else {
            this.n = recyclerView;
        }
    }

    public final void setInnerViewPager(@Nullable ViewPager viewPager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "166916491")) {
            iSurgeon.surgeon$dispatch("166916491", new Object[]{this, viewPager});
        } else {
            this.o = viewPager;
        }
    }

    public final void setInnerViewPager2(@Nullable ViewPager2 viewPager2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-283438357")) {
            iSurgeon.surgeon$dispatch("-283438357", new Object[]{this, viewPager2});
        } else {
            this.p = viewPager2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ParentRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public void onNestedScroll(@NotNull View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type, @NotNull int[] consumed) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "663600816")) {
            iSurgeon.surgeon$dispatch("663600816", new Object[]{this, target, Integer.valueOf(dxConsumed), Integer.valueOf(dyConsumed), Integer.valueOf(dxUnconsumed), Integer.valueOf(dyUnconsumed), Integer.valueOf(type), consumed});
            return;
        }
        kotlin.jvm.internal.i.f(target, "target");
        kotlin.jvm.internal.i.f(consumed, "consumed");
        dispatchNestedScroll(dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, (int[]) null, type, consumed);
    }

    public /* synthetic */ ParentRecyclerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ParentRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        this.s = new int[2];
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: xt.d
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                ParentRecyclerView.d(this.a, view, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        };
        i iVar = new i(this);
        this.v = iVar;
        setOverScrollMode(2);
        addOnLayoutChangeListener(onLayoutChangeListener);
        addOnScrollListener(new a());
        if (d.a.h()) {
            addOnScrollListener(iVar);
        }
        this.w = new b();
        this.closeGapStrategy = true;
    }
}
