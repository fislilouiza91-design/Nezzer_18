package r8;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public RecyclerView f15618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f15619b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f15620c;

    public final int a(ViewGroup viewGroup) {
        CoordinatorLayout coordinatorLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1200654322")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1200654322", new Object[]{this, viewGroup})).intValue();
        }
        if (this.f15618a == null || viewGroup == null) {
            return -1;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "1202314125")) {
            View view = this.f15618a;
            if (view == null) {
                coordinatorLayout = null;
                break;
            }
            while (true) {
                if ((view != null ? view.getParent() : null) != null) {
                    if (view.getParent() instanceof CoordinatorLayout) {
                        ViewParent parent = view.getParent();
                        if (parent instanceof CoordinatorLayout) {
                            coordinatorLayout = (CoordinatorLayout) parent;
                            break;
                        }
                    } else {
                        Object parent2 = view.getParent();
                        view = parent2 instanceof View ? (View) parent2 : null;
                    }
                }
                coordinatorLayout = null;
                break;
            }
        } else {
            coordinatorLayout = (CoordinatorLayout) iSurgeon2.surgeon$dispatch("1202314125", new Object[]{this});
        }
        if (coordinatorLayout == null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "2106176750")) {
                return ((Integer) iSurgeon3.surgeon$dispatch("2106176750", new Object[]{this, viewGroup})).intValue();
            }
            try {
                return viewGroup.getTop();
            } catch (Exception e10) {
                l.d("RcmdFloorExposure", e10, new Object[0]);
                return -1;
            }
        }
        try {
            int[] iArr = new int[2];
            coordinatorLayout.getLocationOnScreen(iArr);
            View childAt = coordinatorLayout.getChildAt(0);
            if (!(childAt instanceof RecyclerView)) {
                return -1;
            }
            int iComputeVerticalScrollOffset = ((RecyclerView) childAt).computeVerticalScrollOffset() + coordinatorLayout.getHeight();
            Rect rect = new Rect();
            Object parent3 = viewGroup.getParent();
            i.d(parent3, "null cannot be cast to non-null type android.view.View");
            ((View) parent3).getGlobalVisibleRect(rect);
            System.out.println((Object) ("calculateY topHeight: " + iArr[1] + " contentTotalHeight: " + iComputeVerticalScrollOffset + " itemTop: " + rect.top + " itemBottom: " + rect.bottom));
            int i10 = rect.top;
            return i10 > 0 ? (iArr[1] + iComputeVerticalScrollOffset) - (rect.bottom - i10) : iArr[1] + iComputeVerticalScrollOffset;
        } catch (Throwable th2) {
            Object obj = Result.constructor-impl(g.a(th2));
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 != null) {
                th3.printStackTrace();
            }
            Result.box-impl(obj);
            return -1;
        }
    }

    public final void b(@Nullable ViewGroup viewGroup) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-385741629")) {
            iSurgeon.surgeon$dispatch("-385741629", new Object[]{this, viewGroup});
            return;
        }
        if (viewGroup == null || this.f15619b.get()) {
            return;
        }
        synchronized (this) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1693219865")) {
                iSurgeon2.surgeon$dispatch("-1693219865", new Object[]{this, viewGroup});
                return;
            }
            if (this.f15619b.compareAndSet(false, true)) {
                try {
                    int iA = wa0.c.a();
                    int iA2 = a(viewGroup);
                    if (iA2 == -1) {
                        return;
                    }
                    HashMap map = new HashMap();
                    map.put("y", String.valueOf(iA2));
                    map.put("screenHeight", String.valueOf(iA));
                    map.put("scale", String.valueOf(iA2 / iA));
                    String str = this.f15620c;
                    if (str == null) {
                        str = CodeInputView.EMPTY_TEXT;
                    }
                    map.put("scene", str);
                    ke.i.g("Rcmd_Floor_Expose", map);
                    obj = Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th2) {
                    obj = Result.constructor-impl(g.a(th2));
                }
                Throwable th3 = Result.exceptionOrNull-impl(obj);
                if (th3 != null) {
                    th3.printStackTrace();
                }
            }
        }
    }

    public final void c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549321751")) {
            iSurgeon.surgeon$dispatch("-1549321751", new Object[]{this, str});
        } else {
            this.f15620c = str;
        }
    }

    public final void d(@Nullable RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-783427480")) {
            iSurgeon.surgeon$dispatch("-783427480", new Object[]{this, recyclerView});
        } else {
            this.f15618a = recyclerView;
        }
    }
}
