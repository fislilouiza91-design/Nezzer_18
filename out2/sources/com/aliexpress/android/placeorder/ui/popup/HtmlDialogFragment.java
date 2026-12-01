package com.aliexpress.android.placeorder.ui.popup;

import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.ui.popup.compliance.HtmlNavUtils;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/HtmlDialogFragment;", "Lcom/aliexpress/android/placeorder/ui/popup/UseCouponDialogFragment;", "<init>", "()V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HtmlDialogFragment extends UseCouponDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public String l = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String m = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String n = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public Integer o;

    public static void Q2(HtmlDialogFragment htmlDialogFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "238582899")) {
            iSurgeon.surgeon$dispatch("238582899", new Object[]{htmlDialogFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(htmlDialogFragment, "this$0");
        htmlDialogFragment.M2();
        Integer num = htmlDialogFragment.o;
        if (num != null) {
            int iIntValue = num.intValue();
            FragmentActivity activity = htmlDialogFragment.getActivity();
            htmlDialogFragment.H2(iIntValue, "html_dialog_event", h0.b(new Pair("avt", activity != null ? Integer.valueOf(activity.hashCode()) : null)));
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment
    @NotNull
    public final View N2(@NotNull LayoutInflater layoutInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-430666332")) {
            return (View) iSurgeon.surgeon$dispatch("-430666332", new Object[]{this, layoutInflater});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "mInflater");
        View viewInflate = layoutInflater.inflate(2131559516, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(2131367211);
        kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.tv_content)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131362431);
        kotlin.jvm.internal.i.e(viewFindViewById2, "view.findViewById(R.id.bt_ok)");
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(HtmlNavUtils.a(HtmlNavUtils.a, com.aliexpress.htmlspannable.a.a(textView, this.m)));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        if (this.n.length() > 0 && (viewFindViewById2 instanceof TextView)) {
            ((TextView) viewFindViewById2).setText(this.n);
        }
        viewFindViewById2.setOnClickListener(new com.aliexpress.android.aeaicart.ui.dialog.a(this, 1));
        return viewInflate;
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment
    @NotNull
    public final String P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1527550180") ? (String) iSurgeon.surgeon$dispatch("1527550180", new Object[]{this}) : this.l;
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment, com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final void onCreate(@Nullable Bundle bundle) {
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1451006351")) {
            iSurgeon.surgeon$dispatch("-1451006351", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setStyle(1, 2131952269);
        try {
            Bundle arguments = getArguments();
            JSONObject object = JSON.parseObject(arguments != null ? arguments.getString("floatFragDataKey") : null);
            String str = InitSecurityBridge.BLANK_STRING;
            if (object == null || (string = object.getString("titleText")) == null) {
                string = object != null ? object.getString("title") : null;
                if (string == null) {
                    string = InitSecurityBridge.BLANK_STRING;
                }
            }
            this.l = string;
            if (object == null || (string2 = object.getString("HTMLText")) == null) {
                string2 = object != null ? object.getString("content") : null;
                if (string2 == null) {
                    string2 = InitSecurityBridge.BLANK_STRING;
                }
            }
            this.m = string2;
            String string3 = object != null ? object.getString("buttonText") : null;
            if (string3 != null) {
                str = string3;
            }
            this.n = str;
            Bundle arguments2 = getArguments();
            this.o = arguments2 != null ? Integer.valueOf(arguments2.getInt("html_dialog_event_id")) : null;
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
