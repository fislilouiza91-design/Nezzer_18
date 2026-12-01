package tw;

import android.view.ViewGroup;
import com.ahe.android.hybridengine.view.AHENativeAutoLoopRecyclerView;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0210a a = new C0210a();

    /* JADX INFO: renamed from: tw.a$a, reason: collision with other inner class name */
    public static final class C0210a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@NotNull ViewGroup viewGroup, @Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1877148212")) {
                iSurgeon.surgeon$dispatch("-1877148212", new Object[]{this, viewGroup, jSONObject});
                return;
            }
            int childCount = viewGroup.getChildCount();
            if (childCount < 0) {
                return;
            }
            int i = 0;
            while (true) {
                AHENativeAutoLoopRecyclerView childAt = viewGroup.getChildAt(i);
                if (childAt != null) {
                    if (childAt instanceof AHENativeRecyclerView) {
                        AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = (AHENativeRecyclerView) childAt;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-2011322829")) {
                            iSurgeon2.surgeon$dispatch("-2011322829", new Object[]{this, aHENativeAutoLoopRecyclerView, jSONObject});
                            return;
                        }
                        aHENativeAutoLoopRecyclerView.setNestedScrollingEnabled(false);
                        AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView2 = aHENativeAutoLoopRecyclerView instanceof AHENativeAutoLoopRecyclerView ? aHENativeAutoLoopRecyclerView : null;
                        if (aHENativeAutoLoopRecyclerView2 != null) {
                            aHENativeAutoLoopRecyclerView2.setOverrideCanScrollHorizontal(true);
                        }
                        if (i.a(aHENativeAutoLoopRecyclerView.getTag(), "AHEAEScrollLayoutView")) {
                            jSONObject.put("width", Integer.valueOf(aHENativeAutoLoopRecyclerView.getLayoutParams().width));
                            jSONObject.put("height", Integer.valueOf(aHENativeAutoLoopRecyclerView.getLayoutParams().height));
                            return;
                        }
                        return;
                    }
                    if (childAt instanceof ViewGroup) {
                        a((ViewGroup) childAt, jSONObject);
                    }
                }
                if (i == childCount) {
                    return;
                } else {
                    i++;
                }
            }
        }
    }
}
