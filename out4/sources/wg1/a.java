package wg1;

import android.util.Patterns;
import com.aliexpress.w.library.page.common.UnifiedFailureActivity;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.agoo.TaobaoConstants;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.android.abilitykit.ability.ModalAbility;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.File;
import java.io.FileInputStream;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    @NotNull
    public static final a a = new a();
    public static Object b;
    public static Object c;
    public static Object d;
    public static JSONObject e;
    public static boolean f;

    @JvmStatic
    @Nullable
    public static final float[] a(@NotNull String str, @NotNull JSONObject jSONObject) {
        if (!dh1.a.b(a.class)) {
            try {
                if (f) {
                    float[] fArr = new float[30];
                    for (int i = 0; i < 30; i++) {
                        fArr[i] = 0.0f;
                    }
                    try {
                        String lowerCase = str.toLowerCase();
                        i.e(lowerCase, "(this as java.lang.String).toLowerCase()");
                        JSONObject jSONObject2 = new JSONObject(jSONObject.optJSONObject(AKPopConfig.ATTACH_MODE_VIEW).toString());
                        String strOptString = jSONObject.optString("screenname");
                        JSONArray jSONArray = new JSONArray();
                        a aVar = a;
                        aVar.h(jSONArray, jSONObject2);
                        aVar.k(fArr, aVar.g(jSONObject2));
                        JSONObject jSONObjectB = aVar.b(jSONObject2);
                        if (jSONObjectB != null) {
                            i.e(strOptString, "screenName");
                            String string = jSONObject2.toString();
                            i.e(string, "viewTree.toString()");
                            aVar.k(fArr, aVar.f(jSONObjectB, jSONArray, strOptString, string, lowerCase));
                            return fArr;
                        }
                    } catch (JSONException unused) {
                    }
                }
            } catch (Throwable th) {
                dh1.a.a(a.class, th);
                return null;
            }
        }
        return null;
    }

    @JvmStatic
    @NotNull
    public static final String c(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        if (dh1.a.b(a.class)) {
            return null;
        }
        try {
            i.f(str, UnifiedFailureActivity.BUTTON_TEXT);
            i.f(str2, "activityName");
            String str4 = str3 + " | " + str2 + AVFSCacheConstants.COMMA_SEP + str;
            if (str4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = str4.toLowerCase();
            i.e(lowerCase, "(this as java.lang.String).toLowerCase()");
            return lowerCase;
        } catch (Throwable th) {
            dh1.a.a(a.class, th);
            return null;
        }
    }

    @JvmStatic
    public static final void d(@Nullable File file) {
        if (dh1.a.b(a.class)) {
            return;
        }
        try {
            try {
                e = new JSONObject();
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                e = new JSONObject(new String(bArr, kotlin.text.d.b));
                b = i0.i(new Pair[]{new Pair("ENGLISH", "1"), new Pair("GERMAN", "2"), new Pair("SPANISH", "3"), new Pair("JAPANESE", "4")});
                c = i0.i(new Pair[]{new Pair("VIEW_CONTENT", ConnectionServiceManager.TYPE_NONE), new Pair("SEARCH", "1"), new Pair("ADD_TO_CART", "2"), new Pair("ADD_TO_WISHLIST", "3"), new Pair("INITIATE_CHECKOUT", "4"), new Pair("ADD_PAYMENT_INFO", "5"), new Pair("PURCHASE", "6"), new Pair("LEAD", "7"), new Pair("COMPLETE_REGISTRATION", TaobaoConstants.MESSAGE_NOTIFY_CLICK)});
                d = i0.i(new Pair[]{new Pair("BUTTON_TEXT", "1"), new Pair("PAGE_TITLE", "2"), new Pair("RESOLVED_DOCUMENT_LINK", "3"), new Pair("BUTTON_ID", "4")});
                f = true;
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            dh1.a.a(a.class, th);
        }
    }

    public final JSONObject b(JSONObject jSONObject) {
        int length;
        if (!dh1.a.b(this)) {
            try {
                if (jSONObject.optBoolean("is_interacted")) {
                    return jSONObject;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
                if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                        i.e(jSONObject2, "children.getJSONObject(i)");
                        JSONObject jSONObjectB = b(jSONObject2);
                        if (jSONObjectB != null) {
                            return jSONObjectB;
                        }
                        if (i2 >= length) {
                            break;
                        }
                        i = i2;
                    }
                }
            } catch (JSONException unused) {
            } catch (Throwable th) {
                dh1.a.a(this, th);
            }
        }
        return null;
    }

    public final boolean e(String[] strArr, String[] strArr2) {
        if (!dh1.a.b(this)) {
            try {
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str = strArr[i];
                    i++;
                    int length2 = strArr2.length;
                    int i2 = 0;
                    while (i2 < length2) {
                        String str2 = strArr2[i2];
                        i2++;
                        if (w.u(str2, str, false)) {
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
                dh1.a.a(this, th);
                return false;
            }
        }
        return false;
    }

    public final float[] f(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3) {
        float[] fArr;
        float f2;
        float[] fArr2 = null;
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            float[] fArr3 = new float[30];
            int i = 0;
            while (true) {
                f2 = BitmapDescriptorFactory.HUE_RED;
                if (i >= 30) {
                    break;
                }
                fArr3[i] = 0.0f;
                i++;
                dh1.a.a(this, th);
                return fArr;
            }
            int length = jSONArray.length();
            fArr3[3] = length > 1 ? length - 1.0f : BitmapDescriptorFactory.HUE_RED;
            try {
                int length2 = jSONArray.length();
                if (length2 > 0) {
                    int i2 = 0;
                    while (true) {
                        int i3 = i2 + 1;
                        fArr = fArr2;
                        try {
                            try {
                                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                                i.e(jSONObject2, "siblings.getJSONObject(i)");
                                if (!dh1.a.b(this)) {
                                    try {
                                        if (((jSONObject2.optInt("classtypebitmask") & 1) << 5) > 0) {
                                            fArr3[9] = fArr3[9] + 1.0f;
                                        }
                                    } catch (Throwable th) {
                                        dh1.a.a(this, th);
                                    }
                                }
                                if (i3 >= length2) {
                                    break;
                                }
                                i2 = i3;
                                fArr2 = fArr;
                            } catch (JSONException unused) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                } else {
                    fArr = null;
                }
            } catch (JSONException unused2) {
            }
            fArr3[13] = -1.0f;
            fArr3[14] = -1.0f;
            String str4 = str + '|' + str3;
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            l(jSONObject, sb2, sb);
            String string = sb.toString();
            i.e(string, "hintSB.toString()");
            String string2 = sb2.toString();
            i.e(string2, "textSB.toString()");
            fArr3[15] = j("COMPLETE_REGISTRATION", "BUTTON_TEXT", string2) ? 1.0f : BitmapDescriptorFactory.HUE_RED;
            fArr3[16] = j("COMPLETE_REGISTRATION", "PAGE_TITLE", str4) ? 1.0f : BitmapDescriptorFactory.HUE_RED;
            fArr3[17] = j("COMPLETE_REGISTRATION", "BUTTON_ID", string) ? 1.0f : BitmapDescriptorFactory.HUE_RED;
            fArr3[18] = w.u(str2, "password", false) ? 1.0f : BitmapDescriptorFactory.HUE_RED;
            fArr3[19] = i("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", str2) ? 1.0f : BitmapDescriptorFactory.HUE_RED;
            fArr3[20] = i("(?i)(sign in)|login|signIn", str2) ? 1.0f : BitmapDescriptorFactory.HUE_RED;
            fArr3[21] = i("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", str2) ? 1.0f : BitmapDescriptorFactory.HUE_RED;
            fArr3[22] = j("PURCHASE", "BUTTON_TEXT", string2) ? 1.0f : BitmapDescriptorFactory.HUE_RED;
            fArr3[24] = j("PURCHASE", "PAGE_TITLE", str4) ? 1.0f : BitmapDescriptorFactory.HUE_RED;
            fArr3[25] = i("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", string2) ? 1.0f : BitmapDescriptorFactory.HUE_RED;
            fArr3[27] = i("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str4) ? 1.0f : BitmapDescriptorFactory.HUE_RED;
            fArr3[28] = j("LEAD", "BUTTON_TEXT", string2) ? 1.0f : BitmapDescriptorFactory.HUE_RED;
            if (j("LEAD", "PAGE_TITLE", str4)) {
                f2 = 1.0f;
            }
            fArr3[29] = f2;
            return fArr3;
        } catch (Throwable th3) {
            th = th3;
            fArr = null;
        }
    }

    public final float[] g(JSONObject jSONObject) {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            int i = 0;
            for (int i2 = 0; i2 < 30; i2++) {
                fArr[i2] = 0.0f;
            }
            String strOptString = jSONObject.optString("text");
            i.e(strOptString, "node.optString(TEXT_KEY)");
            String lowerCase = strOptString.toLowerCase();
            i.e(lowerCase, "(this as java.lang.String).toLowerCase()");
            String strOptString2 = jSONObject.optString("hint");
            i.e(strOptString2, "node.optString(HINT_KEY)");
            String lowerCase2 = strOptString2.toLowerCase();
            i.e(lowerCase2, "(this as java.lang.String).toLowerCase()");
            String strOptString3 = jSONObject.optString("classname");
            i.e(strOptString3, "node.optString(CLASS_NAME_KEY)");
            String lowerCase3 = strOptString3.toLowerCase();
            i.e(lowerCase3, "(this as java.lang.String).toLowerCase()");
            int iOptInt = jSONObject.optInt("inputtype", -1);
            String[] strArr = {lowerCase, lowerCase2};
            if (e(new String[]{"$", "amount", FirebaseAnalytics.Param.PRICE, "total"}, strArr)) {
                fArr[0] = fArr[0] + 1.0f;
            }
            if (e(new String[]{"password", "pwd"}, strArr)) {
                fArr[1] = fArr[1] + 1.0f;
            }
            if (e(new String[]{"tel", "phone"}, strArr)) {
                fArr[2] = fArr[2] + 1.0f;
            }
            if (e(new String[]{FirebaseAnalytics.Event.SEARCH}, strArr)) {
                fArr[4] = fArr[4] + 1.0f;
            }
            if (iOptInt >= 0) {
                fArr[5] = fArr[5] + 1.0f;
            }
            if (iOptInt == 3 || iOptInt == 2) {
                fArr[6] = fArr[6] + 1.0f;
            }
            if (iOptInt == 32 || Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                fArr[7] = fArr[7] + 1.0f;
            }
            if (w.u(lowerCase3, "checkbox", false)) {
                fArr[8] = fArr[8] + 1.0f;
            }
            if (e(new String[]{"complete", ModalAbility.API_CONFIRM, "done", ProtocolConst.KEY_SUBMIT}, new String[]{lowerCase})) {
                fArr[10] = fArr[10] + 1.0f;
            }
            if (w.u(lowerCase3, "radio", false) && w.u(lowerCase3, "button", false)) {
                fArr[12] = fArr[12] + 1.0f;
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
                int length = jSONArrayOptJSONArray.length();
                if (length > 0) {
                    while (true) {
                        int i3 = i + 1;
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                        i.e(jSONObject2, "childViews.getJSONObject(i)");
                        k(fArr, g(jSONObject2));
                        if (i3 >= length) {
                            break;
                        }
                        i = i3;
                    }
                }
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    public final boolean h(JSONArray jSONArray, JSONObject jSONObject) {
        boolean z;
        boolean z2;
        if (!dh1.a.b(this)) {
            try {
                if (jSONObject.optBoolean("is_interacted")) {
                    return true;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
                int length = jSONArrayOptJSONArray.length();
                if (length <= 0) {
                    z = false;
                    z2 = false;
                    break;
                }
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    if (jSONArrayOptJSONArray.getJSONObject(i).optBoolean("is_interacted")) {
                        z = true;
                        z2 = true;
                        break;
                    }
                    if (i2 >= length) {
                        z = false;
                        z2 = false;
                        break;
                    }
                    i = i2;
                }
                JSONArray jSONArray2 = new JSONArray();
                if (z) {
                    int length2 = jSONArrayOptJSONArray.length();
                    if (length2 > 0) {
                        int i3 = 0;
                        while (true) {
                            int i4 = i3 + 1;
                            jSONArray.put(jSONArrayOptJSONArray.getJSONObject(i3));
                            if (i4 >= length2) {
                                break;
                            }
                            i3 = i4;
                        }
                    }
                    return z2;
                }
                int length3 = jSONArrayOptJSONArray.length();
                if (length3 > 0) {
                    int i5 = 0;
                    while (true) {
                        int i6 = i5 + 1;
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i5);
                        i.e(jSONObject2, "child");
                        if (h(jSONArray, jSONObject2)) {
                            jSONArray2.put(jSONObject2);
                            z2 = true;
                        }
                        if (i6 >= length3) {
                            break;
                        }
                        i5 = i6;
                    }
                }
                jSONObject.put("childviews", jSONArray2);
                return z2;
            } catch (JSONException unused) {
            } catch (Throwable th) {
                dh1.a.a(this, th);
            }
        }
        return false;
    }

    public final boolean i(String str, String str2) {
        if (dh1.a.b(this)) {
            return false;
        }
        try {
            return Pattern.compile(str).matcher(str2).find();
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Map] */
    public final boolean j(String str, String str2, String str3) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        if (!dh1.a.b(this)) {
            try {
                JSONObject jSONObject = e;
                String strOptString = null;
                if (jSONObject == null) {
                    i.o("rules");
                    throw null;
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rulesForLanguage");
                if (jSONObjectOptJSONObject5 == null) {
                    jSONObjectOptJSONObject = null;
                } else {
                    ?? r4 = b;
                    if (r4 == 0) {
                        i.o("languageInfo");
                        throw null;
                    }
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject5.optJSONObject((String) r4.get("ENGLISH"));
                }
                if (jSONObjectOptJSONObject == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rulesForEvent")) == null) {
                    jSONObjectOptJSONObject3 = null;
                } else {
                    ?? r1 = c;
                    if (r1 == 0) {
                        i.o("eventInfo");
                        throw null;
                    }
                    jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject((String) r1.get(str));
                }
                if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("positiveRules")) != null) {
                    ?? r0 = d;
                    if (r0 == 0) {
                        i.o("textTypeInfo");
                        throw null;
                    }
                    strOptString = jSONObjectOptJSONObject4.optString((String) r0.get(str2));
                }
                if (strOptString != null) {
                    return i(strOptString, str3);
                }
            } catch (Throwable th) {
                dh1.a.a(this, th);
                return false;
            }
        }
        return false;
    }

    public final void k(float[] fArr, float[] fArr2) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            int length = fArr.length - 1;
            if (length < 0) {
                return;
            }
            int i = 0;
            while (true) {
                int i2 = i + 1;
                fArr[i] = fArr[i] + fArr2[i];
                if (i2 > length) {
                    return;
                } else {
                    i = i2;
                }
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    public final void l(JSONObject jSONObject, StringBuilder sb, StringBuilder sb2) {
        int length;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            String strOptString = jSONObject.optString("text", "");
            i.e(strOptString, "view.optString(TEXT_KEY, \"\")");
            String lowerCase = strOptString.toLowerCase();
            i.e(lowerCase, "(this as java.lang.String).toLowerCase()");
            String strOptString2 = jSONObject.optString("hint", "");
            i.e(strOptString2, "view.optString(HINT_KEY, \"\")");
            String lowerCase2 = strOptString2.toLowerCase();
            i.e(lowerCase2, "(this as java.lang.String).toLowerCase()");
            if (lowerCase.length() > 0) {
                sb.append(lowerCase);
                sb.append(" ");
            }
            if (lowerCase2.length() > 0) {
                sb2.append(lowerCase2);
                sb2.append(" ");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) <= 0) {
                return;
            }
            int i = 0;
            while (true) {
                int i2 = i + 1;
                try {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    i.e(jSONObject2, "currentChildView");
                    l(jSONObject2, sb, sb2);
                } catch (JSONException unused) {
                }
                if (i2 >= length) {
                    return;
                } else {
                    i = i2;
                }
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
