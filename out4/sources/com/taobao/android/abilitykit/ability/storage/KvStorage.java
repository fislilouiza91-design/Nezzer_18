package com.taobao.android.abilitykit.ability.storage;

import android.content.Context;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.utils.KeyPathUtils;
import com.taobao.android.tlog.protocol.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ)\u0010\f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/taobao/android/abilitykit/ability/storage/KvStorage;", "", "<init>", "()V", "Landroid/content/Context;", "ctx", "", Constants.KEY_FILE_NAME, "Lkotlin/l;", "init", "(Landroid/content/Context;Ljava/lang/String;)V", "key", "getLocal", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "value", "setLocal", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "FILE_PREFIX", "Ljava/lang/String;", "DATA_KEY", "", "Lcom/alibaba/fastjson/JSONObject;", "fileMap", "Ljava/util/Map;", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
public final class KvStorage {
    private static final String DATA_KEY = "data";
    private static final String FILE_PREFIX = "ability_storage_";
    public static final KvStorage INSTANCE = new KvStorage();
    private static final Map<String, JSONObject> fileMap = new LinkedHashMap();

    private KvStorage() {
    }

    @JvmStatic
    @Nullable
    public static final Object getLocal(@NotNull Context ctx, @NotNull String fileName, @NotNull String key) {
        i.g(ctx, "ctx");
        i.g(fileName, Constants.KEY_FILE_NAME);
        i.g(key, "key");
        init(ctx, fileName);
        JSONObject jSONObject = fileMap.get(fileName);
        if (jSONObject != null) {
            return KeyPathUtils.getValue(key, jSONObject);
        }
        i.m();
        throw null;
    }

    @JvmStatic
    private static final void init(Context ctx, String fileName) {
        JSONObject jSONObject;
        Map<String, JSONObject> map = fileMap;
        if (map.containsKey(fileName)) {
            return;
        }
        try {
            jSONObject = JSON.parseObject(ctx.getApplicationContext().getSharedPreferences(FILE_PREFIX + fileName, 0).getString("data", null));
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        map.put(fileName, jSONObject);
    }

    @JvmStatic
    public static final void setLocal(@NotNull Context ctx, @NotNull String fileName, @NotNull String key, @Nullable Object value) {
        i.g(ctx, "ctx");
        i.g(fileName, Constants.KEY_FILE_NAME);
        i.g(key, "key");
        init(ctx, fileName);
        JSONObject jSONObject = fileMap.get(fileName);
        if (jSONObject == null) {
            i.m();
            throw null;
        }
        JSONObject jSONObject2 = jSONObject;
        if (KeyPathUtils.setValue(key, jSONObject2, value)) {
            ctx.getApplicationContext().getSharedPreferences(FILE_PREFIX.concat(fileName), 0).edit().putString("data", jSONObject2.toJSONString()).apply();
        }
    }
}
