package ua;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.alibaba.aliexpress.android.search.core.tab.TabViewHolder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements View.OnLayoutChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TabViewHolder f16467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f16468b;

    public b(TabViewHolder tabViewHolder, LinearLayout linearLayout) {
        this.f16467a = tabViewHolder;
        this.f16468b = linearLayout;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(@Nullable View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        BaseViewHolder baseViewHolder = this.f16467a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-20648188")) {
            iSurgeon.surgeon$dispatch("-20648188", new Object[]{this, view, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17)});
            return;
        }
        try {
            ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
            LinearLayout linearLayout = this.f16468b;
            if (layoutParams != null) {
                View view2 = baseViewHolder.itemView;
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                layoutParams2.height = linearLayout != null ? linearLayout.getMeasuredHeight() : 0;
                view2.setLayoutParams(layoutParams2);
            }
            if (linearLayout != null) {
                linearLayout.removeOnLayoutChangeListener(this);
            }
        } catch (Exception unused) {
        }
    }
}
