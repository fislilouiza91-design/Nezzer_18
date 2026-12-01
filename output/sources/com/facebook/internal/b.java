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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final HashMap f42555a;

    public static final class a implements h {
        @Override // com.facebook.internal.b.h
        public final void a(@NotNull String str, @NotNull Bundle bundle, @NotNull Object obj) throws JSONException {
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
        }
    }

    /* JADX INFO: renamed from: com.facebook.internal.b$b, reason: collision with other inner class name */
    public static final class C0366b implements h {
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
                int i12 = 0;
                while (true) {
                    int i13 = i12 + 1;
                    Object obj2 = jSONArray.get(i12);
                    if (!(obj2 instanceof String)) {
                        throw new IllegalArgumentException(kotlin.jvm.internal.i.l(obj2.getClass(), "Unexpected type in an array: "));
                    }
                    arrayList.add(obj2);
                    if (i13 < length) {
                        i12 = i13;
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
        f42555a = map;
        map.put(Boolean.class, new a());
        map.put(Integer.class, new C0366b());
        map.put(Long.class, new c());
        map.put(Double.class, new d());
        map.put(String.class, new e());
        map.put(String[].class, new f());
        map.put(JSONArray.class, new g());
    }

    @JvmStatic
    @NotNull
    public static final Bundle a(@NotNull JSONObject jsonObject) throws JSONException {
        kotlin.jvm.internal.i.f(jsonObject, "jsonObject");
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object obj = jsonObject.get(key);
            if (obj != JSONObject.NULL) {
                if (obj instanceof JSONObject) {
                    bundle.putBundle(key, a((JSONObject) obj));
                } else {
                    h hVar = (h) f42555a.get(obj.getClass());
                    if (hVar == null) {
                        throw new IllegalArgumentException(kotlin.jvm.internal.i.l(obj.getClass(), "Unsupported type: "));
                    }
                    kotlin.jvm.internal.i.e(key, "key");
                    hVar.a(key, bundle, obj);
                }
            }
        }
        return bundle;
    }
}
