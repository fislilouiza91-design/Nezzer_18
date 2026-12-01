package com.taobao.android.abilitykit.utils;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.util.Map;
import java.util.StringTokenizer;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0007J\u001c\u0010\f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0007J$\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/taobao/android/abilitykit/utils/KeyPathUtils;", "", "()V", "DELIMITER", "", "getOrSetValue", "tokens", "Ljava/util/StringTokenizer;", "src", "isSet", "", "value", "getValue", "keyPath", "setValue", "ability_kit_release"}, k = 1, mv = {1, 1, 9})
public final class KeyPathUtils {

    @NotNull
    public static final String DELIMITER = " .[]";
    public static final KeyPathUtils INSTANCE = new KeyPathUtils();

    private KeyPathUtils() {
    }

    @JvmStatic
    @Nullable
    public static final Object getOrSetValue(@NotNull StringTokenizer tokens, @Nullable Object src, boolean isSet, @Nullable Object value) {
        i.g(tokens, "tokens");
        if (src != null && tokens.hasMoreTokens()) {
            do {
                String strNextToken = tokens.nextToken();
                if (!(src instanceof JSONObject)) {
                    Object obj = null;
                    if (src instanceof JSONArray) {
                        i.b(strNextToken, "token");
                        Integer numH = s.h(strNextToken);
                        if (numH != null) {
                            JSONArray jSONArray = (JSONArray) src;
                            if (i.h(jSONArray.size(), numH.intValue()) > 0) {
                                if (isSet && !tokens.hasMoreTokens()) {
                                    jSONArray.set(numH.intValue(), value);
                                    return Boolean.TRUE;
                                }
                                obj = jSONArray.get(numH.intValue());
                            }
                        }
                    }
                    src = obj;
                } else {
                    if (isSet && !tokens.hasMoreTokens()) {
                        ((Map) src).put(strNextToken, value);
                        return Boolean.TRUE;
                    }
                    src = ((JSONObject) src).get(strNextToken);
                }
                if (src == null) {
                    break;
                }
            } while (tokens.hasMoreTokens());
            if (isSet) {
                return Boolean.FALSE;
            }
        }
        return src;
    }

    @JvmStatic
    @Nullable
    public static final Object getValue(@NotNull String keyPath, @Nullable Object src) {
        i.g(keyPath, "keyPath");
        return getOrSetValue(new StringTokenizer(keyPath, DELIMITER, false), src, false, null);
    }

    @JvmStatic
    public static final boolean setValue(@NotNull String keyPath, @Nullable Object src, @Nullable Object value) {
        i.g(keyPath, "keyPath");
        return i.a(getOrSetValue(new StringTokenizer(keyPath, DELIMITER, false), src, true, value), Boolean.TRUE);
    }
}
