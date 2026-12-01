package com.taobao.android.abilitykit.ability;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;
import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.a;
import com.taobao.accs.connection.ConnectionServiceManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p7.c;
import r7.b;
import r7.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0002`\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/taobao/android/abilitykit/ability/ClipboardAbility;", "Lcom/alibaba/ability/a;", "<init>", "()V", "", "api", "Lp7/c;", "context", "", "", "Lcom/alibaba/ability/AbilityData;", "params", "Lo7/a;", "callback", "Lr7/b;", "execute", "(Ljava/lang/String;Lp7/c;Ljava/util/Map;Lo7/a;)Lr7/b;", "Companion", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
public class ClipboardAbility implements a {

    @NotNull
    public static final String API_SET = "set";

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Nullable
    public b execute(@NotNull String api, @NotNull c context, @NotNull Map<String, ? extends Object> params, @NotNull o7.a callback) throws TypeCastException {
        Context applicationContext;
        Boolean boolValueOf;
        i.g(api, "api");
        i.g(context, "context");
        i.g(params, "params");
        i.g(callback, "callback");
        Context contextA = ((p7.a) context).a().a();
        if (contextA == null || (applicationContext = contextA.getApplicationContext()) == null) {
            return new r7.a("400", "NoAppCtx", 4);
        }
        if (api.hashCode() != 113762 || !api.equals("set")) {
            return new r7.a("404", (String) null, 6);
        }
        String strA = MegaUtils.a("text", (String) null, params);
        if (strA == null) {
            strA = MegaUtils.a("value", (String) null, params);
        }
        if (strA == null) {
            return new r7.a("400", "NoValue", 4);
        }
        Object systemService = applicationContext.getSystemService("clipboard");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.content.ClipboardManager");
        }
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("commentValue", strA));
        Boolean bool = Boolean.FALSE;
        Object obj = params.get("silent");
        if (obj == null) {
            boolValueOf = null;
        } else if (obj instanceof Boolean) {
            boolValueOf = (Boolean) obj;
        } else {
            if (obj instanceof Double) {
                boolValueOf = Boolean.valueOf(((int) ((Number) obj).doubleValue()) != 0);
            } else if (obj instanceof Float) {
                boolValueOf = Boolean.valueOf(((int) ((Number) obj).floatValue()) != 0);
            } else if (obj instanceof Number) {
                boolValueOf = Boolean.valueOf(((Number) obj).intValue() != 0);
            } else {
                if (!(obj instanceof String)) {
                    throw new RuntimeException("parse boolean fail, data = [" + obj + ']');
                }
                boolValueOf = Boolean.valueOf(("False".equals(obj) || "false".equals(obj) || ConnectionServiceManager.TYPE_NONE.equals(obj) || "null".equals(obj) || "Null".equals(obj) || "nil".equals(obj)) ? false : true);
            }
        }
        if (boolValueOf != null) {
            bool = boolValueOf;
        }
        if (!bool.equals(Boolean.TRUE)) {
            Toast.makeText(applicationContext, "复制成功", 0).show();
        }
        return new d(3, (Map) null);
    }
}
