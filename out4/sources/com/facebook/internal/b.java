package com.facebook.internal;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    @NotNull
    public static final HashMap a;

    public static final class a implements h {
        @Override // com.facebook.internal.b.h
        public final void a(@NotNull String str, @NotNull Bundle bundle, @NotNull Object obj) throws JSONException {
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
        }
    }

    /* JADX INFO: renamed from: com.facebook.internal.b$b, reason: collision with other inner class name */
    public static final class C0021b implements h {
        @Override // com.facebook.internal.b.h
        public final void a(@NotNull String str, @NotNull Bundle bundle, @NotNull Object obj) throws JSONException {
            bundle.putInt(str, ((Integer) obj).intValue());
        }
    }

    public static final class c implements h {
        @Override // com.facebook.internal.b.h
        public final void a(@NotNull String str, @NotNull Bundle bundle, @NotNull Object obj) throws JSONException {
            bundle.putLong(str, ((Long) obj).longValue());
        }
    }

    public static final class d implements h {
        @Override // com.facebook.internal.b.h
        public final void a(@NotNull String str, @NotNull Bundle bundle, @NotNull Object obj) throws JSONException {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        }
    }

    public static final class e implements h {
        @Override // com.facebook.internal.b.h
        public final void a(@NotNull String str, @NotNull Bundle bundle, @NotNull Object obj) throws JSONException {
            bundle.putString(str, (String) obj);
        }
    }

    public static final class f implements h {
        @Override // com.facebook.internal.b.h
        public final void a(@NotNull String str, @NotNull Bundle bundle, @NotNull Object obj) throws JSONException {
            throw new IllegalArgumentException("Unexpected type from JSON");
        }
    }

    public static final class g implements h {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.facebook.internal.b.h
        public final void a(@NotNull String str, @NotNull Bundle bundle, @NotNull Object obj) throws JSONException {
            JSONArray jSONArray = (JSONArray) obj;
            ArrayList arrayList = new ArrayList();
            if (jSONArray.length() == 0) {
                bundle.putStringArrayList(str, arrayList);
                return;
            }
            int length = jSONArray.length();
            if (length > 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    Object obj2 = jSONArray.get(i);
                    if (!(obj2 instanceof String)) {
                        throw new IllegalArgumentException(kotlin.jvm.internal.i.l(obj2.getClass(), "Unexpected type in an array: "));
                    }
                    arrayList.add(obj2);
                    if (i2 < length) {
                        i = i2;
                    }
                }
            }
            bundle.putStringArrayList(str, arrayList);
        }
    }

    public interface h {
        void a(@NotNull String str, @NotNull Bundle bundle, @NotNull Object obj) throws JSONException;
    }

    static {
        HashMap map = new HashMap();
        a = map;
        map.put(Boolean.class, new a());
        map.put(Integer.class, new C0021b());
        map.put(Long.class, new c());
        map.put(Double.class, new d());
        map.put(String.class, new e());
        map.put(String[].class, new f());
        map.put(JSONArray.class, new g());
    }

    @JvmStatic
    @NotNull
    public static final Bundle a(@NotNull JSONObject jSONObject) throws JSONException {
        kotlin.jvm.internal.i.f(jSONObject, "jsonObject");
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj != JSONObject.NULL) {
                if (obj instanceof JSONObject) {
                    bundle.putBundle(next, a((JSONObject) obj));
                } else {
                    h hVar = (h) a.get(obj.getClass());
                    if (hVar == null) {
                        throw new IllegalArgumentException(kotlin.jvm.internal.i.l(obj.getClass(), "Unsupported type: "));
                    }
                    kotlin.jvm.internal.i.e(next, "key");
                    hVar.a(next, bundle, obj);
                }
            }
        }
        return bundle;
    }
}
