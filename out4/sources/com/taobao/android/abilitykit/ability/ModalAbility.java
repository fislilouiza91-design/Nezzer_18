package com.taobao.android.abilitykit.ability;

import android.app.Activity;
import android.content.Context;
import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.a;
import com.alibaba.fastjson.JSONObject;
import com.taobao.analysis.v3.FalcoSpanStatus;
import com.taobao.android.abilitykit.ability.view.AlertDialog;
import com.taobao.android.abilitykit.ability.view.IAlertResultListener;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p7.c;
import r7.b;
import r7.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0002`\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/taobao/android/abilitykit/ability/ModalAbility;", "Lcom/alibaba/ability/a;", "<init>", "()V", "", "api", "Lp7/c;", "context", "", "", "Lcom/alibaba/ability/AbilityData;", "params", "Lo7/a;", "callback", "Lr7/b;", "execute", "(Ljava/lang/String;Lp7/c;Ljava/util/Map;Lo7/a;)Lr7/b;", "Companion", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
public final class ModalAbility implements a {

    @NotNull
    public static final String API_CONFIRM = "confirm";
    private static final String KEY_CONFIRM = "confirm";

    @Nullable
    public b execute(@NotNull String api, @NotNull c context, @NotNull final Map<String, ? extends Object> params, @NotNull final o7.a callback) {
        i.g(api, "api");
        i.g(context, "context");
        i.g(params, "params");
        i.g(callback, "callback");
        if (!api.equals("confirm")) {
            return new r7.a("501", (String) null, 6);
        }
        Context contextA = ((p7.a) context).a().a();
        if (!(contextA instanceof Activity)) {
            contextA = null;
        }
        Activity activity = (Activity) contextA;
        if (activity == null) {
            return new r7.a("400", "no activity", 4);
        }
        String strA = MegaUtils.a("title", (String) null, params);
        String strA2 = MegaUtils.a("content", (String) null, params);
        String strA3 = MegaUtils.a("confirmButtonText", (String) null, params);
        String strA4 = MegaUtils.a("cancelButtonText", (String) null, params);
        if (strA2 == null || w.E(strA2)) {
            return new r7.a("400", "alert title is null", 4);
        }
        try {
            new AlertDialog(activity, new IAlertResultListener() { // from class: com.taobao.android.abilitykit.ability.ModalAbility$execute$$inlined$let$lambda$1
                @Override // com.taobao.android.abilitykit.ability.view.IAlertResultListener
                public final void onResult(boolean z) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(ModalAbility.API_CONFIRM, Boolean.valueOf(z));
                    if (z) {
                        o7.a aVar = callback;
                        d dVar = new d(jSONObject, ModalAbility.API_CONFIRM);
                        aVar.getClass();
                        aVar.a.onCallback(dVar);
                        return;
                    }
                    o7.a aVar2 = callback;
                    d dVar2 = new d(jSONObject, FalcoSpanStatus.CANCEL);
                    aVar2.getClass();
                    aVar2.a.onCallback(dVar2);
                }
            }, strA, strA2, strA4, strA3).show();
            return new r7.c(3, (Map) null);
        } catch (Exception e) {
            return new r7.a("500", ah1.d.a(e, new StringBuilder("alert exp = ")), 4);
        }
    }
}
