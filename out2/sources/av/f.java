package av;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import com.aliexpress.android.placeorder.types.DialogData;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public final g a(@NotNull String str, @Nullable JSONObject jSONObject) throws JSONException {
        String packageName;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1581348816")) {
            return (g) iSurgeon.surgeon$dispatch("1581348816", new Object[]{this, str, jSONObject});
        }
        i.f(str, "name");
        switch (str.hashCode()) {
            case -2019029869:
                if (str.equals("goto_url")) {
                    c cVar = new c(jSONObject);
                    if (jSONObject == null || !jSONObject.has(DialogData.ActionBtn.ACTION_URL)) {
                        cVar.b = null;
                        return cVar;
                    }
                    cVar.b = jSONObject.getString(DialogData.ActionBtn.ACTION_URL);
                    return cVar;
                }
                return null;
            case 1221600116:
                if (str.equals("show_reminder")) {
                    d dVar = new d(jSONObject);
                    if (jSONObject != null && jSONObject.has("commandName") && jSONObject.has("confirmContent")) {
                        dVar.b = true;
                        return dVar;
                    }
                    dVar.b = false;
                    return dVar;
                }
                return null;
            case 1275453523:
                if (str.equals("show_safe_mode")) {
                    return new e(jSONObject);
                }
                return null;
            case 1691223805:
                if (str.equals("do_update")) {
                    b bVar = new b(jSONObject);
                    if (jSONObject != null && jSONObject.has("appId")) {
                        String string = jSONObject.getString("appId");
                        i.e(string, "args.getString(\"appId\")");
                        bVar.b = string;
                        return bVar;
                    }
                    Application applicationD = AESreFlash.f.a().d();
                    String str2 = "com.alibaba.aliexpresshd";
                    if (applicationD != null && (packageName = applicationD.getPackageName()) != null) {
                        str2 = packageName;
                    }
                    bVar.b = str2;
                    return bVar;
                }
                return null;
            default:
                return null;
        }
    }
}
