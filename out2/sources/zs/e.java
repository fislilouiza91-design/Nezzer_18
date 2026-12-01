package zs;

import android.app.AlertDialog;
import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ahe.jscore.uniapi.ui.AHEUniAPIUI;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    public final void a(@NotNull Context context, @Nullable JSONObject jSONObject, @Nullable AHEUniAPIUI.a aVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1359166668")) {
            iSurgeon.surgeon$dispatch("-1359166668", new Object[]{this, context, jSONObject, aVar});
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        try {
            String string = jSONObject.getString("title");
            String str = InitSecurityBridge.BLANK_STRING;
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            builder.setTitle(string);
            String string2 = jSONObject.getString("message");
            if (string2 == null) {
                string2 = InitSecurityBridge.BLANK_STRING;
            }
            builder.setMessage(string2);
            String string3 = jSONObject.getString("okbutton");
            if (string3 == null) {
                string3 = InitSecurityBridge.BLANK_STRING;
            }
            builder.setPositiveButton(string3, new c(aVar));
            String string4 = jSONObject.getString("cancelbutton");
            if (string4 != null) {
                str = string4;
            }
            builder.setNegativeButton(str, new d(aVar));
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            aVar.a(null);
        }
    }

    public final void b(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "258418864")) {
            iSurgeon.surgeon$dispatch("258418864", new Object[]{this, str, Integer.valueOf(i)});
        } else {
            ToastUtil.b(com.aidc.immortal.a.a, i <= 2 ? 0 : 1, str);
        }
    }
}
