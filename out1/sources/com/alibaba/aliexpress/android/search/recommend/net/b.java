package com.alibaba.aliexpress.android.search.recommend.net;

import android.text.TextUtils;
import android.util.Log;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.android.hybridengine.x0;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.compliance.RcmdBottomComplianceBean;
import com.alibaba.aliexpress.android.search.core.header.ahe.AHEModsBean;
import com.alibaba.aliexpress.android.search.core.jarvis.JarvisManager;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.aliexpress.android.search.core.net.bean.error.ResultError;
import com.alibaba.aliexpress.android.search.core.skeleton.SearchSkeletonDelegate;
import com.alibaba.aliexpress.android.search.core.utils.service.ISearchServiceV3;
import com.alibaba.aliexpress.android.search.recommend.core.RecommendDAICacheHelper;
import com.alibaba.aliexpress.android.search.util.utils.SearchDebugUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vm.n;
import com.aliexpress.service.utils.x;
import ia.c;
import ia.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import ke.f;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import kotlin.text.s;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nRcmdResultParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RcmdResultParser.kt\ncom/alibaba/aliexpress/android/search/recommend/net/RcmdResultParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,732:1\n1855#2,2:733\n1864#2,3:740\n23#3,5:735\n*S KotlinDebug\n*F\n+ 1 RcmdResultParser.kt\ncom/alibaba/aliexpress/android/search/recommend/net/RcmdResultParser\n*L\n314#1:733,2\n674#1:740,3\n545#1:735,5\n*E\n"})
public final class b extends ga.a<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Object f7502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f7503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final r8.a f7504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final c f7505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final l8.a f7506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7507i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f7508j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull mb.b bVar, @Nullable f fVar, @Nullable String str, @Nullable r8.a aVar, @Nullable c cVar, @NotNull l8.a aVar2) {
        super(bVar);
        i.f(aVar2, "searchAdapter");
        this.f7502d = fVar;
        this.f7503e = str;
        this.f7504f = aVar;
        this.f7505g = cVar;
        this.f7506h = aVar2;
        this.f7507i = true;
        this.f7508j = 13;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, ke.e] */
    @Override // ga.a
    public final void a(@NotNull Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1101795420")) {
            iSurgeon.surgeon$dispatch("1101795420", new Object[]{this, exc});
            return;
        }
        super.a(exc);
        ?? r6 = this.f7502d;
        sb.a.C0186a.b(30001, 2, r6 != 0 ? r6.getPage() : null, String.valueOf(exc.getMessage()), i0.g(new Pair[]{new Pair("message", String.valueOf(exc.getMessage())), new Pair("scenario", this.f7503e)}));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, ke.e] */
    @Override // ga.a
    public final w9.b e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "604039732")) {
            return (d) iSurgeon.surgeon$dispatch("604039732", new Object[]{this});
        }
        d dVar = new d();
        ?? r1 = this.f7502d;
        dVar.setPageName(r1 != 0 ? r1.getPage() : null);
        dVar.setDataSource(this.f7505g);
        return dVar;
    }

    /* JADX WARN: Code duplicated, block: B:225:0x045c  */
    /* JADX WARN: Code duplicated, block: B:254:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:256:0x0513  */
    /* JADX WARN: Code duplicated, block: B:257:0x052d  */
    /* JADX WARN: Code duplicated, block: B:265:0x0558 A[Catch: Exception -> 0x0562, TRY_LEAVE, TryCatch #6 {Exception -> 0x0562, blocks: (B:263:0x0552, B:265:0x0558), top: B:558:0x0552 }] */
    /* JADX WARN: Code duplicated, block: B:269:0x0565  */
    /* JADX WARN: Code duplicated, block: B:275:0x0579  */
    /* JADX WARN: Code duplicated, block: B:290:0x05b1 A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:296:0x05c6 A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:299:0x05d1 A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x05d5 A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:302:0x05e9 A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:305:0x05f7 A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:308:0x0600 A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:310:0x0608 A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:311:0x060d  */
    /* JADX WARN: Code duplicated, block: B:314:0x0616 A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:315:0x061b  */
    /* JADX WARN: Code duplicated, block: B:318:0x0622 A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:327:0x063d A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:328:0x0642  */
    /* JADX WARN: Code duplicated, block: B:330:0x0645 A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:332:0x064c  */
    /* JADX WARN: Code duplicated, block: B:335:0x0652 A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:340:0x065f A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:342:0x0663 A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:343:0x0666  */
    /* JADX WARN: Code duplicated, block: B:346:0x066b A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:348:0x0671 A[Catch: Exception -> 0x05bb, LOOP:2: B:348:0x0671->B:350:0x0676, LOOP_START, PHI: r13
      0x0671: PHI (r13v20 int) = (r13v19 int), (r13v21 int) binds: [B:347:0x066f, B:350:0x0676] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:350:0x0676 A[Catch: Exception -> 0x05bb, LOOP:2: B:348:0x0671->B:350:0x0676, LOOP_END, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:353:0x067f A[Catch: Exception -> 0x05bb, LOOP:3: B:353:0x067f->B:355:0x0684, LOOP_START, PHI: r4
      0x067f: PHI (r4v47 int) = (r4v46 int), (r4v48 int) binds: [B:352:0x067d, B:355:0x0684] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:355:0x0684 A[Catch: Exception -> 0x05bb, LOOP:3: B:353:0x067f->B:355:0x0684, LOOP_END, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:357:0x068d A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:360:0x06a2 A[Catch: Exception -> 0x05bb, TryCatch #1 {Exception -> 0x05bb, blocks: (B:288:0x05a9, B:290:0x05b1, B:292:0x05b8, B:294:0x05be, B:296:0x05c6, B:298:0x05cc, B:303:0x05ef, B:305:0x05f7, B:308:0x0600, B:310:0x0608, B:312:0x060e, B:314:0x0616, B:316:0x061c, B:318:0x0622, B:320:0x0628, B:322:0x062d, B:325:0x0635, B:327:0x063d, B:330:0x0645, B:333:0x064e, B:335:0x0652, B:338:0x0659, B:340:0x065f, B:342:0x0663, B:344:0x0667, B:346:0x066b, B:348:0x0671, B:350:0x0676, B:351:0x0679, B:353:0x067f, B:355:0x0684, B:356:0x0687, B:358:0x069a, B:360:0x06a2, B:362:0x06a8, B:357:0x068d, B:299:0x05d1, B:301:0x05d5, B:302:0x05e9), top: B:549:0x05a9 }] */
    /* JADX WARN: Code duplicated, block: B:364:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:367:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:368:0x06da  */
    /* JADX WARN: Code duplicated, block: B:371:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:377:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:391:0x074e  */
    /* JADX WARN: Code duplicated, block: B:393:0x0757 A[Catch: Exception -> 0x07ba, TRY_LEAVE, TryCatch #2 {Exception -> 0x07ba, blocks: (B:389:0x0748, B:393:0x0757), top: B:550:0x0748 }] */
    /* JADX WARN: Code duplicated, block: B:395:0x0768  */
    /* JADX WARN: Code duplicated, block: B:398:0x0773 A[Catch: Exception -> 0x07b5, TryCatch #5 {Exception -> 0x07b5, blocks: (B:396:0x076d, B:398:0x0773, B:400:0x0779, B:402:0x077f), top: B:556:0x076d }] */
    /* JADX WARN: Code duplicated, block: B:418:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:426:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:429:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:434:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:435:0x0809  */
    /* JADX WARN: Code duplicated, block: B:437:0x0811  */
    /* JADX WARN: Code duplicated, block: B:440:0x081f  */
    /* JADX WARN: Code duplicated, block: B:477:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:480:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:481:0x08ed A[Catch: Exception -> 0x08fa, TryCatch #3 {Exception -> 0x08fa, blocks: (B:478:0x08e4, B:482:0x08f6, B:481:0x08ed), top: B:552:0x08e4 }] */
    /* JADX WARN: Code duplicated, block: B:550:0x0748 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:552:0x08e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:569:0x07ce A[EDGE_INSN: B:569:0x07ce->B:423:0x07ce BREAK  A[LOOP:1: B:387:0x0744->B:422:0x07c4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:570:0x0679 A[EDGE_INSN: B:570:0x0679->B:351:0x0679 BREAK  A[LOOP:2: B:348:0x0671->B:350:0x0676], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:571:0x0687 A[EDGE_INSN: B:571:0x0687->B:356:0x0687 BREAK  A[LOOP:3: B:353:0x067f->B:355:0x0684], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, ke.e, ke.f] */
    @Override // ga.a
    public final w9.b i(JSONObject jSONObject) {
        char c10;
        b bVar;
        c cVar;
        String str;
        String str2;
        JSONObject jSONObject2;
        Boolean boolValueOf;
        JSONObject jSONObject3;
        boolean z10;
        String str3;
        String str4;
        ISurgeon iSurgeon;
        JSONObject jSONObject4;
        JSONArray jSONArray;
        d dVarD;
        ConcurrentHashMap<String, AHETemplateItem> concurrentHashMap;
        ArrayList arrayList;
        int size;
        int i10;
        l8.a aVar;
        d dVarD2;
        x0 x0VarC;
        String str5;
        JSONArray jSONArray2;
        String str6;
        JSONObject jSONObject5;
        String string;
        ISurgeon iSurgeon2;
        JSONObject jSONObject6;
        String string2;
        String string3;
        String string4;
        String string5;
        d dVarD3;
        HashMap<String, String> mapF;
        d dVarD4;
        HashMap<String, String> mapF2;
        d dVarD5;
        HashMap<String, String> mapF3;
        d dVarD6;
        HashMap<String, String> mapF4;
        d dVarD7;
        HashMap<String, String> mapB;
        ISurgeon iSurgeon3;
        d dVarD8;
        JSONObject jSONObject7;
        ISurgeon iSurgeon4;
        int i11;
        d dVarD9;
        d dVarD10;
        d dVarD11;
        d dVarD12;
        List<w9.a> cells;
        d dVarD13;
        int cellsCount;
        List<w9.a> list;
        d dVarB;
        CopyOnWriteArrayList<n> cellsAllData;
        int size2;
        int i12;
        int iQ;
        d dVarD14;
        CopyOnWriteArrayList<n> cellsAllData2;
        int i13;
        int i14;
        int i15;
        int i16;
        String string6;
        String string7;
        int iIntValue;
        JSONArray jSONArray3;
        Integer numH;
        int i17;
        String string8;
        Integer numH2;
        d dVarD15;
        d dVarD16;
        Integer integer;
        ResultError resultError;
        ResultError resultError2;
        JSONObject extraError;
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "2020748319")) {
            return (d) iSurgeon5.surgeon$dispatch("2020748319", new Object[]{this, jSONObject});
        }
        k();
        ?? r10 = this.f7502d;
        String str7 = this.f7503e;
        if (jSONObject == null || jSONObject.size() == 0) {
            sb.a.C0186a.b(10000, 2, r10 != 0 ? r10.getPage() : null, "originData is null", i0.g(new Pair[]{new Pair("scenario", str7)}));
        }
        boolean zG = g(jSONObject);
        if (zG) {
            String page = r10 != 0 ? r10.getPage() : null;
            StringBuilder sb2 = new StringBuilder("code = ");
            d dVarD17 = d();
            if (dVarD17 == null || (resultError2 = dVarD17.getResultError()) == null || (extraError = resultError2.getExtraError()) == null) {
                c10 = 3;
                integer = null;
            } else {
                c10 = 3;
                integer = extraError.getInteger("netCode");
            }
            sb2.append(integer == null ? 3 : integer.intValue());
            sb2.append(" , msg = ");
            d dVarD18 = d();
            sb2.append((dVarD18 == null || (resultError = dVarD18.getResultError()) == null) ? null : resultError.getErrorMsg());
            sb.a.C0186a.b(10000, 2, page, sb2.toString(), i0.g(new Pair[]{new Pair("scenario", str7)}));
        } else {
            c10 = 3;
        }
        if (jSONObject != null) {
            d dVarD19 = d();
            if (dVarD19 != null) {
                dVarD19.setPageName(r10 != 0 ? r10.getPage() : null);
            }
            d dVarD20 = d();
            if (dVarD20 != null) {
                dVarD20.setBizType(str7);
            }
            d dVarD21 = d();
            if (dVarD21 != 0) {
                dVarD21.u(r10);
            }
            d dVarD22 = d();
            if (dVarD22 != null) {
                dVarD22.q(JarvisManager.b.a(str7));
            }
            d dVarD23 = d();
            if (dVarD23 != null) {
                dVarD23.v(this.f7504f);
            }
            d dVarD24 = d();
            if (dVarD24 != null) {
                dVarD24.setLastResult(b());
            }
            Boolean bool = jSONObject.getBoolean("isNew");
            Boolean bool2 = jSONObject.getBoolean("isCache");
            if (bool != null && (dVarD16 = d()) != null) {
                dVarD16.t(bool.booleanValue());
            }
            if (bool2 != null && (dVarD15 = d()) != null) {
                dVarD15.m(bool2.booleanValue());
            }
            String string9 = (jSONObject.getJSONObject("body") != null ? jSONObject.getJSONObject("body") : jSONObject).getString("tpp_trace");
            if (string9 == null) {
                string9 = CodeInputView.EMPTY_TEXT;
            }
            JSONObject jSONObject8 = jSONObject.getJSONObject("body");
            char c11 = 1;
            JSONArray jSONArray4 = jSONObject8 != null ? jSONObject8.getJSONArray("result") : null;
            if (jSONArray4 == null) {
                jSONArray4 = jSONObject.getJSONArray("result");
            }
            c cVar2 = this.f7505g;
            if (jSONArray4 == null || jSONArray4.size() <= 0 || jSONArray4.getJSONObject(0) == null) {
                String page2 = r10 != 0 ? r10.getPage() : null;
                StringBuilder sb3 = new StringBuilder("resultArray is null, page = ");
                sb3.append(cVar2 != null ? Integer.valueOf(cVar2.j()) : null);
                sb.a.C0186a.b(10000, 2, page2, sb3.toString(), i0.g(new Pair[]{new Pair("scenario", str7), new Pair("traceId", string9)}));
                d dVarD25 = d();
                if (dVarD25 != null) {
                    dVarD25.setResultError(new ResultError(0, CodeInputView.EMPTY_TEXT));
                }
                return d();
            }
            JSONObject jSONObject9 = jSONArray4.getJSONObject(0);
            if (jSONObject9 == null || jSONObject9.isEmpty()) {
                String page3 = r10 != 0 ? r10.getPage() : null;
                StringBuilder sb4 = new StringBuilder("resultDataObject is null, page = ");
                sb4.append(cVar2 != null ? Integer.valueOf(cVar2.j()) : null);
                cVar = cVar2;
                sb.a.C0186a.b(10000, 2, page3, sb4.toString(), i0.g(new Pair[]{new Pair("scenario", str7), new Pair("traceId", string9)}));
                d dVarD26 = d();
                if (dVarD26 != null) {
                    dVarD26.setResultError(new ResultError(0, CodeInputView.EMPTY_TEXT));
                }
            } else {
                cVar = cVar2;
            }
            c().e(d(), jSONObject9);
            d dVarD27 = d();
            if (dVarD27 != null) {
                dVarD27.setSuccess(jSONObject9 != null ? !jSONObject9.isEmpty() : false);
            }
            d dVarD28 = d();
            if (dVarD28 != null) {
                dVarD28.w(string9);
            }
            JSONObject jSONObject10 = jSONObject9.getJSONObject("mods");
            if (jSONObject10 == null && !zG) {
                sb.a.C0186a.b(10002, 10, r10 != 0 ? r10.getPage() : null, null, i0.g(new Pair[]{new Pair("traceId", string9), new Pair("scenario", str7)}));
            }
            JSONObject jSONObject11 = jSONObject9.getJSONObject("pageInfo");
            if (jSONObject11 == null && !zG) {
                sb.a.C0186a.b(10004, 10, r10 != 0 ? r10.getPage() : null, null, i0.g(new Pair[]{new Pair("traceId", string9), new Pair("scenario", str7)}));
            }
            d dVarD29 = d();
            if (dVarD29 != null) {
                dVarD29.setSuccess(jSONObject10 != null ? !jSONObject10.isEmpty() : false);
            }
            d dVarD30 = d();
            if (dVarD30 != null) {
                dVarD30.setPage((jSONObject11 == null || (string8 = jSONObject11.getString("page")) == null || (numH2 = s.h(string8)) == null) ? 1 : numH2.intValue());
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-293923299")) {
                str = "page";
                str2 = CodeInputView.EMPTY_TEXT;
                Object[] objArr = new Object[4];
                objArr[0] = this;
                objArr[1] = jSONObject10;
                objArr[2] = jSONObject11;
                objArr[c10] = jSONObject9;
                iSurgeon6.surgeon$dispatch("-293923299", objArr);
            } else {
                str = "page";
                str2 = CodeInputView.EMPTY_TEXT;
                JSONObject jSONObject12 = jSONObject9.getJSONObject("layoutInfo");
                if (jSONObject12 != null) {
                    Iterator<Map.Entry<String, Object>> it = jSONObject12.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<String, Object> next = it.next();
                        String key = next.getKey();
                        Object value = next.getValue();
                        if ((value instanceof JSONArray) && ((JSONArray) value).size() > 0) {
                            for (Iterator it2 = ((Iterable) value).iterator(); it2.hasNext(); it2 = it2) {
                                Object next2 = it2.next();
                                Iterator<Map.Entry<String, Object>> it3 = it;
                                if (next2 instanceof String) {
                                    JSONObject jSONObject13 = jSONObject10 != null ? jSONObject10.getJSONObject((String) next2) : null;
                                    ISurgeon iSurgeon7 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon7, "-305644483")) {
                                        Object[] objArr2 = new Object[3];
                                        objArr2[0] = this;
                                        objArr2[c11] = jSONObject13;
                                        objArr2[2] = jSONObject11;
                                        iSurgeon7.surgeon$dispatch("-305644483", objArr2);
                                    } else if (jSONObject13 != null) {
                                        d dVarD31 = d();
                                        String string10 = (dVarD31 == null || !dVarD31.j()) ? jSONObject13.getString("tItemType") : jSONObject13.getString(AHEListBean.ORIGIN_ITEM_TYPE);
                                        if (string10 != null && t.t(string10, "ahe_", false)) {
                                            jSONObject13.put(AHEListBean.ORIGIN_ITEM_TYPE, (Object) string10);
                                            jSONObject13.put("tItemType", AHEModsBean.TYPE_NAME);
                                            jSONObject13.put("pageInfo", (Object) jSONObject11);
                                        }
                                    }
                                    ga.b bVarC = c();
                                    d dVarD32 = d();
                                    i.e(key, "layoutKey");
                                    bVarC.f(dVarD32, key, jSONObject13, jSONObject9);
                                }
                                c11 = 1;
                                it = it3;
                            }
                        }
                        c11 = 1;
                    }
                }
            }
            ISurgeon iSurgeon8 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon8, "-1210227614")) {
                iSurgeon8.surgeon$dispatch("-1210227614", new Object[]{this, jSONObject10, jSONObject11, jSONObject, Boolean.valueOf(zG)});
            } else {
                if (jSONObject10 != null) {
                    ISurgeon iSurgeon9 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon9, "-1243300857")) {
                        jSONObject2 = jSONObject9;
                        iSurgeon9.surgeon$dispatch("-1243300857", new Object[]{this, jSONObject11});
                    } else {
                        jSONObject2 = jSONObject9;
                        d dVarD33 = d();
                        if (dVarD33 != null) {
                            if (jSONObject11 == null || (jSONObject3 = jSONObject11.getJSONObject("antiAddiction")) == null) {
                                boolValueOf = null;
                            } else {
                                if (i.a(jSONObject3.getString("anti_addiction"), "true")) {
                                    int iJ = (cVar != null ? cVar.j() : 0) + 1;
                                    Integer integer2 = jSONObject3.getInteger("addiction_start_page");
                                    if (integer2 != null && iJ == integer2.intValue()) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                } else {
                                    z10 = false;
                                }
                                boolValueOf = Boolean.valueOf(z10);
                            }
                            dVarD33.s(boolValueOf);
                        }
                    }
                    JSONArray jSONArray5 = jSONObject10.getJSONArray("listItems");
                    if (zG == 0 && (jSONArray5 == null || jSONArray5.isEmpty())) {
                        String page4 = r10 != 0 ? r10.getPage() : null;
                        d dVarD34 = d();
                        sb.a.C0186a.b(10005, 10, page4, null, i0.g(new Pair[]{new Pair("traceId", dVarD34 != null ? dVarD34.i() : null), new Pair("scenario", str7)}));
                    } else {
                        int size3 = jSONArray5.size();
                        int i18 = 0;
                        while (i18 < size3) {
                            JSONObject jSONObject14 = jSONArray5.getJSONObject(i18);
                            JSONArray jSONArray6 = jSONArray5;
                            String string11 = jSONObject14.getString("tItemType");
                            int i19 = size3;
                            if (string11 != null && t.t(string11, "ahe_", false)) {
                                jSONObject14.put("tItemType", AHEListBean.TYPE_NAME);
                                jSONObject14.put(AHEListBean.ORIGIN_ITEM_TYPE, string11);
                                jSONObject14.put("templateName", string11);
                                if (jSONObject11 != null) {
                                    jSONObject14.put("pageInfo", jSONObject11);
                                }
                            }
                            c().c(jSONObject14, jSONObject, d());
                            i18++;
                            jSONArray5 = jSONArray6;
                            size3 = i19;
                        }
                    }
                }
                if (i.a(jSONObject.getString(RecommendDAICacheHelper.FROM_DAI_REQUEST), "true")) {
                    bVar = this;
                    str3 = "ahe_";
                } else {
                    bVar = this;
                    int i20 = bVar.f7508j;
                    iSurgeon4 = $surgeonFlag;
                    i11 = i20;
                    if (InstrumentAPI.support(iSurgeon4, "164006905")) {
                        str3 = "ahe_";
                        iSurgeon4.surgeon$dispatch("164006905", new Object[]{bVar, jSONObject10, jSONObject11, jSONObject});
                    } else {
                        str3 = "ahe_";
                        if (ka.c.f14400a.i(str7) && jSONObject11 != null) {
                            try {
                                JSONObject bottomComplianceParams = ((ISearchServiceV3) com.alibaba.droid.ripper.c.getServiceInstance(ISearchServiceV3.class)).getBottomComplianceParams();
                                i.e(bottomComplianceParams, "getServiceInstance(\n    …tBottomComplianceParams()");
                                string6 = bottomComplianceParams.getString("appearAfterRequestCount");
                                try {
                                    if (!TextUtils.isEmpty(string6)) {
                                        i.e(string6, "appearAfterRequestCount");
                                        i17 = Integer.parseInt(string6);
                                        if (i17 >= 1) {
                                            i11 = i17;
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                                string7 = jSONObject11.getString(str);
                                if (string7 != null || (numH = s.h(string7)) == null) {
                                    iIntValue = 1;
                                } else {
                                    iIntValue = numH.intValue();
                                }
                                String string12 = jSONObject11.getString("finished");
                                if ((iIntValue > 0 || iIntValue % i11 != 0) && !TextUtils.equals(string12, "true")) {
                                    try {
                                        dVarD9 = bVar.d();
                                        if (dVarD9 != null && dVarD9.l()) {
                                            bVar.f7507i = true;
                                        }
                                        dVarD10 = bVar.d();
                                        if (dVarD10 == null && !dVarD10.hasMore()) {
                                            bVar.n("finished", jSONObject, null);
                                        } else if (bVar.f7507i) {
                                            bVar.f7507i = false;
                                            bVar.m(bVar.d());
                                            bVar.w(str2, jSONObject, null);
                                        } else {
                                            bVar.w(str2, jSONObject, null);
                                        }
                                        dVarD11 = bVar.d();
                                        if (dVarD11 != null || !dVarD11.l()) {
                                            dVarD12 = bVar.d();
                                            if (dVarD12 != null) {
                                                cells = dVarD12.getCells();
                                            } else {
                                                cells = null;
                                            }
                                            dVarD13 = bVar.d();
                                            if (dVarD13 != null) {
                                                cellsCount = dVarD13.getCellsCount();
                                            } else {
                                                cellsCount = 0;
                                            }
                                            if (bVar.d() != null && bVar.b() != null && (list = cells) != null && !list.isEmpty()) {
                                                dVarB = bVar.b();
                                                if (dVarB != null) {
                                                    cellsAllData = dVarB.getCellsAllData();
                                                } else {
                                                    cellsAllData = null;
                                                }
                                                if (cellsAllData != null) {
                                                    size2 = cellsAllData.size();
                                                } else {
                                                    size2 = 0;
                                                }
                                                i12 = size2 - 1;
                                                if (cellsAllData != null && !cellsAllData.isEmpty()) {
                                                    iQ = bVar.q();
                                                    if (iQ >= 0) {
                                                        if (iQ + cellsCount > i12) {
                                                            i13 = i12 - iQ;
                                                        } else {
                                                            i13 = cellsCount;
                                                        }
                                                        i14 = iQ + i13;
                                                        if (iQ < i12) {
                                                            i15 = i14 - 1;
                                                            if (iQ <= i15) {
                                                                while (true) {
                                                                    cellsAllData.remove(i15);
                                                                    if (i15 == iQ) {
                                                                        break;
                                                                    }
                                                                    i15--;
                                                                }
                                                            }
                                                            i16 = cellsCount - 1;
                                                            if (i13 <= i16) {
                                                                while (true) {
                                                                    cells.remove(i16);
                                                                    if (i16 == i13) {
                                                                        break;
                                                                    }
                                                                    i16--;
                                                                }
                                                            }
                                                            cellsAllData.addAll(iQ, cells);
                                                        }
                                                    } else {
                                                        cellsAllData.addAll(cellsAllData.size() - 1, cells);
                                                    }
                                                    dVarD14 = bVar.d();
                                                    if (dVarD14 != null && (cellsAllData2 = dVarD14.getCellsAllData()) != null) {
                                                        cellsAllData2.addAll(cellsAllData);
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Exception unused2) {
                                    }
                                } else if (jSONObject10 != null && (jSONArray3 = jSONObject10.getJSONArray("listItems")) != null) {
                                    JSONObject jSONObject15 = new JSONObject();
                                    jSONObject15.put("tItemType", RcmdBottomComplianceBean.TYPE_NAME);
                                    jSONObject15.put(AHEScrollableLayout.MSG_PROPERTY_data, bottomComplianceParams);
                                    jSONArray3.add(jSONObject15);
                                    dVarD9 = bVar.d();
                                    if (dVarD9 != null) {
                                        bVar.f7507i = true;
                                    }
                                    dVarD10 = bVar.d();
                                    if (dVarD10 == null) {
                                        if (bVar.f7507i) {
                                            bVar.f7507i = false;
                                            bVar.m(bVar.d());
                                            bVar.w(str2, jSONObject, null);
                                        } else {
                                            bVar.w(str2, jSONObject, null);
                                            dVarD11 = bVar.d();
                                            if (dVarD11 != null) {
                                                dVarD12 = bVar.d();
                                                if (dVarD12 != null) {
                                                    cells = dVarD12.getCells();
                                                } else {
                                                    cells = null;
                                                }
                                                dVarD13 = bVar.d();
                                                if (dVarD13 != null) {
                                                    cellsCount = dVarD13.getCellsCount();
                                                } else {
                                                    cellsCount = 0;
                                                }
                                                if (bVar.d() != null) {
                                                    dVarB = bVar.b();
                                                    if (dVarB != null) {
                                                        cellsAllData = dVarB.getCellsAllData();
                                                    } else {
                                                        cellsAllData = null;
                                                    }
                                                    if (cellsAllData != null) {
                                                        size2 = cellsAllData.size();
                                                    } else {
                                                        size2 = 0;
                                                    }
                                                    i12 = size2 - 1;
                                                    if (cellsAllData != null) {
                                                        iQ = bVar.q();
                                                        if (iQ >= 0) {
                                                            if (iQ + cellsCount > i12) {
                                                                i13 = i12 - iQ;
                                                            } else {
                                                                i13 = cellsCount;
                                                            }
                                                            i14 = iQ + i13;
                                                            if (iQ < i12) {
                                                                i15 = i14 - 1;
                                                                if (iQ <= i15) {
                                                                    while (true) {
                                                                        cellsAllData.remove(i15);
                                                                        if (i15 == iQ) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i15--;
                                                                    }
                                                                }
                                                                i16 = cellsCount - 1;
                                                                if (i13 <= i16) {
                                                                    while (true) {
                                                                        cells.remove(i16);
                                                                        if (i16 == i13) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i16--;
                                                                    }
                                                                }
                                                                cellsAllData.addAll(iQ, cells);
                                                            }
                                                        } else {
                                                            cellsAllData.addAll(cellsAllData.size() - 1, cells);
                                                        }
                                                        dVarD14 = bVar.d();
                                                        if (dVarD14 != null) {
                                                            cellsAllData2.addAll(cellsAllData);
                                                        }
                                                    }
                                                }
                                            } else {
                                                dVarD12 = bVar.d();
                                                if (dVarD12 != null) {
                                                    cells = dVarD12.getCells();
                                                } else {
                                                    cells = null;
                                                }
                                                dVarD13 = bVar.d();
                                                if (dVarD13 != null) {
                                                    cellsCount = dVarD13.getCellsCount();
                                                } else {
                                                    cellsCount = 0;
                                                }
                                                if (bVar.d() != null) {
                                                    dVarB = bVar.b();
                                                    if (dVarB != null) {
                                                        cellsAllData = dVarB.getCellsAllData();
                                                    } else {
                                                        cellsAllData = null;
                                                    }
                                                    if (cellsAllData != null) {
                                                        size2 = cellsAllData.size();
                                                    } else {
                                                        size2 = 0;
                                                    }
                                                    i12 = size2 - 1;
                                                    if (cellsAllData != null) {
                                                        iQ = bVar.q();
                                                        if (iQ >= 0) {
                                                            if (iQ + cellsCount > i12) {
                                                                i13 = i12 - iQ;
                                                            } else {
                                                                i13 = cellsCount;
                                                            }
                                                            i14 = iQ + i13;
                                                            if (iQ < i12) {
                                                                i15 = i14 - 1;
                                                                if (iQ <= i15) {
                                                                    while (true) {
                                                                        cellsAllData.remove(i15);
                                                                        if (i15 == iQ) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i15--;
                                                                    }
                                                                }
                                                                i16 = cellsCount - 1;
                                                                if (i13 <= i16) {
                                                                    while (true) {
                                                                        cells.remove(i16);
                                                                        if (i16 == i13) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i16--;
                                                                    }
                                                                }
                                                                cellsAllData.addAll(iQ, cells);
                                                            }
                                                        } else {
                                                            cellsAllData.addAll(cellsAllData.size() - 1, cells);
                                                        }
                                                        dVarD14 = bVar.d();
                                                        if (dVarD14 != null) {
                                                            cellsAllData2.addAll(cellsAllData);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (bVar.f7507i) {
                                        bVar.f7507i = false;
                                        bVar.m(bVar.d());
                                        bVar.w(str2, jSONObject, null);
                                    } else {
                                        bVar.w(str2, jSONObject, null);
                                        dVarD11 = bVar.d();
                                        if (dVarD11 != null) {
                                            dVarD12 = bVar.d();
                                            if (dVarD12 != null) {
                                                cells = dVarD12.getCells();
                                            } else {
                                                cells = null;
                                            }
                                            dVarD13 = bVar.d();
                                            if (dVarD13 != null) {
                                                cellsCount = dVarD13.getCellsCount();
                                            } else {
                                                cellsCount = 0;
                                            }
                                            if (bVar.d() != null) {
                                                dVarB = bVar.b();
                                                if (dVarB != null) {
                                                    cellsAllData = dVarB.getCellsAllData();
                                                } else {
                                                    cellsAllData = null;
                                                }
                                                if (cellsAllData != null) {
                                                    size2 = cellsAllData.size();
                                                } else {
                                                    size2 = 0;
                                                }
                                                i12 = size2 - 1;
                                                if (cellsAllData != null) {
                                                    iQ = bVar.q();
                                                    if (iQ >= 0) {
                                                        if (iQ + cellsCount > i12) {
                                                            i13 = i12 - iQ;
                                                        } else {
                                                            i13 = cellsCount;
                                                        }
                                                        i14 = iQ + i13;
                                                        if (iQ < i12) {
                                                            i15 = i14 - 1;
                                                            if (iQ <= i15) {
                                                                while (true) {
                                                                    cellsAllData.remove(i15);
                                                                    if (i15 == iQ) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i15--;
                                                                }
                                                            }
                                                            i16 = cellsCount - 1;
                                                            if (i13 <= i16) {
                                                                while (true) {
                                                                    cells.remove(i16);
                                                                    if (i16 == i13) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i16--;
                                                                }
                                                            }
                                                            cellsAllData.addAll(iQ, cells);
                                                        }
                                                    } else {
                                                        cellsAllData.addAll(cellsAllData.size() - 1, cells);
                                                    }
                                                    dVarD14 = bVar.d();
                                                    if (dVarD14 != null) {
                                                        cellsAllData2.addAll(cellsAllData);
                                                    }
                                                }
                                            }
                                        } else {
                                            dVarD12 = bVar.d();
                                            if (dVarD12 != null) {
                                                cells = dVarD12.getCells();
                                            } else {
                                                cells = null;
                                            }
                                            dVarD13 = bVar.d();
                                            if (dVarD13 != null) {
                                                cellsCount = dVarD13.getCellsCount();
                                            } else {
                                                cellsCount = 0;
                                            }
                                            if (bVar.d() != null) {
                                                dVarB = bVar.b();
                                                if (dVarB != null) {
                                                    cellsAllData = dVarB.getCellsAllData();
                                                } else {
                                                    cellsAllData = null;
                                                }
                                                if (cellsAllData != null) {
                                                    size2 = cellsAllData.size();
                                                } else {
                                                    size2 = 0;
                                                }
                                                i12 = size2 - 1;
                                                if (cellsAllData != null) {
                                                    iQ = bVar.q();
                                                    if (iQ >= 0) {
                                                        if (iQ + cellsCount > i12) {
                                                            i13 = i12 - iQ;
                                                        } else {
                                                            i13 = cellsCount;
                                                        }
                                                        i14 = iQ + i13;
                                                        if (iQ < i12) {
                                                            i15 = i14 - 1;
                                                            if (iQ <= i15) {
                                                                while (true) {
                                                                    cellsAllData.remove(i15);
                                                                    if (i15 == iQ) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i15--;
                                                                }
                                                            }
                                                            i16 = cellsCount - 1;
                                                            if (i13 <= i16) {
                                                                while (true) {
                                                                    cells.remove(i16);
                                                                    if (i16 == i13) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i16--;
                                                                }
                                                            }
                                                            cellsAllData.addAll(iQ, cells);
                                                        }
                                                    } else {
                                                        cellsAllData.addAll(cellsAllData.size() - 1, cells);
                                                    }
                                                    dVarD14 = bVar.d();
                                                    if (dVarD14 != null) {
                                                        cellsAllData2.addAll(cellsAllData);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                        }
                    }
                }
                str4 = "version";
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1707703973")) {
                    jSONObject4 = jSONObject2;
                } else {
                    jSONObject4 = jSONObject2;
                    jSONArray = jSONObject4.getJSONArray("templates");
                    dVarD = bVar.d();
                    if (dVarD != null) {
                        dVarD.setTemplates(jSONArray);
                    }
                    if (zG == 0 || !(jSONArray == null || jSONArray.isEmpty())) {
                        concurrentHashMap = new ConcurrentHashMap<>();
                        arrayList = new ArrayList();
                        size = jSONArray.size();
                        i10 = 0;
                        while (true) {
                            aVar = bVar.f7506h;
                            if (i10 >= size) {
                                break;
                            }
                            try {
                                jSONObject5 = jSONArray.getJSONObject(i10);
                                if (jSONObject5 == null) {
                                    str5 = str4;
                                    jSONArray2 = jSONArray;
                                    str6 = str3;
                                } else {
                                    string = jSONObject5.getString("templateName");
                                    String string13 = jSONObject5.getString("url");
                                    String string14 = jSONObject5.getString(str4);
                                    if (string != null) {
                                        jSONArray2 = jSONArray;
                                        str6 = str3;
                                        try {
                                            if (!t.t(string, str6, false) && x.f(string13) && x.f(string14)) {
                                                AHETemplateItem aHETemplateItem = new AHETemplateItem();
                                                aHETemplateItem.name = string;
                                                aHETemplateItem.templateUrl = string13;
                                                i.e(string14, str4);
                                                str5 = str4;
                                                try {
                                                    aHETemplateItem.version = Long.parseLong(string14);
                                                    x0 x0VarC2 = aVar.c();
                                                    AHETemplateItem aHETemplateItemF = x0VarC2 != null ? x0VarC2.f(aHETemplateItem) : null;
                                                    if (aHETemplateItemF == null || aHETemplateItemF.version != aHETemplateItem.version) {
                                                        arrayList.add(aHETemplateItem);
                                                    }
                                                    concurrentHashMap.put(string, aHETemplateItem);
                                                } catch (Exception e10) {
                                                    e = e10;
                                                    e.printStackTrace();
                                                }
                                            } else {
                                                str5 = str4;
                                            }
                                        } catch (Exception e11) {
                                            e = e11;
                                            str5 = str4;
                                        }
                                    } else {
                                        str5 = str4;
                                        jSONArray2 = jSONArray;
                                        str6 = str3;
                                    }
                                }
                            } catch (Exception e12) {
                                e = e12;
                                str5 = str4;
                                jSONArray2 = jSONArray;
                                str6 = str3;
                            }
                            i10++;
                            str3 = str6;
                            str4 = str5;
                            jSONArray = jSONArray2;
                        }
                        dVarD2 = bVar.d();
                        if (dVarD2 != null) {
                            dVarD2.setAheTemplateMap(concurrentHashMap);
                        }
                        if (!arrayList.isEmpty() && (x0VarC = aVar.c()) != null) {
                            x0VarC.u(arrayList);
                        }
                    } else {
                        String page5 = r10 != 0 ? r10.getPage() : null;
                        d dVarD35 = bVar.d();
                        sb.a.C0186a.b(AHECallBackContext.STATUS_FAIL_USER, 10, page5, null, i0.g(new Pair[]{new Pair("traceId", dVarD35 != null ? dVarD35.i() : null), new Pair("scenario", str7)}));
                    }
                }
                iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1714322103")) {
                    iSurgeon2.surgeon$dispatch("1714322103", new Object[]{bVar, jSONObject4, jSONObject});
                } else {
                    jSONObject6 = jSONObject4.getJSONObject("extInfo");
                    if (jSONObject6 != null) {
                        for (String str8 : jSONObject6.keySet()) {
                            if (jSONObject6.get(str8) == null && (dVarD7 = bVar.d()) != null && (mapB = dVarD7.b()) != null) {
                                mapB.put(str8, String.valueOf(jSONObject6.get(str8)));
                            }
                        }
                    }
                    string2 = jSONObject.getString("pvid");
                    string3 = jSONObject.getString("scm");
                    string4 = jSONObject.getString("tpp_buckets");
                    string5 = jSONObject.getString("tpp_trace");
                    if (x.f(string2) && (dVarD6 = bVar.d()) != null && (mapF4 = dVarD6.f()) != null) {
                        mapF4.put("pvid", string2);
                    }
                    if (x.f(string3) && (dVarD5 = bVar.d()) != null && (mapF3 = dVarD5.f()) != null) {
                        mapF3.put("scm", string3);
                    }
                    if (x.f(string4) && (dVarD4 = bVar.d()) != null && (mapF2 = dVarD4.f()) != null) {
                        mapF2.put("tpp_buckets", string4);
                    }
                    if (x.f(string5) && (dVarD3 = bVar.d()) != null && (mapF = dVarD3.f()) != null) {
                        mapF.put("tpp_trace", string5);
                    }
                }
                iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1489109474")) {
                    iSurgeon3.surgeon$dispatch("1489109474", new Object[]{bVar, jSONObject4});
                } else {
                    try {
                        dVarD8 = bVar.d();
                        if (dVarD8 == null) {
                            dVarD8.p(jSONObject4.getJSONObject("jarvisContext"));
                        }
                        bVar.s();
                    } catch (Exception unused4) {
                    }
                }
                jSONObject7 = jSONObject4.getJSONObject("modsStyle");
                if (jSONObject11 != null && jSONObject7 != null) {
                    jSONObject11.put("modsStyle", jSONObject7);
                }
            }
            jSONObject2 = jSONObject9;
            if (i.a(jSONObject.getString(RecommendDAICacheHelper.FROM_DAI_REQUEST), "true")) {
                bVar = this;
                int i21 = bVar.f7508j;
                iSurgeon4 = $surgeonFlag;
                i11 = i21;
                if (InstrumentAPI.support(iSurgeon4, "164006905")) {
                    str3 = "ahe_";
                    iSurgeon4.surgeon$dispatch("164006905", new Object[]{bVar, jSONObject10, jSONObject11, jSONObject});
                } else {
                    str3 = "ahe_";
                    if (ka.c.f14400a.i(str7)) {
                        JSONObject bottomComplianceParams2 = ((ISearchServiceV3) com.alibaba.droid.ripper.c.getServiceInstance(ISearchServiceV3.class)).getBottomComplianceParams();
                        i.e(bottomComplianceParams2, "getServiceInstance(\n    …tBottomComplianceParams()");
                        string6 = bottomComplianceParams2.getString("appearAfterRequestCount");
                        if (!TextUtils.isEmpty(string6)) {
                            i.e(string6, "appearAfterRequestCount");
                            i17 = Integer.parseInt(string6);
                            if (i17 >= 1) {
                                i11 = i17;
                            }
                        }
                        string7 = jSONObject11.getString(str);
                        if (string7 != null) {
                            iIntValue = 1;
                        } else {
                            iIntValue = 1;
                        }
                        String string15 = jSONObject11.getString("finished");
                        if (iIntValue > 0) {
                        }
                        dVarD9 = bVar.d();
                        if (dVarD9 != null) {
                            bVar.f7507i = true;
                        }
                        dVarD10 = bVar.d();
                        if (dVarD10 == null) {
                            if (bVar.f7507i) {
                                bVar.f7507i = false;
                                bVar.m(bVar.d());
                                bVar.w(str2, jSONObject, null);
                            } else {
                                bVar.w(str2, jSONObject, null);
                                dVarD11 = bVar.d();
                                if (dVarD11 != null) {
                                    dVarD12 = bVar.d();
                                    if (dVarD12 != null) {
                                        cells = dVarD12.getCells();
                                    } else {
                                        cells = null;
                                    }
                                    dVarD13 = bVar.d();
                                    if (dVarD13 != null) {
                                        cellsCount = dVarD13.getCellsCount();
                                    } else {
                                        cellsCount = 0;
                                    }
                                    if (bVar.d() != null) {
                                        dVarB = bVar.b();
                                        if (dVarB != null) {
                                            cellsAllData = dVarB.getCellsAllData();
                                        } else {
                                            cellsAllData = null;
                                        }
                                        if (cellsAllData != null) {
                                            size2 = cellsAllData.size();
                                        } else {
                                            size2 = 0;
                                        }
                                        i12 = size2 - 1;
                                        if (cellsAllData != null) {
                                            iQ = bVar.q();
                                            if (iQ >= 0) {
                                                if (iQ + cellsCount > i12) {
                                                    i13 = i12 - iQ;
                                                } else {
                                                    i13 = cellsCount;
                                                }
                                                i14 = iQ + i13;
                                                if (iQ < i12) {
                                                    i15 = i14 - 1;
                                                    if (iQ <= i15) {
                                                        while (true) {
                                                            cellsAllData.remove(i15);
                                                            if (i15 == iQ) {
                                                                break;
                                                                break;
                                                            }
                                                            i15--;
                                                        }
                                                    }
                                                    i16 = cellsCount - 1;
                                                    if (i13 <= i16) {
                                                        while (true) {
                                                            cells.remove(i16);
                                                            if (i16 == i13) {
                                                                break;
                                                                break;
                                                            }
                                                            i16--;
                                                        }
                                                    }
                                                    cellsAllData.addAll(iQ, cells);
                                                }
                                            } else {
                                                cellsAllData.addAll(cellsAllData.size() - 1, cells);
                                            }
                                            dVarD14 = bVar.d();
                                            if (dVarD14 != null) {
                                                cellsAllData2.addAll(cellsAllData);
                                            }
                                        }
                                    }
                                } else {
                                    dVarD12 = bVar.d();
                                    if (dVarD12 != null) {
                                        cells = dVarD12.getCells();
                                    } else {
                                        cells = null;
                                    }
                                    dVarD13 = bVar.d();
                                    if (dVarD13 != null) {
                                        cellsCount = dVarD13.getCellsCount();
                                    } else {
                                        cellsCount = 0;
                                    }
                                    if (bVar.d() != null) {
                                        dVarB = bVar.b();
                                        if (dVarB != null) {
                                            cellsAllData = dVarB.getCellsAllData();
                                        } else {
                                            cellsAllData = null;
                                        }
                                        if (cellsAllData != null) {
                                            size2 = cellsAllData.size();
                                        } else {
                                            size2 = 0;
                                        }
                                        i12 = size2 - 1;
                                        if (cellsAllData != null) {
                                            iQ = bVar.q();
                                            if (iQ >= 0) {
                                                if (iQ + cellsCount > i12) {
                                                    i13 = i12 - iQ;
                                                } else {
                                                    i13 = cellsCount;
                                                }
                                                i14 = iQ + i13;
                                                if (iQ < i12) {
                                                    i15 = i14 - 1;
                                                    if (iQ <= i15) {
                                                        while (true) {
                                                            cellsAllData.remove(i15);
                                                            if (i15 == iQ) {
                                                                break;
                                                                break;
                                                            }
                                                            i15--;
                                                        }
                                                    }
                                                    i16 = cellsCount - 1;
                                                    if (i13 <= i16) {
                                                        while (true) {
                                                            cells.remove(i16);
                                                            if (i16 == i13) {
                                                                break;
                                                                break;
                                                            }
                                                            i16--;
                                                        }
                                                    }
                                                    cellsAllData.addAll(iQ, cells);
                                                }
                                            } else {
                                                cellsAllData.addAll(cellsAllData.size() - 1, cells);
                                            }
                                            dVarD14 = bVar.d();
                                            if (dVarD14 != null) {
                                                cellsAllData2.addAll(cellsAllData);
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (bVar.f7507i) {
                            bVar.f7507i = false;
                            bVar.m(bVar.d());
                            bVar.w(str2, jSONObject, null);
                        } else {
                            bVar.w(str2, jSONObject, null);
                            dVarD11 = bVar.d();
                            if (dVarD11 != null) {
                                dVarD12 = bVar.d();
                                if (dVarD12 != null) {
                                    cells = dVarD12.getCells();
                                } else {
                                    cells = null;
                                }
                                dVarD13 = bVar.d();
                                if (dVarD13 != null) {
                                    cellsCount = dVarD13.getCellsCount();
                                } else {
                                    cellsCount = 0;
                                }
                                if (bVar.d() != null) {
                                    dVarB = bVar.b();
                                    if (dVarB != null) {
                                        cellsAllData = dVarB.getCellsAllData();
                                    } else {
                                        cellsAllData = null;
                                    }
                                    if (cellsAllData != null) {
                                        size2 = cellsAllData.size();
                                    } else {
                                        size2 = 0;
                                    }
                                    i12 = size2 - 1;
                                    if (cellsAllData != null) {
                                        iQ = bVar.q();
                                        if (iQ >= 0) {
                                            if (iQ + cellsCount > i12) {
                                                i13 = i12 - iQ;
                                            } else {
                                                i13 = cellsCount;
                                            }
                                            i14 = iQ + i13;
                                            if (iQ < i12) {
                                                i15 = i14 - 1;
                                                if (iQ <= i15) {
                                                    while (true) {
                                                        cellsAllData.remove(i15);
                                                        if (i15 == iQ) {
                                                            break;
                                                            break;
                                                        }
                                                        i15--;
                                                    }
                                                }
                                                i16 = cellsCount - 1;
                                                if (i13 <= i16) {
                                                    while (true) {
                                                        cells.remove(i16);
                                                        if (i16 == i13) {
                                                            break;
                                                            break;
                                                        }
                                                        i16--;
                                                    }
                                                }
                                                cellsAllData.addAll(iQ, cells);
                                            }
                                        } else {
                                            cellsAllData.addAll(cellsAllData.size() - 1, cells);
                                        }
                                        dVarD14 = bVar.d();
                                        if (dVarD14 != null) {
                                            cellsAllData2.addAll(cellsAllData);
                                        }
                                    }
                                }
                            } else {
                                dVarD12 = bVar.d();
                                if (dVarD12 != null) {
                                    cells = dVarD12.getCells();
                                } else {
                                    cells = null;
                                }
                                dVarD13 = bVar.d();
                                if (dVarD13 != null) {
                                    cellsCount = dVarD13.getCellsCount();
                                } else {
                                    cellsCount = 0;
                                }
                                if (bVar.d() != null) {
                                    dVarB = bVar.b();
                                    if (dVarB != null) {
                                        cellsAllData = dVarB.getCellsAllData();
                                    } else {
                                        cellsAllData = null;
                                    }
                                    if (cellsAllData != null) {
                                        size2 = cellsAllData.size();
                                    } else {
                                        size2 = 0;
                                    }
                                    i12 = size2 - 1;
                                    if (cellsAllData != null) {
                                        iQ = bVar.q();
                                        if (iQ >= 0) {
                                            if (iQ + cellsCount > i12) {
                                                i13 = i12 - iQ;
                                            } else {
                                                i13 = cellsCount;
                                            }
                                            i14 = iQ + i13;
                                            if (iQ < i12) {
                                                i15 = i14 - 1;
                                                if (iQ <= i15) {
                                                    while (true) {
                                                        cellsAllData.remove(i15);
                                                        if (i15 == iQ) {
                                                            break;
                                                            break;
                                                        }
                                                        i15--;
                                                    }
                                                }
                                                i16 = cellsCount - 1;
                                                if (i13 <= i16) {
                                                    while (true) {
                                                        cells.remove(i16);
                                                        if (i16 == i13) {
                                                            break;
                                                            break;
                                                        }
                                                        i16--;
                                                    }
                                                }
                                                cellsAllData.addAll(iQ, cells);
                                            }
                                        } else {
                                            cellsAllData.addAll(cellsAllData.size() - 1, cells);
                                        }
                                        dVarD14 = bVar.d();
                                        if (dVarD14 != null) {
                                            cellsAllData2.addAll(cellsAllData);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                bVar = this;
                str3 = "ahe_";
            }
            str4 = "version";
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1707703973")) {
                jSONObject4 = jSONObject2;
            } else {
                jSONObject4 = jSONObject2;
                jSONArray = jSONObject4.getJSONArray("templates");
                dVarD = bVar.d();
                if (dVarD != null) {
                    dVarD.setTemplates(jSONArray);
                }
                if (zG == 0) {
                    concurrentHashMap = new ConcurrentHashMap<>();
                    arrayList = new ArrayList();
                    size = jSONArray.size();
                    i10 = 0;
                    while (true) {
                        aVar = bVar.f7506h;
                        if (i10 >= size) {
                            break;
                            break;
                        }
                        jSONObject5 = jSONArray.getJSONObject(i10);
                        if (jSONObject5 == null) {
                            str5 = str4;
                            jSONArray2 = jSONArray;
                            str6 = str3;
                        } else {
                            string = jSONObject5.getString("templateName");
                            String string16 = jSONObject5.getString("url");
                            String string17 = jSONObject5.getString(str4);
                            if (string != null) {
                                jSONArray2 = jSONArray;
                                str6 = str3;
                                if (!t.t(string, str6, false)) {
                                    str5 = str4;
                                } else {
                                    str5 = str4;
                                }
                            } else {
                                str5 = str4;
                                jSONArray2 = jSONArray;
                                str6 = str3;
                            }
                        }
                        i10++;
                        str3 = str6;
                        str4 = str5;
                        jSONArray = jSONArray2;
                    }
                    dVarD2 = bVar.d();
                    if (dVarD2 != null) {
                        dVarD2.setAheTemplateMap(concurrentHashMap);
                    }
                    if (!arrayList.isEmpty()) {
                        x0VarC.u(arrayList);
                    }
                } else {
                    concurrentHashMap = new ConcurrentHashMap<>();
                    arrayList = new ArrayList();
                    size = jSONArray.size();
                    i10 = 0;
                    while (true) {
                        aVar = bVar.f7506h;
                        if (i10 >= size) {
                            break;
                            break;
                        }
                        jSONObject5 = jSONArray.getJSONObject(i10);
                        if (jSONObject5 == null) {
                            str5 = str4;
                            jSONArray2 = jSONArray;
                            str6 = str3;
                        } else {
                            string = jSONObject5.getString("templateName");
                            String string18 = jSONObject5.getString("url");
                            String string19 = jSONObject5.getString(str4);
                            if (string != null) {
                                jSONArray2 = jSONArray;
                                str6 = str3;
                                if (!t.t(string, str6, false)) {
                                    str5 = str4;
                                } else {
                                    str5 = str4;
                                }
                            } else {
                                str5 = str4;
                                jSONArray2 = jSONArray;
                                str6 = str3;
                            }
                        }
                        i10++;
                        str3 = str6;
                        str4 = str5;
                        jSONArray = jSONArray2;
                    }
                    dVarD2 = bVar.d();
                    if (dVarD2 != null) {
                        dVarD2.setAheTemplateMap(concurrentHashMap);
                    }
                    if (!arrayList.isEmpty()) {
                        x0VarC.u(arrayList);
                    }
                }
            }
            iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1714322103")) {
                iSurgeon2.surgeon$dispatch("1714322103", new Object[]{bVar, jSONObject4, jSONObject});
            } else {
                jSONObject6 = jSONObject4.getJSONObject("extInfo");
                if (jSONObject6 != null) {
                    while (r1.hasNext()) {
                        if (jSONObject6.get(str8) == null) {
                        }
                    }
                }
                string2 = jSONObject.getString("pvid");
                string3 = jSONObject.getString("scm");
                string4 = jSONObject.getString("tpp_buckets");
                string5 = jSONObject.getString("tpp_trace");
                if (x.f(string2)) {
                    mapF4.put("pvid", string2);
                }
                if (x.f(string3)) {
                    mapF3.put("scm", string3);
                }
                if (x.f(string4)) {
                    mapF2.put("tpp_buckets", string4);
                }
                if (x.f(string5)) {
                    mapF.put("tpp_trace", string5);
                }
            }
            iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1489109474")) {
                iSurgeon3.surgeon$dispatch("1489109474", new Object[]{bVar, jSONObject4});
            } else {
                dVarD8 = bVar.d();
                if (dVarD8 == null) {
                    dVarD8.p(jSONObject4.getJSONObject("jarvisContext"));
                }
                bVar.s();
            }
            jSONObject7 = jSONObject4.getJSONObject("modsStyle");
            if (jSONObject11 != null) {
                jSONObject11.put("modsStyle", jSONObject7);
            }
        } else {
            bVar = this;
        }
        bVar.j(bVar.d());
        if (za.a.f17434a.h()) {
            d dVarD36 = bVar.d();
            y9.b<?> dataSource = dVarD36 != null ? dVarD36.getDataSource() : null;
            c cVar3 = dataSource instanceof c ? (c) dataSource : null;
            if (cVar3 != null) {
                cVar3.k0(bVar.d());
            }
        } else {
            d dVarD37 = bVar.d();
            y9.b<?> dataSource2 = dVarD37 != null ? dVarD37.getDataSource() : null;
            c cVar4 = dataSource2 instanceof c ? (c) dataSource2 : null;
            if (cVar4 != null) {
                d dVarD38 = bVar.d();
                w9.b lastResult = dVarD38 != null ? dVarD38.getLastResult() : null;
                cVar4.k0(lastResult instanceof d ? (d) lastResult : null);
            }
        }
        d dVarD39 = bVar.d();
        y9.b<?> dataSource3 = dVarD39 != null ? dVarD39.getDataSource() : null;
        c cVar5 = dataSource3 instanceof c ? (c) dataSource3 : null;
        if (cVar5 != null) {
            cVar5.n0(bVar.d());
        }
        return bVar.d();
    }

    public final void l(List<w9.a> list, String str, JSONObject jSONObject, d dVar) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2132955401")) {
            iSurgeon.surgeon$dispatch("-2132955401", new Object[]{this, list, str, jSONObject, dVar});
            return;
        }
        JSONObject bottomComplianceParams = ((ISearchServiceV3) com.alibaba.droid.ripper.c.getServiceInstance(ISearchServiceV3.class)).getBottomComplianceParams();
        if (bottomComplianceParams == null) {
            bottomComplianceParams = new JSONObject();
        }
        bottomComplianceParams.put("requestStatus", str);
        if (jSONObject != null) {
            RcmdBottomComplianceBean rcmdBottomComplianceBean = new RcmdBottomComplianceBean();
            rcmdBottomComplianceBean.data = bottomComplianceParams;
            w9.a aVarOnParse = rcmdBottomComplianceBean.onParse(jSONObject, bottomComplianceParams, dVar);
            i.e(aVarOnParse, "RcmdBottomComplianceBean…complianceParams, result)");
            aVarOnParse.setViewAdapter(this.f7506h);
            list.add(aVarOnParse);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    public final void m(d dVar) {
        List<w9.a> cells;
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "790562307")) {
            iSurgeon.surgeon$dispatch("790562307", new Object[]{this, dVar});
            return;
        }
        if (dVar == null) {
            return;
        }
        if (dVar.l()) {
            cells = dVar.getCells();
        } else {
            w9.b lastResult = dVar.getLastResult();
            CopyOnWriteArrayList<n> cellsAllData = lastResult != null ? lastResult.getCellsAllData() : null;
            if (cellsAllData == null || cellsAllData.isEmpty()) {
                cells = dVar.getCells();
            } else {
                w9.b lastResult2 = dVar.getLastResult();
                CopyOnWriteArrayList<n> cellsAllData2 = lastResult2 != null ? lastResult2.getCellsAllData() : null;
                i.d(cellsAllData2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.alibaba.aliexpress.android.search.core.net.bean.AENSearchBaseViewModel>");
                cells = p.b(cellsAllData2);
            }
        }
        int size = cells.size();
        JSONObject bottomComplianceParams = ((ISearchServiceV3) com.alibaba.droid.ripper.c.getServiceInstance(ISearchServiceV3.class)).getBottomComplianceParams();
        if ((bottomComplianceParams != null ? bottomComplianceParams.getString("skeletonCount") : null) != null) {
            String string = bottomComplianceParams.getString("skeletonCount");
            i.e(string, "complianceParams.getString(\"skeletonCount\")");
            i10 = Integer.parseInt(string);
        } else {
            i10 = 260;
        }
        int i11 = size - 1;
        if (!(cells.get(i11) instanceof com.alibaba.aliexpress.android.search.core.compliance.d)) {
            i11 = size;
        }
        int size2 = dVar.getCells().size();
        int i12 = i11 + size2;
        int i13 = i12 > i10 ? i10 - ((i12 - i10) % i10) : (i10 - (i11 % i10)) - size2;
        if (size < i10) {
            i13 = i10 - (i11 % i10);
            size2 = 0;
        } else {
            cells.addAll(i11, dVar.getCells());
        }
        SearchDebugUtil searchDebugUtil = SearchDebugUtil.f7521a;
        if (searchDebugUtil.e() && i13 > 0 && searchDebugUtil.f()) {
            i13 = 1;
        }
        if (i13 > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i14 = 0; i14 < i13; i14++) {
                SearchSkeletonDelegate.a aVar = new SearchSkeletonDelegate.a();
                aVar.setSearchResult(dVar);
                aVar.O0();
                arrayList.add(aVar);
            }
            cells.addAll(i11 + size2, arrayList);
        }
        dVar.getCellsAllData().clear();
        dVar.getCellsAllData().addAll(cells);
        HashMap map = new HashMap();
        map.put("cellCount", size2 + CodeInputView.EMPTY_TEXT);
        map.put("skeletonSize", i13 + CodeInputView.EMPTY_TEXT);
        map.put("dataSize", size + CodeInputView.EMPTY_TEXT);
        map.put("insertPosition", i11 + CodeInputView.EMPTY_TEXT);
        map.put("skeletonCount", i10 + CodeInputView.EMPTY_TEXT);
        ke.i.t(CodeInputView.EMPTY_TEXT, "SearchAddSkeletonException", map);
    }

    public final void n(String str, JSONObject jSONObject, List list) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1509489096")) {
            iSurgeon.surgeon$dispatch("-1509489096", new Object[]{this, list, str, jSONObject});
            return;
        }
        if (d() == null) {
            return;
        }
        if (list == null) {
            d dVarD = d();
            list = dVarD != null ? dVarD.getCellsAllData() : null;
        }
        i.d(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.alibaba.aliexpress.android.search.core.net.bean.AENSearchBaseViewModel>");
        List listB = p.b(list);
        w(str, jSONObject, listB);
        int iQ = q();
        int size = listB.size() - 1;
        if (iQ < 0 || iQ >= size) {
            return;
        }
        listB.subList(iQ, size).clear();
    }

    public final int o() {
        CopyOnWriteArrayList<n> cellsAllData;
        int size = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708838006")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1708838006", new Object[]{this})).intValue();
        }
        int iP = p();
        if (d() == null || iP < 0) {
            return 6;
        }
        d dVarD = d();
        if (dVarD != null && (cellsAllData = dVarD.getCellsAllData()) != null) {
            size = cellsAllData.size();
        }
        return (size - iP) + 6;
    }

    public final int p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-70550434") ? ((Integer) iSurgeon.surgeon$dispatch("-70550434", new Object[]{this})).intValue() : q();
    }

    public final int q() {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "292725086")) {
            return ((Integer) iSurgeon.surgeon$dispatch("292725086", new Object[]{this})).intValue();
        }
        d dVarB = b();
        if (dVarB == null) {
            return -1;
        }
        for (Object obj : dVarB.getCellsAllData()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.l();
                throw null;
            }
            n nVar = (n) obj;
            if ((nVar instanceof SearchSkeletonDelegate.a) && ((SearchSkeletonDelegate.a) nVar).N0()) {
                return i10;
            }
            i10 = i11;
        }
        return -1;
    }

    public final boolean r() {
        CopyOnWriteArrayList<n> cellsAllData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2118885180")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2118885180", new Object[]{this})).booleanValue();
        }
        if (d() == null) {
            return false;
        }
        d dVarD = d();
        return ((dVarD == null || (cellsAllData = dVarD.getCellsAllData()) == null) ? 0 : cellsAllData.size()) >= 1 && q() == -1;
    }

    public final void s() {
        d dVarD;
        JSONObject jSONObjectC;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1640317076")) {
            iSurgeon.surgeon$dispatch("1640317076", new Object[]{this});
            return;
        }
        ka.c cVar = ka.c.f14400a;
        if (!cVar.a(this.f7503e) || d() == null || (dVarD = d()) == null || (jSONObjectC = dVarD.c()) == null || (jSONObject = jSONObjectC.getJSONObject("edgeConfig")) == null) {
            return;
        }
        cVar.j(jSONObject.getString("pageSize"));
    }

    public final void t(@Nullable n nVar) {
        d dVarB;
        CopyOnWriteArrayList<n> cellsAllData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1620293578")) {
            iSurgeon.surgeon$dispatch("-1620293578", new Object[]{this, nVar});
        } else {
            if (nVar == null || (dVarB = b()) == null || (cellsAllData = dVarB.getCellsAllData()) == null) {
                return;
            }
            cellsAllData.remove(nVar);
        }
    }

    public final void u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1765839191")) {
            iSurgeon.surgeon$dispatch("1765839191", new Object[]{this, Boolean.TRUE});
        } else {
            this.f7507i = true;
        }
    }

    public final void v(@Nullable List<n> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1312108923")) {
            iSurgeon.surgeon$dispatch("1312108923", new Object[]{this, list});
            return;
        }
        try {
            n("error", null, list);
        } catch (Exception e10) {
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                e10.getMessage();
            }
        }
    }

    public final void w(String str, JSONObject jSONObject, List list) throws Exception {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1684075142")) {
            iSurgeon.surgeon$dispatch("1684075142", new Object[]{this, list, str, jSONObject});
            return;
        }
        d dVarD = d();
        if (dVarD != null) {
            w9.b lastResult = dVarD.getLastResult();
            String string = null;
            CopyOnWriteArrayList<n> cellsAllData = lastResult != null ? lastResult.getCellsAllData() : null;
            if (cellsAllData == null || cellsAllData.isEmpty()) {
                return;
            }
            if (list == null) {
                w9.b lastResult2 = dVarD.getLastResult();
                list = lastResult2 != null ? lastResult2.getCellsAllData() : null;
            }
            i.d(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.alibaba.aliexpress.android.search.core.net.bean.AENSearchBaseViewModel>");
            List<w9.a> listB = p.b(list);
            if (listB.isEmpty()) {
                l(listB, str, jSONObject, dVarD);
                return;
            }
            int size = listB.size() - 1;
            if (!(listB.get(size) instanceof com.alibaba.aliexpress.android.search.core.compliance.d) || !(listB.get(size).getBean() instanceof RcmdBottomComplianceBean)) {
                l(listB, str, jSONObject, dVarD);
                return;
            }
            w9.a aVar = listB.get(size);
            i.d(aVar, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.core.compliance.RcmdBottomComplianceViewModel");
            BaseSearchBean bean = ((com.alibaba.aliexpress.android.search.core.compliance.d) aVar).getBean();
            RcmdBottomComplianceBean rcmdBottomComplianceBean = bean instanceof RcmdBottomComplianceBean ? (RcmdBottomComplianceBean) bean : null;
            if (rcmdBottomComplianceBean != null && (jSONObject3 = rcmdBottomComplianceBean.data) != null) {
                string = jSONObject3.getString("requestStatus");
            }
            if ((string != null && string.equals(str)) || rcmdBottomComplianceBean == null || (jSONObject2 = rcmdBottomComplianceBean.data) == null) {
                return;
            }
            jSONObject2.put("requestStatus", str);
        }
    }
}
