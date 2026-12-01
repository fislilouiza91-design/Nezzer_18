package lib.android.paypal.com.magnessdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StatFs;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class g {
    public static boolean a;
    public static String b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    public static Object b(Object obj) {
        if (obj instanceof Integer) {
            if (((Integer) obj).intValue() != 12345) {
                return obj;
            }
        } else if (obj instanceof Double) {
            if (((Double) obj).doubleValue() != 12345.0d) {
                return obj;
            }
        } else if (obj instanceof Long) {
            if (((Long) obj).longValue() != 12345) {
                return obj;
            }
        } else if (obj instanceof Float) {
            if (((Float) obj).floatValue() != 12345.0f) {
                return obj;
            }
        } else if (obj instanceof String) {
            return obj.equals("default") ? "-400" : obj;
        }
        return -400;
    }

    public static JSONObject c(@NonNull String str, @NonNull JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(lib.android.paypal.com.magnessdk.c.a.FEATURE.toString(), "s");
        jSONObject.put(lib.android.paypal.com.magnessdk.c.a.PAYLOAD.toString(), jSONArray);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("pairing_id", str);
        String string = lib.android.paypal.com.magnessdk.c.a.AUDIT_KEY.toString();
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONObject);
        jSONObject2.put(string, jSONArray2);
        return jSONObject2;
    }

    public static boolean e(String str, String str2) {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int i = 0;
        while (true) {
            if (i >= strArrSplit.length && i >= strArrSplit2.length) {
                break;
            }
            if (i >= strArrSplit.length || i >= strArrSplit2.length) {
                if (i >= strArrSplit.length) {
                    if (i < strArrSplit2.length && Integer.parseInt(strArrSplit2[i]) != 0) {
                        break;
                    }
                } else if (Integer.parseInt(strArrSplit[i]) != 0) {
                    return true;
                }
                i++;
            } else {
                if (Integer.parseInt(strArrSplit[i]) < Integer.parseInt(strArrSplit2[i])) {
                    break;
                }
                if (Integer.parseInt(strArrSplit[i]) > Integer.parseInt(strArrSplit2[i])) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public static JSONObject h(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("RiskManagerMG", 0);
        b = sharedPreferences.getString("RiskManagerMG", "");
        long jCurrentTimeMillis = sharedPreferences.getLong("RiskManagerMGTIMESTAMP", 0L);
        if (b.equals("") && jCurrentTimeMillis == 0) {
            b = h.b(true);
            jCurrentTimeMillis = System.currentTimeMillis();
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("RiskManagerMG", b);
            editorEdit.putLong("RiskManagerMGTIMESTAMP", jCurrentTimeMillis);
            editorEdit.apply();
        }
        HashMap map = new HashMap();
        map.put("id", b);
        map.put("created_at", jCurrentTimeMillis + "");
        try {
            return new JSONObject("{\"id\":" + ((String) map.get("id")) + ",\"created_at\":" + ((String) map.get("created_at")) + "}");
        } catch (JSONException unused) {
            return null;
        }
    }

    @RequiresApi(21)
    public final long a(int i) {
        String absolutePath;
        long blockSize;
        int blockCount;
        File file = new File("/storage");
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                absolutePath = "";
                break;
            }
            int length = fileArrListFiles.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    absolutePath = "";
                    break;
                }
                File file2 = fileArrListFiles[i2];
                if (file2.exists()) {
                    try {
                        if (android.os.Environment.isExternalStorageRemovable(file2)) {
                            absolutePath = file2.getAbsolutePath();
                            break;
                        }
                        continue;
                    } catch (Exception e2) {
                        lib.android.paypal.com.magnessdk.log.a.a(getClass(), e2);
                    }
                }
                i2++;
            }
            if (!absolutePath.isEmpty()) {
                File file3 = new File(absolutePath);
                if (file3.exists()) {
                    StatFs statFs = new StatFs(file3.getPath());
                    if (i == 600) {
                        blockSize = statFs.getBlockSize();
                        blockCount = statFs.getAvailableBlocks();
                    } else if (i == 601) {
                        blockSize = statFs.getBlockSize();
                        blockCount = statFs.getBlockCount();
                    }
                    return blockSize * ((long) blockCount);
                }
            }
        }
        return 12345L;
    }

    public final boolean d(Context context, String str) {
        try {
            return context.checkCallingOrSelfPermission(str) == 0;
        } catch (Exception e2) {
            lib.android.paypal.com.magnessdk.log.a.a(getClass(), e2);
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6 A[Catch: Exception -> 0x004b, TRY_LEAVE, TryCatch #0 {Exception -> 0x004b, blocks: (B:3:0x0004, B:5:0x000c, B:8:0x0014, B:10:0x0032, B:13:0x003a, B:15:0x0046, B:19:0x004e, B:21:0x0056, B:23:0x005e, B:25:0x006e, B:48:0x00b8, B:49:0x00bb, B:50:0x00c0, B:51:0x00c2, B:53:0x00c6), top: B:59:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca A[RETURN] */
    public final boolean f(lib.android.paypal.com.magnessdk.e eVar, int i, String str, String str2, Context context) {
        int i2;
        try {
            JSONObject jSONObjectOptJSONObject = eVar.a.optJSONObject(str2);
            if (jSONObjectOptJSONObject != null && !str.equalsIgnoreCase("")) {
                String string = jSONObjectOptJSONObject.getString(lib.android.paypal.com.magnessdk.c.i.MIN_VERSION.toString());
                String strReplaceAll = "5.5.1.release".replaceAll(".debug", "").replaceAll(".release", "");
                if (!string.equalsIgnoreCase("") && e(strReplaceAll, string)) {
                    if (!jSONObjectOptJSONObject.getBoolean(lib.android.paypal.com.magnessdk.c.i.OPEN.toString())) {
                        if (i == MagnesSource.PAYPAL.getVersion() || i == MagnesSource.VENMO.getVersion()) {
                            int iOptInt = jSONObjectOptJSONObject.optInt(lib.android.paypal.com.magnessdk.c.i.RAMP_THRESHOLD.toString(), 0);
                            if (!str.equalsIgnoreCase("")) {
                                String lowerCase = str.toLowerCase();
                                int iAbs = Math.abs(iOptInt);
                                int iAbs2 = Math.abs(lowerCase.hashCode());
                                if (iAbs2 > 0) {
                                    switch (str2) {
                                        case "s":
                                            i2 = iAbs2 % 100;
                                            if (i2 < iAbs) {
                                                a = true;
                                            }
                                            if (i2 < iAbs) {
                                                return true;
                                            }
                                            break;
                                        case "hw":
                                            iAbs2 /= 100;
                                            i2 = iAbs2 % 100;
                                            if (i2 < iAbs) {
                                                a = true;
                                            }
                                            if (i2 < iAbs) {
                                                return true;
                                            }
                                            break;
                                        case "td":
                                            iAbs2 /= 1000000;
                                            i2 = iAbs2 % 100;
                                            if (i2 < iAbs) {
                                                a = true;
                                            }
                                            if (i2 < iAbs) {
                                                return true;
                                            }
                                            break;
                                        case "ts":
                                            iAbs2 /= 10000;
                                            i2 = iAbs2 % 100;
                                            if (i2 < iAbs) {
                                                a = true;
                                            }
                                            if (i2 < iAbs) {
                                                return true;
                                            }
                                            break;
                                    }
                                }
                            }
                        }
                    } else {
                        return g(jSONObjectOptJSONObject, i, context);
                    }
                }
            }
            return false;
        } catch (Exception e2) {
            lib.android.paypal.com.magnessdk.log.a.a(getClass(), e2);
            return false;
        }
    }

    public final boolean g(JSONObject jSONObject, int i, Context context) {
        boolean z;
        boolean z2;
        try {
            String packageName = context.getPackageName();
            String strReplaceAll = "5.5.1.release".replaceAll(".debug", "").replaceAll(".release", "");
            Iterator it = h.g(jSONObject.getJSONArray(lib.android.paypal.com.magnessdk.c.i.EXCLUDED.toString())).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (((String) it.next()).equalsIgnoreCase(strReplaceAll)) {
                    z = true;
                    break;
                }
            }
            if (z) {
                ArrayList arrayListG = h.g(jSONObject.getJSONArray(lib.android.paypal.com.magnessdk.c.i.APP_IDS.toString()));
                JSONArray jSONArray = jSONObject.getJSONArray(lib.android.paypal.com.magnessdk.c.i.APP_SOURCES.toString());
                ArrayList arrayList = new ArrayList();
                if (jSONArray != null && jSONArray.length() > 0) {
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        arrayList.add((Integer) jSONArray.get(i2));
                    }
                }
                if (!arrayList.contains(Integer.valueOf(i))) {
                    Iterator it2 = arrayListG.iterator();
                    while (it2.hasNext()) {
                        if (((String) it2.next()).equalsIgnoreCase(packageName)) {
                            z2 = true;
                            if (z2) {
                            }
                        }
                    }
                    z2 = false;
                    if (z2) {
                    }
                }
                return false;
            }
            return true;
        } catch (Exception e2) {
            lib.android.paypal.com.magnessdk.log.a.a(getClass(), e2);
            return false;
        }
    }
}
