package xg1;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import com.facebook.internal.AttributionIdentifiers;
import com.facebook.internal.p0;
import com.facebook.p;
import java.util.Iterator;
import lz0.b;
import ng1.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static final /* synthetic */ int d = 0;

    @Nullable
    public Uri a;

    @Nullable
    public JSONObject b;

    @Nullable
    public Bundle c;

    /* JADX WARN: Code duplicated, block: B:22:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0089 A[Catch: JSONException -> 0x0094, Exception -> 0x00ac, TRY_ENTER, TryCatch #1 {JSONException -> 0x0094, blocks: (B:23:0x0083, B:26:0x0089, B:27:0x008c, B:29:0x0090), top: B:51:0x0083, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0090 A[Catch: JSONException -> 0x0094, Exception -> 0x00ac, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0094, blocks: (B:23:0x0083, B:26:0x0089, B:27:0x008c, B:29:0x0090), top: B:51:0x0083, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x009e A[Catch: JSONException -> 0x00a9, Exception -> 0x00ac, TRY_ENTER, TryCatch #3 {JSONException -> 0x00a9, blocks: (B:33:0x0098, B:36:0x009e, B:37:0x00a1, B:39:0x00a5), top: B:54:0x0098, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5 A[Catch: JSONException -> 0x00a9, Exception -> 0x00ac, TRY_LEAVE, TryCatch #3 {JSONException -> 0x00a9, blocks: (B:33:0x0098, B:36:0x009e, B:37:0x00a1, B:39:0x00a5), top: B:54:0x0098, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void a(Context context, String str, b.b bVar) {
        JSONObject jSONObject;
        Bundle bundle;
        JSONObject jSONObject2;
        Bundle bundle2;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("event", "DEFERRED_APP_LINK");
            p0.L(jSONObject3, AttributionIdentifiers.a.a(context), k.a(context), p.g(context), context);
            p0.M(p.a(), jSONObject3);
            jSONObject3.put("application_package_name", context.getPackageName());
            String strConcat = str.concat("/activities");
            a aVarB = null;
            try {
                String str2 = GraphRequest.j;
                JSONObject jSONObject4 = GraphRequest.c.h(null, strConcat, jSONObject3, null).c().b;
                if (jSONObject4 != null) {
                    String strOptString = jSONObject4.optString("applink_args");
                    long jOptLong = jSONObject4.optLong("click_time", -1L);
                    String strOptString2 = jSONObject4.optString("applink_class");
                    String strOptString3 = jSONObject4.optString("applink_url");
                    if (!TextUtils.isEmpty(strOptString) && (aVarB = b(strOptString)) != null) {
                        if (jOptLong != -1) {
                            try {
                                JSONObject jSONObject5 = aVarB.b;
                                if (jSONObject5 != null) {
                                    jSONObject5.put("com.facebook.platform.APPLINK_TAP_TIME_UTC", jOptLong);
                                }
                                Bundle bundle3 = aVarB.c;
                                if (bundle3 != null) {
                                    bundle3.putString("com.facebook.platform.APPLINK_TAP_TIME_UTC", Long.toString(jOptLong));
                                    if (strOptString2 != null) {
                                        try {
                                            jSONObject = aVarB.b;
                                            if (jSONObject != null) {
                                                jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                            }
                                            bundle = aVarB.c;
                                            if (bundle != null) {
                                                bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                                if (strOptString3 != null) {
                                                    try {
                                                        jSONObject2 = aVarB.b;
                                                        if (jSONObject2 != null) {
                                                            jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                        }
                                                        bundle2 = aVarB.c;
                                                        if (bundle2 != null) {
                                                            bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                        }
                                                    } catch (JSONException unused) {
                                                        p pVar = p.a;
                                                    }
                                                }
                                            } else if (strOptString3 != null) {
                                                jSONObject2 = aVarB.b;
                                                if (jSONObject2 != null) {
                                                    jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                }
                                                bundle2 = aVarB.c;
                                                if (bundle2 != null) {
                                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                }
                                            }
                                        } catch (JSONException unused2) {
                                            p pVar2 = p.a;
                                        }
                                    } else if (strOptString3 != null) {
                                        jSONObject2 = aVarB.b;
                                        if (jSONObject2 != null) {
                                            jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                        bundle2 = aVarB.c;
                                        if (bundle2 != null) {
                                            bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                    }
                                } else if (strOptString2 != null) {
                                    jSONObject = aVarB.b;
                                    if (jSONObject != null) {
                                        jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                    }
                                    bundle = aVarB.c;
                                    if (bundle != null) {
                                        bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                        if (strOptString3 != null) {
                                            jSONObject2 = aVarB.b;
                                            if (jSONObject2 != null) {
                                                jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                            }
                                            bundle2 = aVarB.c;
                                            if (bundle2 != null) {
                                                bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                            }
                                        }
                                    } else if (strOptString3 != null) {
                                        jSONObject2 = aVarB.b;
                                        if (jSONObject2 != null) {
                                            jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                        bundle2 = aVarB.c;
                                        if (bundle2 != null) {
                                            bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                    }
                                } else if (strOptString3 != null) {
                                    jSONObject2 = aVarB.b;
                                    if (jSONObject2 != null) {
                                        jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                    bundle2 = aVarB.c;
                                    if (bundle2 != null) {
                                        bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                }
                            } catch (JSONException unused3) {
                                p pVar3 = p.a;
                            }
                        } else if (strOptString2 != null) {
                            jSONObject = aVarB.b;
                            if (jSONObject != null) {
                                jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                            }
                            bundle = aVarB.c;
                            if (bundle != null) {
                                bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                if (strOptString3 != null) {
                                    jSONObject2 = aVarB.b;
                                    if (jSONObject2 != null) {
                                        jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                    bundle2 = aVarB.c;
                                    if (bundle2 != null) {
                                        bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                }
                            } else if (strOptString3 != null) {
                                jSONObject2 = aVarB.b;
                                if (jSONObject2 != null) {
                                    jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                                bundle2 = aVarB.c;
                                if (bundle2 != null) {
                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                            }
                        } else if (strOptString3 != null) {
                            jSONObject2 = aVarB.b;
                            if (jSONObject2 != null) {
                                jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                            }
                            bundle2 = aVarB.c;
                            if (bundle2 != null) {
                                bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                            }
                        }
                    }
                }
            } catch (Exception unused4) {
                p pVar4 = p.a;
            }
            bVar.a(aVarB);
        } catch (JSONException e) {
            throw new FacebookException("An error occurred while preparing deferred app link", e);
        }
    }

    @Nullable
    public static a b(String str) {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("version");
            if (jSONObject.getJSONObject("bridge_args").getString("method").equals("applink") && string.equals("2")) {
                a aVar = new a();
                JSONObject jSONObject2 = jSONObject.getJSONObject("method_args");
                aVar.b = jSONObject2;
                if (jSONObject2.has("ref")) {
                    aVar.b.getString("ref");
                } else if (aVar.b.has("referer_data")) {
                    JSONObject jSONObject3 = aVar.b.getJSONObject("referer_data");
                    if (jSONObject3.has("fb_ref")) {
                        jSONObject3.getString("fb_ref");
                    }
                }
                if (aVar.b.has("target_url")) {
                    Uri uri = Uri.parse(aVar.b.getString("target_url"));
                    aVar.a = uri;
                    if (!dh1.a.b(a.class) && uri != null) {
                        try {
                            String queryParameter = uri.getQueryParameter("al_applink_data");
                            if (queryParameter != null) {
                                try {
                                    new JSONObject(queryParameter);
                                } catch (JSONException unused) {
                                }
                            }
                        } catch (Throwable th) {
                            dh1.a.a(a.class, th);
                        }
                    }
                }
                if (aVar.b.has("extras")) {
                    JSONObject jSONObject4 = aVar.b.getJSONObject("extras");
                    if (jSONObject4.has("deeplink_context")) {
                        JSONObject jSONObject5 = jSONObject4.getJSONObject("deeplink_context");
                        if (jSONObject5.has("promo_code")) {
                            jSONObject5.getString("promo_code");
                        }
                    }
                }
                aVar.c = c(aVar.b);
                return aVar;
            }
        } catch (FacebookException unused2) {
            p0 p0Var = p0.a;
            p pVar = p.a;
        } catch (JSONException unused3) {
            p0 p0Var2 = p0.a;
            p pVar2 = p.a;
        }
        return null;
    }

    public static Bundle c(JSONObject jSONObject) throws JSONException {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                bundle.putBundle(next, c((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int i = 0;
                if (jSONArray.length() == 0) {
                    bundle.putStringArray(next, new String[0]);
                } else {
                    Object obj2 = jSONArray.get(0);
                    if (obj2 instanceof JSONObject) {
                        Bundle[] bundleArr = new Bundle[jSONArray.length()];
                        while (i < jSONArray.length()) {
                            bundleArr[i] = c(jSONArray.getJSONObject(i));
                            i++;
                        }
                        bundle.putParcelableArray(next, bundleArr);
                    } else {
                        if (obj2 instanceof JSONArray) {
                            throw new FacebookException("Nested arrays are not supported.");
                        }
                        String[] strArr = new String[jSONArray.length()];
                        while (i < jSONArray.length()) {
                            strArr[i] = jSONArray.get(i).toString();
                            i++;
                        }
                        bundle.putStringArray(next, strArr);
                    }
                }
            } else {
                bundle.putString(next, obj.toString());
            }
        }
        return bundle;
    }
}
