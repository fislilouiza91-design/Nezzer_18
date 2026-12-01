package com.aliexpress.android.home.base;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.h0;
import com.alibaba.global.payment.ui.widgets.r;
import com.alibaba.global.payment.ui.widgets.s;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.home.base.addresscheck.AddressCheckLogic;
import com.aliexpress.android.home.base.pojo.AddressCheckerDialog;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicDialogFragment;
import com.aliexpress.module.share.service.ShareConstants;
import java.io.Serializable;
import java.util.HashMap;
import ke.i;
import kotlin.Metadata;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ph.e;
import ug0.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/home/base/ShipToConflictDialog;", "Lcom/aliexpress/framework/base/AEBasicDialogFragment;", "<init>", "()V", "a", "b", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ShipToConflictDialog extends AEBasicDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public String g = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String h = "United States";

    @NotNull
    public String i = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String j = InitSecurityBridge.BLANK_STRING;
    public boolean k;

    @Nullable
    public AddressCheckLogic l;

    public interface a {
        void b(@NotNull String str, @NotNull String str2);

        void c();
    }

    public final class b implements Html.ImageGetter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.text.Html.ImageGetter
        @Nullable
        public final Drawable getDrawable(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-999310929")) {
                return (Drawable) iSurgeon.surgeon$dispatch("-999310929", new Object[]{this, str});
            }
            ShipToConflictDialog shipToConflictDialog = ShipToConflictDialog.this;
            int iA = h.a(shipToConflictDialog.getActivity(), str);
            Drawable drawable = null;
            try {
                FragmentActivity activity = shipToConflictDialog.getActivity();
                if (activity != null) {
                    drawable = activity.getDrawable(iA);
                }
                if (drawable == null) {
                    return drawable;
                }
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                return drawable;
            } catch (Exception e) {
                e.i("ShipToConflictDialog", new Object[]{"Get country flag error", e});
                return drawable;
            }
        }
    }

    public static void E2(ShipToConflictDialog shipToConflictDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1905716510")) {
            iSurgeon.surgeon$dispatch("-1905716510", new Object[]{shipToConflictDialog, view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        a aVar = InstrumentAPI.support(iSurgeon2, "1338846352") ? (a) iSurgeon2.surgeon$dispatch("1338846352", new Object[]{shipToConflictDialog}) : shipToConflictDialog.l;
        if (aVar != null) {
            aVar.c();
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-846682855")) {
            iSurgeon3.surgeon$dispatch("-846682855", new Object[]{shipToConflictDialog});
        } else {
            HashMap map = new HashMap();
            map.put("sourceCountryCode", shipToConflictDialog.g);
            map.put("targetCountryCode", shipToConflictDialog.i);
            map.put("curTime", String.valueOf(System.currentTimeMillis()));
            if (shipToConflictDialog.k) {
                i.F(InitSecurityBridge.BLANK_STRING, "AEAddressSAASServiceAlertCancelClk", map);
            } else {
                i.F(InitSecurityBridge.BLANK_STRING, "AEAddressSAASCountryConflictCancelClk", map);
            }
        }
        ShareConstants.setIsAECodeDialogCanShow(true);
        shipToConflictDialog.dismissAllowingStateLoss();
    }

    public static void F2(ShipToConflictDialog shipToConflictDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1969733955")) {
            iSurgeon.surgeon$dispatch("1969733955", new Object[]{shipToConflictDialog, view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-169447223")) {
            iSurgeon2.surgeon$dispatch("-169447223", new Object[]{shipToConflictDialog});
        } else {
            HashMap map = new HashMap();
            map.put("sourceCountryCode", shipToConflictDialog.g);
            map.put("targetCountryCode", shipToConflictDialog.i);
            map.put("curTime", String.valueOf(System.currentTimeMillis()));
            if (shipToConflictDialog.k) {
                i.F(InitSecurityBridge.BLANK_STRING, "AEAddressSAASServiceAlertConfirmClk", map);
            } else {
                i.F(InitSecurityBridge.BLANK_STRING, "AEAddressSAASCountryConflictConfirmClk", map);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        a aVar = InstrumentAPI.support(iSurgeon3, "1338846352") ? (a) iSurgeon3.surgeon$dispatch("1338846352", new Object[]{shipToConflictDialog}) : shipToConflictDialog.l;
        if (aVar != null) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            String str = InstrumentAPI.support(iSurgeon4, "-1978248861") ? (String) iSurgeon4.surgeon$dispatch("-1978248861", new Object[]{shipToConflictDialog}) : shipToConflictDialog.g;
            ISurgeon iSurgeon5 = $surgeonFlag;
            aVar.b(str, InstrumentAPI.support(iSurgeon5, "-1855008682") ? (String) iSurgeon5.surgeon$dispatch("-1855008682", new Object[]{shipToConflictDialog}) : shipToConflictDialog.i);
        }
        ShareConstants.setIsAECodeDialogCanShow(true);
        shipToConflictDialog.dismissAllowingStateLoss();
    }

    public final void G2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "598167929")) {
            iSurgeon.surgeon$dispatch("598167929", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.k = z;
        }
    }

    public final void H2(@Nullable AddressCheckLogic addressCheckLogic) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1846304390")) {
            iSurgeon.surgeon$dispatch("1846304390", new Object[]{this, addressCheckLogic});
        } else {
            this.l = addressCheckLogic;
        }
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View decorView;
        Window window;
        Window window2;
        TextView textView;
        TextView textView2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1589754892")) {
            return (View) iSurgeon.surgeon$dispatch("1589754892", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131560637, viewGroup, false);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "39905568")) {
            iSurgeon2.surgeon$dispatch("39905568", new Object[]{this});
        } else {
            int iA = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 40.0f);
            Dialog dialog = getDialog();
            if (dialog != null && (window2 = dialog.getWindow()) != null) {
                h0.c(0, window2);
            }
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (window = dialog2.getWindow()) != null) {
                window.requestFeature(1);
            }
            Dialog dialog3 = getDialog();
            Window window3 = dialog3 == null ? null : dialog3.getWindow();
            if (window3 != null && (decorView = window3.getDecorView()) != null) {
                decorView.setPadding(iA, 0, iA, 0);
            }
            WindowManager.LayoutParams attributes = window3 == null ? null : window3.getAttributes();
            if (attributes != null) {
                attributes.width = -1;
            }
            if (attributes != null) {
                attributes.height = -2;
            }
            if (window3 != null) {
                window3.setAttributes(attributes);
            }
        }
        Bundle arguments = getArguments();
        Serializable serializable = arguments == null ? null : arguments.getSerializable("addressCheck");
        if (serializable == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.android.home.base.pojo.AddressCheckerDialog");
        }
        AddressCheckerDialog addressCheckerDialog = (AddressCheckerDialog) serializable;
        String str = addressCheckerDialog.shipToCountry;
        String str2 = InitSecurityBridge.BLANK_STRING;
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        this.g = str;
        String str3 = addressCheckerDialog.shipToCountryFullName;
        if (str3 == null) {
            str3 = InitSecurityBridge.BLANK_STRING;
        }
        this.h = str3;
        String str4 = addressCheckerDialog.addressCountry;
        if (str4 == null) {
            str4 = InitSecurityBridge.BLANK_STRING;
        }
        this.i = str4;
        String str5 = addressCheckerDialog.addressCountryFullName;
        if (str5 == null) {
            str5 = InitSecurityBridge.BLANK_STRING;
        }
        this.j = str5;
        String string = addressCheckerDialog.alertContentText;
        if (string == null) {
            string = com.aidc.immortal.a.a.getString(2131891677);
            kotlin.jvm.internal.i.e(string, "getContext()\n           …R.string.your_cnty_is_xx)");
        }
        TextView textView3 = viewInflate == null ? null : (TextView) viewInflate.findViewById(2131363101);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-211463974")) {
            iSurgeon3.surgeon$dispatch("-211463974", new Object[]{this, string, textView3});
        } else if (string.length() > 0) {
            String strP = t.p(t.p(t.p(string, "{0}", "<img src=\"" + this.g + "\"></img> <b>" + ((Object) this.h) + "</b>"), "{1}", "<img src=\"" + this.i + "\"></img> <b>" + ((Object) this.j) + "</b>"), "{2}", String.valueOf(this.j));
            if (textView3 != null) {
                textView3.setText(Html.fromHtml(strP, new b(), null));
            }
        }
        if (!TextUtils.isEmpty(addressCheckerDialog.alertTitle)) {
            TextView textView4 = viewInflate == null ? null : (TextView) viewInflate.findViewById(2131363112);
            if (textView4 != null) {
                textView4.setText(addressCheckerDialog.alertTitle);
            }
        }
        TextView textView5 = viewInflate == null ? null : (TextView) viewInflate.findViewById(2131362709);
        if (textView5 != null) {
            String string2 = addressCheckerDialog.alertAcceptText;
            if (string2 == null) {
                string2 = com.aidc.immortal.a.a.getString(2131890809);
                kotlin.jvm.internal.i.e(string2, "getContext()\n           …tring(R.string.shipto_xx)");
            }
            String str6 = this.j;
            if (str6 != null) {
                str2 = str6;
            }
            textView5.setText(t.p(string2, "{2}", str2));
        }
        TextView textView6 = viewInflate != null ? (TextView) viewInflate.findViewById(2131363149) : null;
        if (textView6 != null) {
            textView6.setText(addressCheckerDialog.alertDenyText);
        }
        if (viewInflate != null && (textView2 = (TextView) viewInflate.findViewById(2131362709)) != null) {
            textView2.setOnClickListener(new r(this, 4));
        }
        if (viewInflate == null || (textView = (TextView) viewInflate.findViewById(2131363149)) == null) {
            return viewInflate;
        }
        textView.setOnClickListener(new s(this, 6));
        return viewInflate;
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1446429807")) {
            iSurgeon.surgeon$dispatch("-1446429807", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1463330561")) {
            iSurgeon2.surgeon$dispatch("1463330561", new Object[]{this});
            return;
        }
        HashMap map = new HashMap();
        map.put("sourceCountryCode", this.g);
        map.put("targetCountryCode", this.i);
        map.put("curTime", String.valueOf(System.currentTimeMillis()));
        if (this.k) {
            i.g("AEAddressSAASServiceAlertExp", map);
        } else {
            i.g("AEAddressSAASCountryConflictExp", map);
        }
    }
}
