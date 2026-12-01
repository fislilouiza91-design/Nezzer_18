package g50;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.databinding.g;
import com.alibaba.aliexpress.res.widget.dialog.BottomSheetRecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a extends ViewDataBinding {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final FrameLayout s;

    @NonNull
    public final BottomSheetRecyclerView t;

    @NonNull
    public final AppCompatTextView u;

    @Bindable
    public com.aliexpress.android.moduleaidetail.ui.overlay.c v;

    public a(f fVar, View view, FrameLayout frameLayout, BottomSheetRecyclerView bottomSheetRecyclerView, AppCompatTextView appCompatTextView) {
        super(view, 1, fVar);
        this.s = frameLayout;
        this.t = bottomSheetRecyclerView;
        this.u = appCompatTextView;
    }

    @NonNull
    public static a p(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-12474780")) {
            return (a) iSurgeon.surgeon$dispatch("-12474780", new Object[]{layoutInflater, viewGroup, Boolean.FALSE});
        }
        DataBinderMapperImpl dataBinderMapperImpl = g.a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "1629429248") ? (a) iSurgeon2.surgeon$dispatch("1629429248", new Object[]{layoutInflater, viewGroup, Boolean.FALSE, null}) : (a) g.a(layoutInflater, 2131559755, viewGroup, false, (f) null);
    }

    public abstract void q(@Nullable com.aliexpress.android.moduleaidetail.ui.overlay.c cVar);
}
