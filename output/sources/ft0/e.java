package ft0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final TextView f53031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final TextView f53032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final ImageView f53033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ViewGroup f53034d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull View itemView) {
        super(itemView);
        i.f(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(2131365164);
        i.e(viewFindViewById, "itemView.findViewById(R.…_waterfall_view_now_text)");
        this.f53031a = (TextView) viewFindViewById;
        this.f53032b = (TextView) itemView.findViewById(2131362474);
        this.f53033c = (ImageView) itemView.findViewById(2131363849);
        View viewFindViewById2 = itemView.findViewById(2131365163);
        i.e(viewFindViewById2, "itemView.findViewById(R.…ae_waterfall_view_now_cl)");
        this.f53034d = (ViewGroup) viewFindViewById2;
    }

    public static void S(View view) {
        String strN;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1331344328")) {
            iSurgeon.surgeon$dispatch("1331344328", new Object[]{view});
            return;
        }
        String strJ = null;
        ke.i.F("Page_NewMyAE", "WishlistViewNow_Click", null);
        Nav navD = Nav.d(view.getContext());
        dt0.b.a aVar = dt0.b.f51591q;
        dt0.b bVarA = aVar.a();
        if (bVarA == null || (strN = bVarA.n()) == null) {
            dt0.b bVarA2 = aVar.a();
            if (bVarA2 != null) {
                strJ = bVarA2.j();
            }
        } else {
            strJ = strN;
        }
        navD.z(strJ);
    }

    public static void T(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1718858487")) {
            iSurgeon.surgeon$dispatch("-1718858487", new Object[]{view});
            return;
        }
        ke.i.F("Page_NewMyAE", "HistoryViewNow_Click", null);
        Nav navD = Nav.d(view.getContext());
        dt0.b bVarA = dt0.b.f51591q.a();
        navD.z(bVarA != null ? bVarA.f() : null);
    }

    public final void U(boolean z12) {
        String strH;
        String strP;
        ImageView imageView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709666667")) {
            iSurgeon.surgeon$dispatch("1709666667", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        if (com.aliexpress.service.utils.a.p(com.aidc.immortal.a.f8351a) && (imageView = this.f53033c) != null) {
            imageView.setRotation(180.0f);
        }
        dt0.b.a aVar = dt0.b.f51591q;
        TextView textView = this.f53032b;
        if (textView != null) {
            dt0.b bVarA = aVar.a();
            if (bVarA == null || (strP = bVarA.p()) == null) {
                strP = "View";
            }
            textView.setText(strP);
        }
        ViewGroup viewGroup = this.f53034d;
        TextView textView2 = this.f53031a;
        if (!z12) {
            dt0.b bVarA2 = aVar.a();
            textView2.setText(bVarA2 != null ? bVarA2.h() : null);
            ke.i.f("Page_NewMyAE", "HistoryViewNow_Exp", null);
            viewGroup.setOnClickListener(new d());
            return;
        }
        dt0.b bVarA3 = aVar.a();
        if (bVarA3 == null || (strH = bVarA3.o()) == null) {
            dt0.b bVarA4 = aVar.a();
            strH = bVarA4 != null ? bVarA4.h() : null;
        }
        textView2.setText(strH);
        ke.i.f("Page_NewMyAE", "WishlistViewNow_Exp", null);
        viewGroup.setOnClickListener(new c());
    }
}
