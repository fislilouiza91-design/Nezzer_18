package com.aliexpress.anc.decoreation;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tt.e;
import tt.f;
import tt.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DividerHelper {

    @NotNull
    public static final a a = new a();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/anc/decoreation/DividerHelper$DividerType;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "LINEAR_VERTICAL", "LINEAR_HORIZONTAL", "GRID_VERTICAL", "GRID_HORIZONTAL", "STAGGERED_GRID_VERTICAL", "STAGGERED_GRID_HORIZONTAL", "UNKNOWN", "anc-recyclerview_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum DividerType {
        LINEAR_VERTICAL,
        LINEAR_HORIZONTAL,
        GRID_VERTICAL,
        GRID_HORIZONTAL,
        STAGGERED_GRID_VERTICAL,
        STAGGERED_GRID_HORIZONTAL,
        UNKNOWN
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0005\b\u0087\u0002\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/anc/decoreation/DividerHelper$Edge;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", "Companion", "a", "anc-recyclerview_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface Edge {
        public static final int BOTTOM = 3;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = Companion.a;
        public static final int LEFT = 0;
        public static final int RIGHT = 2;
        public static final int TOP = 1;

        /* JADX INFO: renamed from: com.aliexpress.anc.decoreation.DividerHelper$Edge$a, reason: from kotlin metadata */
        public static final class Companion {
            public static final /* synthetic */ Companion a = new Companion();
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final e a(@NotNull f fVar, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-176948030")) {
                return (e) iSurgeon.surgeon$dispatch("-176948030", new Object[]{this, fVar, Integer.valueOf(i)});
            }
            i.f(fVar, "builder");
            g gVarE = fVar.e();
            if (gVarE == null) {
                return null;
            }
            return gVarE.a();
        }

        @NotNull
        public final DividerType b(@NotNull RecyclerView recyclerView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1046158578")) {
                return (DividerType) iSurgeon.surgeon$dispatch("1046158578", new Object[]{this, recyclerView});
            }
            GridLayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                return layoutManager.getOrientation() == 1 ? DividerType.GRID_VERTICAL : DividerType.GRID_HORIZONTAL;
            }
            if (layoutManager instanceof LinearLayoutManager) {
                return ((LinearLayoutManager) layoutManager).getOrientation() == 1 ? DividerType.LINEAR_VERTICAL : DividerType.LINEAR_HORIZONTAL;
            }
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                return ((StaggeredGridLayoutManager) layoutManager).getOrientation() == 1 ? DividerType.STAGGERED_GRID_VERTICAL : DividerType.STAGGERED_GRID_HORIZONTAL;
            }
            return DividerType.UNKNOWN;
        }

        public final int c(@NotNull RecyclerView recyclerView, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-555914715")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-555914715", new Object[]{this, recyclerView, Integer.valueOf(i), Boolean.FALSE})).intValue();
            }
            int iE = e(recyclerView);
            GridLayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                return layoutManager.getSpanSizeLookup().getSpanIndex(i, iE);
            }
            if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
                return layoutManager instanceof LinearLayoutManager ? 0 : -1;
            }
            View viewFindViewByPosition = ((StaggeredGridLayoutManager) layoutManager).findViewByPosition(i);
            Objects.requireNonNull(viewFindViewByPosition, "findViewByPosition for view is null");
            StaggeredGridLayoutManager.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
            if (layoutParams != null) {
                return layoutParams.getSpanIndex();
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        }

        public final int d(@NotNull RecyclerView recyclerView, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-499736038")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-499736038", new Object[]{this, recyclerView, Integer.valueOf(i), Boolean.FALSE})).intValue();
            }
            GridLayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                return layoutManager.getSpanSizeLookup().getSpanSize(i);
            }
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                View viewFindViewByPosition = ((StaggeredGridLayoutManager) layoutManager).findViewByPosition(i);
                Objects.requireNonNull(viewFindViewByPosition, "findViewByPosition for view is null");
                StaggeredGridLayoutManager.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
                }
                if (layoutParams.isFullSpan()) {
                    return e(recyclerView);
                }
            } else if (!(layoutManager instanceof LinearLayoutManager)) {
                return -1;
            }
            return 1;
        }

        public final int e(RecyclerView recyclerView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "596258116")) {
                return ((Integer) iSurgeon.surgeon$dispatch("596258116", new Object[]{this, recyclerView})).intValue();
            }
            GridLayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                return layoutManager.getSpanCount();
            }
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                return ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
            }
            return layoutManager instanceof LinearLayoutManager ? 1 : -1;
        }

        public final boolean f(@NotNull int[] iArr, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1610260147")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1610260147", new Object[]{this, iArr, Integer.valueOf(i)})).booleanValue();
            }
            int length = iArr.length;
            int i2 = 0;
            while (i2 < length) {
                int i3 = iArr[i2];
                i2++;
                if (i == i3) {
                    return true;
                }
            }
            return false;
        }

        @Nullable
        public final Boolean g(@Nullable e eVar, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1413915967")) {
                return (Boolean) iSurgeon.surgeon$dispatch("-1413915967", new Object[]{this, eVar, Integer.valueOf(i)});
            }
            if (eVar == null) {
                return null;
            }
            return eVar.a()[i];
        }

        /* JADX WARN: Code duplicated, block: B:43:0x00d9 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:44:0x00da A[RETURN] */
        public final boolean h(@NotNull RecyclerView recyclerView, int i, int i2) {
            int orientation;
            int iD;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-390553444")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-390553444", new Object[]{this, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
            }
            int iE = e(recyclerView);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1242419857")) {
                orientation = ((Integer) iSurgeon2.surgeon$dispatch("-1242419857", new Object[]{this, recyclerView})).intValue();
            } else {
                GridLayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager instanceof GridLayoutManager) {
                    orientation = layoutManager.getOrientation();
                } else if (layoutManager instanceof LinearLayoutManager) {
                    orientation = ((LinearLayoutManager) layoutManager).getOrientation();
                } else {
                    orientation = layoutManager instanceof StaggeredGridLayoutManager ? ((StaggeredGridLayoutManager) layoutManager).getOrientation() : 1;
                }
            }
            if (orientation == 1) {
                if (d(recyclerView, i2) + c(recyclerView, i2) == iE) {
                    return true;
                }
                return false;
            }
            boolean z = i2 >= i - iE;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1119548852")) {
                return ((Boolean) iSurgeon3.surgeon$dispatch("-1119548852", new Object[]{this, Boolean.valueOf(z), recyclerView, Integer.valueOf(i), Integer.valueOf(i2), Boolean.FALSE})).booleanValue();
            }
            if (!z || i2 >= i) {
                iD = 0;
            } else {
                int i3 = i2;
                iD = 0;
                while (true) {
                    int i4 = i3 + 1;
                    iD += d(recyclerView, i3);
                    if (i4 >= i) {
                        break;
                    }
                    i3 = i4;
                }
            }
            int iC = c(recyclerView, i2);
            if (!z || iD > e(recyclerView) - iC) {
                return false;
            }
            return true;
        }
    }
}
