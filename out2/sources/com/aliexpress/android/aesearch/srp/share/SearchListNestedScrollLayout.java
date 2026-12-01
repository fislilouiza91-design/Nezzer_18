package com.aliexpress.android.aesearch.srp.share;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/share/SearchListNestedScrollLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/MotionEvent;", "ev", InitSecurityBridge.BLANK_STRING, "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/view/View;", "a", "Landroid/view/View;", "getScrollChild", "()Landroid/view/View;", "setScrollChild", "(Landroid/view/View;)V", "scrollChild", "Companion", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SearchListNestedScrollLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public View scrollChild;
    public final int b;
    public float c;
    public float d;
    public float e;

    @NotNull
    public SearchListGestureAxis f;

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SearchListGestureAxis.values().length];
            iArr[SearchListGestureAxis.UNDECIDED.ordinal()] = 1;
            iArr[SearchListGestureAxis.HORIZONTAL.ordinal()] = 2;
            iArr[SearchListGestureAxis.VERTICAL.ordinal()] = 3;
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchListNestedScrollLayout(@NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        this.b = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f = SearchListGestureAxis.UNDECIDED;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3  */
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@NotNull MotionEvent ev2) {
        ViewParent parent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-331341580")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-331341580", new Object[]{this, ev2})).booleanValue();
        }
        kotlin.jvm.internal.i.f(ev2, "ev");
        int actionMasked = ev2.getActionMasked();
        if (actionMasked == 0) {
            this.c = ev2.getX();
            this.d = ev2.getY();
            this.e = ev2.getY();
            this.f = SearchListGestureAxis.UNDECIDED;
            ViewParent parent2 = getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(true);
            }
        } else if (actionMasked == 1) {
            this.f = SearchListGestureAxis.UNDECIDED;
            parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        } else if (actionMasked == 2) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1980550924")) {
                iSurgeon2.surgeon$dispatch("1980550924", new Object[]{this, ev2});
            } else {
                float x = ev2.getX() - this.c;
                float y = ev2.getY() - this.d;
                SearchListGestureAxis searchListGestureAxis = this.f;
                SearchListGestureAxis searchListGestureAxis2 = SearchListGestureAxis.UNDECIDED;
                g gVar = g.a;
                if (searchListGestureAxis == searchListGestureAxis2) {
                    this.f = gVar.a(x, y, this.b);
                }
                int i = b.a[this.f.ordinal()];
                if (i == 2) {
                    ViewParent parent3 = getParent();
                    if (parent3 != null) {
                        parent3.requestDisallowInterceptTouchEvent(true);
                    }
                } else if (i == 3) {
                    float y2 = ev2.getY() - this.e;
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1446520655")) {
                        iSurgeon3.surgeon$dispatch("1446520655", new Object[]{this, Float.valueOf(y2), Float.valueOf(y)});
                    } else {
                        View view = this.scrollChild;
                        boolean z = view != null && view.canScrollVertically(-1);
                        View view2 = this.scrollChild;
                        SearchListScrollOwner searchListScrollOwnerB = gVar.b(y2, y, z, view2 != null && view2.canScrollVertically(1));
                        ViewParent parent4 = getParent();
                        if (parent4 != null) {
                            parent4.requestDisallowInterceptTouchEvent(searchListScrollOwnerB == SearchListScrollOwner.CHILD);
                        }
                    }
                }
                this.e = ev2.getY();
            }
        } else if (actionMasked == 3) {
            this.f = SearchListGestureAxis.UNDECIDED;
            parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Nullable
    public final View getScrollChild() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "920931257") ? (View) iSurgeon.surgeon$dispatch("920931257", new Object[]{this}) : this.scrollChild;
    }

    public final void setScrollChild(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1694099281")) {
            iSurgeon.surgeon$dispatch("-1694099281", new Object[]{this, view});
        } else {
            this.scrollChild = view;
        }
    }
}
