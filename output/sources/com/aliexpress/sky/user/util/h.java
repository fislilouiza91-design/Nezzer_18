package com.aliexpress.sky.user.util;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.feedback.service.R;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.taobao.orange.OConstant;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(DialogInterface dialogInterface, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1192196107")) {
            iSurgeon.surgeon$dispatch("1192196107", new Object[]{dialogInterface, Integer.valueOf(i12)});
        } else {
            dialogInterface.dismiss();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:15:0x003a A[Catch: Exception -> 0x002c, TryCatch #0 {Exception -> 0x002c, blocks: (B:7:0x0023, B:13:0x0030, B:15:0x003a, B:18:0x0043), top: B:23:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:18:0x0043 A[Catch: Exception -> 0x002c, TRY_LEAVE, TryCatch #0 {Exception -> 0x002c, blocks: (B:7:0x0023, B:13:0x0030, B:15:0x003a, B:18:0x0043), top: B:23:0x0023 }] */
    public static void b(String str, FragmentActivity fragmentActivity, DialogInterface dialogInterface, int i12) {
        q61.h hVarH;
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "651626450")) {
            iSurgeon.surgeon$dispatch("651626450", new Object[]{str, fragmentActivity, dialogInterface, Integer.valueOf(i12)});
            return;
        }
        if (str != null) {
            try {
                if (!kotlin.text.t.t(str, OConstant.HTTP, false)) {
                    str = "http://m.aliexpress.com/login.htm";
                }
                hVarH = com.aliexpress.sky.user.manager.c0.g().h();
                if (hVarH != null) {
                    hVarH.k(fragmentActivity, str);
                    lVar = kotlin.l.f58020a;
                } else {
                    lVar = null;
                }
                if (lVar == null) {
                    fragmentActivity.startActivity(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(str)));
                }
            } catch (Exception e12) {
                com.aliexpress.service.utils.l.d("", e12, new Object[0]);
                dm.j.a("showDisableErrorDialog_error", e12);
            }
        } else {
            str = "http://m.aliexpress.com/login.htm";
            hVarH = com.aliexpress.sky.user.manager.c0.g().h();
            if (hVarH != null) {
                hVarH.k(fragmentActivity, str);
                lVar = kotlin.l.f58020a;
            } else {
                lVar = null;
            }
            if (lVar == null) {
                fragmentActivity.startActivity(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(str)));
            }
        }
        dialogInterface.dismiss();
    }

    public static void c(DialogInterface dialogInterface, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "653169047")) {
            iSurgeon.surgeon$dispatch("653169047", new Object[]{dialogInterface, Integer.valueOf(i12)});
        } else {
            dialogInterface.dismiss();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:15:0x003a A[Catch: Exception -> 0x002c, TryCatch #0 {Exception -> 0x002c, blocks: (B:7:0x0023, B:13:0x0030, B:15:0x003a, B:18:0x0043), top: B:23:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:18:0x0043 A[Catch: Exception -> 0x002c, TRY_LEAVE, TryCatch #0 {Exception -> 0x002c, blocks: (B:7:0x0023, B:13:0x0030, B:15:0x003a, B:18:0x0043), top: B:23:0x0023 }] */
    public static void d(int i12, Activity activity, DialogInterface dialogInterface, String str) {
        q61.h hVarH;
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1177381446")) {
            iSurgeon.surgeon$dispatch("1177381446", new Object[]{str, activity, dialogInterface, Integer.valueOf(i12)});
            return;
        }
        if (str != null) {
            try {
                if (!kotlin.text.t.t(str, OConstant.HTTP, false)) {
                    str = "http://m.aliexpress.com/login.htm";
                }
                hVarH = com.aliexpress.sky.user.manager.c0.g().h();
                if (hVarH != null) {
                    hVarH.k(activity, str);
                    lVar = kotlin.l.f58020a;
                } else {
                    lVar = null;
                }
                if (lVar == null) {
                    activity.startActivity(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(str)));
                }
            } catch (Exception e12) {
                com.aliexpress.service.utils.l.d("", e12, new Object[0]);
                dm.j.a("showRegainErrorDialog_error", e12);
            }
        } else {
            str = "http://m.aliexpress.com/login.htm";
            hVarH = com.aliexpress.sky.user.manager.c0.g().h();
            if (hVarH != null) {
                hVarH.k(activity, str);
                lVar = kotlin.l.f58020a;
            } else {
                lVar = null;
            }
            if (lVar == null) {
                activity.startActivity(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(str)));
            }
        }
        dialogInterface.dismiss();
    }

    @JvmStatic
    public static final void e(@Nullable final FragmentActivity fragmentActivity, @Nullable final String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1886479188")) {
            iSurgeon.surgeon$dispatch("1886479188", new Object[]{str, fragmentActivity});
            return;
        }
        if (fragmentActivity != null) {
            com.alibaba.felin.optional.dialog.b bVar = new com.alibaba.felin.optional.dialog.b(fragmentActivity);
            MaterialDialog.b bVar2 = bVar.f12645a;
            bVar2.h(R.string.skyuser_account_disabled_title);
            bVar2.a(R.string.skyuser_account_secure_disabled_content);
            bVar.e(fragmentActivity.getString(R.string.skyuser_cancel), new f());
            bVar.g(fragmentActivity.getString(R.string.skyuser_account_secure_disabled_positive_btn_text), new DialogInterface.OnClickListener() { // from class: com.aliexpress.sky.user.util.g
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i12) {
                    h.b(str, fragmentActivity, dialogInterface, i12);
                }
            });
            bVar.i();
        }
    }

    @JvmStatic
    public static final void f(@Nullable final Activity activity, @Nullable final String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-208170904")) {
            iSurgeon.surgeon$dispatch("-208170904", new Object[]{str, activity});
            return;
        }
        if (activity != null) {
            com.alibaba.felin.optional.dialog.b bVar = new com.alibaba.felin.optional.dialog.b(activity);
            MaterialDialog.b bVar2 = bVar.f12645a;
            bVar2.h(R.string.skyuser_account_garbage_or_stolen_title);
            bVar2.a(R.string.skyuser_account_garbage_or_stolen_content);
            String string = activity.getString(R.string.skyuser_cancel);
            kotlin.jvm.internal.i.e(string, "getString(R.string.skyuser_cancel)");
            Locale locale = activity.getResources().getConfiguration().locale;
            kotlin.jvm.internal.i.e(locale, "resources.configuration.locale");
            String upperCase = string.toUpperCase(locale);
            kotlin.jvm.internal.i.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
            bVar.e(upperCase, new d());
            String string2 = activity.getString(R.string.skyuser_btn_regain_access);
            kotlin.jvm.internal.i.e(string2, "getString(R.string.skyuser_btn_regain_access)");
            Locale locale2 = activity.getResources().getConfiguration().locale;
            kotlin.jvm.internal.i.e(locale2, "resources.configuration.locale");
            String upperCase2 = string2.toUpperCase(locale2);
            kotlin.jvm.internal.i.e(upperCase2, "this as java.lang.String).toUpperCase(locale)");
            bVar.g(upperCase2, new DialogInterface.OnClickListener() { // from class: com.aliexpress.sky.user.util.e
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i12) {
                    h.d(i12, activity, dialogInterface, str);
                }
            });
            bVar.i();
        }
    }
}
