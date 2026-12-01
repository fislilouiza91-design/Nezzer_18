package com.taobao.android.abilitykit.ability.storage;

import android.content.Context;
import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.a;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.tlog.protocol.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p7.c;
import r7.b;
import r7.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0002`\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/taobao/android/abilitykit/ability/storage/LocalStorageAbility;", "Lcom/alibaba/ability/a;", "<init>", "()V", "", "api", "Lp7/c;", "context", "", "", "Lcom/alibaba/ability/AbilityData;", "params", "Lo7/a;", "callback", "Lr7/b;", "execute", "(Ljava/lang/String;Lp7/c;Ljava/util/Map;Lo7/a;)Lr7/b;", "Companion", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
public final class LocalStorageAbility implements a {

    @NotNull
    public static final String API_GET = "get";

    @NotNull
    public static final String API_REMOVE = "remove";

    @NotNull
    public static final String API_SET = "set";

    @Nullable
    public b execute(@NotNull String api, @NotNull c context, @NotNull Map<String, ? extends Object> params, @NotNull o7.a callback) {
        i.g(api, "api");
        i.g(context, "context");
        i.g(params, "params");
        i.g(callback, "callback");
        String strA = MegaUtils.a(Constants.KEY_FILE_NAME, "", params);
        if (strA == null) {
            i.m();
            throw null;
        }
        String strA2 = MegaUtils.a("key", (String) null, params);
        Context contextA = ((p7.a) context).a().a();
        if (strA2 == null || contextA == null) {
            return new r7.a("400", "NullParams, k=" + strA2 + ", ctx=" + contextA, 4);
        }
        int iHashCode = api.hashCode();
        if (iHashCode == -934610812) {
            if (api.equals(API_REMOVE)) {
                KvStorage.setLocal(contextA, strA, strA2, null);
                return new d(3, (Map) null);
            }
            return new r7.a("501", (String) null, 6);
        }
        if (iHashCode != 102230) {
            if (iHashCode == 113762 && api.equals("set")) {
                KvStorage.setLocal(contextA, strA, strA2, params.get("value"));
                return new d(3, (Map) null);
            }
        } else if (api.equals(API_GET)) {
            Object local = KvStorage.getLocal(contextA, strA, strA2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", local);
            return new d(2, jSONObject);
        }
        return new r7.a("501", (String) null, 6);
    }
}
