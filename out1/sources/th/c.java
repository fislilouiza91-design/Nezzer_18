package th;

import android.content.SharedPreferences;
import com.aliexpress.app.AEApp;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, a> f16176a = new HashMap<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile b f16177a;
    }

    public static SharedPreferences a(AEApp aEApp, String str, boolean z10) {
        a aVar;
        HashMap<String, a> map = f16176a;
        synchronized (map) {
            try {
                aVar = map.get(str);
                if (aVar == null) {
                    aVar = new a();
                    map.put(str, aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar.f16177a == null) {
            synchronized (aVar) {
                try {
                    if (aVar.f16177a == null) {
                        if (!z10) {
                            b(aEApp, str);
                        }
                        if (aVar.f16177a == null) {
                            aVar.f16177a = new b(new File(aEApp.getApplicationInfo().dataDir, "shared_prefs" + File.separatorChar + str + ".sp"));
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        return aVar.f16177a;
    }

    public static synchronized void b(AEApp aEApp, String str) {
        if (aEApp == null) {
            return;
        }
        try {
            SharedPreferences sharedPreferencesA = a(aEApp, "sp_replace_flag", true);
            if (!sharedPreferencesA.contains(str)) {
                SharedPreferences sharedPreferencesA2 = a(aEApp, str, true);
                SharedPreferences.Editor editorEdit = sharedPreferencesA2.edit();
                if (((b) sharedPreferencesA2).g() <= 1) {
                    Map<String, ?> all = aEApp.getSharedPreferences(str, 0).getAll();
                    all.size();
                    sharedPreferencesA2.hashCode();
                    if (all.size() > 0) {
                        for (Map.Entry<String, ?> entry : all.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (key != null && key.trim().length() > 0 && value != null) {
                                if (value instanceof String) {
                                    editorEdit.putString(key, (String) value);
                                } else if (value instanceof Long) {
                                    editorEdit.putLong(key, ((Long) value).longValue());
                                } else if (value instanceof Integer) {
                                    editorEdit.putInt(key, ((Integer) value).intValue());
                                } else if (value instanceof Float) {
                                    editorEdit.putFloat(key, ((Float) value).floatValue());
                                } else if (value instanceof Boolean) {
                                    editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
                                }
                            }
                        }
                        editorEdit.apply();
                    }
                }
                sharedPreferencesA.edit().putBoolean(str, true).apply();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
