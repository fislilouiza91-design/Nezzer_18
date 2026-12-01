package com.aliexpress.anc.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/aliexpress/anc/view/ChildRecyclerView;", "Lcom/aliexpress/anc/view/BaseAncRecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "state", "Lkotlin/l;", "onScrollStateChanged", "(I)V", "Landroid/view/MotionEvent;", "ev", InitSecurityBridge.BLANK_STRING, "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "onAttachedToWindow", "()V", "e", "dispatchTouchEvent", "Companion", "a", "anc-recyclerview_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ChildRecyclerView extends BaseAncRecyclerView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public ParentRecyclerView m;
    public float n;
    public float o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ChildRecyclerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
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
    public boolean dispatchTouchEvent(@NotNull MotionEvent e) {
        String str;
        ParentRecyclerView parentRecyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1885214390")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1885214390", new Object[]{this, e})).booleanValue();
        }
        i.f(e, "e");
        float rawX = e.getRawX();
        float rawY = e.getRawY();
        int action = e.getAction();
        if (action == 0) {
            this.n = rawX;
            this.o = rawY;
            ParentRecyclerView parentRecyclerView2 = this.m;
            if (parentRecyclerView2 != null) {
                parentRecyclerView2.requestDisallowInterceptTouchEvent(true);
            }
        } else if (action == 2) {
            float f = rawX - this.n;
            float f2 = rawY - this.o;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "76046900")) {
                str = (String) iSurgeon2.surgeon$dispatch("76046900", new Object[]{this, Float.valueOf(f), Float.valueOf(f2)});
            } else if (Math.abs(f) > Math.abs(f2)) {
                str = f > CommonSearchBar.STYLE_ALPHA_TRANSPARENT ? "r" : "l";
            } else {
                str = f2 > CommonSearchBar.STYLE_ALPHA_TRANSPARENT ? "d" : "u";
            }
            getLocationOnScreen(new int[]{0, 0});
            if (i.a(str, "d")) {
                if (canScrollVertically(-1)) {
                    ParentRecyclerView parentRecyclerView3 = this.m;
                    if (parentRecyclerView3 != null) {
                        parentRecyclerView3.requestDisallowInterceptTouchEvent(true);
                    }
                } else {
                    ParentRecyclerView parentRecyclerView4 = this.m;
                    if (parentRecyclerView4 != null) {
                        parentRecyclerView4.requestDisallowInterceptTouchEvent(false);
                    }
                }
            } else if (i.a(str, "u") && (parentRecyclerView = this.m) != null) {
                parentRecyclerView.requestDisallowInterceptTouchEvent(true);
            }
        }
        return super/*android.view.ViewGroup*/.dispatchTouchEvent(e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.aliexpress.anc.view.ParentRecyclerView] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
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
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1398407800")) {
            iSurgeon.surgeon$dispatch("1398407800", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "263491285")) {
            iSurgeon2.surgeon$dispatch("263491285", new Object[]{this});
            return;
        }
        ViewPager2 parent = getParent();
        if (parent == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.View");
        }
        ViewPager2 viewPager2 = (View) parent;
        ViewPager viewPager = null;
        ?? r4 = this;
        ViewPager2 viewPager3 = null;
        while (true) {
            if ("androidx.viewpager2.widget.ViewPager2.RecyclerViewImpl".equals(viewPager2.getClass().getCanonicalName())) {
                r4.setTag(2131366712, this);
            } else if (viewPager2 instanceof ViewPager) {
                if (!r4.equals(this)) {
                    r4.setTag(2131366712, this);
                }
                viewPager = (ViewPager) viewPager2;
            } else if (viewPager2 instanceof ViewPager2) {
                viewPager3 = viewPager2;
            } else if (viewPager2 instanceof ParentRecyclerView) {
                ?? r0 = (ParentRecyclerView) viewPager2;
                r0.setInnerViewPager(viewPager);
                r0.setInnerViewPager2(viewPager3);
                r0.setChildPagerContainer(r4);
                this.m = r0;
                return;
            }
            ViewPager2 parent2 = viewPager2.getParent();
            if (parent2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
            ViewPager2 viewPager4 = (View) parent2;
            r4 = viewPager2;
            viewPager2 = viewPager4;
        }
    }

    public boolean onInterceptTouchEvent(@NotNull MotionEvent ev2) throws IllegalAccessException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-527269569")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-527269569", new Object[]{this, ev2})).booleanValue();
        }
        i.f(ev2, "ev");
        if (ev2.getAction() == 0) {
            this.n = ev2.getRawX();
            this.o = ev2.getRawY();
            stopFling();
        } else if (ev2.getAction() == 2) {
            float fAbs = Math.abs(ev2.getRawX() - this.n);
            float fAbs2 = Math.abs(ev2.getRawY() - this.o);
            if (fAbs > fAbs2 && fAbs > getMTouchSlop()) {
                return true;
            }
            if (fAbs == CommonSearchBar.STYLE_ALPHA_TRANSPARENT && fAbs2 == CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                return super.onInterceptTouchEvent(ev2);
            }
            if (fAbs2 >= fAbs && fAbs2 > 8.0f) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(ev2);
    }

    public void onScrollStateChanged(int state) {
        int velocityY;
        ParentRecyclerView parentRecyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1696497612")) {
            iSurgeon.surgeon$dispatch("1696497612", new Object[]{this, Integer.valueOf(state)});
            return;
        }
        super.onScrollStateChanged(state);
        if (state != 0 || (velocityY = getVelocityY()) >= 0 || computeVerticalScrollOffset() != 0 || (parentRecyclerView = this.m) == null) {
            return;
        }
        parentRecyclerView.fling(0, velocityY);
    }

    public boolean onTouchEvent(@NotNull MotionEvent ev2) {
        ParentRecyclerView parentRecyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1076332805")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1076332805", new Object[]{this, ev2})).booleanValue();
        }
        i.f(ev2, "ev");
        if (ev2.getAction() == 0) {
            ParentRecyclerView parentRecyclerView2 = this.m;
            if (parentRecyclerView2 != null) {
                parentRecyclerView2.requestDisallowInterceptTouchEvent(true);
            }
        } else if (ev2.getAction() == 2) {
            float fAbs = Math.abs(ev2.getRawX() - this.n);
            float fAbs2 = Math.abs(ev2.getRawY() - this.o);
            if (fAbs > fAbs2 && fAbs > getMTouchSlop()) {
                ParentRecyclerView parentRecyclerView3 = this.m;
                if (parentRecyclerView3 != null) {
                    parentRecyclerView3.requestDisallowInterceptTouchEvent(false);
                }
            } else if (fAbs2 > fAbs && fAbs2 > getMTouchSlop() && (parentRecyclerView = this.m) != null) {
                parentRecyclerView.requestDisallowInterceptTouchEvent(true);
            }
        }
        return super.onTouchEvent(ev2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ChildRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ ChildRecyclerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ChildRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
    }
}
