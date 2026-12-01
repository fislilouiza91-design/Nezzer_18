package com.aliexpress.android.tracking.ui.ahe.event;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.appcompat.widget.k;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.nav.Nav;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import ke.i;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHETriggerTrackingAHEEventEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String ACTION_CALL = "call";
    private static final String ACTION_COPY = "copy";
    private static final String ACTION_EMAIL = "email";
    private static final String ACTION_LINK = "link";
    private static final String ACTION_MAIL = "mail";
    private static final String ACTION_PHONE = "phone";
    private static final String ACTION_TEL = "tel";
    private static final String ACTION_WEB = "web";
    private static final String ACTION_WEBSITE = "website";
    public static final long AHE_EVENT_TRIGGER_TRACKING_AHE_EVENT = 141862559158654990L;
    private static final String CLICK_SPM = "a1z65.aeshippingtracking.carrierPopUp.0";
    private static final String EMAIL_EXP_SPM = "a1z65.aeshippingtracking.carrierPopUp.cpEmail";
    private static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());
    private static final String PAGE_NAME = "Page_AEShippingTracking";
    private static final String PHONE_EXP_SPM = "a1z65.aeshippingtracking.carrierPopUp.cpPhone";
    private static final String WEBSITE_EXP_SPM = "a1z65.aeshippingtracking.carrierPopUp.cpWeb";

    public enum ActionType {
        UNKNOWN,
        COPY,
        TELEPHONE,
        EMAIL,
        LINK
    }

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Context a;
        public final /* synthetic */ ActionType b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;

        public a(Context context, ActionType actionType, String str, String str2) {
            this.a = context;
            this.b = actionType;
            this.c = str;
            this.d = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "754469370")) {
                iSurgeon.surgeon$dispatch("754469370", new Object[]{this});
            } else {
                AHETriggerTrackingAHEEventEventHandler.this.handleAction(this.a, this.b, this.c, this.d);
            }
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ActionType.values().length];
            a = iArr;
            try {
                iArr[ActionType.TELEPHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ActionType.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ActionType.LINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ActionType.COPY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ActionType.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private static ActionType actionTypeForEventName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1573977686")) {
            return (ActionType) iSurgeon.surgeon$dispatch("1573977686", new Object[]{str});
        }
        if (str == null) {
            return ActionType.UNKNOWN;
        }
        String lowerCase = str.trim().toLowerCase(Locale.US);
        if (ACTION_COPY.equals(lowerCase)) {
            return ActionType.COPY;
        }
        if (ACTION_TEL.equals(lowerCase) || ACTION_PHONE.equals(lowerCase) || ACTION_CALL.equals(lowerCase)) {
            return ActionType.TELEPHONE;
        }
        if (ACTION_EMAIL.equals(lowerCase) || ACTION_MAIL.equals(lowerCase)) {
            return ActionType.EMAIL;
        }
        return (ACTION_LINK.equals(lowerCase) || ACTION_WEBSITE.equals(lowerCase) || ACTION_WEB.equals(lowerCase)) ? ActionType.LINK : ActionType.UNKNOWN;
    }

    private Map<String, String> buildParams(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1211199603")) {
            return (Map) iSurgeon.surgeon$dispatch("-1211199603", new Object[]{this, str, str2});
        }
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) ? Collections.EMPTY_MAP : k.b(str, str2);
    }

    private void commitClick(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-986554171")) {
            iSurgeon.surgeon$dispatch("-986554171", new Object[]{this, str, str2, str3});
        } else {
            i.e(PAGE_NAME, str, CLICK_SPM, buildParams(str2, str3));
        }
    }

    private void commitExposure(String str, String str2, String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2049199548")) {
            iSurgeon.surgeon$dispatch("2049199548", new Object[]{this, str, str2, str3, str4});
        } else {
            i.e(PAGE_NAME, str, str2, buildParams(str3, str4));
        }
    }

    private void copyText(Context context, String str, String str2) {
        ClipboardManager clipboardManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1066507500")) {
            iSurgeon.surgeon$dispatch("1066507500", new Object[]{this, context, str, str2});
        } else {
            if (context == null || (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) == null) {
                return;
            }
            clipboardManager.setPrimaryClip(ClipData.newPlainText(InitSecurityBridge.BLANK_STRING, str));
            showToast(context, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAction(Context context, ActionType actionType, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "168778296")) {
            iSurgeon.surgeon$dispatch("168778296", new Object[]{this, context, actionType, str, str2});
            return;
        }
        try {
            int i = b.a[actionType.ordinal()];
            if (i == 1) {
                openDialer(context, str);
                commitClick("carrier_phone_clk", "carrierPhone", str);
                return;
            }
            if (i == 2) {
                openMail(context, str, str2);
                commitClick("carrier_email_clk", "carrierEmail", str);
            } else if (i == 3) {
                openLink(context, str);
                commitClick("carrier_website_clk", "carrierWebsite", str);
            } else {
                if (i != 4) {
                    return;
                }
                copyText(context, str, str2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void openDialer(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "648176359")) {
            iSurgeon.surgeon$dispatch("648176359", new Object[]{this, context, str});
        } else {
            if (context == null) {
                return;
            }
            startActivitySafely(context, new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(str))), null);
        }
    }

    private void openLink(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1898027844")) {
            iSurgeon.surgeon$dispatch("1898027844", new Object[]{this, context, str});
        } else {
            if (context == null) {
                return;
            }
            Nav.d(context).z(str);
        }
    }

    private void openMail(Context context, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "290187723")) {
            iSurgeon.surgeon$dispatch("290187723", new Object[]{this, context, str, str2});
        } else {
            if (context == null) {
                return;
            }
            startActivitySafely(context, new Intent("android.intent.action.SENDTO", Uri.parse("mailto:" + Uri.encode(str) + "?subject=&body=")), str2);
        }
    }

    private void showToast(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055641892")) {
            iSurgeon.surgeon$dispatch("1055641892", new Object[]{this, context, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ToastUtil.b(context, 0, str);
        }
    }

    private void startActivitySafely(Context context, Intent intent, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1849808318")) {
            iSurgeon.surgeon$dispatch("-1849808318", new Object[]{this, context, intent, str});
            return;
        }
        try {
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
            } else {
                showToast(context, str);
            }
        } catch (Throwable th) {
            showToast(context, str);
            th.printStackTrace();
        }
    }

    private static String stringArgument(Object[] objArr, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "879243882")) {
            return (String) iSurgeon.surgeon$dispatch("879243882", new Object[]{objArr, Integer.valueOf(i)});
        }
        if (objArr != null && i < objArr.length) {
            Object obj = objArr[i];
            if (obj instanceof String) {
                return (String) obj;
            }
            if (obj instanceof Number) {
                return String.valueOf(obj);
            }
        }
        return null;
    }

    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1090153986")) {
            iSurgeon.surgeon$dispatch("-1090153986", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        String strStringArgument = stringArgument(objArr, 0);
        String strStringArgument2 = stringArgument(objArr, 1);
        String strStringArgument3 = stringArgument(objArr, 2);
        ActionType actionTypeActionTypeForEventName = actionTypeForEventName(strStringArgument);
        if (actionTypeActionTypeForEventName == ActionType.UNKNOWN || TextUtils.isEmpty(strStringArgument2)) {
            return;
        }
        a aVar = new a(aHERuntimeContext != null ? aHERuntimeContext.q() : null, actionTypeActionTypeForEventName, strStringArgument2, strStringArgument3);
        if (actionTypeActionTypeForEventName == ActionType.COPY) {
            MAIN_HANDLER.postDelayed(aVar, 100L);
        } else if (Looper.myLooper() == Looper.getMainLooper()) {
            aVar.run();
        } else {
            MAIN_HANDLER.post(aVar);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2090940476")) {
            iSurgeon.surgeon$dispatch("-2090940476", new Object[]{this, objArr, aHERuntimeContext});
            return;
        }
        String strStringArgument = stringArgument(objArr, 0);
        String strStringArgument2 = stringArgument(objArr, 1);
        ActionType actionTypeActionTypeForEventName = actionTypeForEventName(strStringArgument);
        if (TextUtils.isEmpty(strStringArgument2)) {
            return;
        }
        try {
            int i = b.a[actionTypeActionTypeForEventName.ordinal()];
            if (i == 1) {
                commitExposure("carrier_phone_exp", PHONE_EXP_SPM, "carrierPhone", strStringArgument2);
            } else if (i == 2) {
                commitExposure("carrier_email_exp", EMAIL_EXP_SPM, "carrierEmail", strStringArgument2);
            } else {
                if (i != 3) {
                    return;
                }
                commitExposure("carrier_website_exp", WEBSITE_EXP_SPM, "carrierWebsite", strStringArgument2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
