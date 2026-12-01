package com.facebook.appevents.ml;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import com.alibaba.global.payment.ui.widgets.j;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.GraphRequest;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.f0;
import com.facebook.internal.p0;
import com.facebook.p;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.taobao.analysis.v3.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.d0;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.ranges.IntRange;
import kotlin.ranges.h;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tg1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class ModelManager {

    @NotNull
    public static final ModelManager a = new ModelManager();

    @NotNull
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    @NotNull
    public static final List<String> c = r.g(new String[]{"other", "fb_mobile_complete_registration", "fb_mobile_add_to_cart", "fb_mobile_purchase", "fb_mobile_initiated_checkout"});

    @NotNull
    public static final List<String> d = r.g(new String[]{DevicePublicKeyStringDef.NONE, "address", "health"});

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/appevents/ml/ModelManager$Task;", "", "(Ljava/lang/String;I)V", "toKey", "", "toUseCase", "MTML_INTEGRITY_DETECT", "MTML_APP_EVENT_PREDICTION", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum Task {
        MTML_INTEGRITY_DETECT,
        MTML_APP_EVENT_PREDICTION;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[Task.valuesCustom().length];
                iArr[Task.MTML_INTEGRITY_DETECT.ordinal()] = 1;
                iArr[Task.MTML_APP_EVENT_PREDICTION.ordinal()] = 2;
                a = iArr;
            }
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Task[] valuesCustom() {
            Task[] taskArrValuesCustom = values();
            return (Task[]) Arrays.copyOf(taskArrValuesCustom, taskArrValuesCustom.length);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public final String toKey() throws NoWhenBranchMatchedException {
            int i = a.a[ordinal()];
            if (i == 1) {
                return "integrity_detect";
            }
            if (i == 2) {
                return "app_event_pred";
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public final String toUseCase() throws NoWhenBranchMatchedException {
            int i = a.a[ordinal()];
            if (i == 1) {
                return "MTML_INTEGRITY_DETECT";
            }
            if (i == 2) {
                return "MTML_APP_EVENT_PRED";
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public static final class a {

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        @Nullable
        public final String c;
        public final int d;

        @Nullable
        public final float[] e;

        @Nullable
        public File f;

        @Nullable
        public tg1.b g;

        @Nullable
        public Runnable h;

        /* JADX INFO: renamed from: com.facebook.appevents.ml.ModelManager$a$a, reason: collision with other inner class name */
        public static final class C0019a {
            @Nullable
            public static a a(@Nullable JSONObject jSONObject) {
                float[] fArr;
                float[] fArr2;
                if (jSONObject == null) {
                    return null;
                }
                try {
                    String string = jSONObject.getString("use_case");
                    String string2 = jSONObject.getString("asset_uri");
                    String strOptString = jSONObject.optString("rules_uri", null);
                    int i = jSONObject.getInt("version_id");
                    ModelManager modelManager = ModelManager.a;
                    JSONArray jSONArray = jSONObject.getJSONArray("thresholds");
                    if (dh1.a.b(ModelManager.class)) {
                        fArr2 = null;
                    } else {
                        try {
                            modelManager.getClass();
                            if (dh1.a.b(modelManager) || jSONArray == null) {
                                fArr = null;
                                fArr2 = fArr;
                            } else {
                                try {
                                    fArr = new float[jSONArray.length()];
                                    int length = jSONArray.length();
                                    if (length > 0) {
                                        int i2 = 0;
                                        while (true) {
                                            int i3 = i2 + 1;
                                            try {
                                                String string3 = jSONArray.getString(i2);
                                                i.e(string3, "jsonArray.getString(i)");
                                                fArr[i2] = Float.parseFloat(string3);
                                            } catch (JSONException unused) {
                                            }
                                            if (i3 >= length) {
                                                break;
                                            }
                                            i2 = i3;
                                        }
                                    }
                                } catch (Throwable th) {
                                    dh1.a.a(modelManager, th);
                                    fArr = null;
                                }
                                fArr2 = fArr;
                            }
                        } catch (Throwable th2) {
                            dh1.a.a(ModelManager.class, th2);
                            fArr2 = null;
                        }
                    }
                    i.e(string, "useCase");
                    i.e(string2, "assetUri");
                    return new a(string, string2, strOptString, i, fArr2);
                } catch (Exception unused2) {
                    return null;
                }
            }

            public static void b(@NotNull a aVar, @NotNull ArrayList arrayList) {
                File[] fileArrListFiles;
                File fileA = f.a();
                int i = aVar.d;
                String str = aVar.a;
                if (fileA != null && (fileArrListFiles = fileA.listFiles()) != null && fileArrListFiles.length != 0) {
                    String str2 = str + '_' + i;
                    int length = fileArrListFiles.length;
                    int i2 = 0;
                    while (i2 < length) {
                        File file = fileArrListFiles[i2];
                        i2++;
                        String name = file.getName();
                        i.e(name, AuthenticationTokenClaims.JSON_KEY_NAME);
                        if (t.t(name, str, false) && !t.t(name, str2, false)) {
                            file.delete();
                        }
                    }
                }
                String str3 = str + '_' + i;
                j jVar = new j(arrayList);
                String str4 = aVar.b;
                File file2 = new File(f.a(), str3);
                if (file2.exists()) {
                    jVar.a(file2);
                } else {
                    new com.facebook.appevents.internal.i(str4, file2, jVar).execute(new String[0]);
                }
            }
        }

        public a(@NotNull String str, @NotNull String str2, @Nullable String str3, int i, @Nullable float[] fArr) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = i;
            this.e = fArr;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Task.valuesCustom().length];
            iArr[Task.MTML_APP_EVENT_PREDICTION.ordinal()] = 1;
            iArr[Task.MTML_INTEGRITY_DETECT.ordinal()] = 2;
            a = iArr;
        }
    }

    @JvmStatic
    @Nullable
    public static final File d(@NotNull Task task) {
        if (!dh1.a.b(ModelManager.class)) {
            try {
                i.f(task, "task");
                a aVar = (a) b.get(task.toUseCase());
                if (aVar != null) {
                    return aVar.f;
                }
            } catch (Throwable th) {
                dh1.a.a(ModelManager.class, th);
                return null;
            }
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final String[] f(@NotNull Task task, @NotNull float[][] fArr, @NotNull String[] strArr) {
        if (!dh1.a.b(ModelManager.class)) {
            try {
                i.f(task, "task");
                a aVar = (a) b.get(task.toUseCase());
                tg1.b bVar = aVar == null ? null : aVar.g;
                if (bVar != null) {
                    float[] fArr2 = aVar.e;
                    int length = strArr.length;
                    int length2 = fArr[0].length;
                    tg1.a aVar2 = new tg1.a(new int[]{length, length2});
                    if (length > 0) {
                        int i = 0;
                        while (true) {
                            int i2 = i + 1;
                            System.arraycopy(fArr[i], 0, aVar2.c, i * length2, length2);
                            if (i2 >= length) {
                                break;
                            }
                            i = i2;
                        }
                    }
                    tg1.a aVarA = bVar.a(aVar2, strArr, task.toKey());
                    if (aVarA != null && fArr2 != null && aVarA.c.length != 0 && fArr2.length != 0) {
                        int i3 = b.a[task.ordinal()];
                        ModelManager modelManager = a;
                        if (i3 == 1) {
                            return modelManager.h(aVarA, fArr2);
                        }
                        if (i3 == 2) {
                            return modelManager.g(aVarA, fArr2);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                }
            } catch (Throwable th) {
                dh1.a.a(ModelManager.class, th);
                return null;
            }
        }
        return null;
    }

    public final void a(JSONObject jSONObject) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    a aVarA = a.C0019a.a(jSONObject.getJSONObject(itKeys.next()));
                    if (aVarA != null) {
                        b.put(aVarA.a, aVarA);
                    }
                } catch (JSONException unused) {
                    return;
                }
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0082 A[Catch: all -> 0x008e, TRY_ENTER, TryCatch #2 {all -> 0x008e, blocks: (B:5:0x0008, B:6:0x001b, B:8:0x0021, B:10:0x0040, B:12:0x0052, B:25:0x0082, B:28:0x0090, B:29:0x0093, B:31:0x009f, B:33:0x00b1, B:36:0x00c2, B:38:0x00c8, B:15:0x0059, B:16:0x005b, B:20:0x006e), top: B:46:0x0008, inners: #0 }] */
    public final void b() {
        Locale locale;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            String str = null;
            int iMax = 0;
            for (Map.Entry entry : b.entrySet()) {
                String str2 = (String) entry.getKey();
                a aVar = (a) entry.getValue();
                if (i.a(str2, Task.MTML_APP_EVENT_PREDICTION.toUseCase())) {
                    str = aVar.b;
                    iMax = Math.max(iMax, aVar.d);
                    FeatureManager featureManager = FeatureManager.a;
                    if (FeatureManager.b(FeatureManager.Feature.SuggestedEvents) && !dh1.a.b(this)) {
                        try {
                            p0 p0Var = p0.a;
                            try {
                                locale = p.a().getResources().getConfiguration().locale;
                            } catch (Exception unused) {
                                locale = null;
                            }
                            if (locale != null) {
                                String language = locale.getLanguage();
                                i.e(language, "locale.language");
                                if (w.u(language, "en", false)) {
                                    aVar.h = new dd0.f(1);
                                    arrayList.add(aVar);
                                }
                            } else {
                                aVar.h = new dd0.f(1);
                                arrayList.add(aVar);
                            }
                        } catch (Throwable th) {
                            dh1.a.a(this, th);
                        }
                    }
                }
                if (i.a(str2, Task.MTML_INTEGRITY_DETECT.toUseCase())) {
                    str = aVar.b;
                    iMax = Math.max(iMax, aVar.d);
                    FeatureManager featureManager2 = FeatureManager.a;
                    if (FeatureManager.b(FeatureManager.Feature.IntelligentIntegrity)) {
                        aVar.h = new f0(2);
                        arrayList.add(aVar);
                    }
                }
            }
            if (str == null || iMax <= 0 || arrayList.isEmpty()) {
                return;
            }
            a.C0019a.b(new a("MTML", str, null, iMax, null), arrayList);
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
        }
    }

    public final JSONObject c() {
        if (!dh1.a.b(this)) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString(ProtocolConst.KEY_FIELDS, TextUtils.join(Constants.Symbol.COMMA, new String[]{"use_case", "version_id", "asset_uri", "rules_uri", "thresholds"}));
                String str = GraphRequest.j;
                GraphRequest graphRequestG = GraphRequest.c.g(null, "app/model_asset", null);
                graphRequestG.d = bundle;
                JSONObject jSONObject = graphRequestG.c().b;
                if (jSONObject != null) {
                    return e(jSONObject);
                }
            } catch (Throwable th) {
                dh1.a.a(this, th);
                return null;
            }
        }
        return null;
    }

    public final JSONObject e(JSONObject jSONObject) {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("data");
                int length = jSONArray.length();
                if (length > 0) {
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("version_id", jSONObject3.getString("version_id"));
                        jSONObject4.put("use_case", jSONObject3.getString("use_case"));
                        jSONObject4.put("thresholds", jSONObject3.getJSONArray("thresholds"));
                        jSONObject4.put("asset_uri", jSONObject3.getString("asset_uri"));
                        if (jSONObject3.has("rules_uri")) {
                            jSONObject4.put("rules_uri", jSONObject3.getString("rules_uri"));
                        }
                        jSONObject2.put(jSONObject3.getString("use_case"), jSONObject4);
                        if (i2 >= length) {
                            break;
                        }
                        i = i2;
                    }
                }
                return jSONObject2;
            } catch (JSONException unused) {
                return new JSONObject();
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    public final String[] g(tg1.a aVar, float[] fArr) {
        if (!dh1.a.b(this)) {
            try {
                int[] iArr = aVar.a;
                int i = iArr[0];
                int i2 = iArr[1];
                float[] fArr2 = aVar.c;
                if (i2 == fArr.length) {
                    IntRange intRangeE = h.e(0, i);
                    ArrayList arrayList = new ArrayList(s.m(intRangeE));
                    d0 it = intRangeE.iterator();
                    while (it.hasNext()) {
                        int iC = it.c();
                        String str = DevicePublicKeyStringDef.NONE;
                        int length = fArr.length;
                        int i3 = 0;
                        int i4 = 0;
                        while (i3 < length) {
                            int i5 = i4 + 1;
                            if (fArr2[(iC * i2) + i4] >= fArr[i3]) {
                                str = d.get(i4);
                            }
                            i3++;
                            i4 = i5;
                        }
                        arrayList.add(str);
                    }
                    Object[] array = arrayList.toArray(new String[0]);
                    if (array != null) {
                        return (String[]) array;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            } catch (Throwable th) {
                dh1.a.a(this, th);
                return null;
            }
        }
        return null;
    }

    public final String[] h(tg1.a aVar, float[] fArr) {
        if (!dh1.a.b(this)) {
            try {
                int[] iArr = aVar.a;
                int i = iArr[0];
                int i2 = iArr[1];
                float[] fArr2 = aVar.c;
                if (i2 == fArr.length) {
                    IntRange intRangeE = h.e(0, i);
                    ArrayList arrayList = new ArrayList(s.m(intRangeE));
                    d0 it = intRangeE.iterator();
                    while (it.hasNext()) {
                        int iC = it.c();
                        String str = "other";
                        int length = fArr.length;
                        int i3 = 0;
                        int i4 = 0;
                        while (i3 < length) {
                            int i5 = i4 + 1;
                            if (fArr2[(iC * i2) + i4] >= fArr[i3]) {
                                str = c.get(i4);
                            }
                            i3++;
                            i4 = i5;
                        }
                        arrayList.add(str);
                    }
                    Object[] array = arrayList.toArray(new String[0]);
                    if (array != null) {
                        return (String[]) array;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            } catch (Throwable th) {
                dh1.a.a(this, th);
                return null;
            }
        }
        return null;
    }
}
