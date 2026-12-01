package com.aliexpress.component.ahe.event;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.g0;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.service.nav.Nav;
import com.ut.mini.UTAnalytics;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.JvmStatic;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHEHTapEventHandler.DX_EVENT_HTAP)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u000e\u001a\u00020\u000b2\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/component/ahe/event/AHEHTapEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "prepareBindEventWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEHTapEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_HTAP = 34696035233L;
    private static boolean enableFixHomeSpm;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private static JSONObject firstActionJsonObject = new JSONObject();

    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        public final void a(@Nullable p4.c cVar, @Nullable Object[] objArr, @Nullable AHERuntimeContext aHERuntimeContext) {
            String str;
            IAppConfig iAppConfigA;
            Intent intent;
            Activity activityF;
            boolean zBooleanValue = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "576887873")) {
                iSurgeon.surgeon$dispatch("576887873", new Object[]{this, cVar, objArr, aHERuntimeContext});
                return;
            }
            Context contextA = pb0.a.a(aHERuntimeContext);
            if (cVar == null || objArr == null || objArr.length == 0 || aHERuntimeContext == null || contextA == null) {
                return;
            }
            Object obj = objArr[0];
            String string = null;
            String str2 = obj instanceof String ? (String) obj : null;
            if (objArr.length >= 2) {
                Object obj2 = objArr[1];
                str = obj2 instanceof String ? (String) obj2 : null;
            } else {
                str = InitSecurityBridge.BLANK_STRING;
            }
            String str3 = str;
            View viewK = aHERuntimeContext.K();
            ke.f fVarC = h.c(aHERuntimeContext);
            if (str2 == null || viewK == null) {
                y51.c cVarB = y51.c.b();
                if (cVarB != null && (iAppConfigA = cVarB.a()) != null && iAppConfigA.isDebug()) {
                    zBooleanValue = true;
                }
                if (zBooleanValue) {
                    ToastUtil.b(com.aidc.immortal.a.a, 1, kotlin.jvm.internal.i.l(str2, "跳转失败，请确认链接配置是否正确， url = "));
                    return;
                }
                return;
            }
            try {
                Companion companion = AHEHTapEventHandler.INSTANCE;
                kotlin.jvm.internal.i.e(fVarC, "spmPageTrack");
                companion.i(viewK, aHERuntimeContext, fVarC, str3, str2, objArr, companion.d().isEmpty());
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            if (!(contextA instanceof Activity) && (activityF = kb0.a.c().f()) != null) {
                contextA = activityF;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "1300288479");
            qb0.b bVar = qb0.b.a;
            if (zSupport) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1300288479", new Object[]{this, contextA, str2})).booleanValue();
            } else {
                try {
                    if ((contextA instanceof Activity) && "YES".equals(Uri.parse(str2).getQueryParameter("_login"))) {
                        if (j61.a.b().k()) {
                            Nav.d(contextA).z(str2);
                            bVar.a(str2);
                        } else {
                            bg0.a.b((Activity) contextA, new g((Activity) contextA, str2));
                        }
                        zBooleanValue = true;
                    }
                } catch (Exception unused) {
                }
            }
            if (zBooleanValue) {
                return;
            }
            Bundle bundle = new Bundle();
            if (objArr.length >= 4) {
                Object obj3 = objArr[3];
                JSONObject jSONObject = obj3 instanceof JSONObject ? (JSONObject) obj3 : null;
                if (jSONObject != null) {
                    bundle.putString("DXHTapExtraData", jSONObject.toString());
                    Activity activity = contextA instanceof Activity ? (Activity) contextA : null;
                    if (activity != null && (intent = activity.getIntent()) != null) {
                        intent.putExtra("DXHTapExtraData", jSONObject.toString());
                    }
                }
            }
            if (objArr.length >= 2) {
                Object obj4 = objArr[1];
                JSONObject jSONObject2 = obj4 instanceof JSONObject ? (JSONObject) obj4 : null;
                if (jSONObject2 != null) {
                    for (Map.Entry entry : jSONObject2.entrySet()) {
                        Object value = entry.getValue();
                        if (value instanceof String) {
                            bundle.putString((String) entry.getKey(), (String) value);
                        } else if (value instanceof Integer) {
                            bundle.putInt((String) entry.getKey(), ((Number) value).intValue());
                        } else if (value instanceof Long) {
                            bundle.putLong((String) entry.getKey(), ((Number) value).longValue());
                        } else if (value instanceof Float) {
                            bundle.putFloat((String) entry.getKey(), ((Number) value).floatValue());
                        } else if (value instanceof Double) {
                            bundle.putDouble((String) entry.getKey(), ((Number) value).doubleValue());
                        } else if (value instanceof Boolean) {
                            bundle.putBoolean((String) entry.getKey(), ((Boolean) value).booleanValue());
                        } else {
                            bundle.putString((String) entry.getKey(), value == null ? null : value.toString());
                        }
                    }
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                Companion companion2 = AHEHTapEventHandler.INSTANCE;
                if (companion2.d().isEmpty()) {
                    Object tag = viewK.getTag(2131362113);
                    if (tag != null) {
                        string = tag.toString();
                    }
                    companion2.h(companion2.g(string));
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
            Nav.d(contextA).C(bundle).z(str2);
            d().put("navCostTime", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            bVar.a(str2);
        }

        @JvmStatic
        public final long b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "190098102") ? ((Long) iSurgeon.surgeon$dispatch("190098102", new Object[]{this})).longValue() : AHEHTapEventHandler.DX_EVENT_HTAP;
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1096768258") ? ((Boolean) iSurgeon.surgeon$dispatch("1096768258", new Object[]{this})).booleanValue() : AHEHTapEventHandler.enableFixHomeSpm;
        }

        @NotNull
        public final JSONObject d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1703929920") ? (JSONObject) iSurgeon.surgeon$dispatch("1703929920", new Object[]{this}) : AHEHTapEventHandler.firstActionJsonObject;
        }

        public final void e(JSONObject jSONObject, LinkedHashMap linkedHashMap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-674943246")) {
                iSurgeon.surgeon$dispatch("-674943246", new Object[]{this, jSONObject, linkedHashMap});
                return;
            }
            if (jSONObject == null) {
                return;
            }
            for (Map.Entry entry : jSONObject.entrySet()) {
                if (entry.getValue() instanceof String) {
                    Object key = entry.getKey();
                    kotlin.jvm.internal.i.e(key, "it.key");
                    Object value = entry.getValue();
                    if (value == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    linkedHashMap.put(key, (String) value);
                } else if (entry.getValue() instanceof JSONObject) {
                    Companion companion = AHEHTapEventHandler.INSTANCE;
                    Object value2 = entry.getValue();
                    if (value2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                    }
                    companion.e((JSONObject) value2, linkedHashMap);
                } else {
                    continue;
                }
            }
        }

        public final void f(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1692395170")) {
                iSurgeon.surgeon$dispatch("1692395170", new Object[]{this, Boolean.valueOf(z)});
            } else {
                AHEHTapEventHandler.enableFixHomeSpm = z;
            }
        }

        public final JSONObject g(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "344665501")) {
                return (JSONObject) iSurgeon.surgeon$dispatch("344665501", new Object[]{this, str});
            }
            JSONObject jSONObject = new JSONObject();
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put("actionName", "floorClick");
            jSONObject.put("timeStamp", Long.valueOf(jCurrentTimeMillis));
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            jSONObject.put("extraParam", str);
            return jSONObject;
        }

        public final void h(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-206427580")) {
                iSurgeon.surgeon$dispatch("-206427580", new Object[]{this, jSONObject});
            } else {
                kotlin.jvm.internal.i.f(jSONObject, "<set-?>");
                AHEHTapEventHandler.firstActionJsonObject = jSONObject;
            }
        }

        /* JADX WARN: Code duplicated, block: B:65:0x019e  */
        public final void i(final View view, AHERuntimeContext aHERuntimeContext, final ke.f fVar, String str, String str2, Object[] objArr, boolean z) {
            char c;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1225701982")) {
                iSurgeon.surgeon$dispatch("1225701982", new Object[]{this, view, aHERuntimeContext, fVar, str, str2, objArr, Boolean.valueOf(z)});
                return;
            }
            final Object tag = view.getTag(2131362113);
            int iB = h.b(aHERuntimeContext);
            if (tag instanceof String) {
                ke.f fVarA = ke.g.a(fVar);
                final ke.g spmTracker = fVarA == null ? null : fVarA.getSpmTracker();
                if (spmTracker != null) {
                    spmTracker.g((String) tag);
                }
                bc0.i.a.a(new kv1.a<String>() { // from class: com.aliexpress.component.ahe.event.AHEHTapEventHandler$Companion$trackClick$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @NotNull
                    public final String invoke() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-995262155")) {
                            return (String) iSurgeon2.surgeon$dispatch("-995262155", new Object[]{this});
                        }
                        StringBuilder sb = new StringBuilder("DXHTapEventHandler view = ");
                        sb.append(view);
                        sb.append(", spmPageTrack = ");
                        sb.append(fVar);
                        sb.append(", spm = ");
                        sb.append(tag);
                        sb.append(",  tracker.spm_cnt = ");
                        ke.g gVar = spmTracker;
                        sb.append((Object) (gVar == null ? null : gVar.c()));
                        return sb.toString();
                    }
                });
                LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("spm-cnt", tag), new Pair("listno", String.valueOf(iB)), new Pair("_lang", LanguageUtil.getAppLanguage()), new Pair("action", str2)});
                if (kotlin.jvm.internal.i.a(aHERuntimeContext == null ? null : aHERuntimeContext.m(), "homepage")) {
                    if (kotlin.jvm.internal.i.a(fVar.getPage(), "Home") && w.u((CharSequence) tag, "home", false)) {
                        c = 2;
                    } else {
                        c = 2;
                        ke.i.u("fix_home_htab_click", i0.k(new Pair[]{new Pair("page", fVar.getPage()), new Pair("spmA", fVar.getSPM_A()), new Pair("spmB", fVar.getSPM_B()), new Pair("spm", tag)}));
                    }
                    linkedHashMapK.put("trackBizType", "homepage");
                } else {
                    c = 2;
                }
                if (objArr.length >= 3) {
                    Object obj = objArr[c];
                    if (obj instanceof JSONObject) {
                        e(g0.b(obj) ? (JSONObject) obj : null, linkedHashMapK);
                    }
                }
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(str)) {
                    linkedHashMapK.put(PhotoPickerActivity.BIZ_CODE, str);
                    jSONObject.put(PhotoPickerActivity.BIZ_CODE, str);
                    if (z) {
                        jSONObject.put("isFirstClickAction", "true");
                    }
                } else if (z) {
                    jSONObject.put("isFirstClickAction", "true");
                }
                if (kotlin.jvm.internal.i.a(aHERuntimeContext == null ? null : aHERuntimeContext.m(), "homepage")) {
                    jSONObject.put("trackBizType", "homepage");
                }
                UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(jSONObject.toString());
                if (z) {
                    linkedHashMapK.put("isFirstClickAction", "true");
                }
                if (c()) {
                    if (!kotlin.jvm.internal.i.a(aHERuntimeContext == null ? null : aHERuntimeContext.m(), "homepage") || kotlin.jvm.internal.i.a(fVar.getPage(), "Home")) {
                        ke.i.F(fVar.getPage(), "Floor_Click", linkedHashMapK);
                    } else {
                        ke.i.F("Home", "Floor_Click", linkedHashMapK);
                    }
                } else {
                    ke.i.F(fVar.getPage(), "Floor_Click", linkedHashMapK);
                }
                qb0.a.a.b(linkedHashMapK, (String) tag);
            }
        }
    }

    @JvmStatic
    public static final void aheHandleEvent(@Nullable p4.c cVar, @Nullable Object[] objArr, @Nullable AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1548795591")) {
            iSurgeon.surgeon$dispatch("-1548795591", new Object[]{cVar, objArr, aHERuntimeContext});
        } else {
            INSTANCE.a(cVar, objArr, aHERuntimeContext);
        }
    }

    @JvmStatic
    public static final long getDX_EVENT_HTAP() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1119059646") ? ((Long) iSurgeon.surgeon$dispatch("1119059646", new Object[0])).longValue() : INSTANCE.b();
    }

    public static final boolean getEnableFixHomeSpm() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-979129862") ? ((Boolean) iSurgeon.surgeon$dispatch("-979129862", new Object[0])).booleanValue() : INSTANCE.c();
    }

    @NotNull
    public static final JSONObject getFirstActionJsonObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1871451208") ? (JSONObject) iSurgeon.surgeon$dispatch("1871451208", new Object[0]) : INSTANCE.d();
    }

    public static final void setEnableFixHomeSpm(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1764062890")) {
            iSurgeon.surgeon$dispatch("1764062890", new Object[]{Boolean.valueOf(z)});
        } else {
            INSTANCE.f(z);
        }
    }

    public static final void setFirstActionJsonObject(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "691765052")) {
            iSurgeon.surgeon$dispatch("691765052", new Object[]{jSONObject});
        } else {
            INSTANCE.h(jSONObject);
        }
    }

    public void handleEvent(@Nullable p4.c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1175254901")) {
            iSurgeon.surgeon$dispatch("-1175254901", new Object[]{this, event, args, runtimeContext});
        } else {
            INSTANCE.a(event, args, runtimeContext);
        }
    }

    public void prepareBindEventWithArgs(@Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1406864553")) {
            iSurgeon.surgeon$dispatch("-1406864553", new Object[]{this, args, runtimeContext});
        } else {
            super.prepareBindEventWithArgs(args, runtimeContext);
        }
    }
}
