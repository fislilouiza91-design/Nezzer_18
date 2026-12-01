package com.aliexpress.sky.user.util;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkyRuBanLoginDialogFragment;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeySettingActivity;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static AlertDialog f40202a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SkyRuBanLoginDialogFragment f40203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ FragmentManager f40204b;

        public a(SkyRuBanLoginDialogFragment skyRuBanLoginDialogFragment, FragmentManager fragmentManager) {
            this.f40203a = skyRuBanLoginDialogFragment;
            this.f40204b = fragmentManager;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1351625679")) {
                iSurgeon.surgeon$dispatch("-1351625679", new Object[]{this});
                return;
            }
            try {
                this.f40203a.show(this.f40204b, SkyRuBanLoginDialogFragment.f39591b.a());
            } catch (Exception e12) {
                dm.j.a("SkyLoginFragmentShowBanRuDialog", e12);
            }
        }
    }

    public interface b {
        void a();

        void b();
    }

    public static void a(SkyPasskeySettingActivity skyPasskeySettingActivity, z61.a.C1119a c1119a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310711606")) {
            return;
        }
        if (skyPasskeySettingActivity != null) {
            try {
                AlertDialog.Builder builder = new AlertDialog.Builder(skyPasskeySettingActivity);
                View viewInflate = LayoutInflater.from(skyPasskeySettingActivity).inflate(2131560763, (ViewGroup) null, false);
                TextView textView = (TextView) viewInflate.findViewById(2131368062);
                TextView textView2 = (TextView) viewInflate.findViewById(2131367211);
                TextView textView3 = (TextView) viewInflate.findViewById(2131367205);
                TextView textView4 = (TextView) viewInflate.findViewById(2131367142);
                textView.setText(2131886329);
                textView2.setText(2131886330);
                textView3.setText(2131886328);
                textView4.setText(2131886327);
                builder.setView(viewInflate);
                AlertDialog alertDialogCreate = builder.create();
                alertDialogCreate.show();
                Window window = alertDialogCreate.getWindow();
                if (window != null) {
                    window.setBackgroundDrawableResource(2131234292);
                    window.getWindowManager().getDefaultDisplay();
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.height = -2;
                    attributes.width = (int) (((double) com.aliexpress.service.utils.a.i(skyPasskeySettingActivity.getApplicationContext())) * 0.8d);
                    window.setAttributes(attributes);
                }
                alertDialogCreate.setCanceledOnTouchOutside(false);
                textView3.setOnClickListener(new t(c1119a, alertDialogCreate));
                textView4.setOnClickListener(new u(c1119a, alertDialogCreate));
            } catch (Exception e12) {
                dm.j.a("showDeletePasskeyDialog", e12);
            }
        }
    }

    public static void b(FragmentManager fragmentManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2078102445")) {
            iSurgeon.surgeon$dispatch("2078102445", new Object[]{fragmentManager});
        } else {
            if (fragmentManager == null) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new a(new SkyRuBanLoginDialogFragment(), fragmentManager));
        }
    }

    public static void c(FragmentActivity fragmentActivity, String str, b bVar, String str2, String str3) {
        AlertDialog alertDialogCreate;
        AlertDialog alertDialog;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-352915477")) {
            iSurgeon.surgeon$dispatch("-352915477", new Object[]{fragmentActivity, 2131886125, str, 2131886123, 2131886126, bVar, str2, str3});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AlertDialog alertDialog2 = f40202a;
        if (alertDialog2 == null || !alertDialog2.isShowing()) {
            c0.h(str3, "memberUnmatchSaas_Exposure", new HashMap());
            q qVar = new q(str3, bVar, str2);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "92076494")) {
                alertDialog = (AlertDialog) iSurgeon2.surgeon$dispatch("92076494", new Object[]{fragmentActivity, 2131886125, str, 2131886123, 2131886126, qVar});
            } else if (fragmentActivity != null) {
                try {
                    AlertDialog.Builder builder = new AlertDialog.Builder(fragmentActivity);
                    View viewInflate = LayoutInflater.from(fragmentActivity).inflate(2131560764, (ViewGroup) null, false);
                    TextView textView = (TextView) viewInflate.findViewById(2131368062);
                    TextView textView2 = (TextView) viewInflate.findViewById(2131367211);
                    TextView textView3 = (TextView) viewInflate.findViewById(2131367205);
                    TextView textView4 = (TextView) viewInflate.findViewById(2131367142);
                    textView.setText(2131886125);
                    textView2.setText(str);
                    textView3.setText(2131886126);
                    textView4.setText(2131886123);
                    builder.setView(viewInflate);
                    alertDialogCreate = builder.create();
                    try {
                        alertDialogCreate.show();
                        Window window = alertDialogCreate.getWindow();
                        if (window != null) {
                            window.setBackgroundDrawableResource(2131234292);
                            window.getWindowManager().getDefaultDisplay();
                            WindowManager.LayoutParams attributes = window.getAttributes();
                            attributes.height = -2;
                            attributes.width = (int) (((double) com.aliexpress.service.utils.a.i(fragmentActivity.getApplicationContext())) * 0.8d);
                            window.setAttributes(attributes);
                        }
                        alertDialogCreate.setCanceledOnTouchOutside(false);
                        textView3.setOnClickListener(new r(qVar, alertDialogCreate));
                        textView4.setOnClickListener(new s(qVar, alertDialogCreate));
                    } catch (Throwable th2) {
                        th = th2;
                        th.printStackTrace();
                        dm.j.a("SkyDialog_showErrorDialog_error", th);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    alertDialogCreate = null;
                }
                alertDialog = alertDialogCreate;
            } else {
                alertDialog = null;
            }
            f40202a = alertDialog;
        }
    }
}
