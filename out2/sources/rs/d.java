package rs;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.windvane.plugin.AEPagePlugin;
import com.aliexpress.service.utils.l;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SuppressLint({"StaticFieldLeak"})
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static String a = "";
    public static String b = "";
    public static String c = "";
    public static String d = "";
    public static int e;

    @NotNull
    public static final d f = new d();

    public final void a(@NotNull Activity activity, @NotNull String str, @Nullable AEPagePlugin.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-30251308")) {
            iSurgeon.surgeon$dispatch("-30251308", new Object[]{this, activity, str, aVar});
            return;
        }
        i.f(str, "params");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1851089865")) {
            iSurgeon2.surgeon$dispatch("-1851089865", new Object[]{this, str});
        } else {
            try {
                JSONObject object = JSON.parseObject(str);
                String string = object.getString("startDate");
                i.e(string, "jsonParams.getString(\"startDate\")");
                a = string;
                String string2 = object.getString("endDate");
                i.e(string2, "jsonParams.getString(\"endDate\")");
                b = string2;
                String string3 = object.getString("title");
                i.e(string3, "jsonParams.getString(\"title\")");
                c = string3;
                String string4 = object.getString("description");
                i.e(string4, "jsonParams.getString(\"description\")");
                d = string4;
                e = object.getIntValue("remind");
                i.e(object.getString(DialogData.ActionBtn.ACTION_URL), "jsonParams.getString(\"url\")");
            } catch (Exception unused) {
            }
        }
        if (TextUtils.isEmpty(a) || TextUtils.isEmpty(b) || TextUtils.isEmpty(c)) {
            aVar.a("failed");
            return;
        }
        if (f61.b.c(activity, new String[]{"android.permission.WRITE_CALENDAR"})) {
            a.a.a(activity, a, b, c, d, e, aVar);
            return;
        }
        if (f61.b.f(activity, "android.permission.WRITE_CALENDAR")) {
            com.aliexpress.common.util.b.e(activity, InitSecurityBridge.BLANK_STRING, 0, "android.permission.WRITE_CALENDAR");
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2084447510")) {
            iSurgeon3.surgeon$dispatch("-2084447510", new Object[]{this, activity});
            return;
        }
        try {
            View viewInflate = LayoutInflater.from(activity).inflate(2131558782, (ViewGroup) null);
            i.e(viewInflate, "LayoutInflater.from(cont…permission_request, null)");
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setView(viewInflate);
            builder.setCancelable(false);
            AlertDialog alertDialogCreate = builder.create();
            i.e(alertDialogCreate, "builder.create()");
            Window window = alertDialogCreate.getWindow();
            if (window != null) {
                window.setBackgroundDrawableResource(2131233962);
            }
            ((Button) viewInflate.findViewById(2131362471)).setOnClickListener(new b(alertDialogCreate));
            ((Button) viewInflate.findViewById(2131362472)).setOnClickListener(new c(activity, alertDialogCreate));
            alertDialogCreate.show();
        } catch (Exception e2) {
            l.d(e2.getMessage(), e2, new Object[0]);
        }
    }

    public final void b(@NotNull Activity activity, @Nullable AEPagePlugin.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1496457682")) {
            iSurgeon.surgeon$dispatch("1496457682", new Object[]{this, activity, cVar});
        } else {
            cVar.a(Boolean.valueOf(f61.b.c(activity, new String[]{"android.permission.WRITE_CALENDAR"})));
        }
    }
}
