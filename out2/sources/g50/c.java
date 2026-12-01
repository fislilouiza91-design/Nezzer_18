package g50;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.databinding.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class c extends ViewDataBinding {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final AppCompatTextView s;

    @NonNull
    public final AppCompatTextView t;

    @NonNull
    public final AppCompatTextView u;

    @NonNull
    public final AppCompatTextView v;

    @NonNull
    public final AppCompatTextView w;

    @Bindable
    public com.aliexpress.android.moduleaidetail.ui.overlay.a x;

    public c(f fVar, View view, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5) {
        super(view, 0, fVar);
        this.s = appCompatTextView;
        this.t = appCompatTextView2;
        this.u = appCompatTextView3;
        this.v = appCompatTextView4;
        this.w = appCompatTextView5;
    }

    @NonNull
    public static c p(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-833398194")) {
            return (c) iSurgeon.surgeon$dispatch("-833398194", new Object[]{layoutInflater, viewGroup, Boolean.FALSE});
        }
        DataBinderMapperImpl dataBinderMapperImpl = g.a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "-1640171278") ? (c) iSurgeon2.surgeon$dispatch("-1640171278", new Object[]{layoutInflater, viewGroup, Boolean.FALSE, null}) : (c) g.a(layoutInflater, 2131559756, viewGroup, false, (f) null);
    }

    public abstract void q(@Nullable com.aliexpress.android.moduleaidetail.ui.overlay.a aVar);
}
