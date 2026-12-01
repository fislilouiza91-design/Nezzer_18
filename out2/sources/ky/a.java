package ky;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ahe.jscore.sdk.util.ScreenUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wt.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final int a(@NotNull Context context, @Nullable RecyclerView recyclerView, boolean z, boolean z2) {
        int spanCount = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "633831217")) {
            return ((Integer) iSurgeon.surgeon$dispatch("633831217", new Object[]{this, context, recyclerView, Boolean.valueOf(z), Boolean.valueOf(z2)})).intValue();
        }
        i.f(context, "context");
        if (recyclerView == null || recyclerView.getMeasuredWidth() <= 0) {
            return b(context, z);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1375091400")) {
            return ((Integer) iSurgeon2.surgeon$dispatch("-1375091400", new Object[]{this, context, recyclerView, Boolean.valueOf(z), Boolean.valueOf(z2)})).intValue();
        }
        int iA = f.a.a(context, 6.0f);
        int paddingRight = recyclerView.getPaddingRight() + recyclerView.getPaddingLeft();
        if (z && z2) {
            return recyclerView.getMeasuredWidth() - paddingRight;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1705816633")) {
            spanCount = ((Integer) iSurgeon3.surgeon$dispatch("1705816633", new Object[]{this, recyclerView})).intValue();
        } else if (recyclerView.getItemDecorationCount() > 0) {
            RecyclerView.ItemDecoration itemDecorationAt = recyclerView.getItemDecorationAt(0);
            i.e(itemDecorationAt, "recyclerView.getItemDecorationAt(0)");
            if (itemDecorationAt instanceof tt.a) {
                StaggeredGridLayoutManager layoutManager = recyclerView.getLayoutManager();
                StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager instanceof StaggeredGridLayoutManager ? layoutManager : null;
                if (staggeredGridLayoutManager != null) {
                    spanCount = staggeredGridLayoutManager.getSpanCount();
                }
            }
        }
        return spanCount > 0 ? ((recyclerView.getMeasuredWidth() - ((1 + spanCount) * iA)) - paddingRight) / spanCount : b(context, z);
    }

    public final int b(Context context, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1287798578")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1287798578", new Object[]{this, context, Boolean.valueOf(z)})).intValue();
        }
        int screenWidth = ScreenUtil.getScreenWidth(context);
        return z ? screenWidth : (screenWidth - (f.a.a(context, 6.0f) * 3)) / 2;
    }

    public final int c(@NotNull Context context, int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "228562248")) {
            return ((Integer) iSurgeon.surgeon$dispatch("228562248", new Object[]{this, context, Boolean.valueOf(z), Integer.valueOf(i)})).intValue();
        }
        i.f(context, "context");
        int screenWidth = ScreenUtil.getScreenWidth(context);
        return z ? screenWidth : (screenWidth - (f.a.a(context, 6.0f) * 2)) / i;
    }
}
