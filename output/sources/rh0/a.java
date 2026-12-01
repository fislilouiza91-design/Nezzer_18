package rh0;

import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f67443a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static volatile Object f67444b = i0.e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static SharedPreferences f67445c;

    public final void a(@Nullable SharedPreferences sharedPreferences) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-688976057")) {
            iSurgeon.surgeon$dispatch("-688976057", new Object[]{this, sharedPreferences});
            return;
        }
        if (sharedPreferences == null) {
            return;
        }
        f67445c = sharedPreferences;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, ?> all = sharedPreferences.getAll();
        i.e(all, "sp.all");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            i.e(key, "key");
            if (t.l(key, "_pic_translate", false)) {
                String str = value instanceof String ? (String) value : null;
                if (str == null) {
                    str = "0";
                }
                linkedHashMap.put(key, str);
            }
        }
        f67444b = linkedHashMap;
    }

    public final void b(@NotNull LinkedHashMap linkedHashMap) {
        SharedPreferences.Editor editorEdit;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1132116601")) {
            iSurgeon.surgeon$dispatch("1132116601", new Object[]{this, linkedHashMap});
            return;
        }
        SharedPreferences sharedPreferences = f67445c;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (t.l(str, "_pic_translate", false)) {
                editorEdit.putString(str, str2);
            }
        }
        editorEdit.apply();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    public final boolean c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1928717866")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1928717866", new Object[]{this, str})).booleanValue();
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        return i.a(f67444b.get(i.l("_pic_translate", str)), "1");
    }
}
