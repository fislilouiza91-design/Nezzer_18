package com.facebook;

import com.facebook.internal.p0;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class GraphResponse {
    public static final /* synthetic */ int e = 0;

    @Nullable
    public final HttpURLConnection a;

    @Nullable
    public final JSONObject b;

    @Nullable
    public final FacebookRequestError c;

    @Nullable
    public final JSONObject d;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/facebook/GraphResponse$PagingDirection;", "", "(Ljava/lang/String;I)V", "NEXT", "PREVIOUS", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum PagingDirection {
        NEXT,
        PREVIOUS;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static PagingDirection[] valuesCustom() {
            PagingDirection[] pagingDirectionArrValuesCustom = values();
            return (PagingDirection[]) Arrays.copyOf(pagingDirectionArrValuesCustom, pagingDirectionArrValuesCustom.length);
        }
    }

    public static final class a {
        @JvmStatic
        @NotNull
        public static ArrayList a(@NotNull AbstractList abstractList, @Nullable HttpURLConnection httpURLConnection, @Nullable FacebookException facebookException) {
            kotlin.jvm.internal.i.f(abstractList, "requests");
            ArrayList arrayList = new ArrayList(kotlin.collections.s.m(abstractList));
            Iterator it = abstractList.iterator();
            while (it.hasNext()) {
                arrayList.add(new GraphResponse((GraphRequest) it.next(), httpURLConnection, new FacebookRequestError(httpURLConnection, facebookException)));
            }
            return arrayList;
        }

        public static GraphResponse b(GraphRequest graphRequest, HttpURLConnection httpURLConnection, Object obj, Object obj2) throws JSONException {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                FacebookRequestError.INSTANCE.getClass();
                FacebookRequestError facebookRequestErrorA = FacebookRequestError.Companion.a(jSONObject, obj2, httpURLConnection);
                if (facebookRequestErrorA != null) {
                    facebookRequestErrorA.toString();
                    if (facebookRequestErrorA.getErrorCode() == 190) {
                        p0 p0Var = p0.a;
                        AccessToken accessToken = graphRequest.a;
                        if (accessToken != null) {
                            AccessToken.INSTANCE.getClass();
                            if (accessToken.equals(AccessToken.Companion.d())) {
                                if (facebookRequestErrorA.getSubErrorCode() != 493) {
                                    f.f.a().d(null, true);
                                } else {
                                    AccessToken accessTokenD = AccessToken.Companion.d();
                                    if (kotlin.jvm.internal.i.a(accessTokenD != null ? Boolean.valueOf(accessTokenD.isExpired()) : null, Boolean.FALSE)) {
                                        AccessToken.Companion.c();
                                    }
                                }
                            }
                        }
                    }
                    return new GraphResponse(graphRequest, httpURLConnection, facebookRequestErrorA);
                }
                Object objT = p0.t("body", "FACEBOOK_NON_JSON_RESULT", jSONObject);
                if (objT instanceof JSONObject) {
                    JSONObject jSONObject2 = (JSONObject) objT;
                    return new GraphResponse(graphRequest, httpURLConnection, jSONObject2.toString(), jSONObject2);
                }
                if (objT instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objT;
                    String string = jSONArray.toString();
                    kotlin.jvm.internal.i.f(graphRequest, ProtocolConst.KEY_REQUEST);
                    kotlin.jvm.internal.i.f(string, "rawResponse");
                    return new GraphResponse(graphRequest, httpURLConnection, null, jSONArray, null);
                }
                obj = JSONObject.NULL;
                kotlin.jvm.internal.i.e(obj, "NULL");
            }
            if (obj == JSONObject.NULL) {
                return new GraphResponse(graphRequest, httpURLConnection, obj.toString(), null);
            }
            throw new FacebookException(kotlin.jvm.internal.i.l(obj.getClass().getSimpleName(), "Got unexpected object type in response, class: "));
        }

        @JvmStatic
        @NotNull
        public static ArrayList c(@Nullable InputStream inputStream, @Nullable HttpURLConnection httpURLConnection, @NotNull t tVar) throws Throwable {
            Object obj;
            kotlin.jvm.internal.i.f(tVar, "requests");
            String strJ = p0.J(inputStream);
            com.facebook.internal.d0.a aVar = com.facebook.internal.d0.d;
            com.facebook.internal.d0.a.b(LoggingBehavior.INCLUDE_RAW_RESPONSES, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", Integer.valueOf(strJ.length()), strJ);
            Object objNextValue = new JSONTokener(strJ).nextValue();
            kotlin.jvm.internal.i.e(objNextValue, "resultObject");
            int size = tVar.c.size();
            ArrayList arrayList = new ArrayList(size);
            if (size == 1) {
                GraphRequest graphRequest = (GraphRequest) tVar.get(0);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("body", objNextValue);
                    jSONObject.put("code", httpURLConnection == null ? 200 : httpURLConnection.getResponseCode());
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(jSONObject);
                    obj = jSONArray;
                } catch (IOException e) {
                    arrayList.add(new GraphResponse(graphRequest, httpURLConnection, new FacebookRequestError(httpURLConnection, e)));
                    obj = objNextValue;
                } catch (JSONException e2) {
                    arrayList.add(new GraphResponse(graphRequest, httpURLConnection, new FacebookRequestError(httpURLConnection, e2)));
                    obj = objNextValue;
                }
            } else {
                obj = objNextValue;
            }
            if (obj instanceof JSONArray) {
                JSONArray jSONArray2 = (JSONArray) obj;
                if (jSONArray2.length() == size) {
                    int length = jSONArray2.length();
                    if (length > 0) {
                        int i = 0;
                        while (true) {
                            int i2 = i + 1;
                            GraphRequest graphRequest2 = (GraphRequest) tVar.get(i);
                            try {
                                Object obj2 = ((JSONArray) obj).get(i);
                                kotlin.jvm.internal.i.e(obj2, "obj");
                                arrayList.add(b(graphRequest2, httpURLConnection, obj2, objNextValue));
                            } catch (FacebookException e3) {
                                arrayList.add(new GraphResponse(graphRequest2, httpURLConnection, new FacebookRequestError(httpURLConnection, e3)));
                            } catch (JSONException e4) {
                                arrayList.add(new GraphResponse(graphRequest2, httpURLConnection, new FacebookRequestError(httpURLConnection, e4)));
                            }
                            if (i2 >= length) {
                                break;
                            }
                            i = i2;
                        }
                    }
                    com.facebook.internal.d0.a aVar2 = com.facebook.internal.d0.d;
                    com.facebook.internal.d0.a.b(LoggingBehavior.REQUESTS, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", tVar.b, Integer.valueOf(strJ.length()), arrayList);
                    return arrayList;
                }
            }
            throw new FacebookException("Unexpected number of results");
        }
    }

    public GraphResponse(@NotNull GraphRequest graphRequest, @Nullable HttpURLConnection httpURLConnection, @Nullable JSONObject jSONObject, @Nullable JSONArray jSONArray, @Nullable FacebookRequestError facebookRequestError) {
        kotlin.jvm.internal.i.f(graphRequest, ProtocolConst.KEY_REQUEST);
        this.a = httpURLConnection;
        this.b = jSONObject;
        this.c = facebookRequestError;
        this.d = jSONObject;
    }

    @NotNull
    public final String toString() {
        String str;
        try {
            Locale locale = Locale.US;
            HttpURLConnection httpURLConnection = this.a;
            str = String.format(locale, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(httpURLConnection == null ? 200 : httpURLConnection.getResponseCode())}, 1));
        } catch (IOException unused) {
            str = "unknown";
        }
        StringBuilder sbA = androidx.appcompat.view.a.a("{Response:  responseCode: ", str, ", graphObject: ");
        sbA.append(this.b);
        sbA.append(", error: ");
        sbA.append(this.c);
        sbA.append("}");
        String string = sbA.toString();
        kotlin.jvm.internal.i.e(string, "StringBuilder()\n        .append(\"{Response: \")\n        .append(\" responseCode: \")\n        .append(responseCode)\n        .append(\", graphObject: \")\n        .append(graphObject)\n        .append(\", error: \")\n        .append(error)\n        .append(\"}\")\n        .toString()");
        return string;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GraphResponse(@NotNull GraphRequest graphRequest, @Nullable HttpURLConnection httpURLConnection, @NotNull String str, @Nullable JSONObject jSONObject) {
        this(graphRequest, httpURLConnection, jSONObject, null, null);
        kotlin.jvm.internal.i.f(graphRequest, ProtocolConst.KEY_REQUEST);
        kotlin.jvm.internal.i.f(str, "rawResponse");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GraphResponse(@NotNull GraphRequest graphRequest, @Nullable HttpURLConnection httpURLConnection, @NotNull FacebookRequestError facebookRequestError) {
        this(graphRequest, httpURLConnection, null, null, facebookRequestError);
        kotlin.jvm.internal.i.f(graphRequest, ProtocolConst.KEY_REQUEST);
    }
}
