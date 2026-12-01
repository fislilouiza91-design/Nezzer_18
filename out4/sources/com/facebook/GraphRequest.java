package com.facebook;

import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.MonitorItemConstants;
import com.facebook.internal.j0;
import com.facebook.internal.p0;
import com.facebook.internal.q0;
import com.huawei.hms.framework.common.ContainerUtils;
import com.iap.ac.android.rpc.http.impl.HttpUrlTransport;
import com.taobao.accs.common.Constants;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class GraphRequest {

    @NotNull
    public static final String j;
    public static final Pattern k;

    @Nullable
    public static volatile String l;

    @Nullable
    public final AccessToken a;

    @Nullable
    public final String b;

    @Nullable
    public JSONObject c;

    @NotNull
    public Bundle d;

    @Nullable
    public String e;

    @Nullable
    public final String f;

    @Nullable
    public b g;

    @Nullable
    public HttpMethod h;
    public boolean i;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u0019*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u0001:\u0001\u001aB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0012\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/facebook/GraphRequest$ParcelableResourceWithMimeType;", "Landroid/os/Parcelable;", "RESOURCE", "resource", "", "mimeType", "<init>", "(Landroid/os/Parcelable;Ljava/lang/String;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "", "describeContents", "()I", "out", Constants.KEY_FLAGS, "Lkotlin/l;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getMimeType", "()Ljava/lang/String;", "Landroid/os/Parcelable;", "getResource", "()Landroid/os/Parcelable;", "Companion", "b", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class ParcelableResourceWithMimeType<RESOURCE extends Parcelable> implements Parcelable {

        @Nullable
        private final String mimeType;

        @Nullable
        private final RESOURCE resource;

        @JvmField
        @NotNull
        public static final Parcelable.Creator<ParcelableResourceWithMimeType<?>> CREATOR = new a();

        public static final class a implements Parcelable.Creator<ParcelableResourceWithMimeType<?>> {
            @Override // android.os.Parcelable.Creator
            public final ParcelableResourceWithMimeType<?> createFromParcel(Parcel parcel) {
                kotlin.jvm.internal.i.f(parcel, "source");
                return new ParcelableResourceWithMimeType<>(parcel, (DefaultConstructorMarker) null);
            }

            @Override // android.os.Parcelable.Creator
            public final ParcelableResourceWithMimeType<?>[] newArray(int i) {
                return new ParcelableResourceWithMimeType[i];
            }
        }

        public /* synthetic */ ParcelableResourceWithMimeType(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 1;
        }

        @Nullable
        public final String getMimeType() {
            return this.mimeType;
        }

        @Nullable
        public final RESOURCE getResource() {
            return this.resource;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel out, int flags) {
            kotlin.jvm.internal.i.f(out, "out");
            out.writeString(this.mimeType);
            out.writeParcelable(this.resource, flags);
        }

        public ParcelableResourceWithMimeType(RESOURCE resource, @Nullable String str) {
            this.mimeType = str;
            this.resource = resource;
        }

        private ParcelableResourceWithMimeType(Parcel parcel) {
            this.mimeType = parcel.readString();
            this.resource = (RESOURCE) parcel.readParcelable(p.a().getClassLoader());
        }
    }

    public static final class a {

        @NotNull
        public final GraphRequest a;

        @Nullable
        public final Object b;

        public a(@NotNull GraphRequest graphRequest, @Nullable Object obj) {
            this.a = graphRequest;
            this.b = obj;
        }
    }

    public interface b {
        void a(@NotNull GraphResponse graphResponse);
    }

    public static final class c {
        public static final String a(Object obj) {
            String str = GraphRequest.j;
            if (obj instanceof String) {
                return (String) obj;
            }
            if ((obj instanceof Boolean) || (obj instanceof Number)) {
                return obj.toString();
            }
            if (!(obj instanceof Date)) {
                throw new IllegalArgumentException("Unsupported parameter type.");
            }
            String str2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
            kotlin.jvm.internal.i.e(str2, "iso8601DateFormat.format(value)");
            return str2;
        }

        public static HttpURLConnection b(URL url) throws IOException {
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            if (uRLConnectionOpenConnection == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            if (GraphRequest.l == null) {
                GraphRequest.l = String.format("%s.%s", Arrays.copyOf(new Object[]{"FBAndroidSDK", "17.0.2"}, 2));
                p0 p0Var = p0.a;
            }
            httpURLConnection.setRequestProperty("User-Agent", GraphRequest.l);
            httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
            httpURLConnection.setChunkedStreamingMode(0);
            return httpURLConnection;
        }

        @JvmStatic
        @NotNull
        public static ArrayList c(@NotNull t tVar) throws Throwable {
            Exception exc;
            HttpURLConnection httpURLConnectionO;
            ArrayList arrayListD;
            kotlin.jvm.internal.i.f(tVar, "requests");
            q0.d(tVar);
            HttpURLConnection httpURLConnection = null;
            try {
                httpURLConnectionO = o(tVar);
                exc = null;
            } catch (Exception e) {
                exc = e;
                httpURLConnectionO = null;
            } catch (Throwable th) {
                th = th;
                p0.k(httpURLConnection);
                throw th;
            }
            try {
                if (httpURLConnectionO != null) {
                    arrayListD = d(tVar, httpURLConnectionO);
                } else {
                    ArrayList arrayListA = GraphResponse.a.a(tVar.c, null, new FacebookException(exc));
                    l(tVar, arrayListA);
                    arrayListD = arrayListA;
                }
                p0.k(httpURLConnectionO);
                return arrayListD;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = httpURLConnectionO;
                p0.k(httpURLConnection);
                throw th;
            }
        }

        @JvmStatic
        @NotNull
        public static ArrayList d(@NotNull t tVar, @NotNull HttpURLConnection httpURLConnection) {
            ArrayList arrayListA;
            kotlin.jvm.internal.i.f(httpURLConnection, "connection");
            kotlin.jvm.internal.i.f(tVar, "requests");
            InputStream errorStream = null;
            try {
                try {
                    try {
                        if (!p.h()) {
                            throw new FacebookException("GraphRequest can't be used when Facebook SDK isn't fully initialized");
                        }
                        errorStream = httpURLConnection.getResponseCode() >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                        arrayListA = GraphResponse.a.c(errorStream, httpURLConnection, tVar);
                        p0.d(errorStream);
                        p0.k(httpURLConnection);
                        int size = tVar.c.size();
                        if (size != arrayListA.size()) {
                            throw new FacebookException(String.format(Locale.US, "Received %d responses while expecting %d", Arrays.copyOf(new Object[]{Integer.valueOf(arrayListA.size()), Integer.valueOf(size)}, 2)));
                        }
                        l(tVar, arrayListA);
                        com.facebook.f fVarA = com.facebook.f.f.a();
                        AccessToken accessToken = fVarA.c;
                        if (accessToken != null) {
                            long time = new Date().getTime();
                            if (accessToken.getSource().getCanExtendToken() && time - fVarA.e.getTime() > 3600000 && time - accessToken.getLastRefresh().getTime() > 86400000) {
                                fVarA.a();
                            }
                        }
                        return arrayListA;
                    } catch (Exception e) {
                        com.facebook.internal.d0.a aVar = com.facebook.internal.d0.d;
                        com.facebook.internal.d0.a.b(LoggingBehavior.REQUESTS, "Response", "Response <Error>: %s", e);
                        arrayListA = GraphResponse.a.a(tVar, httpURLConnection, new FacebookException(e));
                    }
                } catch (FacebookException e2) {
                    com.facebook.internal.d0.a aVar2 = com.facebook.internal.d0.d;
                    com.facebook.internal.d0.a.b(LoggingBehavior.REQUESTS, "Response", "Response <Error>: %s", e2);
                    arrayListA = GraphResponse.a.a(tVar, httpURLConnection, e2);
                }
            } catch (Throwable th) {
                p0.d(null);
                throw th;
            }
        }

        public static boolean e(Object obj) {
            return (obj instanceof Bitmap) || (obj instanceof byte[]) || (obj instanceof Uri) || (obj instanceof ParcelFileDescriptor) || (obj instanceof ParcelableResourceWithMimeType);
        }

        public static boolean f(Object obj) {
            return (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof Date);
        }

        @JvmStatic
        @NotNull
        public static GraphRequest g(@Nullable AccessToken accessToken, @Nullable String str, @Nullable b bVar) {
            return new GraphRequest(accessToken, str, null, null, bVar, 32);
        }

        @JvmStatic
        @NotNull
        public static GraphRequest h(@Nullable AccessToken accessToken, @Nullable String str, @Nullable JSONObject jSONObject, @Nullable b bVar) {
            GraphRequest graphRequest = new GraphRequest(accessToken, str, null, HttpMethod.POST, bVar, 32);
            graphRequest.c = jSONObject;
            return graphRequest;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002a  */
        public static void i(JSONObject jSONObject, String str, d dVar) {
            String strGroup;
            boolean z;
            Matcher matcher = GraphRequest.k.matcher(str);
            if (matcher.matches()) {
                strGroup = matcher.group(1);
                kotlin.jvm.internal.i.e(strGroup, "matcher.group(1)");
            } else {
                strGroup = str;
            }
            if (kotlin.text.t.t(strGroup, "me/", false) || kotlin.text.t.t(strGroup, "/me/", false)) {
                int iC = kotlin.text.w.C(str, com.taobao.analysis.v3.Constants.Symbol.COLON, 0, false, 6);
                int iC2 = kotlin.text.w.C(str, "?", 0, false, 6);
                if (iC <= 3 || (iC2 != -1 && iC >= iC2)) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                boolean z2 = z && kotlin.text.t.m(next, "image", true);
                kotlin.jvm.internal.i.e(next, "key");
                kotlin.jvm.internal.i.e(objOpt, "value");
                j(next, objOpt, dVar, z2);
            }
        }

        public static void j(String str, Object obj, d dVar, boolean z) {
            Class<?> cls = obj.getClass();
            if (JSONObject.class.isAssignableFrom(cls)) {
                JSONObject jSONObject = (JSONObject) obj;
                if (z) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String str2 = String.format("%s[%s]", Arrays.copyOf(new Object[]{str, next}, 2));
                        Object objOpt = jSONObject.opt(next);
                        kotlin.jvm.internal.i.e(objOpt, "jsonObject.opt(propertyName)");
                        j(str2, objOpt, dVar, z);
                    }
                    return;
                }
                if (jSONObject.has(ProtocolConst.KEY_ID)) {
                    String strOptString = jSONObject.optString(ProtocolConst.KEY_ID);
                    kotlin.jvm.internal.i.e(strOptString, "jsonObject.optString(\"id\")");
                    j(str, strOptString, dVar, z);
                    return;
                } else if (jSONObject.has("url")) {
                    String strOptString2 = jSONObject.optString("url");
                    kotlin.jvm.internal.i.e(strOptString2, "jsonObject.optString(\"url\")");
                    j(str, strOptString2, dVar, z);
                    return;
                } else {
                    if (jSONObject.has("fbsdk:create_object")) {
                        String string = jSONObject.toString();
                        kotlin.jvm.internal.i.e(string, "jsonObject.toString()");
                        j(str, string, dVar, z);
                        return;
                    }
                    return;
                }
            }
            if (!JSONArray.class.isAssignableFrom(cls)) {
                if (String.class.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls)) {
                    dVar.a(str, obj.toString());
                    return;
                }
                if (Date.class.isAssignableFrom(cls)) {
                    String str3 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
                    kotlin.jvm.internal.i.e(str3, "iso8601DateFormat.format(date)");
                    dVar.a(str, str3);
                    return;
                } else {
                    p0 p0Var = p0.a;
                    String str4 = GraphRequest.j;
                    p pVar = p.a;
                    return;
                }
            }
            JSONArray jSONArray = (JSONArray) obj;
            int length = jSONArray.length();
            if (length <= 0) {
                return;
            }
            int i = 0;
            while (true) {
                int i2 = i + 1;
                String str5 = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{str, Integer.valueOf(i)}, 2));
                Object objOpt2 = jSONArray.opt(i);
                kotlin.jvm.internal.i.e(objOpt2, "jsonArray.opt(i)");
                j(str5, objOpt2, dVar, z);
                if (i2 >= length) {
                    return;
                } else {
                    i = i2;
                }
            }
        }

        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v8 */
        public static void k(t tVar, com.facebook.internal.d0 d0Var, int i, URL url, OutputStream outputStream, boolean z) throws Throwable {
            String strB;
            int i2 = 2;
            f fVar = new f(outputStream, d0Var, z);
            int i3 = 1;
            if (i == 1) {
                GraphRequest graphRequest = (GraphRequest) tVar.c.get(0);
                HashMap map = new HashMap();
                for (String str : graphRequest.d.keySet()) {
                    Object obj = graphRequest.d.get(str);
                    if (e(obj)) {
                        kotlin.jvm.internal.i.e(str, "key");
                        map.put(str, new a(graphRequest, obj));
                    }
                }
                if (d0Var != null) {
                    d0Var.b();
                }
                Bundle bundle = graphRequest.d;
                for (String str2 : bundle.keySet()) {
                    Object obj2 = bundle.get(str2);
                    if (f(obj2)) {
                        kotlin.jvm.internal.i.e(str2, "key");
                        fVar.g(str2, obj2, graphRequest);
                    }
                }
                if (d0Var != null) {
                    d0Var.b();
                }
                m(map, fVar);
                JSONObject jSONObject = graphRequest.c;
                if (jSONObject != null) {
                    String path = url.getPath();
                    kotlin.jvm.internal.i.e(path, "url.path");
                    i(jSONObject, path, fVar);
                    return;
                }
                return;
            }
            tVar.getClass();
            Iterator<GraphRequest> it = tVar.iterator();
            while (true) {
                if (it.hasNext()) {
                    AccessToken accessToken = it.next().a;
                    if (accessToken != null) {
                        strB = accessToken.getApplicationId();
                        break;
                    }
                } else {
                    String str3 = GraphRequest.j;
                    strB = p.b();
                    break;
                }
            }
            if (strB.length() == 0) {
                throw new FacebookException("App ID was not specified at the request or Settings.");
            }
            fVar.a("batch_app_id", strB);
            HashMap map2 = new HashMap();
            JSONArray jSONArray = new JSONArray();
            for (GraphRequest graphRequest2 : tVar) {
                graphRequest2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                int i4 = j0.a;
                Object[] objArr = new Object[i3];
                objArr[0] = p.f();
                String strH = graphRequest2.h(String.format("https://graph.%s", Arrays.copyOf(objArr, i3)));
                graphRequest2.a();
                Uri uri = Uri.parse(graphRequest2.b(strH, i3));
                String path2 = uri.getPath();
                String query = uri.getQuery();
                Object[] objArr2 = new Object[i2];
                objArr2[0] = path2;
                objArr2[i3] = query;
                String str4 = String.format("%s?%s", Arrays.copyOf(objArr2, i2));
                jSONObject2.put("relative_url", str4);
                jSONObject2.put("method", graphRequest2.h);
                AccessToken accessToken2 = graphRequest2.a;
                if (accessToken2 != null) {
                    com.facebook.internal.d0.d.d(accessToken2.getToken());
                }
                ArrayList arrayList = new ArrayList();
                Iterator<String> it2 = graphRequest2.d.keySet().iterator();
                while (true) {
                    boolean zHasNext = it2.hasNext();
                    String str5 = GraphRequest.j;
                    if (!zHasNext) {
                        break;
                    }
                    Object obj3 = graphRequest2.d.get(it2.next());
                    if (e(obj3)) {
                        Locale locale = Locale.ROOT;
                        Integer numValueOf = Integer.valueOf(map2.size());
                        Object[] objArr3 = new Object[i2];
                        objArr3[0] = MonitorCacheEvent.CACHE_FILE;
                        objArr3[1] = numValueOf;
                        String str6 = String.format(locale, "%s%d", Arrays.copyOf(objArr3, i2));
                        arrayList.add(str6);
                        map2.put(str6, new a(graphRequest2, obj3));
                        i2 = 2;
                    }
                }
                if (!arrayList.isEmpty()) {
                    jSONObject2.put("attached_files", TextUtils.join(com.taobao.analysis.v3.Constants.Symbol.COMMA, arrayList));
                }
                JSONObject jSONObject3 = graphRequest2.c;
                if (jSONObject3 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    i(jSONObject3, str4, new r(arrayList2));
                    jSONObject2.put("body", TextUtils.join(ContainerUtils.FIELD_DELIMITER, arrayList2));
                }
                jSONArray.put(jSONObject2);
                i2 = 2;
                i3 = 1;
            }
            Closeable closeable = fVar.a;
            if (closeable instanceof a0) {
                a0 a0Var = (a0) closeable;
                fVar.c("batch", null, null);
                fVar.b("[", new Object[0]);
                int i5 = 0;
                for (GraphRequest graphRequest3 : tVar) {
                    int i6 = i5 + 1;
                    JSONObject jSONObject4 = jSONArray.getJSONObject(i5);
                    a0Var.f(graphRequest3);
                    if (i5 > 0) {
                        fVar.b(",%s", jSONObject4.toString());
                    } else {
                        fVar.b("%s", jSONObject4.toString());
                    }
                    i5 = i6;
                }
                fVar.b("]", new Object[0]);
                com.facebook.internal.d0 d0Var2 = fVar.b;
                if (d0Var2 != null) {
                    String strL = kotlin.jvm.internal.i.l("batch", "    ");
                    String string = jSONArray.toString();
                    kotlin.jvm.internal.i.e(string, "requestJsonArray.toString()");
                    d0Var2.a(string, strL);
                }
            } else {
                String string2 = jSONArray.toString();
                kotlin.jvm.internal.i.e(string2, "requestJsonArray.toString()");
                fVar.a("batch", string2);
            }
            if (d0Var != null) {
                d0Var.b();
            }
            m(map2, fVar);
        }

        @JvmStatic
        public static void l(@NotNull t tVar, @NotNull ArrayList arrayList) {
            kotlin.jvm.internal.i.f(tVar, "requests");
            int size = tVar.c.size();
            ArrayList arrayList2 = new ArrayList();
            if (size > 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    GraphRequest graphRequest = (GraphRequest) tVar.c.get(i);
                    if (graphRequest.g != null) {
                        arrayList2.add(new Pair(graphRequest.g, arrayList.get(i)));
                    }
                    if (i2 >= size) {
                        break;
                    } else {
                        i = i2;
                    }
                }
            }
            if (arrayList2.size() > 0) {
                Runnable qVar = new com.alibaba.aliexpresshd.home.manager.q(arrayList2, tVar, 2);
                Handler handler = tVar.a;
                if ((handler == null ? null : Boolean.valueOf(handler.post(qVar))) == null) {
                    qVar.run();
                }
            }
        }

        public static void m(HashMap map, f fVar) throws Throwable {
            for (Map.Entry entry : map.entrySet()) {
                String str = GraphRequest.j;
                if (e(((a) entry.getValue()).b)) {
                    fVar.g((String) entry.getKey(), ((a) entry.getValue()).b, ((a) entry.getValue()).a);
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:67:0x017c  */
        /* JADX WARN: Code duplicated, block: B:92:? A[SYNTHETIC] */
        @JvmStatic
        public static void n(@NotNull t tVar, @NotNull HttpURLConnection httpURLConnection) throws Throwable {
            boolean z;
            Throwable th;
            FilterOutputStream filterOutputStream;
            t tVar2;
            FilterOutputStream filterOutputStream2;
            URL url;
            boolean z2;
            y yVar;
            kotlin.jvm.internal.i.f(tVar, "requests");
            com.facebook.internal.d0 d0Var = new com.facebook.internal.d0(LoggingBehavior.REQUESTS);
            int size = tVar.c.size();
            Iterator<GraphRequest> it = tVar.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                GraphRequest next = it.next();
                Iterator<String> it2 = next.d.keySet().iterator();
                while (it2.hasNext()) {
                    if (e(next.d.get(it2.next()))) {
                        z = false;
                        break loop0;
                    }
                }
            }
            FilterOutputStream filterOutputStream3 = null;
            HttpMethod httpMethod = size == 1 ? ((GraphRequest) tVar.c.get(0)).h : null;
            if (httpMethod == null) {
                httpMethod = HttpMethod.POST;
            }
            httpURLConnection.setRequestMethod(httpMethod.name());
            if (z) {
                httpURLConnection.setRequestProperty(HttpUrlTransport.HEADER_CONTENT_TYPE, HttpUrlTransport.DEFAULT_CONTENT_TYPE);
                httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
            } else {
                httpURLConnection.setRequestProperty(HttpUrlTransport.HEADER_CONTENT_TYPE, String.format("multipart/form-data; boundary=%s", Arrays.copyOf(new Object[]{GraphRequest.j}, 1)));
            }
            boolean z3 = z;
            URL url2 = httpURLConnection.getURL();
            d0Var.b();
            d0Var.a(tVar.b, "Id");
            kotlin.jvm.internal.i.e(url2, "url");
            d0Var.a(url2, MonitorItemConstants.KEY_URL);
            String requestMethod = httpURLConnection.getRequestMethod();
            kotlin.jvm.internal.i.e(requestMethod, "connection.requestMethod");
            d0Var.a(requestMethod, "Method");
            String requestProperty = httpURLConnection.getRequestProperty("User-Agent");
            kotlin.jvm.internal.i.e(requestProperty, "connection.getRequestProperty(\"User-Agent\")");
            d0Var.a(requestProperty, "User-Agent");
            String requestProperty2 = httpURLConnection.getRequestProperty(HttpUrlTransport.HEADER_CONTENT_TYPE);
            kotlin.jvm.internal.i.e(requestProperty2, "connection.getRequestProperty(\"Content-Type\")");
            d0Var.a(requestProperty2, HttpUrlTransport.HEADER_CONTENT_TYPE);
            httpURLConnection.setConnectTimeout(0);
            httpURLConnection.setReadTimeout(0);
            HttpMethod httpMethod2 = HttpMethod.POST;
            LoggingBehavior loggingBehavior = d0Var.a;
            String str = d0Var.b;
            if (httpMethod != httpMethod2) {
                String string = d0Var.c.toString();
                kotlin.jvm.internal.i.e(string, "contents.toString()");
                com.facebook.internal.d0.a.c(loggingBehavior, str, string);
                d0Var.c = new StringBuilder();
                return;
            }
            httpURLConnection.setDoOutput(true);
            try {
                FilterOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                if (z3) {
                    try {
                        bufferedOutputStream = new GZIPOutputStream(bufferedOutputStream);
                    } catch (Throwable th2) {
                        th = th2;
                        filterOutputStream3 = bufferedOutputStream;
                        if (filterOutputStream3 == null) {
                            throw th;
                        }
                        filterOutputStream3.close();
                        throw th;
                    }
                }
                try {
                    Iterator it3 = tVar.d.iterator();
                    while (true) {
                        try {
                            try {
                                if (!it3.hasNext()) {
                                    Iterator<GraphRequest> it4 = tVar.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            tVar2 = tVar;
                                            filterOutputStream2 = bufferedOutputStream;
                                            url = url2;
                                            z2 = z3;
                                        } else if (it4.next().g instanceof e) {
                                        }
                                        k(tVar2, d0Var, size, url, filterOutputStream2, z2);
                                        filterOutputStream2.close();
                                        String string2 = d0Var.c.toString();
                                        kotlin.jvm.internal.i.e(string2, "contents.toString()");
                                        com.facebook.internal.d0.a.c(loggingBehavior, str, string2);
                                        d0Var.c = new StringBuilder();
                                        return;
                                    }
                                }
                                try {
                                    if (((t.a) it3.next()) instanceof t.b) {
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    filterOutputStream = bufferedOutputStream;
                                    filterOutputStream3 = filterOutputStream;
                                    if (filterOutputStream3 == null) {
                                        throw th;
                                    }
                                    filterOutputStream3.close();
                                    throw th;
                                }
                                k(tVar2, d0Var, size, url, filterOutputStream2, z2);
                                filterOutputStream2.close();
                                String string3 = d0Var.c.toString();
                                kotlin.jvm.internal.i.e(string3, "contents.toString()");
                                com.facebook.internal.d0.a.c(loggingBehavior, str, string3);
                                d0Var.c = new StringBuilder();
                                return;
                            } catch (Throwable th4) {
                                th = th4;
                                filterOutputStream3 = filterOutputStream2;
                                th = th;
                                if (filterOutputStream3 == null) {
                                    throw th;
                                }
                                filterOutputStream3.close();
                                throw th;
                            }
                            z zVar = new z(filterOutputStream, tVar, yVar.b, yVar.e);
                            tVar2 = tVar;
                            z2 = z3;
                            url = url2;
                            filterOutputStream2 = zVar;
                            size = size;
                        } catch (Throwable th5) {
                            th = th5;
                            th = th;
                            filterOutputStream3 = filterOutputStream;
                            if (filterOutputStream3 == null) {
                                throw th;
                            }
                            filterOutputStream3.close();
                            throw th;
                        }
                        yVar = new y(tVar.a);
                        k(tVar, null, size, url2, yVar, z3);
                        filterOutputStream = bufferedOutputStream;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    filterOutputStream = bufferedOutputStream;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        }

        @JvmStatic
        @NotNull
        public static HttpURLConnection o(@NotNull t tVar) throws Throwable {
            URL url;
            kotlin.jvm.internal.i.f(tVar, "requests");
            for (GraphRequest graphRequest : tVar) {
                if (HttpMethod.GET == graphRequest.h) {
                    p0 p0Var = p0.a;
                    if (p0.A(graphRequest.d.getString(ProtocolConst.KEY_FIELDS))) {
                        com.facebook.internal.d0.a aVar = com.facebook.internal.d0.d;
                        LoggingBehavior loggingBehavior = LoggingBehavior.DEVELOPER_ERRORS;
                        StringBuilder sb = new StringBuilder("GET requests for /");
                        String str = graphRequest.b;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        sb.append(" should contain an explicit \"fields\" parameter.");
                        com.facebook.internal.d0.a.c(loggingBehavior, "Request", sb.toString());
                    }
                }
            }
            try {
                if (tVar.c.size() == 1) {
                    url = new URL(((GraphRequest) tVar.c.get(0)).g());
                } else {
                    int i = j0.a;
                    url = new URL(String.format("https://graph.%s", Arrays.copyOf(new Object[]{p.f()}, 1)));
                }
                HttpURLConnection httpURLConnectionB = null;
                try {
                    httpURLConnectionB = b(url);
                    n(tVar, httpURLConnectionB);
                    return httpURLConnectionB;
                } catch (IOException e) {
                    p0.k(httpURLConnectionB);
                    throw new FacebookException("could not construct request body", e);
                } catch (JSONException e2) {
                    p0.k(httpURLConnectionB);
                    throw new FacebookException("could not construct request body", e2);
                }
            } catch (MalformedURLException e3) {
                throw new FacebookException("could not construct URL for request", e3);
            }
        }
    }

    public interface d {
        void a(@NotNull String str, @NotNull String str2);
    }

    public interface e extends b {
        void b();
    }

    public static final class f implements d {

        @NotNull
        public final OutputStream a;

        @Nullable
        public final com.facebook.internal.d0 b;
        public boolean c = true;
        public final boolean d;

        public f(@NotNull OutputStream outputStream, @Nullable com.facebook.internal.d0 d0Var, boolean z) {
            this.a = outputStream;
            this.b = d0Var;
            this.d = z;
        }

        @Override // com.facebook.GraphRequest.d
        public final void a(@NotNull String str, @NotNull String str2) throws IOException {
            kotlin.jvm.internal.i.f(str, "key");
            kotlin.jvm.internal.i.f(str2, "value");
            c(str, null, null);
            f("%s", str2);
            h();
            com.facebook.internal.d0 d0Var = this.b;
            if (d0Var == null) {
                return;
            }
            d0Var.a(str2, kotlin.jvm.internal.i.l(str, "    "));
        }

        public final void b(@NotNull String str, @NotNull Object... objArr) throws IOException {
            kotlin.jvm.internal.i.f(objArr, "args");
            OutputStream outputStream = this.a;
            if (this.d) {
                Locale locale = Locale.US;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                String strEncode = URLEncoder.encode(String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)), "UTF-8");
                kotlin.jvm.internal.i.e(strEncode, "encode(String.format(Locale.US, format, *args), \"UTF-8\")");
                byte[] bytes = strEncode.getBytes(kotlin.text.d.b);
                kotlin.jvm.internal.i.e(bytes, "(this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
                return;
            }
            if (this.c) {
                Charset charset = kotlin.text.d.b;
                byte[] bytes2 = "--".getBytes(charset);
                kotlin.jvm.internal.i.e(bytes2, "(this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes2);
                String str2 = GraphRequest.j;
                if (str2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                byte[] bytes3 = str2.getBytes(charset);
                kotlin.jvm.internal.i.e(bytes3, "(this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes3);
                byte[] bytes4 = "\r\n".getBytes(charset);
                kotlin.jvm.internal.i.e(bytes4, "(this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes4);
                this.c = false;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, objArr.length);
            byte[] bytes5 = String.format(str, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length)).getBytes(kotlin.text.d.b);
            kotlin.jvm.internal.i.e(bytes5, "(this as java.lang.String).getBytes(charset)");
            outputStream.write(bytes5);
        }

        public final void c(@Nullable String str, @Nullable String str2, @Nullable String str3) throws IOException {
            if (this.d) {
                byte[] bytes = String.format("%s=", Arrays.copyOf(new Object[]{str}, 1)).getBytes(kotlin.text.d.b);
                kotlin.jvm.internal.i.e(bytes, "(this as java.lang.String).getBytes(charset)");
                this.a.write(bytes);
                return;
            }
            b("Content-Disposition: form-data; name=\"%s\"", str);
            if (str2 != null) {
                b("; filename=\"%s\"", str2);
            }
            f("", new Object[0]);
            if (str3 != null) {
                f("%s: %s", HttpUrlTransport.HEADER_CONTENT_TYPE, str3);
            }
            f("", new Object[0]);
        }

        public final void d(@NotNull Uri uri, @NotNull String str, @Nullable String str2) throws Throwable {
            int iJ;
            long j;
            kotlin.jvm.internal.i.f(str, "key");
            kotlin.jvm.internal.i.f(uri, "contentUri");
            if (str2 == null) {
                str2 = "content/unknown";
            }
            c(str, str, str2);
            OutputStream outputStream = this.a;
            if (outputStream instanceof y) {
                p0 p0Var = p0.a;
                Cursor cursorQuery = null;
                try {
                    cursorQuery = p.a().getContentResolver().query(uri, null, null, null, null);
                    if (cursorQuery == null) {
                        j = 0;
                    } else {
                        int columnIndex = cursorQuery.getColumnIndex("_size");
                        cursorQuery.moveToFirst();
                        long j2 = cursorQuery.getLong(columnIndex);
                        cursorQuery.close();
                        j = j2;
                    }
                    ((y) outputStream).h(j);
                    iJ = 0;
                } catch (Throwable th) {
                    if (cursorQuery == null) {
                        throw th;
                    }
                    cursorQuery.close();
                    throw th;
                }
            } else {
                InputStream inputStreamOpenInputStream = p.a().getContentResolver().openInputStream(uri);
                p0 p0Var2 = p0.a;
                iJ = p0.j(inputStreamOpenInputStream, outputStream);
            }
            f("", new Object[0]);
            h();
            com.facebook.internal.d0 d0Var = this.b;
            if (d0Var == null) {
                return;
            }
            d0Var.a(String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iJ)}, 1)), kotlin.jvm.internal.i.l(str, "    "));
        }

        public final void e(@NotNull String str, @NotNull ParcelFileDescriptor parcelFileDescriptor, @Nullable String str2) throws Throwable {
            int iJ;
            kotlin.jvm.internal.i.f(str, "key");
            kotlin.jvm.internal.i.f(parcelFileDescriptor, "descriptor");
            if (str2 == null) {
                str2 = "content/unknown";
            }
            c(str, str, str2);
            OutputStream outputStream = this.a;
            if (outputStream instanceof y) {
                ((y) outputStream).h(parcelFileDescriptor.getStatSize());
                iJ = 0;
            } else {
                ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
                p0 p0Var = p0.a;
                iJ = p0.j(autoCloseInputStream, outputStream);
            }
            f("", new Object[0]);
            h();
            com.facebook.internal.d0 d0Var = this.b;
            if (d0Var == null) {
                return;
            }
            d0Var.a(String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iJ)}, 1)), kotlin.jvm.internal.i.l(str, "    "));
        }

        public final void f(@NotNull String str, @NotNull Object... objArr) throws IOException {
            b(str, Arrays.copyOf(objArr, objArr.length));
            if (this.d) {
                return;
            }
            b("\r\n", new Object[0]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void g(@NotNull String str, @Nullable Object obj, @Nullable GraphRequest graphRequest) throws Throwable {
            kotlin.jvm.internal.i.f(str, "key");
            OutputStream outputStream = this.a;
            if (outputStream instanceof a0) {
                ((a0) outputStream).f(graphRequest);
            }
            String str2 = GraphRequest.j;
            if (c.f(obj)) {
                a(str, c.a(obj));
                return;
            }
            boolean z = obj instanceof Bitmap;
            com.facebook.internal.d0 d0Var = this.b;
            if (z) {
                Bitmap bitmap = (Bitmap) obj;
                kotlin.jvm.internal.i.f(bitmap, "bitmap");
                c(str, str, "image/png");
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
                f("", new Object[0]);
                h();
                if (d0Var == null) {
                    return;
                }
                d0Var.a("<Image>", kotlin.jvm.internal.i.l(str, "    "));
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                kotlin.jvm.internal.i.f(bArr, "bytes");
                c(str, str, "content/unknown");
                outputStream.write(bArr);
                f("", new Object[0]);
                h();
                if (d0Var == null) {
                    return;
                }
                d0Var.a(String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(bArr.length)}, 1)), kotlin.jvm.internal.i.l(str, "    "));
                return;
            }
            if (obj instanceof Uri) {
                d((Uri) obj, str, null);
                return;
            }
            if (obj instanceof ParcelFileDescriptor) {
                e(str, (ParcelFileDescriptor) obj, null);
                return;
            }
            if (!(obj instanceof ParcelableResourceWithMimeType)) {
                throw new IllegalArgumentException("value is not a supported type.");
            }
            ParcelableResourceWithMimeType parcelableResourceWithMimeType = (ParcelableResourceWithMimeType) obj;
            Parcelable resource = parcelableResourceWithMimeType.getResource();
            String mimeType = parcelableResourceWithMimeType.getMimeType();
            if (resource instanceof ParcelFileDescriptor) {
                e(str, (ParcelFileDescriptor) resource, mimeType);
            } else {
                if (!(resource instanceof Uri)) {
                    throw new IllegalArgumentException("value is not a supported type.");
                }
                d((Uri) resource, str, mimeType);
            }
        }

        public final void h() throws IOException {
            if (!this.d) {
                f("--%s", GraphRequest.j);
                return;
            }
            byte[] bytes = ContainerUtils.FIELD_DELIMITER.getBytes(kotlin.text.d.b);
            kotlin.jvm.internal.i.e(bytes, "(this as java.lang.String).getBytes(charset)");
            this.a.write(bytes);
        }
    }

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        kotlin.jvm.internal.i.e(charArray, "(this as java.lang.String).toCharArray()");
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt(11) + 30;
        if (iNextInt > 0) {
            int i = 0;
            do {
                i++;
                sb.append(charArray[secureRandom.nextInt(charArray.length)]);
            } while (i < iNextInt);
        }
        String string = sb.toString();
        kotlin.jvm.internal.i.e(string, "buffer.toString()");
        j = string;
        k = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    @JvmOverloads
    public GraphRequest() {
        this(null, null, null, null, null, 63);
    }

    public static String f() {
        String strB = p.b();
        String strC = p.c();
        if (strB.length() > 0 && strC.length() > 0) {
            return ah1.e.a('|', strB, strC);
        }
        p0 p0Var = p0.a;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    public final void a() {
        Bundle bundle = this.d;
        String strE = e();
        boolean zU = strE == null ? false : kotlin.text.w.u(strE, "|", false);
        if (strE == null || !kotlin.text.t.t(strE, "IG", false) || zU || !i()) {
            if ((kotlin.jvm.internal.i.a(p.f(), "instagram.com") ? true ^ i() : true) || zU) {
                String strE2 = e();
                if (strE2 != null) {
                    bundle.putString(AccessToken.ACCESS_TOKEN_KEY, strE2);
                }
            } else {
                bundle.putString(AccessToken.ACCESS_TOKEN_KEY, f());
            }
        } else {
            bundle.putString(AccessToken.ACCESS_TOKEN_KEY, f());
        }
        if (!bundle.containsKey(AccessToken.ACCESS_TOKEN_KEY)) {
            p0 p0Var = p0.a;
            p.c();
        }
        bundle.putString("sdk", "android");
        bundle.putString("format", "json");
        p pVar = p.a;
        p.i(LoggingBehavior.GRAPH_API_DEBUG_INFO);
        p.i(LoggingBehavior.GRAPH_API_DEBUG_WARNING);
    }

    public final String b(String str, boolean z) {
        if (!z && this.h == HttpMethod.POST) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str2 : this.d.keySet()) {
            Object obj = this.d.get(str2);
            if (obj == null) {
                obj = "";
            }
            if (c.f(obj)) {
                builderBuildUpon.appendQueryParameter(str2, c.a(obj).toString());
            } else if (this.h != HttpMethod.GET) {
                throw new IllegalArgumentException(String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName()}, 1)));
            }
        }
        String string = builderBuildUpon.toString();
        kotlin.jvm.internal.i.e(string, "uriBuilder.toString()");
        return string;
    }

    @NotNull
    public final GraphResponse c() throws Throwable {
        List listZ = kotlin.collections.o.z(new GraphRequest[]{this});
        kotlin.jvm.internal.i.f(listZ, "requests");
        ArrayList arrayListC = c.c(new t(listZ));
        if (arrayListC.size() == 1) {
            return (GraphResponse) arrayListC.get(0);
        }
        throw new FacebookException("invalid state: expected a single response");
    }

    @NotNull
    public final s d() {
        List listZ = kotlin.collections.o.z(new GraphRequest[]{this});
        kotlin.jvm.internal.i.f(listZ, "requests");
        t tVar = new t(listZ);
        q0.d(tVar);
        s sVar = new s(tVar);
        sVar.executeOnExecutor(p.d(), new Void[0]);
        return sVar;
    }

    public final String e() {
        AccessToken accessToken = this.a;
        if (accessToken != null) {
            if (!this.d.containsKey(AccessToken.ACCESS_TOKEN_KEY)) {
                String token = accessToken.getToken();
                com.facebook.internal.d0.d.d(token);
                return token;
            }
        } else if (!this.d.containsKey(AccessToken.ACCESS_TOKEN_KEY)) {
            return f();
        }
        return this.d.getString(AccessToken.ACCESS_TOKEN_KEY);
    }

    @NotNull
    public final String g() {
        String str;
        String str2;
        if (this.h == HttpMethod.POST && (str2 = this.b) != null && kotlin.text.t.l(str2, "/videos", false)) {
            int i = j0.a;
            str = String.format("https://graph-video.%s", Arrays.copyOf(new Object[]{p.f()}, 1));
        } else {
            int i2 = j0.a;
            String strF = p.f();
            kotlin.jvm.internal.i.f(strF, "subdomain");
            str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{strF}, 1));
        }
        String strH = h(str);
        a();
        return b(strH, false);
    }

    public final String h(String str) {
        if (!(!kotlin.jvm.internal.i.a(p.f(), "instagram.com") ? true : !i())) {
            int i = j0.a;
            str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{p.t}, 1));
        }
        Pattern pattern = k;
        String str2 = this.b;
        if (!pattern.matcher(str2).matches()) {
            str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{this.f, str2}, 2));
        }
        return String.format("%s/%s", Arrays.copyOf(new Object[]{str, str2}, 2));
    }

    public final boolean i() {
        String str = this.b;
        if (str == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder("^/?");
        sb.append(p.b());
        sb.append("/?.*");
        return this.i || Pattern.matches(sb.toString(), str) || Pattern.matches("^/?app/?.*", str);
    }

    public final void j(@Nullable b bVar) {
        p pVar = p.a;
        p.i(LoggingBehavior.GRAPH_API_DEBUG_INFO);
        p.i(LoggingBehavior.GRAPH_API_DEBUG_WARNING);
        this.g = bVar;
    }

    public final void k(@Nullable HttpMethod httpMethod) {
        if (httpMethod == null) {
            httpMethod = HttpMethod.GET;
        }
        this.h = httpMethod;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("{Request:  accessToken: ");
        Object obj = this.a;
        if (obj == null) {
            obj = "null";
        }
        sb.append(obj);
        sb.append(", graphPath: ");
        sb.append(this.b);
        sb.append(", graphObject: ");
        sb.append(this.c);
        sb.append(", httpMethod: ");
        sb.append(this.h);
        sb.append(", parameters: ");
        sb.append(this.d);
        sb.append("}");
        String string = sb.toString();
        kotlin.jvm.internal.i.e(string, "StringBuilder()\n        .append(\"{Request: \")\n        .append(\" accessToken: \")\n        .append(if (accessToken == null) \"null\" else accessToken)\n        .append(\", graphPath: \")\n        .append(graphPath)\n        .append(\", graphObject: \")\n        .append(graphObject)\n        .append(\", httpMethod: \")\n        .append(httpMethod)\n        .append(\", parameters: \")\n        .append(parameters)\n        .append(\"}\")\n        .toString()");
        return string;
    }

    public GraphRequest(AccessToken accessToken, String str, Bundle bundle, HttpMethod httpMethod, b bVar, int i) {
        accessToken = (i & 1) != 0 ? null : accessToken;
        str = (i & 2) != 0 ? null : str;
        bundle = (i & 4) != 0 ? null : bundle;
        httpMethod = (i & 8) != 0 ? null : httpMethod;
        bVar = (i & 16) != 0 ? null : bVar;
        this.a = accessToken;
        this.b = str;
        this.f = null;
        j(bVar);
        k(httpMethod);
        if (bundle != null) {
            this.d = new Bundle(bundle);
        } else {
            this.d = new Bundle();
        }
        this.f = p.e();
    }
}
