package com.aliexpress.android.aehome.page;

import aa0.z0;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import aq0.a0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.adc.module.service.IAdcService;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aehome.page.repo.HomeRepositoryImpl;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.aehome.page.repo.r a;

    @Nullable
    public final qv.d b;

    @NotNull
    public final AtomicBoolean c;

    @NotNull
    public final AtomicLong d;

    @NotNull
    public final kotlin.e e;

    @NotNull
    public String f;

    @NotNull
    public final String g;

    @NotNull
    public final Handler h;

    public interface a {
        void a(@NotNull JSONArray jSONArray, @NotNull String str);

        void b(@NotNull sw.b bVar, @Nullable JSONArray jSONArray);

        void c(@NotNull sw.b bVar);

        void onError(@NotNull String str, @Nullable String str2);
    }

    public static final class b implements com.aliexpress.android.aehome.page.repo.i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ a b;
        public final /* synthetic */ AtomicBoolean c;

        public b(a aVar, AtomicBoolean atomicBoolean) {
            this.b = aVar;
            this.c = atomicBoolean;
        }

        @Override // com.aliexpress.android.aehome.page.repo.i
        public final void a(@NotNull JSONObject jSONObject, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "107012608")) {
                iSurgeon.surgeon$dispatch("107012608", new Object[]{this, str, jSONObject});
                return;
            }
            kotlin.jvm.internal.i.f(jSONObject, AHEWrapperView.DATA);
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                String strConcat = "[UseCase] CDN stream chunk chunkId=".concat(str);
                System.out.println((Object) ("HomeFlowLog_New: " + "[UseCase] CDN stream chunk chunkId=".concat(str)));
                if (eVar.g()) {
                    eVar.a().add(strConcat);
                }
            }
            g.b(g.this, str, jSONObject, this.b, this.c);
        }

        @Override // com.aliexpress.android.aehome.page.repo.i
        public final void onError(@NotNull String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-261186592")) {
                iSurgeon.surgeon$dispatch("-261186592", new Object[]{this, str, str2});
                return;
            }
            if (vw.e.a.f()) {
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[UseCase] CDN stream error code=" + str + " msg=" + str2);
                System.out.println((Object) sb.toString());
            }
            q40.b.a.a("dataFlow", "cdnStreamError", com.facebook.m.c("code=", str, " msg=", str2));
            this.b.onError(str, str2);
        }

        @Override // com.aliexpress.android.aehome.page.repo.i
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1321057667")) {
                iSurgeon.surgeon$dispatch("1321057667", new Object[]{this});
                return;
            }
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [UseCase] CDN stream finish");
                if (eVar.g()) {
                    eVar.a().add("[UseCase] CDN stream finish");
                }
            }
            g.c(g.this, this.b, this.c);
        }
    }

    public static final class c implements com.aliexpress.android.aehome.page.repo.i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ a b;

        public c(a aVar) {
            this.b = aVar;
        }

        @Override // com.aliexpress.android.aehome.page.repo.i
        public final void a(@NotNull JSONObject jSONObject, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-718470639")) {
                iSurgeon.surgeon$dispatch("-718470639", new Object[]{this, str, jSONObject});
                return;
            }
            kotlin.jvm.internal.i.f(jSONObject, AHEWrapperView.DATA);
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                String strConcat = "[UseCase] stream chunk chunkId=".concat(str);
                System.out.println((Object) ("HomeFlowLog_New: " + "[UseCase] stream chunk chunkId=".concat(str)));
                if (eVar.g()) {
                    eVar.a().add(strConcat);
                }
            }
            g gVar = g.this;
            g.b(gVar, str, jSONObject, this.b, gVar.n());
        }

        @Override // com.aliexpress.android.aehome.page.repo.i
        public final void onError(@NotNull String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1069480687")) {
                iSurgeon.surgeon$dispatch("1069480687", new Object[]{this, str, str2});
                return;
            }
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[UseCase] stream error code=" + str + " msg=" + str2);
                System.out.println((Object) sb.toString());
            }
            q40.b.a.a("dataFlow", "firstScreenStreamError", com.facebook.m.c("code=", str, " msg=", str2));
            boolean zC = nw.b.a.c();
            a aVar = this.b;
            if (zC) {
                aVar.onError(str, str2);
                return;
            }
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [UseCase] no cache available, fallback to CDN");
                if (eVar.g()) {
                    eVar.a().add("[UseCase] no cache available, fallback to CDN");
                }
            }
            g.this.k(aVar);
        }

        @Override // com.aliexpress.android.aehome.page.repo.i
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-639707948")) {
                iSurgeon.surgeon$dispatch("-639707948", new Object[]{this});
                return;
            }
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [UseCase] stream finish");
                if (eVar.g()) {
                    eVar.a().add("[UseCase] stream finish");
                }
            }
            a aVar = this.b;
            g gVar = g.this;
            g.c(gVar, aVar, gVar.n());
        }
    }

    public static final class d implements com.aliexpress.android.aehome.page.repo.i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ a b;
        public final /* synthetic */ long c;

        public d(a aVar, long j) {
            this.b = aVar;
            this.c = j;
        }

        @Override // com.aliexpress.android.aehome.page.repo.i
        public final void a(@NotNull JSONObject jSONObject, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-610050353")) {
                iSurgeon.surgeon$dispatch("-610050353", new Object[]{this, str, jSONObject});
                return;
            }
            kotlin.jvm.internal.i.f(jSONObject, AHEWrapperView.DATA);
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                StringBuilder sb = new StringBuilder("refresh request[");
                long j = this.c;
                sb.append(j);
                sb.append("] receive chunk=");
                sb.append(str);
                sb.append(" globalCurrency=");
                sb.append(bb0.b.j().getAppCurrencyCode());
                sb.append(" responseCurrency=");
                sb.append(jSONObject.getString("currency"));
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder("HOME_CURRENCY_LOG: ");
                sb2.append("refresh request[" + j + "] receive chunk=" + str + " globalCurrency=" + bb0.b.j().getAppCurrencyCode() + " responseCurrency=" + jSONObject.getString("currency"));
                System.out.println((Object) sb2.toString());
                if (eVar.g()) {
                    eVar.a().add(string);
                }
            }
            if (eVar.f()) {
                String strConcat = "[UseCase] stream refresh chunk chunkId=".concat(str);
                System.out.println((Object) ("HomeFlowLog_New: " + "[UseCase] stream refresh chunk chunkId=".concat(str)));
                if (eVar.g()) {
                    eVar.a().add(strConcat);
                }
            }
            g gVar = g.this;
            g.b(gVar, str, jSONObject, this.b, gVar.n());
        }

        @Override // com.aliexpress.android.aehome.page.repo.i
        public final void onError(@NotNull String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "71736305")) {
                iSurgeon.surgeon$dispatch("71736305", new Object[]{this, str, str2});
                return;
            }
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                StringBuilder sb = new StringBuilder("refresh request[");
                long j = this.c;
                sb.append(j);
                sb.append("] error code=");
                sb.append(str);
                String strB = a0.b(sb, " message=", str2);
                StringBuilder sb2 = new StringBuilder("HOME_CURRENCY_LOG: ");
                sb2.append("refresh request[" + j + "] error code=" + str + " message=" + str2);
                System.out.println((Object) sb2.toString());
                if (eVar.g()) {
                    eVar.a().add(strB);
                }
            }
            if (eVar.f()) {
                StringBuilder sb3 = new StringBuilder("HomeFlowLog_New: ");
                sb3.append("[UseCase] stream refresh error code=" + str + " msg=" + str2);
                System.out.println((Object) sb3.toString());
            }
            q40.b.a.a("dataFlow", "refreshStreamError", com.facebook.m.c("code=", str, " msg=", str2));
            this.b.onError(str, str2);
        }

        @Override // com.aliexpress.android.aehome.page.repo.i
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "282139410")) {
                iSurgeon.surgeon$dispatch("282139410", new Object[]{this});
                return;
            }
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                StringBuilder sb = new StringBuilder("refresh request[");
                long j = this.c;
                sb.append(j);
                sb.append("] finish globalCurrency=");
                sb.append(bb0.b.j().getAppCurrencyCode());
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder("HOME_CURRENCY_LOG: ");
                StringBuilder sbA = androidx.concurrent.futures.a.a(j, "refresh request[", "] finish globalCurrency=");
                sbA.append(bb0.b.j().getAppCurrencyCode());
                sb2.append(sbA.toString());
                System.out.println((Object) sb2.toString());
                if (eVar.g()) {
                    eVar.a().add(string);
                }
            }
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [UseCase] stream refresh finish");
                if (eVar.g()) {
                    eVar.a().add("[UseCase] stream refresh finish");
                }
            }
            a aVar = this.b;
            g gVar = g.this;
            g.c(gVar, aVar, gVar.n());
        }
    }

    public g(ow.a aVar, HomeRepositoryImpl homeRepositoryImpl, qv.d dVar) {
        kotlin.jvm.internal.i.f(aVar, ManifestProperty.FetchType.CONFIG);
        this.a = homeRepositoryImpl;
        this.b = dVar;
        uw.c.a.a();
        uw.b.a.d();
        this.c = new AtomicBoolean(false);
        this.d = new AtomicLong(0L);
        this.e = kotlin.f.b(new kv1.a<ht.b>() { // from class: com.aliexpress.android.aehome.page.HomePageUseCase$protocolParser$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ht.b m253invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1314900912")) {
                    return (ht.b) iSurgeon.surgeon$dispatch("-1314900912", new Object[]{this});
                }
                BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
                kotlin.jvm.internal.i.e(baseInitApplication, "getContext()");
                ht.b bVar = new ht.b(baseInitApplication, new ht.b.c[0]);
                bVar.h("homepage");
                return bVar;
            }
        });
        this.f = InitSecurityBridge.BLANK_STRING;
        this.g = "ae_home_tabbar_choice";
        this.h = new Handler(Looper.getMainLooper());
    }

    public static void a(List list) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        IDMComponent data;
        JSONObject data2;
        String floorName;
        JSONObject fields;
        String floorName2;
        JSONObject fields2;
        IDMComponent data3;
        JSONObject fields3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-858055085")) {
            iSurgeon.surgeon$dispatch("-858055085", new Object[]{list});
            return;
        }
        kotlin.jvm.internal.i.f(list, "$bodyList");
        try {
            vw.e eVar = vw.e.a;
            String strC0 = o40.j.a.c0();
            if (eVar.f()) {
                System.out.println((Object) (strC0 + ": HomeSourceV4 asyncADCPreInit start"));
                if (eVar.g()) {
                    eVar.a().add("HomeSourceV4 asyncADCPreInit start");
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                lt.d dVar = (lt.d) it.next();
                String string = (dVar == null || (data3 = dVar.getData()) == null || (fields3 = data3.getFields()) == null) ? null : fields3.getString(DialogData.ActionBtn.ACTION_URL);
                if (string == null || string.length() == 0) {
                    JSONArray jSONArray = (dVar == null || (data = dVar.getData()) == null || (data2 = data.getData()) == null) ? null : data2.getJSONArray(AHEWrapperView.DATA);
                    if (jSONArray != null) {
                        for (Object obj : jSONArray) {
                            JSONObject jSONObject4 = obj instanceof JSONObject ? (JSONObject) obj : null;
                            String string2 = (jSONObject4 == null || (jSONObject3 = jSONObject4.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS)) == null) ? null : jSONObject3.getString(DialogData.ActionBtn.ACTION_URL);
                            if (string2 == null || string2.length() == 0) {
                                JSONObject jSONObject5 = obj instanceof JSONObject ? (JSONObject) obj : null;
                                String string3 = (jSONObject5 == null || (jSONObject2 = jSONObject5.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS)) == null) ? null : jSONObject2.getString("nnJumpUrl");
                                if (string3 != null && string3.length() != 0) {
                                    arrayList.add(string3);
                                }
                                JSONObject jSONObject6 = obj instanceof JSONObject ? (JSONObject) obj : null;
                                String string4 = (jSONObject6 == null || (jSONObject = jSONObject6.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS)) == null) ? null : jSONObject.getString("dealsJumpUrl");
                                if (string4 != null && string4.length() != 0) {
                                    arrayList.add(string4);
                                }
                            } else {
                                arrayList.add(string2);
                            }
                        }
                    }
                } else {
                    arrayList.add(string);
                }
                if (dVar != null && (floorName2 = dVar.getFloorName()) != null && kotlin.text.w.u(floorName2, "ae_home_new_big_sale_mixed_many_codes", false)) {
                    IDMComponent data4 = dVar.getData();
                    Object obj2 = (data4 == null || (fields2 = data4.getFields()) == null) ? null : fields2.get(AHEWrapperView.DATA);
                    if (obj2 instanceof JSONArray) {
                        for (Object obj3 : (Iterable) obj2) {
                            JSONObject jSONObject7 = obj3 instanceof JSONObject ? (JSONObject) obj3 : null;
                            Object obj4 = jSONObject7 != null ? jSONObject7.get("products") : null;
                            if (obj4 instanceof JSONArray) {
                                for (Object obj5 : (Iterable) obj4) {
                                    JSONObject jSONObject8 = obj5 instanceof JSONObject ? (JSONObject) obj5 : null;
                                    String string5 = jSONObject8 != null ? jSONObject8.getString("linkUrl") : null;
                                    if (string5 != null && string5.length() != 0) {
                                        arrayList.add(string5);
                                    }
                                }
                            }
                        }
                    }
                }
                if (dVar != null && (floorName = dVar.getFloorName()) != null && kotlin.text.w.u(floorName, "ae_home_banner", false)) {
                    IDMComponent data5 = dVar.getData();
                    Object obj6 = (data5 == null || (fields = data5.getFields()) == null) ? null : fields.get(AHEWrapperView.DATA);
                    JSONObject jSONObject9 = obj6 instanceof JSONObject ? (JSONObject) obj6 : null;
                    String string6 = jSONObject9 != null ? jSONObject9.getString("graphicalLinkUrl") : null;
                    if (string6 != null) {
                        o40.h hVar = o40.h.a;
                        String strC1 = o40.j.a.c0();
                        if (hVar.c()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(strC1);
                            sb.append(": ");
                            sb.append("HomeSourceV4 asyncADCPreInit homeNewUser end ， " + arrayList);
                            System.out.println((Object) sb.toString());
                            if (hVar.d()) {
                                hVar.a().add("HomeSourceV4 asyncADCPreInit homeNewUser end ， " + arrayList);
                            }
                        }
                        ((IAdcService) com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class)).startPreRender(string6, "homeNewUser", null);
                    }
                }
            }
            vw.e eVar2 = vw.e.a;
            String strC2 = o40.j.a.c0();
            if (eVar2.f()) {
                String str = "HomePageUseCase asyncADCPreInit home end ， " + arrayList;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strC2);
                sb2.append(": ");
                sb2.append("HomePageUseCase asyncADCPreInit home end ， " + arrayList);
                System.out.println((Object) sb2.toString());
                if (eVar2.g()) {
                    eVar2.a().add(str);
                }
            }
            ((IAdcService) com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class)).startPrefetchPages(arrayList, "home");
        } catch (Exception e) {
            o40.r rVar = o40.r.a;
            o40.r.a.u(1, "asyncADCPreInit", e.getMessage(), "common");
            vw.e eVar3 = vw.e.a;
            String strC3 = o40.j.a.c0();
            if (eVar3.f()) {
                String strA = ah1.d.a(e, new StringBuilder("HomeSourceV4 asyncADCPreInit error =  "));
                System.out.println((Object) com.aliexpress.component.photopicker.m.a(e, new StringBuilder("HomeSourceV4 asyncADCPreInit error =  "), android.taobao.windvane.extra.uc.v.b(strC3, ": ")));
                if (eVar3.g()) {
                    eVar3.a().add(strA);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:200:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:203:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:205:0x0648  */
    /* JADX WARN: Code duplicated, block: B:209:0x0663  */
    /* JADX WARN: Code duplicated, block: B:211:0x066e  */
    /* JADX WARN: Code duplicated, block: B:212:0x0671  */
    /* JADX WARN: Code duplicated, block: B:214:0x0675  */
    /* JADX WARN: Code duplicated, block: B:215:0x067a  */
    /* JADX WARN: Code duplicated, block: B:217:0x067e  */
    /* JADX WARN: Code duplicated, block: B:220:0x0689  */
    /* JADX WARN: Code duplicated, block: B:222:0x068f  */
    /* JADX WARN: Code duplicated, block: B:226:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:231:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:232:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:300:0x06bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x06af A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:200:0x05b2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:203:0x05e4, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r20v11 */
    /* JADX WARN: Type inference failed for: r20v12 */
    /* JADX WARN: Type inference failed for: r20v13 */
    /* JADX WARN: Type inference failed for: r20v14 */
    /* JADX WARN: Type inference failed for: r20v15 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r30v10 */
    /* JADX WARN: Type inference failed for: r30v13 */
    /* JADX WARN: Type inference failed for: r30v14 */
    /* JADX WARN: Type inference failed for: r30v15 */
    /* JADX WARN: Type inference failed for: r30v16 */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v4 */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r30v9, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v54, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v55, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.util.ArrayList] */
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
    public static final void b(g gVar, String str, JSONObject jSONObject, a aVar, AtomicBoolean atomicBoolean) {
        List list;
        String str2;
        ?? r31;
        ?? r21;
        Object obj;
        ?? r32;
        ?? r22;
        Throwable th;
        ?? r33;
        ?? r23;
        vw.e eVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ISurgeon iSurgeon;
        String str3;
        IAncItemModel iAncItemModel;
        zv.b bVar;
        String strS0;
        String str4;
        String str5;
        gVar.getClass();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "783129115")) {
            iSurgeon2.surgeon$dispatch("783129115", new Object[]{gVar, str, jSONObject, aVar, atomicBoolean});
            return;
        }
        boolean zEquals = str.equals("full");
        qv.b bVar2 = qv.b.a;
        q40.b bVar3 = q40.b.a;
        String str6 = "ae_home_searchbar";
        qv.d dVar = gVar.b;
        if (zEquals) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-751987932")) {
                iSurgeon3.surgeon$dispatch("-751987932", new Object[]{gVar, jSONObject, aVar});
                return;
            }
            JSONArray jSONArrayJ = gVar.j(jSONObject, false);
            lt.c cVarT = gVar.t(jSONObject);
            if (cVarT == null) {
                bVar3.a("dataFlow", "parseFullResponse", "full response ProtocolParser returned null");
                aVar.onError("parse_error", "full response parse failed");
                return;
            }
            List<lt.d> listC = cVarT.c();
            List<lt.d> list2 = listC;
            if (list2 == null || list2.isEmpty()) {
                bVar3.a("dataFlow", "parseFullResponse", "full response bodyList empty / chunk incomplete");
                aVar.onError("parse_empty", "full response empty bodyList");
                return;
            }
            sw.a aVar2 = sw.a.a;
            aVar2.b(aVar2.c(jSONObject, listC), listC);
            EmptyList emptyListA = cVarT.a();
            if (emptyListA == null) {
                emptyListA = EmptyList.INSTANCE;
            }
            qv.b.a aVarC = bVar2.c(emptyListA, listC, dVar);
            if (dVar != null) {
                dVar.a(aVarC.b(), aVarC.a());
            }
            List listI0 = y.i0(aVarC.a().values());
            List<AHETemplateItem> list3 = listI0;
            int iA = h0.a(kotlin.collections.s.m(list3));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (AHETemplateItem aHETemplateItem : list3) {
                List list4 = listI0;
                Pair pair = new Pair(aHETemplateItem.name, String.valueOf(aHETemplateItem.version));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
                listI0 = list4;
                list3 = list3;
            }
            List<AHETemplateItem> list5 = list3;
            List list6 = listI0;
            int iA2 = h0.a(kotlin.collections.s.m(list5));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 < 16 ? 16 : iA2);
            for (AHETemplateItem aHETemplateItem2 : list5) {
                String str7 = aHETemplateItem2.name;
                String str8 = aHETemplateItem2.templateUrl;
                if (str8 == null) {
                    str8 = InitSecurityBridge.BLANK_STRING;
                }
                Pair pair2 = new Pair(str7, str8);
                linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
            }
            List<lt.d> list7 = listC;
            ArrayList arrayList4 = new ArrayList();
            Iterator it = list7.iterator();
            while (it.hasNext()) {
                IAncItemModel iAncItemModelE = gVar.e((lt.d) it.next(), linkedHashMap, linkedHashMap2);
                if (iAncItemModelE != null) {
                    arrayList4.add(iAncItemModelE);
                }
            }
            vw.e eVar2 = vw.e.a;
            if (eVar2.f()) {
                String str9 = "[UseCase] full response body=" + listC.size() + " converted=" + arrayList4.size();
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[UseCase] full response body=" + listC.size() + " converted=" + arrayList4.size());
                System.out.println((Object) sb.toString());
                if (eVar2.g()) {
                    eVar2.a().add(str9);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            for (Object obj2 : arrayList4) {
                IAncItemModel iAncItemModel2 = (IAncItemModel) obj2;
                zv.b bVar4 = iAncItemModel2 instanceof zv.b ? (zv.b) iAncItemModel2 : null;
                String strS1 = bVar4 != null ? bVar4.S0() : null;
                if (strS1 == null) {
                    strS1 = InitSecurityBridge.BLANK_STRING;
                }
                if (kotlin.text.t.t(strS1, "ae_home_searchbar", false)) {
                    arrayList5.add(obj2);
                } else {
                    arrayList6.add(obj2);
                }
            }
            Pair pair3 = new Pair(arrayList5, arrayList6);
            List list8 = (List) pair3.component1();
            List list9 = (List) pair3.component2();
            ArrayList arrayList7 = new ArrayList();
            for (Object obj3 : list8) {
                if (obj3 instanceof zv.b) {
                    arrayList7.add(obj3);
                }
            }
            sw.b bVarD = gVar.d(list9, list6, arrayList7, gVar.g(listC), new vv.a(gVar.h(jSONObject)), gVar.i(listC), y.E(list7));
            if (jSONArrayJ == null || jSONArrayJ.isEmpty()) {
                jSONArrayJ = null;
            } else {
                vw.e eVar3 = vw.e.a;
                if (eVar3.f()) {
                    String str10 = "[UseCase] full response recommend extracted, size=" + jSONArrayJ.size();
                    StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                    sb2.append("[UseCase] full response recommend extracted, size=" + jSONArrayJ.size());
                    System.out.println((Object) sb2.toString());
                    if (eVar3.g()) {
                        eVar3.a().add(str10);
                    }
                }
            }
            aVar.b(bVarD, jSONArrayJ);
            gVar.f(listC);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "126742482")) {
                iSurgeon4.surgeon$dispatch("126742482", new Object[]{gVar, jSONObject});
            } else {
                kotlin.jvm.internal.i.f(jSONObject, AHEWrapperView.DATA);
                nw.d.a.e(jSONObject);
            }
            if (jSONArrayJ == null || jSONArrayJ.isEmpty()) {
                return;
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "699100940")) {
                iSurgeon5.surgeon$dispatch("699100940", new Object[]{gVar, jSONArrayJ});
                return;
            } else {
                nw.d.a.f(jSONArrayJ);
                return;
            }
        }
        if (!str.equals("1")) {
            JSONArray jSONArrayJ2 = gVar.j(jSONObject, str.equals("2"));
            if (jSONArrayJ2 == null || jSONArrayJ2.isEmpty()) {
                vw.e eVar4 = vw.e.a;
                if (eVar4.f()) {
                    String strB = android.taobao.windvane.extra.uc.i.b("[UseCase] stream chunk ", str, " no recommend floors extracted");
                    System.out.println((Object) android.taobao.windvane.jsbridge.api.d.c("[UseCase] stream chunk ", str, " no recommend floors extracted", new StringBuilder("HomeFlowLog_New: ")));
                    if (eVar4.g()) {
                        eVar4.a().add(strB);
                        return;
                    }
                    return;
                }
                return;
            }
            vw.e eVar5 = vw.e.a;
            if (eVar5.f()) {
                StringBuilder sbA = androidx.appcompat.view.a.a("[UseCase] stream chunk ", str, " → ");
                sbA.append(jSONArrayJ2.size());
                sbA.append(" recommend floors (raw JSON)");
                String string = sbA.toString();
                StringBuilder sb3 = new StringBuilder("HomeFlowLog_New: ");
                StringBuilder sbA2 = androidx.appcompat.view.a.a("[UseCase] stream chunk ", str, " → ");
                sbA2.append(jSONArrayJ2.size());
                sbA2.append(" recommend floors (raw JSON)");
                sb3.append(sbA2.toString());
                System.out.println((Object) sb3.toString());
                if (eVar5.g()) {
                    eVar5.a().add(string);
                }
            }
            aVar.a(jSONArrayJ2, str);
            if (atomicBoolean != 0) {
                atomicBoolean.set(true);
            }
            if (str.equals("2")) {
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "699100940")) {
                    iSurgeon6.surgeon$dispatch("699100940", new Object[]{gVar, jSONArrayJ2});
                    return;
                } else {
                    nw.d.a.f(jSONArrayJ2);
                    return;
                }
            }
            return;
        }
        lt.c cVarT2 = gVar.t(jSONObject);
        if (cVarT2 == null) {
            bVar3.a("dataFlow", "parseStreamChunk1", "stream chunk 1 ProtocolParser returned null");
            aVar.onError("parse_error", "stream chunk 1 parse failed");
            return;
        }
        List<lt.d> listC2 = cVarT2.c();
        List<lt.d> list10 = listC2;
        if (list10 == null || list10.isEmpty()) {
            bVar3.a("dataFlow", "parseStreamChunk1", "stream chunk 1 bodyList empty / chunk incomplete");
            aVar.onError("parse_empty", "stream chunk 1 empty bodyList");
            return;
        }
        mw.c.a.c(gVar.f, jSONObject.getString("source"), listC2);
        o40.j.a.z().put("streamChunk1Ready", Boolean.TRUE);
        sw.a aVar3 = sw.a.a;
        aVar3.b(aVar3.c(jSONObject, listC2), listC2);
        EmptyList emptyListA2 = cVarT2.a();
        if (emptyListA2 == null) {
            emptyListA2 = EmptyList.INSTANCE;
        }
        qv.b.a aVarC2 = bVar2.c(emptyListA2, listC2, dVar);
        if (dVar != null) {
            dVar.a(aVarC2.b(), aVarC2.a());
        }
        List listI1 = y.i0(aVarC2.a().values());
        List<AHETemplateItem> list11 = listI1;
        int iA3 = h0.a(kotlin.collections.s.m(list11));
        if (iA3 < 16) {
            iA3 = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iA3);
        for (AHETemplateItem aHETemplateItem3 : list11) {
            String str11 = str6;
            Pair pair4 = new Pair(aHETemplateItem3.name, String.valueOf(aHETemplateItem3.version));
            linkedHashMap3.put(pair4.getFirst(), pair4.getSecond());
            str6 = str11;
        }
        String str12 = str6;
        int iA4 = h0.a(kotlin.collections.s.m(list11));
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(iA4 < 16 ? 16 : iA4);
        for (AHETemplateItem aHETemplateItem4 : list11) {
            String str13 = aHETemplateItem4.name;
            String str14 = aHETemplateItem4.templateUrl;
            if (str14 == null) {
                str14 = InitSecurityBridge.BLANK_STRING;
            }
            Pair pair5 = new Pair(str13, str14);
            linkedHashMap4.put(pair5.getFirst(), pair5.getSecond());
        }
        atomicBoolean = listC2;
        ArrayList arrayList8 = new ArrayList();
        Iterator it2 = atomicBoolean.iterator();
        while (it2.hasNext()) {
            IAncItemModel iAncItemModelE2 = gVar.e((lt.d) it2.next(), linkedHashMap3, linkedHashMap4);
            if (iAncItemModelE2 != null) {
                arrayList8.add(iAncItemModelE2);
            }
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "1603965485")) {
            list = listI1;
            iSurgeon7.surgeon$dispatch("1603965485", new Object[]{gVar, jSONObject});
            r33 = atomicBoolean;
            r23 = arrayList8;
            str2 = "126742482";
        } else {
            list = listI1;
            try {
                Object obj4 = jSONObject.get("currency");
                String str15 = obj4 instanceof String ? (String) obj4 : null;
                ISurgeon iSurgeon8 = $surgeonFlag;
                arrayList8 = InstrumentAPI.support(iSurgeon8, "1822922154");
                try {
                    boolean zBooleanValue = arrayList8 != 0 ? ((Boolean) iSurgeon8.surgeon$dispatch("1822922154", new Object[]{gVar})).booleanValue() : bb0.a.c();
                    String appCurrencyCode = bb0.b.j().getAppCurrencyCode();
                    boolean zN = bb0.b.j().n();
                    str2 = "126742482";
                    try {
                        if (Log.isLoggable("HomeCurrencyGate", 3)) {
                            tg0.e.q().g();
                        }
                        gVar.s(str15, appCurrencyCode, zN, zBooleanValue);
                        if (zBooleanValue) {
                            vw.e eVar6 = vw.e.a;
                            if (eVar6.f()) {
                                String str16 = "skip all home currency writes by switch, responseCurrency=" + str15;
                                StringBuilder sb4 = new StringBuilder("HOME_CURRENCY_LOG: ");
                                sb4.append("skip all home currency writes by switch, responseCurrency=" + str15);
                                System.out.println((Object) sb4.toString());
                                if (eVar6.g()) {
                                    eVar6.a().add(str16);
                                }
                            }
                        } else {
                            if (Log.isLoggable("fixCurrency", 2)) {
                                if (kotlin.jvm.internal.i.a(tg0.e.q().g(), "US")) {
                                    bb0.b.j().s("USD");
                                } else if (kotlin.jvm.internal.i.a(tg0.e.q().g(), "MX")) {
                                    bb0.b.j().s("MXN");
                                } else if (kotlin.jvm.internal.i.a(tg0.e.q().g(), "FR")) {
                                    bb0.b.j().s("EUR");
                                }
                                ag0.j.f(com.aidc.immortal.a.a);
                            }
                            if (str15 != null && str15.length() != 0 && !zN) {
                                bb0.b.j().s(str15);
                                ag0.j.f(com.aidc.immortal.a.a);
                                EventCenter eventCenterB = EventCenter.b();
                                EventType eventTypeBuild = EventType.build("APP_SETTING_CHANGE", SecExceptionCode.SEC_ERROR_DYN_STORE);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("source", "event_setting_change_on_home_init");
                                kotlin.l lVar = kotlin.l.a;
                                eventCenterB.d(EventBean.build(eventTypeBuild, jSONObject2));
                            }
                        }
                        obj = Result.constructor-impl(kotlin.l.a);
                        r22 = arrayList8;
                        r32 = atomicBoolean;
                    } catch (Throwable th2) {
                        th = th2;
                        r21 = arrayList8;
                        r31 = atomicBoolean;
                        obj = Result.constructor-impl(kotlin.g.a(th));
                        r22 = r21;
                        r32 = r31;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str2 = "126742482";
                    r21 = arrayList8;
                    r31 = atomicBoolean;
                    obj = Result.constructor-impl(kotlin.g.a(th));
                    r22 = r21;
                    r32 = r31;
                    th = Result.exceptionOrNull-impl(obj);
                    r23 = r22;
                    r33 = r32;
                    if (th != null) {
                        o40.r rVar = o40.r.a;
                        o40.r.a.u(1, "updateCurrency", th.getMessage(), "common");
                        bVar3.a(bVar3.i(), bVar3.i(), "parseCurrency:" + th.getMessage());
                        r23 = r22;
                        r33 = r32;
                    }
                    eVar = vw.e.a;
                    if (eVar.f()) {
                        str5 = "[UseCase] stream chunk 1 body=" + listC2.size() + " converted=" + r23.size() + " templates=" + list.size();
                        StringBuilder sb5 = new StringBuilder("HomeFlowLog_New: ");
                        sb5.append("[UseCase] stream chunk 1 body=" + listC2.size() + " converted=" + r23.size() + " templates=" + list.size());
                        System.out.println((Object) sb5.toString());
                        if (eVar.g()) {
                            eVar.a().add(str5);
                        }
                    }
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    for (Object obj5 : r23) {
                        iAncItemModel = (IAncItemModel) obj5;
                        if (iAncItemModel instanceof zv.b) {
                            bVar = (zv.b) iAncItemModel;
                        } else {
                            bVar = null;
                        }
                        if (bVar != null) {
                            strS0 = bVar.S0();
                        } else {
                            strS0 = null;
                        }
                        if (strS0 == null) {
                            strS0 = InitSecurityBridge.BLANK_STRING;
                        }
                        str4 = str12;
                        if (kotlin.text.t.t(strS0, str4, false)) {
                            arrayList.add(obj5);
                        } else {
                            arrayList2.add(obj5);
                        }
                        str12 = str4;
                    }
                    Pair pair6 = new Pair(arrayList, arrayList2);
                    List list12 = (List) pair6.component1();
                    List list13 = (List) pair6.component2();
                    arrayList3 = new ArrayList();
                    for (Object obj6 : list12) {
                        if (obj6 instanceof zv.b) {
                            arrayList3.add(obj6);
                        }
                    }
                    aVar.c(gVar.d(list13, list, arrayList3, gVar.g(listC2), new vv.a(gVar.h(jSONObject)), gVar.i(listC2), y.E((Iterable) r33)));
                    gVar.f(listC2);
                    iSurgeon = $surgeonFlag;
                    str3 = str2;
                    if (InstrumentAPI.support(iSurgeon, str3)) {
                        iSurgeon.surgeon$dispatch(str3, new Object[]{gVar, jSONObject});
                    } else {
                        nw.d.a.e(jSONObject);
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                atomicBoolean = atomicBoolean;
                arrayList8 = arrayList8;
            }
            th = Result.exceptionOrNull-impl(obj);
            r23 = r22;
            r33 = r32;
            if (th != null) {
                o40.r rVar2 = o40.r.a;
                o40.r.a.u(1, "updateCurrency", th.getMessage(), "common");
                bVar3.a(bVar3.i(), bVar3.i(), "parseCurrency:" + th.getMessage());
                r23 = r22;
                r33 = r32;
            }
        }
        eVar = vw.e.a;
        if (eVar.f()) {
            str5 = "[UseCase] stream chunk 1 body=" + listC2.size() + " converted=" + r23.size() + " templates=" + list.size();
            StringBuilder sb6 = new StringBuilder("HomeFlowLog_New: ");
            sb6.append("[UseCase] stream chunk 1 body=" + listC2.size() + " converted=" + r23.size() + " templates=" + list.size());
            System.out.println((Object) sb6.toString());
            if (eVar.g()) {
                eVar.a().add(str5);
            }
        }
        arrayList = new ArrayList();
        arrayList2 = new ArrayList();
        while (r3.hasNext()) {
            iAncItemModel = (IAncItemModel) obj5;
            if (iAncItemModel instanceof zv.b) {
                bVar = (zv.b) iAncItemModel;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                strS0 = bVar.S0();
            } else {
                strS0 = null;
            }
            if (strS0 == null) {
                strS0 = InitSecurityBridge.BLANK_STRING;
            }
            str4 = str12;
            if (kotlin.text.t.t(strS0, str4, false)) {
                arrayList.add(obj5);
            } else {
                arrayList2.add(obj5);
            }
            str12 = str4;
        }
        Pair pair7 = new Pair(arrayList, arrayList2);
        List list14 = (List) pair7.component1();
        List list15 = (List) pair7.component2();
        arrayList3 = new ArrayList();
        while (r0.hasNext()) {
            if (obj6 instanceof zv.b) {
                arrayList3.add(obj6);
            }
        }
        aVar.c(gVar.d(list15, list, arrayList3, gVar.g(listC2), new vv.a(gVar.h(jSONObject)), gVar.i(listC2), y.E((Iterable) r33)));
        gVar.f(listC2);
        iSurgeon = $surgeonFlag;
        str3 = str2;
        if (InstrumentAPI.support(iSurgeon, str3)) {
            iSurgeon.surgeon$dispatch(str3, new Object[]{gVar, jSONObject});
        } else {
            nw.d.a.e(jSONObject);
        }
    }

    public static final void c(g gVar, a aVar, AtomicBoolean atomicBoolean) {
        gVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-496887831")) {
            iSurgeon.surgeon$dispatch("-496887831", new Object[]{gVar, aVar, atomicBoolean});
            return;
        }
        if (atomicBoolean.get()) {
            return;
        }
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [UseCase] stream finished without recommend dispatched, firing empty onRecommendResult");
            if (eVar.g()) {
                eVar.a().add("[UseCase] stream finished without recommend dispatched, firing empty onRecommendResult");
            }
        }
        q40.b.a.a("dataFlow", "chunkIncomplete", "recommend chunk missing on stream finish (chunk2 = null/empty)");
        aVar.a(new JSONArray(), "2");
    }

    public final sw.b d(List<? extends IAncItemModel> list, List<? extends AHETemplateItem> list2, List<zv.b> list3, LinkedHashMap<String, com.aliexpress.android.aehome.modules.base.a> linkedHashMap, vv.a aVar, com.aliexpress.android.home.base.vm.b bVar, List<? extends lt.d> list4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "388330243")) {
            return (sw.b) iSurgeon.surgeon$dispatch("388330243", new Object[]{this, list, list2, list3, linkedHashMap, aVar, bVar, list4});
        }
        EmptyList emptyList = EmptyList.INSTANCE;
        xv.a aVar2 = new xv.a(this.f, list, list2, emptyList);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("home.floorList", aVar2);
        linkedHashMap2.put("home.searchBar", new iw.a(2, list3));
        linkedHashMap2.put("home.appBar", aVar);
        return new sw.b(new sw.d(InitSecurityBridge.BLANK_STRING, this.f, i0.e()), emptyList, linkedHashMap, linkedHashMap2, list2, bVar, list4);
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
    public final IAncItemModel e(lt.d dVar, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        IDMComponent data;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1625115622")) {
            return (IAncItemModel) iSurgeon.surgeon$dispatch("1625115622", new Object[]{this, dVar, linkedHashMap, linkedHashMap2});
        }
        if (dVar != null && (data = dVar.getData()) != null) {
            String strB = lt.f.b(data);
            if (strB == null || strB.length() == 0) {
                vw.e eVar = vw.e.a;
                if (eVar.f()) {
                    String str = "[UseCase] convert skip: templateName empty (id=" + data.getId() + ')';
                    StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                    sb.append("[UseCase] convert skip: templateName empty (id=" + data.getId() + ')');
                    System.out.println((Object) sb.toString());
                    if (eVar.g()) {
                        eVar.a().add(str);
                    }
                }
            } else {
                String str2 = (String) linkedHashMap2.get(strB);
                if (str2 != null && str2.length() != 0) {
                    JSONObject fields = data.getFields();
                    if (fields == null) {
                        fields = new JSONObject();
                    }
                    if (this.f.length() > 0) {
                        fields.put("dataTag", this.f);
                    }
                    JSONObject jSONObject = new JSONObject();
                    JSONObject data2 = data.getData();
                    if (data2 != null) {
                        jSONObject.putAll(data2);
                    }
                    jSONObject.putAll(fields);
                    String id = data.getId();
                    if (id == null) {
                        id = strB;
                    }
                    jSONObject.put("id", id);
                    String str3 = (String) linkedHashMap.get(strB);
                    if (str3 == null) {
                        str3 = "1";
                    }
                    jSONObject.put("floor_version", str3);
                    if (!jSONObject.containsKey("cellId")) {
                        String id2 = data.getId();
                        if (id2 == null) {
                            id2 = strB;
                        }
                        jSONObject.put("cellId", id2);
                    }
                    JSONObject jSONObjectB = f.b(jSONObject, fields, AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                    String containerType = data.getContainerType();
                    if (containerType == null) {
                        containerType = IGlobalHouyiService.Constant.TYPE_AHE;
                    }
                    jSONObjectB.put("engineType", containerType);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("name", strB);
                    String str4 = (String) linkedHashMap.get(strB);
                    jSONObject2.put("version", str4 != null ? str4 : "1");
                    String str5 = (String) linkedHashMap2.get(strB);
                    if (str5 == null) {
                        str5 = InitSecurityBridge.BLANK_STRING;
                    }
                    jSONObject2.put(DialogData.ActionBtn.ACTION_URL, str5);
                    kotlin.l lVar = kotlin.l.a;
                    jSONObjectB.put(AHEWrapperView.TEMPLATE, jSONObject2);
                    jSONObjectB.put(AHEWrapperView.DATA, jSONObject);
                    zv.b bVar = new zv.b();
                    bVar.C(jSONObjectB);
                    bVar.W0(data);
                    return bVar;
                }
                vw.e eVar2 = vw.e.a;
                if (eVar2.f()) {
                    StringBuilder sbA = androidx.appcompat.view.a.a("[UseCase] convert skip native: ", strB, " (no AHE template, containerType=");
                    String containerType2 = data.getContainerType();
                    if (containerType2 == null) {
                        containerType2 = "null";
                    }
                    String strB2 = z0.b(sbA, containerType2, ')');
                    StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                    StringBuilder sbA2 = androidx.appcompat.view.a.a("[UseCase] convert skip native: ", strB, " (no AHE template, containerType=");
                    String containerType3 = data.getContainerType();
                    sbA2.append(containerType3 != null ? containerType3 : "null");
                    sbA2.append(')');
                    sb2.append(sbA2.toString());
                    System.out.println((Object) sb2.toString());
                    if (eVar2.g()) {
                        eVar2.a().add(strB2);
                        return null;
                    }
                }
            }
        }
        return null;
    }

    public final void f(List<? extends lt.d> list) {
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-669801727")) {
            iSurgeon.surgeon$dispatch("-669801727", new Object[]{this, list});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "728962543")) {
            iSurgeon2.surgeon$dispatch("728962543", new Object[]{this, list});
        } else {
            List<? extends lt.d> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                this.h.postDelayed(new com.aliexpress.adc.adapter.prerender.m(list, i), x40.d.a.k());
            }
        }
        uw.b.a.h();
    }

    public final LinkedHashMap<String, com.aliexpress.android.aehome.modules.base.a> g(List<? extends lt.d> list) {
        Object objB;
        IDMComponent data;
        IDMComponent data2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "919057792")) {
            return (LinkedHashMap) iSurgeon.surgeon$dispatch("919057792", new Object[]{this, list});
        }
        LinkedHashMap<String, com.aliexpress.android.aehome.modules.base.a> linkedHashMap = new LinkedHashMap<>();
        Iterator<T> it = list.iterator();
        while (true) {
            objB = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            lt.d dVar = (lt.d) next;
            if (dVar != null && (data2 = dVar.getData()) != null) {
                objB = lt.f.b(data2);
            }
            if (kotlin.jvm.internal.i.a(objB, "ae_home_kr_topBar")) {
                objB = next;
                break;
            }
        }
        lt.d dVar2 = (lt.d) objB;
        if (dVar2 != null && (data = dVar2.getData()) != null) {
            JSONObject jSONObject = new JSONObject();
            String strB = lt.f.b(data);
            if (strB == null) {
                strB = "ae_home_kr_topBar";
            }
            jSONObject.put("name", strB);
            JSONObject fields = data.getFields();
            if (fields == null) {
                fields = new JSONObject();
            }
            jSONObject.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, fields);
            com.aliexpress.android.aehome.modules.topBar.viewmodel.a aVar = new com.aliexpress.android.aehome.modules.topBar.viewmodel.a();
            aVar.b(jSONObject);
            linkedHashMap.put("ae_home_kr_topBar", aVar);
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                String str = "[UseCase] extractAppBarFloors topBar items=" + aVar.c().e().size();
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[UseCase] extractAppBarFloors topBar items=" + aVar.c().e().size());
                System.out.println((Object) sb.toString());
                if (eVar.g()) {
                    eVar.a().add(str);
                }
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public final Map<String, Object> h(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2013686333")) {
            return (Map) iSurgeon.surgeon$dispatch("-2013686333", new Object[]{this, jSONObject});
        }
        kotlin.jvm.internal.i.f(jSONObject, "rawResponse");
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(AHEWrapperView.DATA);
            if (jSONObject2 == null) {
                return i0.e();
            }
            JSONObject jSONObject3 = jSONObject2.getJSONObject("global");
            if (jSONObject3 == null) {
                return i0.e();
            }
            JSONObject jSONObject4 = jSONObject3.getJSONObject("extension");
            return jSONObject4 == null ? i0.e() : o(jSONObject4);
        } catch (Exception unused) {
            return i0.e();
        }
    }

    public final com.aliexpress.android.home.base.vm.b i(List<? extends lt.d> list) {
        IDMComponent data;
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671076762")) {
            return (com.aliexpress.android.home.base.vm.b) iSurgeon.surgeon$dispatch("-1671076762", new Object[]{this, list});
        }
        for (lt.d dVar : list) {
            if (dVar != null && (data = dVar.getData()) != null && (strB = lt.f.b(data)) != null) {
                String lowerCase = strB.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.i.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (kotlin.text.w.u(lowerCase, this.g, false)) {
                    return new com.aliexpress.android.home.base.vm.b(data);
                }
            }
        }
        return null;
    }

    public final JSONArray j(JSONObject jSONObject, boolean z) {
        JSONObject jSONObject2;
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1213046241")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("-1213046241", new Object[]{this, jSONObject, Boolean.valueOf(z)});
        }
        try {
            JSONObject jSONObject3 = jSONObject.getJSONObject(AHEWrapperView.DATA);
            if (jSONObject3 != null) {
                Boolean boolValueOf = z ? Boolean.valueOf(kotlin.jvm.internal.i.a(jSONObject.get("degraded"), Boolean.TRUE)) : null;
                JSONObject jSONObject4 = jSONObject3.getJSONObject(AHEWrapperView.DATA);
                if (jSONObject4 != null) {
                    jSONObject3 = jSONObject4;
                }
                JSONArray jSONArray2 = new JSONArray();
                Set setKeySet = jSONObject3.keySet();
                kotlin.jvm.internal.i.e(setKeySet, "dataObj.keys");
                Iterator it = y.i0(setKeySet).iterator();
                while (it.hasNext()) {
                    JSONObject jSONObject5 = jSONObject3.getJSONObject((String) it.next());
                    if (jSONObject5 != null) {
                        String string = jSONObject5.getString("compName");
                        if (string == null) {
                            string = InitSecurityBridge.BLANK_STRING;
                        }
                        if (kotlin.text.w.u(string, "more_to_love", false)) {
                            if (boolValueOf != null && string.equals("more_to_love_product_list")) {
                                JSONObject jSONObject6 = jSONObject5.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                                Object objI = (jSONObject6 == null || (jSONArray = jSONObject6.getJSONArray(AHEWrapperView.DATA)) == null) ? null : y.I(jSONArray);
                                JSONObject jSONObject7 = objI instanceof JSONObject ? (JSONObject) objI : null;
                                if (jSONObject7 != null && (jSONObject2 = jSONObject7.getJSONObject("pageInfo")) != null) {
                                    jSONObject2.put("degraded", boolValueOf);
                                }
                            }
                            jSONArray2.add(jSONObject5);
                        }
                    }
                }
                if (!jSONArray2.isEmpty()) {
                    return jSONArray2;
                }
            }
        } catch (Exception e) {
            if (vw.e.a.f()) {
                System.out.println((Object) com.aliexpress.component.photopicker.m.a(e, new StringBuilder("[UseCase] extractRecommendFloors error: "), new StringBuilder("HomeFlowLog_New: ")));
            }
            q40.b.a.a("dataFlow", "extractRecommendFloors", e.getMessage());
        }
        return null;
    }

    public final void k(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1013990130")) {
            iSurgeon.surgeon$dispatch("1013990130", new Object[]{this, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "callback");
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [UseCase] firstScreenCDNStreamRequest enter");
            if (eVar.g()) {
                eVar.a().add("[UseCase] firstScreenCDNStreamRequest enter");
            }
        }
        Pair<String, String> pairA = com.aliexpress.android.aehome.page.repo.s.a.a(true);
        com.aliexpress.android.aehome.page.repo.f fVarA = com.aliexpress.android.aehome.page.repo.f.a.a((String) pairA.component1(), (String) pairA.component2());
        this.f = fVarA.g();
        this.a.b(fVarA, new b(aVar, new AtomicBoolean(false)));
    }

    public final void l(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1735461463")) {
            iSurgeon.surgeon$dispatch("1735461463", new Object[]{this, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "callback");
        Pair<String, String> pairA = com.aliexpress.android.aehome.page.repo.s.a.a(true);
        com.aliexpress.android.aehome.page.repo.f fVarA = com.aliexpress.android.aehome.page.repo.f.a.a((String) pairA.component1(), (String) pairA.component2());
        this.f = fVarA.g();
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            String str = "[UseCase] send firstScreen request, streamId = " + this.f;
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[UseCase] send firstScreen request, streamId = " + this.f);
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
        this.a.a(fVarA, new c(aVar));
    }

    @NotNull
    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2001261488") ? (String) iSurgeon.surgeon$dispatch("2001261488", new Object[]{this}) : this.f;
    }

    @NotNull
    public final AtomicBoolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1867800958") ? (AtomicBoolean) iSurgeon.surgeon$dispatch("1867800958", new Object[]{this}) : this.c;
    }

    public final Map<String, Object> o(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1259628433")) {
            return (Map) iSurgeon.surgeon$dispatch("1259628433", new Object[]{this, jSONObject});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(jSONObject.size());
        for (Map.Entry entry : jSONObject.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                kotlin.jvm.internal.i.e(str, "k");
                linkedHashMap.put(str, value);
            }
        }
        return linkedHashMap;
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
    @Nullable
    public final sw.b p(@NotNull JSONObject jSONObject) {
        sw.b bVar;
        qv.d dVar = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-498874875")) {
            return (sw.b) iSurgeon.surgeon$dispatch("-498874875", new Object[]{this, jSONObject});
        }
        try {
            lt.c cVarT = t(jSONObject);
            if (cVarT != null) {
                List<lt.d> listC = cVarT.c();
                List<lt.d> list = listC;
                if (list != null && !list.isEmpty()) {
                    sw.a aVar = sw.a.a;
                    aVar.b(aVar.c(jSONObject, listC), listC);
                    EmptyList emptyListA = cVarT.a();
                    if (emptyListA == null) {
                        emptyListA = EmptyList.INSTANCE;
                    }
                    qv.b.a aVarC = qv.b.a.c(emptyListA, listC, dVar);
                    if (dVar != null) {
                        dVar.a(aVarC.b(), aVarC.a());
                    }
                    List<? extends AHETemplateItem> listI0 = y.i0(aVarC.a().values());
                    List<? extends AHETemplateItem> list2 = listI0;
                    int iA = h0.a(kotlin.collections.s.m(list2));
                    int i = 16;
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                    for (AHETemplateItem aHETemplateItem : list2) {
                        List<lt.d> list3 = listC;
                        bVar = null;
                        try {
                            Pair pair = new Pair(aHETemplateItem.name, String.valueOf(aHETemplateItem.version));
                            linkedHashMap.put(pair.getFirst(), pair.getSecond());
                            listC = list3;
                        } catch (Exception e) {
                            e = e;
                            if (vw.e.a.f()) {
                                System.out.println((Object) com.aliexpress.component.photopicker.m.a(e, new StringBuilder("[UseCase] parseCacheData error: "), new StringBuilder("HomeFlowLog_New: ")));
                            }
                            q40.b.a.a("dataFlow", "parseCacheData", e.getMessage());
                            return bVar;
                        }
                    }
                    List<lt.d> list4 = listC;
                    bVar = null;
                    List<? extends AHETemplateItem> list5 = listI0;
                    int iA2 = h0.a(kotlin.collections.s.m(list5));
                    if (iA2 >= 16) {
                        i = iA2;
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(i);
                    Iterator it = list5.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        String str = InitSecurityBridge.BLANK_STRING;
                        if (!zHasNext) {
                            break;
                        }
                        AHETemplateItem aHETemplateItem2 = (AHETemplateItem) it.next();
                        String str2 = aHETemplateItem2.name;
                        String str3 = aHETemplateItem2.templateUrl;
                        if (str3 != null) {
                            str = str3;
                        }
                        Pair pair2 = new Pair(str2, str);
                        linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
                    }
                    ArrayList<IAncItemModel> arrayList = new ArrayList();
                    Iterator<T> it2 = list4.iterator();
                    while (it2.hasNext()) {
                        IAncItemModel iAncItemModelE = e((lt.d) it2.next(), linkedHashMap, linkedHashMap2);
                        if (iAncItemModelE != null) {
                            arrayList.add(iAncItemModelE);
                        }
                    }
                    for (IAncItemModel iAncItemModel : arrayList) {
                        zv.b bVar2 = iAncItemModel instanceof zv.b ? (zv.b) iAncItemModel : null;
                        if (bVar2 != null) {
                            JSONObject jSONObjectY0 = bVar2.y0();
                            JSONObject jSONObject2 = jSONObjectY0 != null ? jSONObjectY0.getJSONObject(AHEWrapperView.DATA) : null;
                            if (jSONObject2 != null) {
                                JSONObject jSONObject3 = jSONObject2.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                                if (jSONObject3 == null) {
                                    jSONObject3 = new JSONObject();
                                }
                                jSONObject3.put("isFromCache", Boolean.TRUE);
                                jSONObject2.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject3);
                            }
                        }
                    }
                    vw.e eVar = vw.e.a;
                    if (eVar.f()) {
                        String str4 = "[UseCase] parseCacheData body=" + list4.size() + " converted=" + arrayList.size();
                        StringBuilder sb = new StringBuilder();
                        sb.append("HomeFlowLog_New");
                        sb.append(": ");
                        sb.append("[UseCase] parseCacheData body=" + list4.size() + " converted=" + arrayList.size());
                        System.out.println((Object) sb.toString());
                        if (eVar.g()) {
                            eVar.a().add(str4);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : arrayList) {
                        IAncItemModel iAncItemModel2 = (IAncItemModel) obj;
                        zv.b bVar3 = iAncItemModel2 instanceof zv.b ? (zv.b) iAncItemModel2 : null;
                        String strS0 = bVar3 != null ? bVar3.S0() : null;
                        if (strS0 == null) {
                            strS0 = InitSecurityBridge.BLANK_STRING;
                        }
                        if (kotlin.text.t.t(strS0, "ae_home_searchbar", false)) {
                            arrayList2.add(obj);
                        } else {
                            arrayList3.add(obj);
                        }
                    }
                    Pair pair3 = new Pair(arrayList2, arrayList3);
                    List list6 = (List) pair3.component1();
                    List<? extends IAncItemModel> list7 = (List) pair3.component2();
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj2 : list6) {
                        if (obj2 instanceof zv.b) {
                            arrayList4.add(obj2);
                        }
                    }
                    return d(list7, listI0, arrayList4, g(list4), new vv.a(h(jSONObject)), i(list4), EmptyList.INSTANCE);
                }
            }
            return null;
        } catch (Exception e2) {
            e = e2;
            bVar = null;
        }
    }

    public final void q(@Nullable String str, @Nullable String str2, @NotNull j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-736218265")) {
            iSurgeon.surgeon$dispatch("-736218265", new Object[]{this, str, str2, jVar});
            return;
        }
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            StringBuilder sb = new StringBuilder("[UseCase] recommendSubTabRequest tpp=");
            sb.append(str != null);
            sb.append(" catNav=");
            sb.append(str2 != null);
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
            StringBuilder sb3 = new StringBuilder("[UseCase] recommendSubTabRequest tpp=");
            sb3.append(str != null);
            sb3.append(" catNav=");
            System.out.println((Object) a8.a.b(sb3, str2 != null, sb2));
            if (eVar.g()) {
                eVar.a().add(string);
            }
        }
        this.a.c(com.aliexpress.android.aehome.page.repo.f.i.b(str, str2), jVar);
    }

    public final void r(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "820755544")) {
            iSurgeon.surgeon$dispatch("820755544", new Object[]{this, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "callback");
        long jIncrementAndGet = this.d.incrementAndGet();
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            StringBuilder sbA = androidx.concurrent.futures.a.a(jIncrementAndGet, "refresh request[", "] enter country=");
            sbA.append(tg0.e.q().g());
            sbA.append(" currency=");
            sbA.append(bb0.b.j().getAppCurrencyCode());
            sbA.append(" thread=");
            sbA.append(Thread.currentThread().getName());
            String string = sbA.toString();
            StringBuilder sb = new StringBuilder("HOME_CURRENCY_LOG: ");
            StringBuilder sbA2 = androidx.concurrent.futures.a.a(jIncrementAndGet, "refresh request[", "] enter country=");
            sbA2.append(tg0.e.q().g());
            sbA2.append(" currency=");
            sbA2.append(bb0.b.j().getAppCurrencyCode());
            sbA2.append(" thread=");
            sbA2.append(Thread.currentThread().getName());
            sb.append(sbA2.toString());
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(string);
            }
        }
        Pair<String, String> pairA = com.aliexpress.android.aehome.page.repo.s.a.a(false);
        String str = (String) pairA.component1();
        String str2 = (String) pairA.component2();
        com.aliexpress.android.aehome.page.repo.f fVarC = com.aliexpress.android.aehome.page.repo.f.a.c(str, str2);
        this.f = fVarC.g();
        if (eVar.f()) {
            StringBuilder sbA3 = androidx.concurrent.futures.a.a(jIncrementAndGet, "refresh request[", "] frozen streamId=");
            sbA3.append(fVarC.g());
            sbA3.append(" country=");
            sbA3.append(tg0.e.q().g());
            sbA3.append(" currency=");
            sbA3.append(bb0.b.j().getAppCurrencyCode());
            sbA3.append(" tpp=");
            String strA = b.b.a(str, " catNav=", str2, sbA3);
            StringBuilder sb2 = new StringBuilder("HOME_CURRENCY_LOG: ");
            StringBuilder sbA4 = androidx.concurrent.futures.a.a(jIncrementAndGet, "refresh request[", "] frozen streamId=");
            sbA4.append(fVarC.g());
            sbA4.append(" country=");
            sbA4.append(tg0.e.q().g());
            sbA4.append(" currency=");
            sbA4.append(bb0.b.j().getAppCurrencyCode());
            sbA4.append(" tpp=");
            sbA4.append(str);
            sbA4.append(" catNav=");
            sbA4.append(str2);
            sb2.append(sbA4.toString());
            System.out.println((Object) sb2.toString());
            if (eVar.g()) {
                eVar.a().add(strA);
            }
        }
        this.a.a(fVarC, new d(aVar, jIncrementAndGet));
    }

    public final void s(String str, String str2, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "450782657")) {
            iSurgeon.surgeon$dispatch("450782657", new Object[]{this, str, str2, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        try {
            HashMap map = new HashMap();
            String str3 = InitSecurityBridge.BLANK_STRING;
            if (str2 == null) {
                str2 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("local_currency", str2);
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            map.put("server_currency", str);
            String strG = tg0.e.q().g();
            if (strG != null) {
                str3 = strG;
            }
            map.put("country", str3);
            map.put("user_set", z ? "1" : "0");
            map.put("blocked", z2 ? "1" : "0");
            ke.i.u("home_currency_diff", map);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final lt.c t(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1516857730")) {
            return (lt.c) iSurgeon.surgeon$dispatch("1516857730", new Object[]{this, jSONObject});
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ISurgeon iSurgeon2 = $surgeonFlag;
            lt.c cVarF = (InstrumentAPI.support(iSurgeon2, "417587738") ? (ht.b) iSurgeon2.surgeon$dispatch("417587738", new Object[]{this}) : (ht.b) this.e.getValue()).f(jSONObject);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                StringBuilder sb = new StringBuilder("[UseCase] tryParse cost=");
                sb.append(jCurrentTimeMillis2);
                sb.append("ms body=");
                List<lt.d> listC = cVarF.c();
                sb.append(listC != null ? listC.size() : 0);
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                StringBuilder sb3 = new StringBuilder("[UseCase] tryParse cost=");
                sb3.append(jCurrentTimeMillis2);
                sb3.append("ms body=");
                List<lt.d> listC2 = cVarF.c();
                sb3.append(listC2 != null ? listC2.size() : 0);
                sb2.append(sb3.toString());
                System.out.println((Object) sb2.toString());
                if (eVar.g()) {
                    eVar.a().add(string);
                }
            }
            return cVarF;
        } catch (Exception e) {
            if (vw.e.a.f()) {
                System.out.println((Object) com.aliexpress.component.photopicker.m.a(e, new StringBuilder("[UseCase] tryParse threw: "), new StringBuilder("HomeFlowLog_New: ")));
            }
            q40.b.a.a("dataFlow", "tryParse", e.getMessage());
            return null;
        }
    }
}
