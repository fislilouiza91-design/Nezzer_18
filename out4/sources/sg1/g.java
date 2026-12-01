package sg1;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.RestrictTo;
import com.facebook.p;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class g {

    @NotNull
    public static final g a = new g();

    @NotNull
    public static final HashMap<String, Method> b = new HashMap<>();

    @NotNull
    public static final HashMap<String, Class<?>> c = new HashMap<>();
    public static final String d = p.a().getPackageName();
    public static final SharedPreferences e = p.a().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
    public static final SharedPreferences f = p.a().getSharedPreferences("com.facebook.internal.PURCHASE", 0);

    @JvmStatic
    @NotNull
    public static final ArrayList<String> f(@NotNull Context context, @Nullable Object obj) {
        if (dh1.a.b(g.class)) {
            return null;
        }
        try {
            g gVar = a;
            return gVar.a(gVar.e(context, "inapp", obj));
        } catch (Throwable th) {
            dh1.a.a(g.class, th);
            return null;
        }
    }

    public final ArrayList<String> a(ArrayList<String> arrayList) {
        SharedPreferences sharedPreferences = f;
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            ArrayList<String> arrayList2 = new ArrayList<>();
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            for (String str : arrayList) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String string = jSONObject.getString("productId");
                    long j = jSONObject.getLong("purchaseTime");
                    String string2 = jSONObject.getString("purchaseToken");
                    if (jCurrentTimeMillis - (j / 1000) <= 86400 && !kotlin.jvm.internal.i.a(sharedPreferences.getString(string, ""), string2)) {
                        editorEdit.putString(string, string2);
                        arrayList2.add(str);
                    }
                } catch (JSONException unused) {
                }
            }
            editorEdit.apply();
            return arrayList2;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    public final Class<?> b(Context context, String str) {
        Class<?> clsLoadClass;
        if (dh1.a.b(this)) {
            return null;
        }
        HashMap<String, Class<?>> map = c;
        try {
            Class<?> cls = map.get(str);
            if (cls != null) {
                return cls;
            }
            int i = k.a;
            if (dh1.a.b(k.class)) {
                clsLoadClass = null;
            } else {
                try {
                    clsLoadClass = context.getClassLoader().loadClass(str);
                } catch (ClassNotFoundException unused) {
                    clsLoadClass = null;
                } catch (Throwable th) {
                    dh1.a.a(k.class, th);
                    clsLoadClass = null;
                }
            }
            if (clsLoadClass != null) {
                map.put(str, clsLoadClass);
            }
            return clsLoadClass;
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x008a  */
    public final Method c(Class<?> cls, String str) {
        Class[] clsArr;
        Method methodB;
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            HashMap<String, Method> map = b;
            Method method = map.get(str);
            if (method != null) {
                return method;
            }
            Class cls2 = Integer.TYPE;
            switch (str) {
                case "getPurchases":
                    kotlin.jvm.internal.i.e(cls2, "TYPE");
                    clsArr = new Class[]{cls2, String.class, String.class, String.class};
                    break;
                case "isBillingSupported":
                    kotlin.jvm.internal.i.e(cls2, "TYPE");
                    clsArr = new Class[]{cls2, String.class, String.class};
                    break;
                case "asInterface":
                    clsArr = new Class[]{IBinder.class};
                    break;
                case "getPurchaseHistory":
                    kotlin.jvm.internal.i.e(cls2, "TYPE");
                    clsArr = new Class[]{cls2, String.class, String.class, String.class, Bundle.class};
                    break;
                case "getSkuDetails":
                    kotlin.jvm.internal.i.e(cls2, "TYPE");
                    clsArr = new Class[]{cls2, String.class, String.class, Bundle.class};
                    break;
                default:
                    clsArr = null;
                    break;
            }
            if (clsArr == null) {
                methodB = k.b(cls, str, null);
            } else {
                int i = k.a;
                methodB = k.b(cls, str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            }
            if (methodB != null) {
                map.put(str, methodB);
            }
            return methodB;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    public final ArrayList d(Context context, Object obj) {
        ArrayList<String> stringArrayList;
        char c2 = 0;
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Context context2 = context;
            Object obj2 = obj;
            if (i(context2, "inapp", obj2)) {
                String string = null;
                int i = 0;
                boolean z = false;
                while (true) {
                    Bundle bundle = new Bundle();
                    Object[] objArr = new Object[5];
                    objArr[c2] = 6;
                    objArr[1] = d;
                    objArr[2] = "inapp";
                    objArr[3] = string;
                    objArr[4] = bundle;
                    Object objH = h(context2, "com.android.vending.billing.IInAppBillingService", "getPurchaseHistory", obj2, objArr);
                    if (objH != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        Bundle bundle2 = (Bundle) objH;
                        if (bundle2.getInt("RESPONSE_CODE") != 0 || (stringArrayList = bundle2.getStringArrayList("INAPP_PURCHASE_DATA_LIST")) == null) {
                            string = null;
                        } else {
                            for (String str : stringArrayList) {
                                try {
                                    if (jCurrentTimeMillis - (new JSONObject(str).getLong("purchaseTime") / 1000) > 1200) {
                                        z = true;
                                        break;
                                    }
                                    arrayList.add(str);
                                    i++;
                                } catch (JSONException unused) {
                                }
                            }
                            string = bundle2.getString("INAPP_CONTINUATION_TOKEN");
                        }
                    } else {
                        string = null;
                    }
                    if (i >= 30 || string == null || z) {
                        break;
                    }
                    context2 = context;
                    obj2 = obj;
                    c2 = 0;
                }
            }
            return arrayList;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0064 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:31:0x0066 A[EDGE_INSN: B:31:0x0066->B:25:0x0066 BREAK  A[LOOP:0: B:11:0x001a->B:33:?], SYNTHETIC] */
    public final ArrayList e(Context context, String str, Object obj) {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (obj != null && i(context, str, obj)) {
                String string = null;
                int size = 0;
                do {
                    Object objH = h(context, "com.android.vending.billing.IInAppBillingService", "getPurchases", obj, new Object[]{3, d, str, string});
                    if (objH == null) {
                        string = null;
                        if (size < 30) {
                            break;
                            break;
                        }
                    } else {
                        Bundle bundle = (Bundle) objH;
                        if (bundle.getInt("RESPONSE_CODE") == 0) {
                            ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                            if (stringArrayList == null) {
                                break;
                            }
                            size += stringArrayList.size();
                            arrayList.addAll(stringArrayList);
                            string = bundle.getString("INAPP_CONTINUATION_TOKEN");
                        } else {
                            string = null;
                        }
                        if (size < 30) {
                            break;
                        }
                    }
                } while (string != null);
            }
            return arrayList;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    public final LinkedHashMap g(Context context, ArrayList arrayList, Object obj, boolean z) {
        int size;
        int i = 0;
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (obj != null && !arrayList.isEmpty()) {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
                Object objH = h(context, "com.android.vending.billing.IInAppBillingService", "getSkuDetails", obj, new Object[]{3, d, z ? "subs" : "inapp", bundle});
                if (objH != null) {
                    Bundle bundle2 = (Bundle) objH;
                    if (bundle2.getInt("RESPONSE_CODE") == 0) {
                        ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList != null && arrayList.size() == stringArrayList.size() && (size = arrayList.size() - 1) >= 0) {
                            while (true) {
                                int i2 = i + 1;
                                Object obj2 = arrayList.get(i);
                                kotlin.jvm.internal.i.e(obj2, "skuList[i]");
                                String str = stringArrayList.get(i);
                                kotlin.jvm.internal.i.e(str, "skuDetailsList[i]");
                                linkedHashMap.put(obj2, str);
                                if (i2 > size) {
                                    break;
                                }
                                i = i2;
                            }
                        }
                        k(linkedHashMap);
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    public final Object h(Context context, String str, String str2, Object obj, Object[] objArr) {
        Method methodC;
        if (!dh1.a.b(this)) {
            try {
                Class<?> clsB = b(context, str);
                if (clsB != null && (methodC = c(clsB, str2)) != null) {
                    int i = k.a;
                    return k.d(clsB, obj, methodC, Arrays.copyOf(objArr, objArr.length));
                }
            } catch (Throwable th) {
                dh1.a.a(this, th);
                return null;
            }
        }
        return null;
    }

    public final boolean i(Context context, String str, Object obj) {
        if (!dh1.a.b(this) && obj != null) {
            try {
                try {
                    Object objH = h(context, "com.android.vending.billing.IInAppBillingService", "isBillingSupported", obj, new Object[]{3, d, str});
                    if (objH != null && ((Integer) objH).intValue() == 0) {
                        return true;
                    }
                } catch (Throwable th) {
                    th = th;
                    dh1.a.a(this, th);
                    return false;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return false;
    }

    public final LinkedHashMap j(ArrayList arrayList) {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String string = e.getString(str, null);
                if (string != null) {
                    List listM = w.M(string, new String[]{";"}, 2, 2);
                    if (jCurrentTimeMillis - Long.parseLong((String) listM.get(0)) < 43200) {
                        kotlin.jvm.internal.i.e(str, "sku");
                        linkedHashMap.put(str, listM.get(1));
                    } else {
                        continue;
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    public final void k(LinkedHashMap linkedHashMap) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences.Editor editorEdit = e.edit();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                editorEdit.putString((String) entry.getKey(), jCurrentTimeMillis + ';' + ((String) entry.getValue()));
            }
            editorEdit.apply();
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
