package n70;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.h0;
import androidx.fragment.app.n;
import androidx.fragment.app.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaisku.types.findsimilar.FindSimilarRouteParams;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.service.nav.Nav;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Ln70/e;", "Landroidx/fragment/app/n;", "<init>", "()V", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class e extends n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a h = new a();
    public boolean a;

    @Nullable
    public FindSimilarRouteParams b;

    @Nullable
    public String c;

    @Nullable
    public String d;

    @Nullable
    public t70.d e;

    @NotNull
    public final Handler f = new Handler(Looper.getMainLooper());

    @NotNull
    public final o g = new o(this, 4);

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final e a(@NotNull FindSimilarRouteParams findSimilarRouteParams, @Nullable String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-270656864")) {
                return (e) iSurgeon.surgeon$dispatch("-270656864", new Object[]{this, findSimilarRouteParams, str, str2});
            }
            e eVar = new e();
            Bundle bundle = new Bundle();
            bundle.putSerializable("arg_route_params", findSimilarRouteParams);
            if (str != null && str.length() != 0) {
                bundle.putString("arg_title", str);
            }
            if (str2 != null && str2.length() != 0) {
                bundle.putString("arg_button_text", str2);
            }
            eVar.setArguments(bundle);
            return eVar;
        }

        public final boolean b(@NotNull FragmentManager fragmentManager, @NotNull FindSimilarRouteParams findSimilarRouteParams, @Nullable String str, @Nullable String str2, @Nullable t70.d dVar) {
            Object obj;
            boolean z = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-863617529")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-863617529", new Object[]{this, fragmentManager, findSimilarRouteParams, str, str2, dVar})).booleanValue();
            }
            i.f(fragmentManager, "fragmentManager");
            try {
                if (fragmentManager.B("SkuUnavailableFindSimilarDialogFragment") != null) {
                    z = false;
                } else {
                    e eVarA = a(findSimilarRouteParams, str, str2);
                    eVarA.G2(dVar);
                    if (fragmentManager.M()) {
                        androidx.fragment.app.b bVar = new androidx.fragment.app.b(fragmentManager);
                        bVar.g(0, eVarA, "SkuUnavailableFindSimilarDialogFragment", 1);
                        bVar.o(true);
                    } else {
                        eVarA.showNow(fragmentManager, "SkuUnavailableFindSimilarDialogFragment");
                    }
                }
                obj = Result.constructor-impl(Boolean.valueOf(z));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Boolean bool = Boolean.FALSE;
            if (Result.isFailure-impl(obj)) {
                obj = bool;
            }
            return ((Boolean) obj).booleanValue();
        }
    }

    public static void E2(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-171923853")) {
            iSurgeon.surgeon$dispatch("-171923853", new Object[]{eVar});
        } else {
            if (!eVar.isAdded() || eVar.isRemoving() || eVar.isDetached()) {
                return;
            }
            eVar.dismissAllowingStateLoss();
        }
    }

    public static void F2(e eVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1612010425")) {
            iSurgeon.surgeon$dispatch("-1612010425", new Object[]{eVar, view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-886135492")) {
            iSurgeon2.surgeon$dispatch("-886135492", new Object[]{eVar});
            return;
        }
        eVar.f.removeCallbacks(eVar.g);
        if (eVar.isRemoving() || eVar.isDetached()) {
            return;
        }
        FindSimilarRouteParams findSimilarRouteParams = eVar.b;
        if (findSimilarRouteParams == null) {
            eVar.dismissAllowingStateLoss();
            return;
        }
        Context context = eVar.getContext();
        if (context == null) {
            eVar.dismissAllowingStateLoss();
            return;
        }
        t70.d dVar = eVar.e;
        if (dVar != null) {
            dVar.a("BDG_unavailable_float_Click", "unavailable_float");
        }
        t70.c cVar = t70.c.a;
        try {
            Result.constructor-impl(Boolean.valueOf(Nav.d(context).C(cVar.a(findSimilarRouteParams)).z(cVar.c(findSimilarRouteParams))));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        eVar.dismissAllowingStateLoss();
    }

    public final void G2(@Nullable t70.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-785378642")) {
            iSurgeon.surgeon$dispatch("-785378642", new Object[]{this, dVar});
        } else {
            this.e = dVar;
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-204935169")) {
            iSurgeon.surgeon$dispatch("-204935169", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        this.a = bundle != null ? bundle.getBoolean("state_already_exposed", false) : false;
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("arg_route_params") : null;
        this.b = serializable instanceof FindSimilarRouteParams ? (FindSimilarRouteParams) serializable : null;
        Bundle arguments2 = getArguments();
        this.c = arguments2 != null ? arguments2.getString("arg_title") : null;
        Bundle arguments3 = getArguments();
        this.d = arguments3 != null ? arguments3.getString("arg_button_text") : null;
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "294642632")) {
            return (Dialog) iSurgeon.surgeon$dispatch("294642632", new Object[]{this, bundle});
        }
        Dialog dialog = new Dialog(requireContext());
        dialog.requestWindowFeature(1);
        Window window = dialog.getWindow();
        if (window != null) {
            h0.c(0, window);
        }
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.clearFlags(2);
            window2.setDimAmount(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        }
        dialog.setCanceledOnTouchOutside(true);
        dialog.setCancelable(true);
        return dialog;
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1556999643")) {
            return (View) iSurgeon.surgeon$dispatch("-1556999643", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559115, viewGroup, false);
        i.e(viewInflate, "inflater.inflate(R.layou…imilar, container, false)");
        return viewInflate;
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2116188902")) {
            iSurgeon.surgeon$dispatch("-2116188902", new Object[]{this});
            return;
        }
        this.f.removeCallbacks(this.g);
        this.b = null;
        super.onDestroyView();
    }

    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1439824412")) {
            iSurgeon.surgeon$dispatch("-1439824412", new Object[]{this});
            return;
        }
        super/*androidx.fragment.app.Fragment*/.onResume();
        if (!this.a) {
            this.a = true;
            t70.d dVar = this.e;
            if (dVar != null) {
                dVar.b("Page_Detail_BDG_unavailable_float_Exposure", "unavailable_float", false);
            }
        }
        Handler handler = this.f;
        o oVar = this.g;
        handler.removeCallbacks(oVar);
        handler.postDelayed(oVar, OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
    }

    public final void onSaveInstanceState(@NotNull Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1637298886")) {
            iSurgeon.surgeon$dispatch("-1637298886", new Object[]{this, bundle});
            return;
        }
        i.f(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("state_already_exposed", this.a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0045  */
    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1934954008")) {
            iSurgeon.surgeon$dispatch("1934954008", new Object[]{this, view, bundle});
            return;
        }
        i.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131367951);
        AppCompatTextView appCompatTextViewFindViewById2 = view.findViewById(2131366444);
        String string2 = this.c;
        if (string2 == null) {
            string2 = getString(2131890156);
        } else {
            if (w.E(string2)) {
                string2 = null;
            }
            if (string2 == null) {
                string2 = getString(2131890156);
            }
        }
        appCompatTextViewFindViewById.setText(string2);
        String str = this.d;
        if (str == null) {
            string = getString(2131890154);
        } else {
            string = w.E(str) ? null : str;
            if (string == null) {
                string = getString(2131890154);
            }
        }
        appCompatTextViewFindViewById2.setText(string);
        appCompatTextViewFindViewById2.setOnClickListener(new av0.c(this, 5));
    }
}
