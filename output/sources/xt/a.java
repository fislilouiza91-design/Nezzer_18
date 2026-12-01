package xt;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wt.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final View f73390a;

    public a(@NotNull View itemView) {
        i.f(itemView, "itemView");
        this.f73390a = itemView;
    }

    public final void a(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-739392498")) {
            iSurgeon.surgeon$dispatch("-739392498", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        f.a aVar = f.f72473a;
        View view = this.f73390a;
        Context context = view.getContext();
        i.e(context, "itemView.context");
        int iA = aVar.a(context, i12);
        Context context2 = view.getContext();
        i.e(context2, "itemView.context");
        int iA2 = aVar.a(context2, i13);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart(iA);
            marginLayoutParams.setMarginEnd(iA2);
        }
    }

    public final void b(int i12, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1291063205")) {
            iSurgeon.surgeon$dispatch("-1291063205", new Object[]{this, 2131366745, str});
            return;
        }
        TextView textView = (TextView) this.f73390a.findViewById(2131366745);
        if (str == null) {
            if (textView == null) {
                return;
            }
            textView.setText("");
        } else {
            if (textView == null) {
                return;
            }
            textView.setText(str);
        }
    }

    public final void c(int i12, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-944266888")) {
            iSurgeon.surgeon$dispatch("-944266888", new Object[]{this, 2131363136, Boolean.valueOf(z12)});
            return;
        }
        View viewFindViewById = this.f73390a.findViewById(2131363136);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setVisibility(z12 ? 0 : 8);
    }

    @Override // xt.c
    @Nullable
    public final <T> T getView(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1805514859") ? (T) iSurgeon.surgeon$dispatch("-1805514859", new Object[]{this, 2131367599}) : (T) this.f73390a.findViewById(2131367599);
    }

    @Override // xt.c
    public final void setVisible(int i12, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "273783338")) {
            iSurgeon.surgeon$dispatch("273783338", new Object[]{this, Integer.valueOf(i12), Boolean.valueOf(z12)});
            return;
        }
        View viewFindViewById = this.f73390a.findViewById(i12);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setVisibility(z12 ? 0 : 8);
    }
}
