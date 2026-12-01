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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f61069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f61070b;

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
        int i12 = 0;
        while (true) {
            if (i12 >= strArrSplit.length && i12 >= strArrSplit2.length) {
                break;
            }
            if (i12 >= strArrSplit.length || i12 >= strArrSplit2.length) {
                if (i12 >= strArrSplit.length) {
                    if (i12 < strArrSplit2.length && Integer.parseInt(strArrSplit2[i12]) != 0) {
                        break;
                    }
                } else if (Integer.parseInt(strArrSplit[i12]) != 0) {
                    return true;
                }
                i12++;
            } else {
                if (Integer.parseInt(strArrSplit[i12]) < Integer.parseInt(strArrSplit2[i12])) {
                    break;
                }
                if (Integer.parseInt(strArrSplit[i12]) > Integer.parseInt(strArrSplit2[i12])) {
                    return true;
                }
                i12++;
            }
        }
        return false;
    }

    public static JSONObject h(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("RiskManagerMG", 0);
        f61070b = sharedPreferences.getString("RiskManagerMG", "");
        long jCurrentTimeMillis = sharedPreferences.getLong("RiskManagerMGTIMESTAMP", 0L);
        if (f61070b.equals("") && jCurrentTimeMillis == 0) {
            f61070b = h.b(true);
            jCurrentTimeMillis = System.currentTimeMillis();
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("RiskManagerMG", f61070b);
            editorEdit.putLong("RiskManagerMGTIMESTAMP", jCurrentTimeMillis);
            editorEdit.apply();
        }
        HashMap map = new HashMap();
        map.put("id", f61070b);
        map.put("created_at", jCurrentTimeMillis + "");
        try {
            return new JSONObject("{\"id\":" + ((String) map.get("id")) + ",\"created_at\":" + ((String) map.get("created_at")) + "}");
        } catch (JSONException unused) {
            return null;
        }
    }

    @RequiresApi(21)
    public final long a(int i12) {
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
            int i13 = 0;
            while (true) {
                if (i13 >= length) {
                    absolutePath = "";
                    break;
                }
                File file2 = fileArrListFiles[i13];
                if (file2.exists()) {
                    try {
                        if (android.os.Environment.isExternalStorageRemovable(file2)) {
                            absolutePath = file2.getAbsolutePath();
                            break;
                        }
                        continue;
                    } catch (Exception e12) {
                        lib.android.paypal.com.magnessdk.log.a.a(getClass(), e12);
                    }
                }
                i13++;
            }
            if (!absolutePath.isEmpty()) {
                File file3 = new File(absolutePath);
                if (file3.exists()) {
                    StatFs statFs = new StatFs(file3.getPath());
                    if (i12 == 600) {
                        blockSize = statFs.getBlockSize();
                        blockCount = statFs.getAvailableBlocks();
                    } else if (i12 == 601) {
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
        } catch (Exception e12) {
            lib.android.paypal.com.magnessdk.log.a.a(getClass(), e12);
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6 A[Catch: Exception -> 0x004b, TRY_LEAVE, TryCatch #0 {Exception -> 0x004b, blocks: (B:3:0x0004, B:5:0x000c, B:8:0x0014, B:10:0x0032, B:13:0x003a, B:15:0x0046, B:19:0x004e, B:21:0x0056, B:23:0x005e, B:25:0x006e, B:48:0x00b8, B:49:0x00bb, B:50:0x00c0, B:51:0x00c2, B:53:0x00c6), top: B:59:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca A[RETURN] */
    public final boolean f(lib.android.paypal.com.magnessdk.e eVar, int i12, String str, String str2, Context context) {
        int i13;
        try {
            JSONObject jSONObjectOptJSONObject = eVar.f61064a.optJSONObject(str2);
            if (jSONObjectOptJSONObject != null && !str.equalsIgnoreCase("")) {
                String string = jSONObjectOptJSONObject.getString(lib.android.paypal.com.magnessdk.c.i.MIN_VERSION.toString());
                String strReplaceAll = "5.5.1.release".replaceAll(".debug", "").replaceAll(".release", "");
                if (!string.equalsIgnoreCase("") && e(strReplaceAll, string)) {
                    if (!jSONObjectOptJSONObject.getBoolean(lib.android.paypal.com.magnessdk.c.i.OPEN.toString())) {
                        if (i12 == MagnesSource.PAYPAL.getVersion() || i12 == MagnesSource.VENMO.getVersion()) {
                            int iOptInt = jSONObjectOptJSONObject.optInt(lib.android.paypal.com.magnessdk.c.i.RAMP_THRESHOLD.toString(), 0);
                            if (!str.equalsIgnoreCase("")) {
                                String lowerCase = str.toLowerCase();
                                int iAbs = Math.abs(iOptInt);
                                int iAbs2 = Math.abs(lowerCase.hashCode());
                                if (iAbs2 > 0) {
                                    switch (str2) {
                                        case "s":
                                            i13 = iAbs2 % 100;
                                            if (i13 < iAbs) {
                                                f61069a = true;
                                            }
                                            if (i13 < iAbs) {
                                                return true;
                                            }
                                            break;
                                        case "hw":
                                            iAbs2 /= 100;
                                            i13 = iAbs2 % 100;
                                            if (i13 < iAbs) {
                                                f61069a = true;
                                            }
                                            if (i13 < iAbs) {
                                                return true;
                                            }
                                            break;
                                        case "td":
                                            iAbs2 /= 1000000;
                                            i13 = iAbs2 % 100;
                                            if (i13 < iAbs) {
                                                f61069a = true;
                                            }
                                            if (i13 < iAbs) {
                                                return true;
                                            }
                                            break;
                                        case "ts":
                                            iAbs2 /= 10000;
                                            i13 = iAbs2 % 100;
                                            if (i13 < iAbs) {
                                                f61069a = true;
                                            }
                                            if (i13 < iAbs) {
                                                return true;
                                            }
                                            break;
                                    }
                                }
                            }
                        }
                    } else {
                        return g(jSONObjectOptJSONObject, i12, context);
                    }
                }
            }
            return false;
        } catch (Exception e12) {
            lib.android.paypal.com.magnessdk.log.a.a(getClass(), e12);
            return false;
        }
    }

    public final boolean g(JSONObject jSONObject, int i12, Context context) {
        boolean z12;
        boolean z13;
        try {
            String packageName = context.getPackageName();
            String strReplaceAll = "5.5.1.release".replaceAll(".debug", "").replaceAll(".release", "");
            Iterator it = h.g(jSONObject.getJSONArray(lib.android.paypal.com.magnessdk.c.i.EXCLUDED.toString())).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z12 = false;
                    break;
                }
                if (((String) it.next()).equalsIgnoreCase(strReplaceAll)) {
                    z12 = true;
                    break;
                }
            }
            if (z12) {
                ArrayList arrayListG = h.g(jSONObject.getJSONArray(lib.android.paypal.com.magnessdk.c.i.APP_IDS.toString()));
                JSONArray jSONArray = jSONObject.getJSONArray(lib.android.paypal.com.magnessdk.c.i.APP_SOURCES.toString());
                ArrayList arrayList = new ArrayList();
                if (jSONArray != null && jSONArray.length() > 0) {
                    for (int i13 = 0; i13 < jSONArray.length(); i13++) {
                        arrayList.add((Integer) jSONArray.get(i13));
                    }
                }
                if (!arrayList.contains(Integer.valueOf(i12))) {
                    Iterator it2 = arrayListG.iterator();
                    while (it2.hasNext()) {
                        if (((String) it2.next()).equalsIgnoreCase(packageName)) {
                            z13 = true;
                            if (z13) {
                            }
                        }
                    }
                    z13 = false;
                    if (z13) {
                    }
                }
                return false;
            }
            return true;
        } catch (Exception e12) {
            lib.android.paypal.com.magnessdk.log.a.a(getClass(), e12);
            return false;
        }
    }
}
