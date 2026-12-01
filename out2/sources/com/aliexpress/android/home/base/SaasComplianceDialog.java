package com.aliexpress.android.home.base;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.h0;
import com.alibaba.aliexpresshd.home.splash.x;
import com.alibaba.global.payment.ui.widgets.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.page.b;
import com.aliexpress.android.home.base.addresscheck.AddressCheckLogic;
import com.aliexpress.android.home.base.pojo.ShipToSwitch;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicDialogFragment;
import java.io.Serializable;
import java.util.HashMap;
import ke.i;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/home/base/SaasComplianceDialog;", "Lcom/aliexpress/framework/base/AEBasicDialogFragment;", "<init>", "()V", "a", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SaasComplianceDialog extends AEBasicDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public AddressCheckLogic g;

    @Nullable
    public String h = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String i = InitSecurityBridge.BLANK_STRING;

    public interface a {
        void a();

        void d();
    }

    public static void E2(SaasComplianceDialog saasComplianceDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "310960101")) {
            iSurgeon.surgeon$dispatch("310960101", new Object[]{saasComplianceDialog, view});
            return;
        }
        saasComplianceDialog.L2(true);
        a aVarH2 = saasComplianceDialog.H2();
        if (aVarH2 != null) {
            aVarH2.d();
        }
        saasComplianceDialog.dismissAllowingStateLoss();
    }

    public static void F2(SaasComplianceDialog saasComplianceDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-528073561")) {
            iSurgeon.surgeon$dispatch("-528073561", new Object[]{saasComplianceDialog, view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-571263173")) {
            iSurgeon2.surgeon$dispatch("-571263173", new Object[]{saasComplianceDialog});
        } else {
            HashMap map = new HashMap();
            map.put("sourceCountryCode", saasComplianceDialog.h);
            map.put("targetCountryCode", saasComplianceDialog.i);
            map.put("curTime", String.valueOf(System.currentTimeMillis()));
            i.F(InitSecurityBridge.BLANK_STRING, "AEAddressSAASLegalAlertConfirmClk", map);
        }
        a aVarH2 = saasComplianceDialog.H2();
        if (aVarH2 != null) {
            aVarH2.a();
        }
        saasComplianceDialog.dismissAllowingStateLoss();
    }

    public static void G2(SaasComplianceDialog saasComplianceDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-108556730")) {
            iSurgeon.surgeon$dispatch("-108556730", new Object[]{saasComplianceDialog, view});
            return;
        }
        saasComplianceDialog.L2(false);
        a aVarH2 = saasComplianceDialog.H2();
        if (aVarH2 != null) {
            aVarH2.d();
        }
        saasComplianceDialog.dismissAllowingStateLoss();
    }

    @Nullable
    public final a H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1026755697") ? (a) iSurgeon.surgeon$dispatch("1026755697", new Object[]{this}) : this.g;
    }

    public final void I2(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "330309562")) {
            iSurgeon.surgeon$dispatch("330309562", new Object[]{this, str});
        } else {
            this.i = str;
        }
    }

    public final void J2(@Nullable AddressCheckLogic addressCheckLogic) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "500594087")) {
            iSurgeon.surgeon$dispatch("500594087", new Object[]{this, addressCheckLogic});
        } else {
            this.g = addressCheckLogic;
        }
    }

    public final void K2(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "19273153")) {
            iSurgeon.surgeon$dispatch("19273153", new Object[]{this, str});
        } else {
            this.h = str;
        }
    }

    public final void L2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879134899")) {
            iSurgeon.surgeon$dispatch("-879134899", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        HashMap map = new HashMap();
        map.put("sourceCountryCode", this.h);
        map.put("targetCountryCode", this.i);
        map.put("curTime", String.valueOf(System.currentTimeMillis()));
        if (z) {
            i.F(InitSecurityBridge.BLANK_STRING, "AEAddressSAASLegalAlertCloseClk", map);
        } else {
            i.F(InitSecurityBridge.BLANK_STRING, "AEAddressSAASLegalAlertCancelClk", map);
        }
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Window window;
        Window window2;
        Window window3;
        ImageView imageView;
        TextView textView;
        TextView textView2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-286176806")) {
            return (View) iSurgeon.surgeon$dispatch("-286176806", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131560606, viewGroup, false);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1613799826")) {
            iSurgeon2.surgeon$dispatch("-1613799826", new Object[]{this});
        } else {
            int iA = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 40.0f);
            Dialog dialog = getDialog();
            if (dialog != null && (window3 = dialog.getWindow()) != null) {
                h0.c(0, window3);
            }
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
                window2.requestFeature(1);
            }
            Dialog dialog3 = getDialog();
            if (dialog3 != null && (window = dialog3.getWindow()) != null) {
                window.getDecorView().setPadding(iA, 0, iA, 0);
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.width = -1;
                }
                if (attributes != null) {
                    attributes.height = -2;
                }
                window.setAttributes(attributes);
            }
        }
        Bundle arguments = getArguments();
        Serializable serializable = arguments == null ? null : arguments.getSerializable("shipToSwitch");
        if (serializable == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.android.home.base.pojo.ShipToSwitch");
        }
        ShipToSwitch.Model model = ((ShipToSwitch) serializable).model;
        TextView textView3 = viewInflate == null ? null : (TextView) viewInflate.findViewById(2131363112);
        if (textView3 != null) {
            textView3.setText(model.title);
        }
        TextView textView4 = viewInflate == null ? null : (TextView) viewInflate.findViewById(2131363101);
        if (textView4 != null) {
            textView4.setText(model.content);
        }
        TextView textView5 = viewInflate == null ? null : (TextView) viewInflate.findViewById(2131362709);
        if (textView5 != null) {
            textView5.setText(model.buttonOk);
        }
        TextView textView6 = viewInflate != null ? (TextView) viewInflate.findViewById(2131363149) : null;
        if (textView6 != null) {
            textView6.setText(model.buttonCancel);
        }
        if (viewInflate != null && (textView2 = (TextView) viewInflate.findViewById(2131362709)) != null) {
            textView2.setOnClickListener(new b(this, 4));
        }
        if (viewInflate != null && (textView = (TextView) viewInflate.findViewById(2131363149)) != null) {
            textView.setOnClickListener(new x(this, 8));
        }
        if (viewInflate == null || (imageView = (ImageView) viewInflate.findViewById(2131364161)) == null) {
            return viewInflate;
        }
        imageView.setOnClickListener(new q(this, 6));
        return viewInflate;
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1786748035")) {
            iSurgeon.surgeon$dispatch("1786748035", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1061514611")) {
            iSurgeon2.surgeon$dispatch("1061514611", new Object[]{this});
            return;
        }
        HashMap map = new HashMap();
        map.put("sourceCountryCode", this.h);
        map.put("targetCountryCode", this.i);
        map.put("curTime", String.valueOf(System.currentTimeMillis()));
        i.g("AEAddressSAASLegalAlertExp", map);
    }
}
