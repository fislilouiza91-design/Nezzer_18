package ng1;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.alipay.android.phone.mobilesdk.socketcraft.api.DefaultWebSocketClient;
import com.facebook.AccessToken;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.FlushReason;
import com.facebook.appevents.FlushResult;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.d0;
import com.facebook.internal.p0;
import com.huawei.agconnect.exception.AGCServerException;
import com.huawei.hms.ads.installreferrer.api.ReferrerDetails;
import com.iap.ac.android.rpc.http.impl.HttpUrlTransport;
import com.taobao.accs.flowcontrol.FlowControl;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UninitializedPropertyAccessException;
import kotlin.collections.i0;
import kotlin.collections.q;
import kotlin.collections.y;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import kotlin.l;
import kotlin.ranges.IntRange;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i {
    public static final String a;
    public static final int b;

    @NotNull
    public static volatile c c;
    public static final ScheduledExecutorService d;

    @Nullable
    public static ScheduledFuture<?> e;

    @NotNull
    public static final e f;

    static {
        new i();
        a = i.class.getName();
        b = 100;
        c = new c();
        d = Executors.newSingleThreadScheduledExecutor();
        f = new e();
    }

    @JvmStatic
    @Nullable
    public static final GraphRequest a(@NotNull final AccessTokenAppIdPair accessTokenAppIdPair, @NotNull final s sVar, boolean z, @NotNull final q qVar) {
        if (!dh1.a.b(i.class)) {
            try {
                String applicationId = accessTokenAppIdPair.getApplicationId();
                com.facebook.internal.o oVarH = FetchedAppSettingsManager.h(applicationId, false);
                String str = GraphRequest.j;
                final GraphRequest graphRequestH = GraphRequest.c.h(null, String.format("%s/activities", Arrays.copyOf(new Object[]{applicationId}, 1)), null, null);
                graphRequestH.i = true;
                Bundle bundle = graphRequestH.d;
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putString(AccessToken.ACCESS_TOKEN_KEY, accessTokenAppIdPair.getAccessTokenString());
                synchronized (l.c()) {
                    dh1.a.b(l.class);
                }
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = l.c;
                String strC = l.a.c();
                if (strC != null) {
                    bundle.putString(ReferrerDetails.KEY_INSTALL_REFERRER, strC);
                }
                graphRequestH.d = bundle;
                int iD = sVar.d(graphRequestH, com.facebook.p.a(), oVarH != null ? oVarH.a : false, z);
                if (iD != 0) {
                    qVar.a += iD;
                    graphRequestH.j(new GraphRequest.b() { // from class: ng1.g
                        @Override // com.facebook.GraphRequest.b
                        public final void a(GraphResponse graphResponse) {
                            AccessTokenAppIdPair accessTokenAppIdPair2 = accessTokenAppIdPair;
                            GraphRequest graphRequest = graphRequestH;
                            s sVar2 = sVar;
                            q qVar2 = qVar;
                            if (dh1.a.b(i.class)) {
                                return;
                            }
                            try {
                                i.e(accessTokenAppIdPair2, graphRequest, graphResponse, sVar2, qVar2);
                            } catch (Throwable th) {
                                dh1.a.a(i.class, th);
                            }
                        }
                    });
                    return graphRequestH;
                }
            } catch (Throwable th) {
                dh1.a.a(i.class, th);
                return null;
            }
        }
        return null;
    }

    @JvmStatic
    @NotNull
    public static final ArrayList b(@NotNull c cVar, @NotNull q qVar) {
        if (dh1.a.b(i.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.i.f(cVar, "appEventCollection");
            boolean zG = com.facebook.p.g(com.facebook.p.a());
            ArrayList arrayList = new ArrayList();
            for (AccessTokenAppIdPair accessTokenAppIdPair : cVar.e()) {
                s sVarB = cVar.b(accessTokenAppIdPair);
                if (sVarB == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                final GraphRequest graphRequestA = a(accessTokenAppIdPair, sVarB, zG, qVar);
                if (graphRequestA != null) {
                    arrayList.add(graphRequestA);
                    com.facebook.appevents.cloudbridge.b.a.getClass();
                    if (com.facebook.appevents.cloudbridge.b.c) {
                        HashSet<Integer> hashSet = com.facebook.appevents.cloudbridge.d.a;
                        p0.K(new Runnable() { // from class: com.facebook.appevents.cloudbridge.c
                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            /* JADX WARN: Code duplicated, block: B:201:0x0493  */
                            /* JADX WARN: Code duplicated, block: B:203:0x04af  */
                            /* JADX WARN: Code duplicated, block: B:206:0x0509  */
                            /* JADX WARN: Code duplicated, block: B:209:0x055d A[Catch: IOException -> 0x0585, UnknownHostException -> 0x0588, TryCatch #9 {UnknownHostException -> 0x0588, IOException -> 0x0585, blocks: (B:207:0x0552, B:209:0x055d, B:220:0x058e, B:222:0x0598, B:227:0x05a8, B:229:0x05e5, B:236:0x0602, B:240:0x0608, B:241:0x060b, B:242:0x060c, B:212:0x056b, B:213:0x056f, B:215:0x0575, B:243:0x063d, B:244:0x0644), top: B:274:0x0552 }] */
                            /* JADX WARN: Code duplicated, block: B:211:0x056a  */
                            /* JADX WARN: Code duplicated, block: B:212:0x056b A[Catch: IOException -> 0x0585, UnknownHostException -> 0x0588, TryCatch #9 {UnknownHostException -> 0x0588, IOException -> 0x0585, blocks: (B:207:0x0552, B:209:0x055d, B:220:0x058e, B:222:0x0598, B:227:0x05a8, B:229:0x05e5, B:236:0x0602, B:240:0x0608, B:241:0x060b, B:242:0x060c, B:212:0x056b, B:213:0x056f, B:215:0x0575, B:243:0x063d, B:244:0x0644), top: B:274:0x0552 }] */
                            /* JADX WARN: Code duplicated, block: B:215:0x0575 A[Catch: IOException -> 0x0585, UnknownHostException -> 0x0588, LOOP:3: B:213:0x056f->B:215:0x0575, LOOP_END, TryCatch #9 {UnknownHostException -> 0x0588, IOException -> 0x0585, blocks: (B:207:0x0552, B:209:0x055d, B:220:0x058e, B:222:0x0598, B:227:0x05a8, B:229:0x05e5, B:236:0x0602, B:240:0x0608, B:241:0x060b, B:242:0x060c, B:212:0x056b, B:213:0x056f, B:215:0x0575, B:243:0x063d, B:244:0x0644), top: B:274:0x0552 }] */
                            /* JADX WARN: Code duplicated, block: B:226:0x05a7  */
                            /* JADX WARN: Code duplicated, block: B:229:0x05e5 A[Catch: IOException -> 0x0585, UnknownHostException -> 0x0588, TRY_LEAVE, TryCatch #9 {UnknownHostException -> 0x0588, IOException -> 0x0585, blocks: (B:207:0x0552, B:209:0x055d, B:220:0x058e, B:222:0x0598, B:227:0x05a8, B:229:0x05e5, B:236:0x0602, B:240:0x0608, B:241:0x060b, B:242:0x060c, B:212:0x056b, B:213:0x056f, B:215:0x0575, B:243:0x063d, B:244:0x0644), top: B:274:0x0552 }] */
                            /* JADX WARN: Code duplicated, block: B:232:0x05f9 A[Catch: all -> 0x05fd, LOOP:2: B:272:0x05f3->B:232:0x05f9, LOOP_END, TryCatch #8 {all -> 0x05fd, blocks: (B:230:0x05f3, B:232:0x05f9, B:235:0x0600), top: B:272:0x05f3 }] */
                            /* JADX WARN: Code duplicated, block: B:243:0x063d A[Catch: IOException -> 0x0585, UnknownHostException -> 0x0588, TryCatch #9 {UnknownHostException -> 0x0588, IOException -> 0x0585, blocks: (B:207:0x0552, B:209:0x055d, B:220:0x058e, B:222:0x0598, B:227:0x05a8, B:229:0x05e5, B:236:0x0602, B:240:0x0608, B:241:0x060b, B:242:0x060c, B:212:0x056b, B:213:0x056f, B:215:0x0575, B:243:0x063d, B:244:0x0644), top: B:274:0x0552 }] */
                            /* JADX WARN: Code duplicated, block: B:247:0x0676  */
                            /* JADX WARN: Code duplicated, block: B:277:0x0600 A[EDGE_INSN: B:277:0x0600->B:235:0x0600 BREAK  A[LOOP:2: B:272:0x05f3->B:232:0x05f9], SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:312:? A[RETURN, SYNTHETIC] */
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r0v13 */
                            /* JADX WARN: Type inference failed for: r0v131, types: [java.util.List] */
                            /* JADX WARN: Type inference failed for: r0v133, types: [java.util.ArrayList] */
                            /* JADX WARN: Type inference failed for: r0v14 */
                            /* JADX WARN: Type inference failed for: r3v27, types: [java.lang.Object, java.util.Map] */
                            /* JADX WARN: Type inference failed for: r5v13 */
                            /* JADX WARN: Type inference failed for: r5v2 */
                            /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.String] */
                            /* JADX WARN: Type inference failed for: r6v31, types: [java.lang.Object, java.util.Map] */
                            /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.Object, java.util.Map] */
                            @Override // java.lang.Runnable
                            public final void run() throws JSONException, NoWhenBranchMatchedException {
                                ?? r5;
                                String str;
                                GraphRequest graphRequest;
                                String str2;
                                String str3;
                                String str4;
                                ?? B;
                                int iMax;
                                List listC0;
                                LinkedHashMap linkedHashMap;
                                d.a aVar;
                                String str5;
                                String string;
                                Map mapA;
                                AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1 appEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1;
                                URLConnection uRLConnectionOpenConnection;
                                HttpURLConnection httpURLConnection;
                                String str6;
                                Set<String> setKeySet;
                                boolean z;
                                StringBuilder sb;
                                BufferedReader bufferedReader;
                                String line;
                                AppEventUserAndAppDataField appEventUserAndAppDataField;
                                String str7;
                                AppEventsConversionsAPITransformer.DataProcessingParameterName dataProcessingParameterName;
                                ArrayList arrayList2;
                                CustomEventField customEventField;
                                LinkedHashMap linkedHashMap2;
                                String str8 = "POST";
                                c cVar2 = this;
                                GraphRequest graphRequest2 = graphRequestA;
                                String str9 = graphRequest2.b;
                                List listM = str9 == null ? null : w.M(str9, new String[]{"/"}, 0, 6);
                                String str10 = "CAPITransformerWebRequests";
                                if (listM == null || listM.size() != 2) {
                                    d0.a aVar2 = d0.d;
                                    d0.a.b(LoggingBehavior.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n GraphPathComponents Error when logging: \n%s", graphRequest2);
                                    return;
                                }
                                try {
                                    d.a aVar3 = d.c;
                                    String str11 = "credentials";
                                    try {
                                        if (aVar3 == null) {
                                            i.o("credentials");
                                            throw null;
                                        }
                                        String str12 = aVar3.b;
                                        if (aVar3 == null) {
                                            i.o("credentials");
                                            throw null;
                                        }
                                        String str13 = str12 + "/capi/" + aVar3.a + "/events";
                                        JSONObject jSONObject = graphRequest2.c;
                                        if (jSONObject != null) {
                                            LinkedHashMap linkedHashMapS = i0.s(p0.h(jSONObject));
                                            String str14 = graphRequest2.e;
                                            if (str14 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                                            }
                                            linkedHashMapS.put("custom_events", str14);
                                            StringBuilder sb2 = new StringBuilder();
                                            for (String str15 : linkedHashMapS.keySet()) {
                                                sb2.append(str15);
                                                sb2.append(" : ");
                                                sb2.append(linkedHashMapS.get(str15));
                                                sb2.append(System.getProperty("line.separator"));
                                            }
                                            d0.a aVar4 = d0.d;
                                            d0.a.b(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "\nGraph Request data: \n\n%s \n\n", sb2);
                                            Object obj = AppEventsConversionsAPITransformer.a;
                                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                                            ArrayList<Map> arrayList3 = new ArrayList();
                                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                                            Object obj2 = linkedHashMapS.get(OtherEventConstants.EVENT.getRawValue());
                                            AppEventType.Companion companion = AppEventType.INSTANCE;
                                            if (obj2 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            String str16 = (String) obj2;
                                            companion.getClass();
                                            AppEventType appEventType = str16.equals("MOBILE_APP_INSTALL") ? AppEventType.MOBILE_APP_INSTALL : str16.equals("CUSTOM_APP_EVENTS") ? AppEventType.CUSTOM : AppEventType.OTHER;
                                            if (appEventType != AppEventType.OTHER) {
                                                for (Map.Entry entry : linkedHashMapS.entrySet()) {
                                                    String str17 = (String) entry.getKey();
                                                    Object value = entry.getValue();
                                                    AppEventUserAndAppDataField.INSTANCE.getClass();
                                                    GraphRequest graphRequest3 = graphRequest2;
                                                    String str18 = "rawValue";
                                                    i.f(str17, "rawValue");
                                                    AppEventUserAndAppDataField[] appEventUserAndAppDataFieldArrValuesCustom = AppEventUserAndAppDataField.valuesCustom();
                                                    String str19 = str11;
                                                    int length = appEventUserAndAppDataFieldArrValuesCustom.length;
                                                    int i = 0;
                                                    while (true) {
                                                        if (i >= length) {
                                                            appEventUserAndAppDataField = null;
                                                            break;
                                                        }
                                                        AppEventUserAndAppDataField appEventUserAndAppDataField2 = appEventUserAndAppDataFieldArrValuesCustom[i];
                                                        int i2 = i;
                                                        if (i.a(appEventUserAndAppDataField2.getRawValue(), str17)) {
                                                            appEventUserAndAppDataField = appEventUserAndAppDataField2;
                                                            break;
                                                        }
                                                        i = i2 + 1;
                                                    }
                                                    String str20 = str8;
                                                    if (appEventUserAndAppDataField != null) {
                                                        i.f(value, "value");
                                                        ?? r3 = AppEventsConversionsAPITransformer.a;
                                                        AppEventsConversionsAPITransformer.b bVar = (AppEventsConversionsAPITransformer.b) r3.get(appEventUserAndAppDataField);
                                                        if (bVar == null) {
                                                            str7 = str13;
                                                        } else {
                                                            int i3 = AppEventsConversionsAPITransformer.c.b[bVar.a.ordinal()];
                                                            str7 = str13;
                                                            if (i3 == 1) {
                                                                AppEventsConversionsAPITransformer.b bVar2 = (AppEventsConversionsAPITransformer.b) r3.get(appEventUserAndAppDataField);
                                                                ConversionsAPIUserAndAppDataField conversionsAPIUserAndAppDataField = bVar2 == null ? null : bVar2.b;
                                                                if (conversionsAPIUserAndAppDataField != null) {
                                                                    linkedHashMap4.put(conversionsAPIUserAndAppDataField.getRawValue(), value);
                                                                }
                                                            } else if (i3 == 2) {
                                                                if (appEventUserAndAppDataField == AppEventUserAndAppDataField.USER_DATA) {
                                                                    try {
                                                                        p0 p0Var = p0.a;
                                                                        linkedHashMap3.putAll(p0.h(new JSONObject((String) value)));
                                                                    } catch (JSONException e2) {
                                                                        d0.a aVar5 = d0.d;
                                                                        d0.a.b(LoggingBehavior.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", value, e2);
                                                                    }
                                                                } else {
                                                                    AppEventsConversionsAPITransformer.b bVar3 = (AppEventsConversionsAPITransformer.b) r3.get(appEventUserAndAppDataField);
                                                                    ConversionsAPIUserAndAppDataField conversionsAPIUserAndAppDataField2 = bVar3 == null ? null : bVar3.b;
                                                                    if (conversionsAPIUserAndAppDataField2 != null) {
                                                                        linkedHashMap3.put(conversionsAPIUserAndAppDataField2.getRawValue(), value);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        str10 = str10;
                                                        linkedHashMap4 = linkedHashMap4;
                                                    } else {
                                                        str7 = str13;
                                                        boolean zEquals = str17.equals(ConversionsAPISection.CUSTOM_EVENTS.getRawValue());
                                                        boolean z2 = value instanceof String;
                                                        if (appEventType == AppEventType.CUSTOM && zEquals && z2) {
                                                            String str21 = (String) value;
                                                            i.f(str21, "appEvents");
                                                            ArrayList arrayList4 = new ArrayList();
                                                            try {
                                                                p0 p0Var2 = p0.a;
                                                                Iterator it = p0.g(new JSONArray(str21)).iterator();
                                                                while (it.hasNext()) {
                                                                    String str22 = (String) it.next();
                                                                    p0 p0Var3 = p0.a;
                                                                    Iterator it2 = it;
                                                                    arrayList4.add(p0.h(new JSONObject(str22)));
                                                                    it = it2;
                                                                }
                                                                if (arrayList4.isEmpty()) {
                                                                    arrayList2 = null;
                                                                } else {
                                                                    arrayList2 = new ArrayList();
                                                                    Iterator it3 = arrayList4.iterator();
                                                                    while (it3.hasNext()) {
                                                                        Map map = (Map) it3.next();
                                                                        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                                                                        Iterator it4 = it3;
                                                                        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                                                                        for (String str23 : map.keySet()) {
                                                                            CustomEventField.INSTANCE.getClass();
                                                                            i.f(str23, str18);
                                                                            String str24 = str18;
                                                                            CustomEventField[] customEventFieldArrValuesCustom = CustomEventField.valuesCustom();
                                                                            String str25 = str10;
                                                                            int length2 = customEventFieldArrValuesCustom.length;
                                                                            int i4 = 0;
                                                                            while (true) {
                                                                                if (i4 >= length2) {
                                                                                    customEventField = null;
                                                                                    break;
                                                                                }
                                                                                CustomEventField customEventField2 = customEventFieldArrValuesCustom[i4];
                                                                                int i5 = i4;
                                                                                if (i.a(customEventField2.getRawValue(), str23)) {
                                                                                    customEventField = customEventField2;
                                                                                    break;
                                                                                }
                                                                                i4 = i5 + 1;
                                                                            }
                                                                            AppEventsConversionsAPITransformer.a aVar6 = (AppEventsConversionsAPITransformer.a) AppEventsConversionsAPITransformer.b.get(customEventField);
                                                                            if (customEventField == null || aVar6 == null) {
                                                                                linkedHashMap2 = linkedHashMap4;
                                                                            } else {
                                                                                linkedHashMap2 = linkedHashMap4;
                                                                                ConversionsAPICustomEventField conversionsAPICustomEventField = aVar6.b;
                                                                                ConversionsAPISection conversionsAPISection = aVar6.a;
                                                                                if (conversionsAPISection == null) {
                                                                                    try {
                                                                                        String rawValue = conversionsAPICustomEventField.getRawValue();
                                                                                        if (customEventField == CustomEventField.EVENT_NAME && ((String) map.get(str23)) != null) {
                                                                                            Object obj3 = map.get(str23);
                                                                                            if (obj3 == null) {
                                                                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                                            }
                                                                                            String rawValue2 = (String) obj3;
                                                                                            ?? r6 = AppEventsConversionsAPITransformer.c;
                                                                                            if (r6.containsKey(rawValue2)) {
                                                                                                ConversionsAPIEventName conversionsAPIEventName = (ConversionsAPIEventName) r6.get(rawValue2);
                                                                                                rawValue2 = conversionsAPIEventName == null ? "" : conversionsAPIEventName.getRawValue();
                                                                                            }
                                                                                            linkedHashMap7.put(rawValue, rawValue2);
                                                                                        } else if (customEventField == CustomEventField.EVENT_TIME && ((Integer) map.get(str23)) != null) {
                                                                                            Object obj4 = map.get(str23);
                                                                                            if (obj4 == null) {
                                                                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                                                                                            }
                                                                                            Object objA = AppEventsConversionsAPITransformer.a(obj4, str23);
                                                                                            if (objA == null) {
                                                                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                                                                                            }
                                                                                            linkedHashMap7.put(rawValue, objA);
                                                                                        }
                                                                                    } catch (ClassCastException e3) {
                                                                                        d0.a aVar7 = d0.d;
                                                                                        d0.a.b(LoggingBehavior.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents ClassCastException: \n %s ", kotlin.b.b(e3));
                                                                                    }
                                                                                } else if (conversionsAPISection == ConversionsAPISection.CUSTOM_DATA) {
                                                                                    String rawValue3 = conversionsAPICustomEventField.getRawValue();
                                                                                    Object obj5 = map.get(str23);
                                                                                    if (obj5 == null) {
                                                                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                                                                                    }
                                                                                    Object objA2 = AppEventsConversionsAPITransformer.a(obj5, str23);
                                                                                    if (objA2 == null) {
                                                                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                                                                                    }
                                                                                    linkedHashMap6.put(rawValue3, objA2);
                                                                                } else {
                                                                                    continue;
                                                                                }
                                                                            }
                                                                            str18 = str24;
                                                                            str10 = str25;
                                                                            linkedHashMap4 = linkedHashMap2;
                                                                        }
                                                                        String str26 = str18;
                                                                        String str27 = str10;
                                                                        LinkedHashMap linkedHashMap8 = linkedHashMap4;
                                                                        if (!linkedHashMap6.isEmpty()) {
                                                                            linkedHashMap7.put(ConversionsAPISection.CUSTOM_DATA.getRawValue(), linkedHashMap6);
                                                                        }
                                                                        arrayList2.add(linkedHashMap7);
                                                                        it3 = it4;
                                                                        str18 = str26;
                                                                        str10 = str27;
                                                                        linkedHashMap4 = linkedHashMap8;
                                                                    }
                                                                    str10 = str10;
                                                                    linkedHashMap4 = linkedHashMap4;
                                                                }
                                                            } catch (JSONException e4) {
                                                                d0.a aVar8 = d0.d;
                                                                d0.a.b(LoggingBehavior.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", str21, e4);
                                                            }
                                                            if (arrayList2 != null) {
                                                                arrayList3.addAll(arrayList2);
                                                            }
                                                        } else {
                                                            str10 = str10;
                                                            linkedHashMap4 = linkedHashMap4;
                                                            AppEventsConversionsAPITransformer.DataProcessingParameterName.INSTANCE.getClass();
                                                            AppEventsConversionsAPITransformer.DataProcessingParameterName[] dataProcessingParameterNameArrValuesCustom = AppEventsConversionsAPITransformer.DataProcessingParameterName.valuesCustom();
                                                            int length3 = dataProcessingParameterNameArrValuesCustom.length;
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 >= length3) {
                                                                    dataProcessingParameterName = null;
                                                                    break;
                                                                }
                                                                dataProcessingParameterName = dataProcessingParameterNameArrValuesCustom[i6];
                                                                if (i.a(dataProcessingParameterName.getRawValue(), str17)) {
                                                                    break;
                                                                } else {
                                                                    i6++;
                                                                }
                                                            }
                                                            if (dataProcessingParameterName != null) {
                                                                linkedHashMap5.put(str17, value);
                                                            }
                                                        }
                                                    }
                                                    graphRequest2 = graphRequest3;
                                                    str11 = str19;
                                                    str8 = str20;
                                                    str13 = str7;
                                                    str10 = str10;
                                                    linkedHashMap4 = linkedHashMap4;
                                                }
                                            }
                                            str = str8;
                                            graphRequest = graphRequest2;
                                            str2 = str10;
                                            str3 = str11;
                                            str4 = str13;
                                            LinkedHashMap linkedHashMap9 = linkedHashMap4;
                                            if (appEventType != AppEventType.OTHER) {
                                                Object obj6 = linkedHashMapS.get(OtherEventConstants.INSTALL_EVENT_TIME.getRawValue());
                                                i.f(appEventType, "eventType");
                                                LinkedHashMap linkedHashMap10 = new LinkedHashMap();
                                                linkedHashMap10.put(OtherEventConstants.ACTION_SOURCE.getRawValue(), OtherEventConstants.APP.getRawValue());
                                                linkedHashMap10.put(ConversionsAPISection.USER_DATA.getRawValue(), linkedHashMap3);
                                                linkedHashMap10.put(ConversionsAPISection.APP_DATA.getRawValue(), linkedHashMap9);
                                                linkedHashMap10.putAll(linkedHashMap5);
                                                int i7 = AppEventsConversionsAPITransformer.c.c[appEventType.ordinal()];
                                                if (i7 != 1) {
                                                    if (i7 == 2 && !arrayList3.isEmpty()) {
                                                        B = new ArrayList();
                                                        for (Map map2 : arrayList3) {
                                                            LinkedHashMap linkedHashMap11 = new LinkedHashMap();
                                                            linkedHashMap11.putAll(linkedHashMap10);
                                                            linkedHashMap11.putAll(map2);
                                                            B.add(linkedHashMap11);
                                                        }
                                                    }
                                                } else if (obj6 != null) {
                                                    LinkedHashMap linkedHashMap12 = new LinkedHashMap();
                                                    linkedHashMap12.putAll(linkedHashMap10);
                                                    linkedHashMap12.put(ConversionsAPICustomEventField.EVENT_NAME.getRawValue(), OtherEventConstants.MOBILE_APP_INSTALL.getRawValue());
                                                    linkedHashMap12.put(ConversionsAPICustomEventField.EVENT_TIME.getRawValue(), obj6);
                                                    B = q.b(linkedHashMap12);
                                                }
                                            }
                                            if (B == 0) {
                                                return;
                                            }
                                            d.b().addAll((Collection) B);
                                            iMax = Math.max(0, d.b().size() + FlowControl.DELAY_MAX_BRUSH);
                                            if (iMax > 0) {
                                                List<Map<String, Object>> listB = p.b(y.C(d.b(), iMax));
                                                i.f(listB, "<set-?>");
                                                d.d = listB;
                                            }
                                            int iMin = Math.min(d.b().size(), 10);
                                            listC0 = y.c0(d.b(), new IntRange(0, iMin - 1));
                                            d.b().subList(0, iMin).clear();
                                            JSONArray jSONArray = new JSONArray((Collection) listC0);
                                            linkedHashMap = new LinkedHashMap();
                                            linkedHashMap.put("data", jSONArray);
                                            aVar = d.c;
                                            if (aVar != null) {
                                                i.o(str3);
                                                throw null;
                                            }
                                            linkedHashMap.put("accessKey", aVar.c);
                                            JSONObject jSONObject2 = new JSONObject(linkedHashMap);
                                            d0.a aVar9 = d0.d;
                                            LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                                            String string2 = jSONObject2.toString(2);
                                            i.e(string2, "jsonBodyStr.toString(2)");
                                            str5 = str2;
                                            d0.a.b(loggingBehavior, str5, "\nTransformed_CAPI_JSON:\nURL: %s\nFROM=========\n%s\n>>>>>>TO>>>>>>\n%s\n=============\n", str4, graphRequest, string2);
                                            string = jSONObject2.toString();
                                            mapA = com.alibaba.global.payment.cards.d.a(HttpUrlTransport.HEADER_CONTENT_TYPE, "application/json");
                                            appEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1 = new AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1(listC0);
                                            String str28 = str4;
                                            i.f(str28, "urlStr");
                                            try {
                                                uRLConnectionOpenConnection = new URL(str28).openConnection();
                                                if (uRLConnectionOpenConnection != null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
                                                }
                                                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                                str6 = str;
                                                httpURLConnection.setRequestMethod(str6);
                                                setKeySet = mapA.keySet();
                                                if (setKeySet == null) {
                                                    for (String str29 : setKeySet) {
                                                        httpURLConnection.setRequestProperty(str29, (String) mapA.get(str29));
                                                    }
                                                }
                                                if (!httpURLConnection.getRequestMethod().equals(str6) || httpURLConnection.getRequestMethod().equals("PUT")) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                httpURLConnection.setDoOutput(z);
                                                httpURLConnection.setConnectTimeout(DefaultWebSocketClient.DEFAULT_CONNECTION_TIMEOUT);
                                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream, "UTF-8"));
                                                bufferedWriter.write(string);
                                                bufferedWriter.flush();
                                                bufferedWriter.close();
                                                bufferedOutputStream.close();
                                                sb = new StringBuilder();
                                                if (d.a.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                                                    bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                                                    while (true) {
                                                        try {
                                                            line = bufferedReader.readLine();
                                                            if (line != null) {
                                                                break;
                                                            } else {
                                                                sb.append(line);
                                                            }
                                                        } catch (Throwable th) {
                                                            try {
                                                                throw th;
                                                            } catch (Throwable th2) {
                                                                kotlin.io.b.a(bufferedReader, th);
                                                                throw th2;
                                                            }
                                                        }
                                                    }
                                                    l lVar = l.a;
                                                    bufferedReader.close();
                                                }
                                                String string3 = sb.toString();
                                                i.e(string3, "connResponseSB.toString()");
                                                d0.a aVar10 = d0.d;
                                                d0.a.b(LoggingBehavior.APP_EVENTS, str5, "\nResponse Received: \n%s\n%s", string3, Integer.valueOf(httpURLConnection.getResponseCode()));
                                                appEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1.invoke(string3, Integer.valueOf(httpURLConnection.getResponseCode()));
                                                return;
                                            } catch (UnknownHostException e5) {
                                                d0.a aVar11 = d0.d;
                                                d0.a.b(LoggingBehavior.APP_EVENTS, str5, "Connection failed, retrying: \n%s", e5.toString());
                                                appEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1.invoke((Object) null, Integer.valueOf(AGCServerException.SERVER_NOT_AVAILABLE));
                                                return;
                                            } catch (IOException e6) {
                                                d0.a aVar12 = d0.d;
                                                d0.a.b(LoggingBehavior.DEVELOPER_ERRORS, str5, "Send to server failed: \n%s", e6.toString());
                                                return;
                                            }
                                        }
                                        str = "POST";
                                        graphRequest = graphRequest2;
                                        str2 = "CAPITransformerWebRequests";
                                        str3 = "credentials";
                                        str4 = str13;
                                        B = 0;
                                        if (B == 0) {
                                            return;
                                        }
                                        d.b().addAll((Collection) B);
                                        iMax = Math.max(0, d.b().size() + FlowControl.DELAY_MAX_BRUSH);
                                        if (iMax > 0) {
                                            List<Map<String, Object>> listB2 = p.b(y.C(d.b(), iMax));
                                            i.f(listB2, "<set-?>");
                                            d.d = listB2;
                                        }
                                        int iMin2 = Math.min(d.b().size(), 10);
                                        listC0 = y.c0(d.b(), new IntRange(0, iMin2 - 1));
                                        d.b().subList(0, iMin2).clear();
                                        JSONArray jSONArray2 = new JSONArray((Collection) listC0);
                                        linkedHashMap = new LinkedHashMap();
                                        linkedHashMap.put("data", jSONArray2);
                                        aVar = d.c;
                                        if (aVar != null) {
                                            i.o(str3);
                                            throw null;
                                        }
                                        linkedHashMap.put("accessKey", aVar.c);
                                        JSONObject jSONObject3 = new JSONObject(linkedHashMap);
                                        d0.a aVar13 = d0.d;
                                        LoggingBehavior loggingBehavior2 = LoggingBehavior.APP_EVENTS;
                                        String string4 = jSONObject3.toString(2);
                                        i.e(string4, "jsonBodyStr.toString(2)");
                                        str5 = str2;
                                        d0.a.b(loggingBehavior2, str5, "\nTransformed_CAPI_JSON:\nURL: %s\nFROM=========\n%s\n>>>>>>TO>>>>>>\n%s\n=============\n", str4, graphRequest, string4);
                                        string = jSONObject3.toString();
                                        mapA = com.alibaba.global.payment.cards.d.a(HttpUrlTransport.HEADER_CONTENT_TYPE, "application/json");
                                        appEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1 = new AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1(listC0);
                                        String str210 = str4;
                                        i.f(str210, "urlStr");
                                        uRLConnectionOpenConnection = new URL(str210).openConnection();
                                        if (uRLConnectionOpenConnection != null) {
                                            throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
                                        }
                                        httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                        str6 = str;
                                        httpURLConnection.setRequestMethod(str6);
                                        setKeySet = mapA.keySet();
                                        if (setKeySet == null) {
                                            while (r7.hasNext()) {
                                                httpURLConnection.setRequestProperty(str29, (String) mapA.get(str29));
                                            }
                                        }
                                        if (httpURLConnection.getRequestMethod().equals(str6)) {
                                            z = true;
                                        } else {
                                            z = true;
                                        }
                                        httpURLConnection.setDoOutput(z);
                                        httpURLConnection.setConnectTimeout(DefaultWebSocketClient.DEFAULT_CONNECTION_TIMEOUT);
                                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream2, "UTF-8"));
                                        bufferedWriter2.write(string);
                                        bufferedWriter2.flush();
                                        bufferedWriter2.close();
                                        bufferedOutputStream2.close();
                                        sb = new StringBuilder();
                                        if (d.a.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                                            bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                                            while (true) {
                                                line = bufferedReader.readLine();
                                                if (line != null) {
                                                    break;
                                                    break;
                                                }
                                                sb.append(line);
                                            }
                                            l lVar2 = l.a;
                                            bufferedReader.close();
                                        }
                                        String string5 = sb.toString();
                                        i.e(string5, "connResponseSB.toString()");
                                        d0.a aVar14 = d0.d;
                                        d0.a.b(LoggingBehavior.APP_EVENTS, str5, "\nResponse Received: \n%s\n%s", string5, Integer.valueOf(httpURLConnection.getResponseCode()));
                                        appEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1.invoke(string5, Integer.valueOf(httpURLConnection.getResponseCode()));
                                        return;
                                    } catch (UninitializedPropertyAccessException e7) {
                                        e = e7;
                                        r5 = cVar2;
                                    }
                                } catch (UninitializedPropertyAccessException e8) {
                                    e = e8;
                                    r5 = "CAPITransformerWebRequests";
                                }
                                d0.a aVar15 = d0.d;
                                d0.a.b(LoggingBehavior.DEVELOPER_ERRORS, r5, "\n Credentials not initialized Error when logging: \n%s", e);
                            }
                        });
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            dh1.a.a(i.class, th);
            return null;
        }
    }

    @JvmStatic
    public static final void c(@NotNull FlushReason flushReason) {
        if (dh1.a.b(i.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(flushReason, "reason");
            d.execute(new androidx.lifecycle.d(flushReason, 5));
        } catch (Throwable th) {
            dh1.a.a(i.class, th);
        }
    }

    @JvmStatic
    public static final void d(@NotNull FlushReason flushReason) {
        if (dh1.a.b(i.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(flushReason, "reason");
            c.a(d.a());
            try {
                q qVarF = f(flushReason, c);
                if (qVarF != null) {
                    Intent intent = new Intent("com.facebook.sdk.APP_EVENTS_FLUSHED");
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_NUM_EVENTS_FLUSHED", qVarF.a);
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT", qVarF.b);
                    l2.a.b(com.facebook.p.a()).d(intent);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            dh1.a.a(i.class, th);
        }
    }

    @JvmStatic
    public static final void e(@NotNull AccessTokenAppIdPair accessTokenAppIdPair, @NotNull GraphRequest graphRequest, @NotNull GraphResponse graphResponse, @NotNull s sVar, @NotNull q qVar) {
        FlushResult flushResult;
        boolean z = true;
        if (dh1.a.b(i.class)) {
            return;
        }
        try {
            FacebookRequestError facebookRequestError = graphResponse.c;
            FlushResult flushResult2 = FlushResult.SUCCESS;
            if (facebookRequestError == null) {
                flushResult = flushResult2;
            } else if (facebookRequestError.getErrorCode() == -1) {
                flushResult = FlushResult.NO_CONNECTIVITY;
            } else {
                String.format("Failed:\n  Response: %s\n  Error %s", Arrays.copyOf(new Object[]{graphResponse.toString(), facebookRequestError.toString()}, 2));
                flushResult = FlushResult.SERVER_ERROR;
            }
            com.facebook.p pVar = com.facebook.p.a;
            com.facebook.p.i(LoggingBehavior.APP_EVENTS);
            if (facebookRequestError == null) {
                z = false;
            }
            synchronized (sVar) {
                if (!dh1.a.b(sVar)) {
                    if (z) {
                        try {
                            sVar.c.addAll(sVar.d);
                        } catch (Throwable th) {
                            dh1.a.a(sVar, th);
                        }
                    }
                    sVar.d.clear();
                    sVar.e = 0;
                }
            }
            FlushResult flushResult3 = FlushResult.NO_CONNECTIVITY;
            if (flushResult == flushResult3) {
                com.facebook.p.d().execute(new h(accessTokenAppIdPair, sVar, 0));
            }
            if (flushResult == flushResult2 || qVar.b == flushResult3) {
                return;
            }
            kotlin.jvm.internal.i.f(flushResult, "<set-?>");
            qVar.b = flushResult;
        } catch (Throwable th2) {
            dh1.a.a(i.class, th2);
        }
    }

    @JvmStatic
    @VisibleForTesting(otherwise = 2)
    @Nullable
    public static final q f(@NotNull FlushReason flushReason, @NotNull c cVar) {
        if (!dh1.a.b(i.class)) {
            try {
                kotlin.jvm.internal.i.f(flushReason, "reason");
                kotlin.jvm.internal.i.f(cVar, "appEventCollection");
                q qVar = new q();
                qVar.b = FlushResult.SUCCESS;
                ArrayList arrayListB = b(cVar, qVar);
                if (!arrayListB.isEmpty()) {
                    d0.a aVar = d0.d;
                    LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                    String str = a;
                    kotlin.jvm.internal.i.e(str, "TAG");
                    d0.a.b(loggingBehavior, str, "Flushing %d events due to %s.", Integer.valueOf(qVar.a), flushReason.toString());
                    Iterator it = arrayListB.iterator();
                    while (it.hasNext()) {
                        ((GraphRequest) it.next()).c();
                    }
                    return qVar;
                }
            } catch (Throwable th) {
                dh1.a.a(i.class, th);
                return null;
            }
        }
        return null;
    }
}
