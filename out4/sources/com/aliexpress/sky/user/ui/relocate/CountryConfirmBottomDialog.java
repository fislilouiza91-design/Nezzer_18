package com.aliexpress.sky.user.ui.relocate;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.cart.anc.biz.components.summary_tab.UsSummaryTabVH;
import com.aliexpress.sky.user.ui.relocate.CheckIPResultPojo;
import com.aliexpress.sky.user.ui.relocate.CountryConfirmBottomDialog;
import com.aliexpress.sky.user.util.c0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s61.c;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/sky/user/ui/relocate/CountryConfirmBottomDialog;", "Ls61/c;", "<init>", "()V", "a", "b", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCountryConfirmBottomDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CountryConfirmBottomDialog.kt\ncom/aliexpress/sky/user/ui/relocate/CountryConfirmBottomDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n1#2:168\n*E\n"})
public final class CountryConfirmBottomDialog extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @Nullable
    public b a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(b bVar, String str, DialogInterface dialogInterface) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1422320902")) {
                iSurgeon.surgeon$dispatch("-1422320902", new Object[]{bVar, str, dialogInterface});
            } else {
                bVar.a(str);
            }
        }

        @NotNull
        public final CountryConfirmBottomDialog b(@NotNull CheckIPResultPojo.CountryCheckInfo countryCheckInfo, @Nullable final String str, @NotNull final b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1569848708")) {
                return (CountryConfirmBottomDialog) iSurgeon.surgeon$dispatch("-1569848708", new Object[]{this, countryCheckInfo, str, bVar});
            }
            CountryConfirmBottomDialog countryConfirmBottomDialog = new CountryConfirmBottomDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("data", countryCheckInfo);
            bundle.putString("user_choose_code", str);
            countryConfirmBottomDialog.setArguments(bundle);
            countryConfirmBottomDialog.I2(bVar);
            countryConfirmBottomDialog.setCancelable(false);
            Dialog dialog = countryConfirmBottomDialog.getDialog();
            if (dialog != null) {
                dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: a71.e
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        CountryConfirmBottomDialog.a.a(bVar, str, dialogInterface);
                    }
                });
            }
            return countryConfirmBottomDialog;
        }
    }

    public interface b {
        void a(@Nullable String str);
    }

    public static void E2(CountryConfirmBottomDialog countryConfirmBottomDialog, String str, CheckIPResultPojo.CountryCheckInfo countryCheckInfo, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-247671577")) {
            iSurgeon.surgeon$dispatch("-247671577", new Object[]{countryConfirmBottomDialog, str, countryCheckInfo, view});
            return;
        }
        b bVar = countryConfirmBottomDialog.a;
        if (bVar != null) {
            com.aliexpress.sky.user.ui.relocate.a aVar = com.aliexpress.sky.user.ui.relocate.a.a;
            if (str == null) {
                str = "";
            }
            bVar.a(aVar.c(str, countryCheckInfo, true, countryConfirmBottomDialog.getContext()));
        }
        countryConfirmBottomDialog.dismiss();
    }

    public static void F2(CountryConfirmBottomDialog countryConfirmBottomDialog, String str, CheckIPResultPojo.CountryCheckInfo countryCheckInfo, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "551902952")) {
            iSurgeon.surgeon$dispatch("551902952", new Object[]{countryConfirmBottomDialog, str, countryCheckInfo, view});
            return;
        }
        b bVar = countryConfirmBottomDialog.a;
        if (bVar != null) {
            com.aliexpress.sky.user.ui.relocate.a aVar = com.aliexpress.sky.user.ui.relocate.a.a;
            if (str == null) {
                str = "";
            }
            bVar.a(aVar.c(str, countryCheckInfo, true, countryConfirmBottomDialog.getContext()));
        }
        countryConfirmBottomDialog.dismiss();
    }

    public static void G2(CountryConfirmBottomDialog countryConfirmBottomDialog, String str, CheckIPResultPojo.CountryCheckInfo countryCheckInfo, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1047246106")) {
            iSurgeon.surgeon$dispatch("-1047246106", new Object[]{countryConfirmBottomDialog, str, countryCheckInfo, view});
            return;
        }
        b bVar = countryConfirmBottomDialog.a;
        if (bVar != null) {
            com.aliexpress.sky.user.ui.relocate.a aVar = com.aliexpress.sky.user.ui.relocate.a.a;
            if (str == null) {
                str = "";
            }
            bVar.a(aVar.c(str, countryCheckInfo, false, countryConfirmBottomDialog.getContext()));
        }
        countryConfirmBottomDialog.dismiss();
    }

    public final CharSequence H2(String str, CheckIPResultPojo.CountryCheckInfo countryCheckInfo) {
        String strN;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1902544841")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("-1902544841", new Object[]{this, str, countryCheckInfo});
        }
        String strP = "";
        if (countryCheckInfo == null || (strN = countryCheckInfo.ipCountry) == null) {
            strN = "";
        }
        if (!TextUtils.isEmpty(e.q().n(getContext(), strN))) {
            strN = e.q().n(getContext(), strN);
        }
        if (str == null || w.E(str)) {
            return "";
        }
        if (countryCheckInfo != null && (str2 = countryCheckInfo.errorContent) != null) {
            i.e(strN, "ipCountryName");
            strP = t.p(t.p(str2, "{ip_country}", strN), "{region_country}", str);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strP);
        i.e(strN, "ipCountryName");
        int iC = w.C(strP, strN, 0, false, 6);
        while (iC > 0) {
            int length = strN.length() + iC;
            spannableStringBuilder.setSpan(new StyleSpan(1), iC, length, 33);
            iC = w.C(strP, strN, length, false, 4);
        }
        int iC2 = w.C(strP, str, 0, false, 6);
        while (iC2 > 0) {
            int length2 = str.length() + iC2;
            spannableStringBuilder.setSpan(new StyleSpan(1), iC2, length2, 33);
            iC2 = w.C(strP, str, length2, false, 4);
        }
        return spannableStringBuilder;
    }

    public final void I2(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1887180830")) {
            iSurgeon.surgeon$dispatch("-1887180830", new Object[]{this, bVar});
        } else {
            this.a = bVar;
        }
    }

    @Override // s61.c
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1219962786")) {
            iSurgeon.surgeon$dispatch("-1219962786", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
            setStyle(1, 2131952381);
        }
    }

    @Override // s61.c
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        String str;
        Object obj;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "168493158")) {
            return (View) iSurgeon.surgeon$dispatch("168493158", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131560745, viewGroup, false);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("data") : null;
        final CheckIPResultPojo.CountryCheckInfo countryCheckInfo = serializable instanceof CheckIPResultPojo.CountryCheckInfo ? (CheckIPResultPojo.CountryCheckInfo) serializable : null;
        Bundle arguments2 = getArguments();
        final String string = arguments2 != null ? arguments2.getString("user_choose_code") : null;
        String strN = e.q().n(getContext(), string);
        TextView textView = (TextView) viewInflate.findViewById(2131367294);
        TextView textView2 = (TextView) viewInflate.findViewById(2131367292);
        TextView textView3 = (TextView) viewInflate.findViewById(2131367291);
        TextView textView4 = (TextView) viewInflate.findViewById(2131367290);
        View viewFindViewById = viewInflate.findViewById(2131364194);
        if (countryCheckInfo == null || (str = countryCheckInfo.ipCountry) == null) {
            str = "";
        }
        textView.setText(countryCheckInfo != null ? countryCheckInfo.displayContent : null);
        try {
            obj = Result.constructor-impl(H2(strN, countryCheckInfo));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        textView2.setText((CharSequence) obj);
        textView3.setText(countryCheckInfo != null ? countryCheckInfo.confirmTag : null);
        textView4.setText(countryCheckInfo != null ? countryCheckInfo.cancelTag : null);
        textView3.setOnClickListener(new View.OnClickListener() { // from class: a71.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        CountryConfirmBottomDialog.G2((CountryConfirmBottomDialog) this, (String) string, (CheckIPResultPojo.CountryCheckInfo) countryCheckInfo, view);
                        break;
                    default:
                        UsSummaryTabVH.AEGCartSummaryViewHolder.X((UsSummaryTabVH.AEGCartSummaryViewHolder) this, (View) string, (im0.a) countryCheckInfo, view);
                        break;
                }
            }
        });
        if (str.equals("CN")) {
            textView4.setVisibility(8);
        } else {
            textView4.setOnClickListener(new View.OnClickListener() { // from class: a71.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CountryConfirmBottomDialog.E2(this.a, string, countryCheckInfo, view);
                }
            });
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: a71.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CountryConfirmBottomDialog.F2(this.a, string, countryCheckInfo, view);
            }
        });
        c0.i(i0.k(new Pair[]{new Pair("ipCountry", countryCheckInfo != null ? countryCheckInfo.ipCountry : null), new Pair("regionCountry", string)}));
        return viewInflate;
    }
}
