package mp;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.appcompat.widget.k;
import androidx.fragment.app.Fragment;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.d;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTHitBuilders;
import com.ut.mini.UTTracker;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import jq.c;
import jq.e;
import ke.f;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nTrackAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackAdapter.kt\ncom/aliexpress/adc/adapter/handler/track/TrackAdapter\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,290:1\n215#2,2:291\n*S KotlinDebug\n*F\n+ 1 TrackAdapter.kt\ncom/aliexpress/adc/adapter/handler/track/TrackAdapter\n*L\n129#1:291,2\n*E\n"})
public final class b implements rr.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public String a;

    @NotNull
    public String b;

    @Override // rr.a
    @Nullable
    public final Map<String, String> a(@Nullable c cVar, @Nullable Context context) {
        String pageSpmPre;
        String pageSpmUrl;
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1198380587")) {
            return (Map) iSurgeon.surgeon$dispatch("-1198380587", new Object[]{this, cVar, context});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        e eVarJ = cVar != null ? cVar.j() : null;
        Fragment fragmentA = eVarJ != null ? eVarJ.a() : null;
        if (fragmentA instanceof f) {
            f fVar = (f) fragmentA;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1740943760")) {
                map = (Map) iSurgeon2.surgeon$dispatch("-1740943760", new Object[]{this, fVar});
            } else {
                HashMap map2 = new HashMap();
                if (fVar.getSpmTracker() == null || fVar.getHostActivity() == null) {
                    pageSpmPre = InitSecurityBridge.BLANK_STRING;
                    pageSpmUrl = InitSecurityBridge.BLANK_STRING;
                } else {
                    pageSpmPre = UTAnalytics.getInstance().getDefaultTracker().getPageSpmPre(fVar.getHostActivity());
                    i.e(pageSpmPre, "getInstance().defaultTra…e(pageTrack.hostActivity)");
                    pageSpmUrl = UTAnalytics.getInstance().getDefaultTracker().getPageSpmUrl(fVar.getHostActivity());
                    i.e(pageSpmUrl, "getInstance().defaultTra…l(pageTrack.hostActivity)");
                }
                map2.put("spm-pre", pageSpmPre);
                map2.put("spm-url", pageSpmUrl);
                map = map2;
            }
            linkedHashMap.putAll(map);
        }
        Map<String, String> mapO = ke.i.o(linkedHashMap);
        if (!TextUtils.isEmpty(this.a)) {
            mapO.put("pageId", this.a);
        }
        if (!TextUtils.isEmpty(this.b)) {
            mapO.put("referPageId", this.b);
        }
        return mapO;
    }

    @Override // rr.a
    public final void b(@Nullable Context context, @NotNull Uri uri, @Nullable rr.b bVar, @NotNull LinkedHashMap linkedHashMap) {
        String queryParameter;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-366454722")) {
            iSurgeon.surgeon$dispatch("-366454722", new Object[]{this, context, uri, bVar, linkedHashMap});
            return;
        }
        i.f(uri, "uri");
        i.f(linkedHashMap, AHEWrapperView.DATA);
        if (context != null && (context instanceof f) && ((f) context).needTrack()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-152374530")) {
                iSurgeon2.surgeon$dispatch("-152374530", new Object[]{this, context});
            } else {
                if (context instanceof Activity) {
                    o().pageDisAppear(context);
                }
                o().pageAppearDonotSkip(context);
            }
            o().updatePageUrl(context, uri);
            c(context, linkedHashMap);
            if (bVar != null) {
                String str = bVar.b;
                try {
                    String str2 = bVar.a;
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1859827176")) {
                        iSurgeon3.surgeon$dispatch("-1859827176", new Object[]{this, context, str2});
                    } else {
                        o().updatePageName(context, str2);
                    }
                    c(context, bVar.c);
                    if (!TextUtils.isEmpty(str)) {
                        Uri uri2 = Uri.parse(str);
                        i.e(uri2, "parse(pageUTParams.spmUrl)");
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-419492747")) {
                            iSurgeon4.surgeon$dispatch("-419492747", new Object[]{this, context, uri2});
                        } else {
                            o().updatePageUrl(context, uri2);
                        }
                    }
                    Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
            if (!uri.isHierarchical() || (queryParameter = uri.getQueryParameter("scm")) == null) {
                return;
            }
            o().updatePageProperties(context, k.b("scm", queryParameter));
        }
    }

    @Override // rr.a
    public final void c(@Nullable Context context, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "853145490")) {
            iSurgeon.surgeon$dispatch("853145490", new Object[]{this, context, map});
        } else {
            o().updatePageProperties(context, map);
        }
    }

    @Override // rr.a
    public final void d(@Nullable String str, int i, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1333450687")) {
            iSurgeon.surgeon$dispatch("-1333450687", new Object[]{this, str, Integer.valueOf(i), str2, str3, str4, map});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            d.i("TBUserTrack", "Param pageName shouldn't be empty.");
        } else if (i <= 0) {
            d.i("TBUserTrack", "Param eventId should > 0.");
        } else {
            o().send(new UTOriginalCustomHitBuilder(str, i, str2, str3, str4, map).build());
        }
    }

    @Override // rr.a
    public final void e(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1339244283")) {
            iSurgeon.surgeon$dispatch("-1339244283", new Object[]{this, context, Boolean.TRUE});
            return;
        }
        if (context instanceof Activity) {
            o().pageDisAppear(context);
        }
        o().pageAppearDonotSkip(context);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // rr.a
    public final void f(@NotNull Context context, @Nullable c cVar, @Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        String string;
        String string2;
        ke.e aVar;
        ke.g spmTracker;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549994074")) {
            iSurgeon.surgeon$dispatch("-1549994074", new Object[]{this, context, cVar, jSONObject});
            return;
        }
        if (cVar == null) {
            return;
        }
        String str = InitSecurityBridge.BLANK_STRING;
        if (jSONObject != null) {
            string2 = jSONObject.getString("pageName");
            if (string2 == null) {
                string2 = InitSecurityBridge.BLANK_STRING;
            }
            string = jSONObject.getString("spmUrl");
            jSONObject2 = jSONObject.getJSONObject("params");
        } else {
            jSONObject2 = null;
            string = null;
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONObject2 != null) {
            for (Map.Entry entry : jSONObject2.entrySet()) {
                if (!i.a(entry.getKey(), "pageId")) {
                    if (entry.getValue() != null) {
                        linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
                    } else {
                        linkedHashMap.put(entry.getKey(), InitSecurityBridge.BLANK_STRING);
                    }
                }
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1832776934")) {
            aVar = (f) iSurgeon2.surgeon$dispatch("-1832776934", new Object[]{this, string2, cVar});
        } else {
            ke.e eVarA = cVar.j().a();
            ke.e eVar = eVarA instanceof f ? (f) eVarA : null;
            aVar = eVar == null ? new a(string2) : eVar;
        }
        boolean zNeedTrack = aVar.needTrack();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1375292280")) {
            iSurgeon3.surgeon$dispatch("-1375292280", new Object[]{this, aVar, linkedHashMap});
        } else {
            String str2 = (String) linkedHashMap.get("spm-cnt");
            if (str2 != null && (spmTracker = aVar.getSpmTracker()) != null) {
                spmTracker.g(str2);
            }
        }
        aVar.setPage(string2);
        if (!zNeedTrack) {
            ke.i.x(aVar, linkedHashMap);
        }
        c(context, linkedHashMap);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1859827176")) {
            iSurgeon4.surgeon$dispatch("-1859827176", new Object[]{this, context, string2});
        } else {
            o().updatePageName(context, string2);
        }
        if (!TextUtils.isEmpty(string)) {
            Uri uri = Uri.parse(string);
            i.e(uri, "parse(spmUrl)");
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-419492747")) {
                iSurgeon5.surgeon$dispatch("-419492747", new Object[]{this, context, uri});
            } else {
                o().updatePageUrl(context, uri);
            }
        }
        String str3 = (String) linkedHashMap.get("pageId");
        if (str3 == null) {
            str3 = InitSecurityBridge.BLANK_STRING;
        }
        this.a = str3;
        String str4 = (String) linkedHashMap.get("referPageId");
        if (str4 != null) {
            str = str4;
        }
        this.b = str;
        o().pageAppearDonotSkip(context, string2);
        try {
            Result.constructor-impl(cVar.d().k().put("spm", UTAnalytics.getInstance().getDefaultTracker().getPageSpmUrl(aVar.getHostActivity())));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // rr.a
    public final void g(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1164915018")) {
            iSurgeon.surgeon$dispatch("-1164915018", new Object[]{this, map});
        } else {
            o().updateNextPageProperties(map);
        }
    }

    @Override // rr.a
    public final void h(@Nullable Context context, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1789487823")) {
            iSurgeon.surgeon$dispatch("-1789487823", new Object[]{this, obj, context});
        }
    }

    @Override // rr.a
    public final void i(@Nullable Context context, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-157689094")) {
            iSurgeon.surgeon$dispatch("-157689094", new Object[]{this, context, str});
        } else {
            o().updatePageUtparam(context, str);
        }
    }

    @Override // rr.a
    public final void j(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2111229771")) {
            iSurgeon.surgeon$dispatch("-2111229771", new Object[]{this, str});
        } else {
            o().updateNextPageUtparam(str);
        }
    }

    @Override // rr.a
    public final void k(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1311208495")) {
            iSurgeon.surgeon$dispatch("1311208495", new Object[]{this, context});
        } else {
            o().pageDisAppear(context);
        }
    }

    @Override // rr.a
    public final void l(@Nullable String str, @Nullable String str2, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1732132574")) {
            iSurgeon.surgeon$dispatch("1732132574", new Object[]{this, str, str2, map});
            return;
        }
        UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(str2);
        uTCustomHitBuilder.setEventPage(str);
        uTCustomHitBuilder.setProperties(map);
        o().send(uTCustomHitBuilder.build());
    }

    @Override // rr.a
    public final void m(@Nullable String str, @Nullable String str2, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-686585038")) {
            iSurgeon.surgeon$dispatch("-686585038", new Object[]{this, str, str2, map});
            return;
        }
        UTHitBuilders.UTControlHitBuilder uTControlHitBuilder = TextUtils.isEmpty(str) ? new UTHitBuilders.UTControlHitBuilder(str2) : new UTHitBuilders.UTControlHitBuilder(str, str2);
        uTControlHitBuilder.setProperties(map);
        o().send(uTControlHitBuilder.build());
    }

    @Override // rr.a
    public final void n(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "130982489")) {
            iSurgeon.surgeon$dispatch("130982489", new Object[]{this, context});
        } else {
            o().skipPage(context);
        }
    }

    public final UTTracker o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-505489874")) {
            return (UTTracker) iSurgeon.surgeon$dispatch("-505489874", new Object[]{this});
        }
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        i.e(defaultTracker, "getInstance().defaultTracker");
        return defaultTracker;
    }
}
