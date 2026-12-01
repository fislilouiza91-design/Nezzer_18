package ih1;

import com.facebook.share.model.CameraEffectArguments;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    @NotNull
    public static final HashMap<Class<?>, d> a = i0.g(new Pair[]{new Pair(String.class, new C0090a()), new Pair(String[].class, new b()), new Pair(JSONArray.class, new c())});

    /* JADX INFO: renamed from: ih1.a$a, reason: collision with other inner class name */
    public static final class C0090a implements d {
        @Override // ih1.a.d
        public final void a(@NotNull String str, @Nullable Object obj, @NotNull JSONObject jSONObject) throws JSONException {
            i.f(str, "key");
            jSONObject.put(str, obj);
        }
    }

    public static final class b implements d {
        @Override // ih1.a.d
        public final void a(@NotNull String str, @Nullable Object obj, @NotNull JSONObject jSONObject) throws JSONException {
            i.f(str, "key");
            JSONArray jSONArray = new JSONArray();
            String[] strArr = (String[]) obj;
            int length = strArr.length;
            int i = 0;
            while (i < length) {
                String str2 = strArr[i];
                i++;
                jSONArray.put(str2);
            }
            jSONObject.put(str, jSONArray);
        }
    }

    public static final class c implements d {
        @Override // ih1.a.d
        public final void a(@NotNull String str, @Nullable Object obj, @NotNull JSONObject jSONObject) throws JSONException {
            i.f(str, "key");
            throw new IllegalArgumentException("JSONArray's are not supported in bundles.");
        }
    }

    public interface d {
        void a(@NotNull String str, @Nullable Object obj, @NotNull JSONObject jSONObject) throws JSONException;
    }

    @JvmStatic
    @Nullable
    public static final JSONObject a(@Nullable CameraEffectArguments cameraEffectArguments) throws JSONException {
        if (cameraEffectArguments == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : cameraEffectArguments.keySet()) {
            Object obj = cameraEffectArguments.get(str);
            if (obj != null) {
                d dVar = a.get(obj.getClass());
                if (dVar == null) {
                    throw new IllegalArgumentException(i.l(obj.getClass(), "Unsupported type: "));
                }
                dVar.a(str, obj, jSONObject);
            }
        }
        return jSONObject;
    }
}
