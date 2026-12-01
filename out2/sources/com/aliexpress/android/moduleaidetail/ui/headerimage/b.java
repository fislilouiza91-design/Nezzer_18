package com.aliexpress.android.moduleaidetail.ui.headerimage;

import androidx.lifecycle.LiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaidetail.types.headerimage.HeaderTabType;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.searchframework.rcmd.detail.DetailStoreRcmdManager;
import com.taobao.orange.OrangeConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.d0;
import kotlin.jvm.JvmStatic;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a E = new a();

    @Nullable
    public String A;
    public boolean B;

    @Nullable
    public String C;
    public long D;

    @NotNull
    public Object g;
    public boolean h;

    @Nullable
    public String i;

    @Nullable
    public String j;

    @Nullable
    public String k;

    @Nullable
    public JSONArray l;
    public long m;

    @Nullable
    public String n;

    @Nullable
    public String o;

    @Nullable
    public String p;

    @Nullable
    public String q;

    @Nullable
    public String r;

    @Nullable
    public String s;

    @Nullable
    public String t;
    public int u;

    @NotNull
    public HeaderTabType v;

    @Nullable
    public String w;
    public boolean x;

    @NotNull
    public List<c60.f> y;

    @Nullable
    public String z;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.ui.headerimage.b$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0065a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[HeaderTabType.values().length];
                iArr[HeaderTabType.Items.ordinal()] = 1;
                iArr[HeaderTabType.DescSummary.ordinal()] = 2;
                iArr[HeaderTabType.Size.ordinal()] = 3;
                iArr[HeaderTabType.Sku.ordinal()] = 4;
                iArr[HeaderTabType.Reviews.ordinal()] = 5;
                iArr[HeaderTabType.ReviewSummary.ordinal()] = 6;
                iArr[HeaderTabType.AIGuideSummary.ordinal()] = 7;
                iArr[HeaderTabType.Outfit.ordinal()] = 8;
                a = iArr;
            }
        }

        @JvmStatic
        @NotNull
        public final List a(@NotNull ArrayList arrayList, float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "348453122")) {
                return (List) iSurgeon.surgeon$dispatch("348453122", new Object[]{this, arrayList, Float.valueOf(f)});
            }
            return kotlin.collections.y.f0(arrayList, f <= 0.75f ? 10 : 6);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @JvmStatic
        public final int b(@NotNull List<? extends a60.c> list, @NotNull HeaderTabType headerTabType) throws NoWhenBranchMatchedException {
            int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1215808769")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1215808769", new Object[]{this, list, headerTabType})).intValue();
            }
            kotlin.jvm.internal.i.f(list, "items");
            kotlin.jvm.internal.i.f(headerTabType, "tab");
            switch (C0065a.a[headerTabType.ordinal()]) {
                case 1:
                    for (a60.c cVar : list) {
                        if ((cVar instanceof a60.c.j) || (cVar instanceof a60.c.C0001c)) {
                            return i;
                        }
                        i++;
                    }
                    return -1;
                case 2:
                    Iterator<? extends a60.c> it = list.iterator();
                    while (it.hasNext()) {
                        if (it.next() instanceof a60.c.b) {
                            return i;
                        }
                        i++;
                    }
                    return -1;
                case 3:
                    Iterator<? extends a60.c> it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (it2.next() instanceof a60.c.h) {
                            return i;
                        }
                        i++;
                    }
                    return -1;
                case 4:
                    Iterator<? extends a60.c> it3 = list.iterator();
                    while (it3.hasNext()) {
                        if (it3.next() instanceof a60.c.i) {
                            return i;
                        }
                        i++;
                    }
                    return -1;
                case 5:
                    Iterator<? extends a60.c> it4 = list.iterator();
                    while (it4.hasNext()) {
                        if (it4.next() instanceof a60.c.f) {
                            return i;
                        }
                        i++;
                    }
                    return -1;
                case 6:
                    Iterator<? extends a60.c> it5 = list.iterator();
                    while (it5.hasNext()) {
                        if (it5.next() instanceof a60.c.g) {
                            return i;
                        }
                        i++;
                    }
                    return -1;
                case 7:
                    Iterator<? extends a60.c> it6 = list.iterator();
                    while (it6.hasNext()) {
                        if (it6.next() instanceof a60.c.a) {
                            return i;
                        }
                        i++;
                    }
                    return -1;
                case 8:
                    return -1;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        @JvmStatic
        public final float c(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2142691165")) {
                return ((Float) iSurgeon.surgeon$dispatch("-2142691165", new Object[]{this, Boolean.valueOf(z)})).floatValue();
            }
            return z ? 0.75f : 1.0f;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:81:0x01d7  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v5 */
        /* JADX WARN: Type inference failed for: r5v8, types: [java.util.ArrayList] */
        @JvmStatic
        @Nullable
        public final a60.b d(@Nullable JSONObject jSONObject, int i, @NotNull a60.c cVar, @NotNull List<? extends a60.c> list, @Nullable String str, @NotNull List<c60.f> list2) throws NoWhenBranchMatchedException {
            boolean z;
            List list3;
            a60.h.a aVar;
            ?? H;
            int i2;
            int i3;
            int iIntValue;
            int i4;
            boolean zIsEmpty;
            List listB;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1659431173")) {
                return (a60.b) iSurgeon.surgeon$dispatch("-1659431173", new Object[]{this, jSONObject, Integer.valueOf(i), cVar, list, str, list2});
            }
            kotlin.jvm.internal.i.f(list, "items");
            kotlin.jvm.internal.i.f(list2, "allSkuValues");
            List<? extends a60.c> list4 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list4) {
                if (obj instanceof a60.c.C0001c) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((a60.c.C0001c) it.next()).a());
            }
            List<c60.f> list5 = list2;
            if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                Iterator it2 = list5.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    if (!((c60.f) it2.next()).h().isEmpty()) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-408248271")) {
                list3 = (List) iSurgeon2.surgeon$dispatch("-408248271", new Object[]{this, list2});
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (c60.f fVar : list5) {
                    if (fVar.h().isEmpty()) {
                        String strG = fVar.g();
                        if (strG != null) {
                            Long lI = kotlin.text.s.i(fVar.k());
                            aVar = new a60.h.a(lI != null ? lI.longValue() : 0L, fVar.i(), strG);
                        } else {
                            aVar = null;
                        }
                        H = kotlin.collections.r.h(aVar);
                    } else {
                        List<String> listH = fVar.h();
                        H = new ArrayList(kotlin.collections.s.m(listH));
                        for (String str2 : listH) {
                            Long lI2 = kotlin.text.s.i(fVar.k());
                            H.add(new a60.h.a(lI2 != null ? lI2.longValue() : 0L, fVar.i(), str2));
                        }
                    }
                    kotlin.collections.v.q(arrayList3, (Iterable) H);
                }
                list3 = arrayList3;
            }
            a60.h hVar = list3.isEmpty() ? null : new a60.h(null, list3);
            int iIntValue2 = -1;
            if (!(cVar instanceof a60.c.C0001c)) {
                if (!(cVar instanceof a60.c.i)) {
                    if (cVar instanceof a60.c.j ? true : cVar instanceof a60.c.h ? true : cVar instanceof a60.c.f ? true : cVar instanceof a60.c.g ? true : cVar instanceof a60.c.b ? true : cVar instanceof a60.c.a ? true : cVar instanceof a60.c.d ? true : cVar instanceof a60.c.e) {
                        return null;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (list2.isEmpty()) {
                    return new a60.b.a(str, 0, kotlin.collections.q.b(((a60.c.i) cVar).c()), null, false, false, null, 1016);
                }
                if (z) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1299662402")) {
                        iIntValue = ((Integer) iSurgeon3.surgeon$dispatch("1299662402", new Object[]{this, list, Integer.valueOf(i)})).intValue();
                    } else if (list.isEmpty()) {
                        iIntValue = 0;
                    } else {
                        boolean z2 = kotlin.collections.y.I(list) instanceof a60.c.j;
                        if ((list4 instanceof Collection) && list4.isEmpty()) {
                            i3 = 0;
                        } else {
                            Iterator it3 = list4.iterator();
                            i3 = 0;
                            while (it3.hasNext()) {
                                if ((((a60.c) it3.next()) instanceof a60.c.h) && (i3 = i3 + 1) < 0) {
                                    kotlin.collections.r.k();
                                    throw null;
                                }
                            }
                        }
                        iIntValue = (i - (z2 ? 1 : 0)) - i3;
                    }
                    i2 = iIntValue;
                } else {
                    i2 = -1;
                }
                a60.c.i iVar = (a60.c.i) cVar;
                return new a60.b.a(str, i2, arrayList2, iVar.b(), true, z, new a60.h(kotlin.text.s.i(iVar.a()), list3), 56);
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon4, "-602060117")) {
                if (!list.isEmpty()) {
                    int iMin = Math.min(i, list.size() - 1);
                    if (iMin >= 0) {
                        int i5 = 0;
                        while (true) {
                            if (list.get(i5) instanceof a60.c.C0001c) {
                                iIntValue2++;
                            }
                            if (i5 == iMin) {
                                break;
                            }
                            i5++;
                        }
                    }
                    if (iIntValue2 < 0) {
                    }
                    zIsEmpty = arrayList2.isEmpty();
                    listB = arrayList2;
                    if (zIsEmpty) {
                        listB = kotlin.collections.q.b(((a60.c.C0001c) cVar).a());
                    }
                    return new a60.b.a(str, i4, listB, null, false, z, hVar, 120);
                }
                i4 = 0;
                zIsEmpty = arrayList2.isEmpty();
                listB = arrayList2;
                if (zIsEmpty) {
                    listB = kotlin.collections.q.b(((a60.c.C0001c) cVar).a());
                }
                return new a60.b.a(str, i4, listB, null, false, z, hVar, 120);
            }
            iIntValue2 = ((Integer) iSurgeon4.surgeon$dispatch("-602060117", new Object[]{this, list, Integer.valueOf(i)})).intValue();
            i4 = iIntValue2;
            zIsEmpty = arrayList2.isEmpty();
            listB = arrayList2;
            if (zIsEmpty) {
                listB = kotlin.collections.q.b(((a60.c.C0001c) cVar).a());
            }
            return new a60.b.a(str, i4, listB, null, false, z, hVar, 120);
        }
    }

    /* JADX WARN: Code duplicated, block: B:277:0x0457  */
    /* JADX WARN: Code duplicated, block: B:284:0x0485  */
    /* JADX WARN: Code duplicated, block: B:287:0x0490  */
    /* JADX WARN: Code duplicated, block: B:288:0x0495  */
    /* JADX WARN: Code duplicated, block: B:290:0x0498  */
    /* JADX WARN: Code duplicated, block: B:291:0x049b  */
    /* JADX WARN: Code duplicated, block: B:293:0x049e  */
    /* JADX WARN: Code duplicated, block: B:294:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:296:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:297:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:299:0x04af  */
    /* JADX WARN: Code duplicated, block: B:300:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:302:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:303:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:308:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:314:0x04de  */
    /* JADX WARN: Code duplicated, block: B:317:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:325:0x0507  */
    /* JADX WARN: Code duplicated, block: B:328:0x050c  */
    /* JADX WARN: Code duplicated, block: B:329:0x0517  */
    /* JADX WARN: Code duplicated, block: B:331:0x0526  */
    /* JADX WARN: Code duplicated, block: B:334:0x0533  */
    /* JADX WARN: Code duplicated, block: B:337:0x053d  */
    /* JADX WARN: Code duplicated, block: B:339:0x0542  */
    /* JADX WARN: Code duplicated, block: B:342:0x054e  */
    /* JADX WARN: Code duplicated, block: B:346:0x0564  */
    /* JADX WARN: Code duplicated, block: B:352:0x058b  */
    /* JADX WARN: Code duplicated, block: B:354:0x058e  */
    /* JADX WARN: Code duplicated, block: B:357:0x059b  */
    /* JADX WARN: Code duplicated, block: B:364:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:368:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:370:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:373:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:376:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:379:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:380:0x05fa A[Catch: all -> 0x0636, TRY_LEAVE, TryCatch #8 {all -> 0x0636, blocks: (B:377:0x05ee, B:403:0x0648, B:380:0x05fa, B:387:0x0618, B:390:0x061f, B:392:0x0623, B:395:0x062a, B:397:0x0630, B:400:0x0638, B:401:0x063b, B:402:0x063e, B:386:0x0610, B:383:0x0606), top: B:723:0x05ee, inners: #20 }] */
    /* JADX WARN: Code duplicated, block: B:389:0x061e  */
    /* JADX WARN: Code duplicated, block: B:397:0x0630 A[Catch: all -> 0x0636, TryCatch #8 {all -> 0x0636, blocks: (B:377:0x05ee, B:403:0x0648, B:380:0x05fa, B:387:0x0618, B:390:0x061f, B:392:0x0623, B:395:0x062a, B:397:0x0630, B:400:0x0638, B:401:0x063b, B:402:0x063e, B:386:0x0610, B:383:0x0606), top: B:723:0x05ee, inners: #20 }] */
    /* JADX WARN: Code duplicated, block: B:408:0x065b  */
    /* JADX WARN: Code duplicated, block: B:412:0x0671  */
    /* JADX WARN: Code duplicated, block: B:413:0x0680  */
    /* JADX WARN: Code duplicated, block: B:415:0x068a  */
    /* JADX WARN: Code duplicated, block: B:417:0x0694  */
    /* JADX WARN: Code duplicated, block: B:418:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:420:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:421:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:424:0x06ba A[PHI: r0
      0x06ba: PHI (r0v222 com.alibaba.fastjson.JSONArray) = (r0v221 com.alibaba.fastjson.JSONArray), (r0v229 com.alibaba.fastjson.JSONArray) binds: [B:414:0x0688, B:422:0x06b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:426:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:429:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:431:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:432:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:434:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:436:0x0703 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:437:0x0705  */
    /* JADX WARN: Code duplicated, block: B:438:0x0708  */
    /* JADX WARN: Code duplicated, block: B:441:0x0724  */
    /* JADX WARN: Code duplicated, block: B:443:0x0731  */
    /* JADX WARN: Code duplicated, block: B:448:0x074a  */
    /* JADX WARN: Code duplicated, block: B:450:0x075b  */
    /* JADX WARN: Code duplicated, block: B:452:0x075e  */
    /* JADX WARN: Code duplicated, block: B:453:0x0761  */
    /* JADX WARN: Code duplicated, block: B:456:0x077c  */
    /* JADX WARN: Code duplicated, block: B:458:0x0789  */
    /* JADX WARN: Code duplicated, block: B:461:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:463:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:465:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:470:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:473:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:474:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:477:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:478:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:488:0x081d  */
    /* JADX WARN: Code duplicated, block: B:491:0x0822  */
    /* JADX WARN: Code duplicated, block: B:494:0x0830  */
    /* JADX WARN: Code duplicated, block: B:495:0x0841  */
    /* JADX WARN: Code duplicated, block: B:498:0x084b  */
    /* JADX WARN: Code duplicated, block: B:503:0x086b A[LOOP:4: B:501:0x0865->B:503:0x086b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:509:0x08a3  */
    /* JADX WARN: Code duplicated, block: B:512:0x08bd A[Catch: all -> 0x08c5, TryCatch #12 {all -> 0x08c5, blocks: (B:510:0x08b4, B:512:0x08bd, B:516:0x08c8), top: B:731:0x08b4 }] */
    /* JADX WARN: Code duplicated, block: B:515:0x08c7  */
    /* JADX WARN: Code duplicated, block: B:521:0x08db  */
    /* JADX WARN: Code duplicated, block: B:524:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:527:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:535:0x091b  */
    /* JADX WARN: Code duplicated, block: B:540:0x0931  */
    /* JADX WARN: Code duplicated, block: B:543:0x093e  */
    /* JADX WARN: Code duplicated, block: B:544:0x0950  */
    /* JADX WARN: Code duplicated, block: B:547:0x095b  */
    /* JADX WARN: Code duplicated, block: B:555:0x097a  */
    /* JADX WARN: Code duplicated, block: B:558:0x097f  */
    /* JADX WARN: Code duplicated, block: B:559:0x0982  */
    /* JADX WARN: Code duplicated, block: B:561:0x098b  */
    /* JADX WARN: Code duplicated, block: B:564:0x0995  */
    /* JADX WARN: Code duplicated, block: B:571:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:574:0x09b7  */
    /* JADX WARN: Code duplicated, block: B:575:0x09bc  */
    /* JADX WARN: Code duplicated, block: B:580:0x09d4  */
    /* JADX WARN: Code duplicated, block: B:581:0x09ed  */
    /* JADX WARN: Code duplicated, block: B:583:0x09f8  */
    /* JADX WARN: Code duplicated, block: B:590:0x0a2a  */
    /* JADX WARN: Code duplicated, block: B:593:0x0a2f  */
    /* JADX WARN: Code duplicated, block: B:594:0x0a31 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:595:0x0a33  */
    /* JADX WARN: Code duplicated, block: B:596:0x0a37  */
    /* JADX WARN: Code duplicated, block: B:599:0x0a40 A[Catch: all -> 0x0a46, TryCatch #13 {all -> 0x0a46, blocks: (B:597:0x0a3a, B:599:0x0a40, B:603:0x0a49), top: B:733:0x0a3a }] */
    /* JADX WARN: Code duplicated, block: B:602:0x0a48  */
    /* JADX WARN: Code duplicated, block: B:608:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:617:0x0a7a  */
    /* JADX WARN: Code duplicated, block: B:624:0x0aa9  */
    /* JADX WARN: Code duplicated, block: B:645:0x0b21  */
    /* JADX WARN: Code duplicated, block: B:648:0x0b2f  */
    /* JADX WARN: Code duplicated, block: B:649:0x0b34  */
    /* JADX WARN: Code duplicated, block: B:657:0x0b69  */
    /* JADX WARN: Code duplicated, block: B:660:0x0b6e  */
    /* JADX WARN: Code duplicated, block: B:668:0x0b9b  */
    /* JADX WARN: Code duplicated, block: B:674:0x0baa  */
    /* JADX WARN: Code duplicated, block: B:680:0x0bbe  */
    /* JADX WARN: Code duplicated, block: B:683:0x0bc3  */
    /* JADX WARN: Code duplicated, block: B:684:0x0bcb  */
    /* JADX WARN: Code duplicated, block: B:687:0x0bd0  */
    /* JADX WARN: Code duplicated, block: B:688:0x0bd8  */
    /* JADX WARN: Code duplicated, block: B:691:0x0bdd  */
    /* JADX WARN: Code duplicated, block: B:692:0x0be5  */
    /* JADX WARN: Code duplicated, block: B:695:0x0bea  */
    /* JADX WARN: Code duplicated, block: B:696:0x0bf2  */
    /* JADX WARN: Code duplicated, block: B:699:0x0bf7  */
    /* JADX WARN: Code duplicated, block: B:700:0x0bff  */
    /* JADX WARN: Code duplicated, block: B:703:0x0c04  */
    /* JADX WARN: Code duplicated, block: B:704:0x0c0c  */
    /* JADX WARN: Code duplicated, block: B:711:0x0ba0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:713:0x0962 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:721:0x046a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:725:0x05ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:727:0x04ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:731:0x08b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:739:0x04c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:747:0x0606 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:757:0x0a87 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:763:0x0a0f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:770:0x092c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:771:0x092d A[EDGE_INSN: B:771:0x092d->B:539:0x092d BREAK  A[LOOP:1: B:525:0x08f2->B:772:0x08f2, LOOP_LABEL: LOOP:1: B:525:0x08f2->B:772:0x08f2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:775:? A[LOOP:2: B:533:0x0915->B:775:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:777:0x0882 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:778:0x085d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:779:0x0888 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:781:0x0845 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:785:0x07f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:790:0x07b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:793:0x0733 A[SYNTHETIC] */
    public final void A1(@Nullable JSONObject jSONObject) {
        Object obj;
        ArrayList arrayList;
        Object obj2;
        String str;
        JSONObject jSONObject2;
        Object obj3;
        Object obj4;
        char c;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        a60.c.g.a aVar;
        Object obj9;
        Object obj10;
        ArrayList arrayList2;
        Object obj11;
        Object obj12;
        ISurgeon iSurgeon;
        Object obj13;
        JSONObject jSONObject3;
        ArrayList arrayList3;
        String string;
        String str2;
        String string2;
        String str3;
        String string3;
        String str4;
        JSONArray jSONArray;
        Object obj14;
        JSONArray jSONArray2;
        String str5;
        a60.c.a aVar2;
        int size;
        int i;
        Object obj15;
        JSONObject jSONObject4;
        String string4;
        String string5;
        String string6;
        String str6;
        String string7;
        ISurgeon iSurgeon2;
        Object obj16;
        JSONObject jSONObject5;
        String string8;
        String string9;
        String string10;
        Object obj17;
        JSONArray jSONArray3;
        StringBuilder sb;
        int size2;
        int i2;
        String string11;
        Object obj18;
        String str7;
        ISurgeon iSurgeon3;
        JSONArray jSONArray4;
        int size3;
        int i3;
        JSONObject jSONObject6;
        ISurgeon iSurgeon4;
        JSONArray jSONArray5;
        ISurgeon iSurgeon5;
        EmptyList arrayList4;
        d0 it;
        EmptyList emptyList;
        String string12;
        EmptyList emptyList2;
        JSONArray jSONArray6;
        ISurgeon iSurgeon6;
        EmptyList arrayList5;
        d0 it2;
        EmptyList emptyList3;
        JSONArray jSONArray7;
        ArrayList arrayList6;
        d0 it3;
        String string13;
        EmptyList emptyList4;
        String string14;
        String string15;
        String str8;
        String string16;
        String str9;
        a60.c.h hVar;
        ISurgeon iSurgeon7;
        JSONObject jSONObject7;
        Object obj19;
        EmptyList emptyList5;
        ISurgeon iSurgeon8;
        Iterator<String> it4;
        String strG;
        ISurgeon iSurgeon9;
        Object obj20;
        String str10;
        String str11;
        Iterator it5;
        Object next;
        String str12;
        List<c60.f> list;
        Iterator<T> it6;
        JSONObject jSONObject8;
        String string17;
        ISurgeon iSurgeon10;
        JSONArray jSONArray8;
        int size4;
        int i4;
        Object obj21;
        JSONObject jSONObject9;
        String string18;
        String str13;
        String string19;
        Object obj22;
        Float f;
        float fFloatValue;
        ISurgeon iSurgeon11;
        ISurgeon iSurgeon12;
        Object obj23;
        JSONObject jSONObject10;
        String str14;
        Object obj24;
        String str15;
        JSONArray jSONArray9;
        String string20;
        ISurgeon iSurgeon13;
        Object obj25;
        Object obj26;
        Integer integer;
        int iIntValue;
        Object obj27;
        String string21;
        Object obj28;
        JSONObject jSONObject11;
        JSONObject jSONObject12;
        Object obj29;
        JSONObject jSONObject13;
        String string22;
        String string23;
        String string24;
        String string25;
        String string26;
        String string27;
        int i5 = 0;
        ISurgeon iSurgeon14 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon14, "1651413303")) {
            iSurgeon14.surgeon$dispatch("1651413303", new Object[]{this, jSONObject, null});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        ISurgeon iSurgeon15 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon15, "96215707")) {
            arrayList = (ArrayList) iSurgeon15.surgeon$dispatch("96215707", new Object[]{this, jSONObject});
        } else {
            try {
                obj = Result.constructor-impl((ArrayList) JSON.parseObject(jSONObject.getString("imgList"), new TypeReference<ArrayList<String>>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageFloorViewModel$parseImgList$1$1
                }, new Feature[0]));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            arrayList = (ArrayList) obj;
        }
        ArrayList<String> arrayList7 = arrayList;
        boolean zEquals = "true".equals(jSONObject.getString("showLongImage"));
        ArrayList arrayList8 = new ArrayList();
        ISurgeon iSurgeon16 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon16, "1210852000")) {
            iSurgeon16.surgeon$dispatch("1210852000", new Object[]{this, jSONObject, arrayList7, arrayList8});
        } else {
            try {
                JSONObject jSONObject14 = jSONObject.getJSONObject("itemVideo");
                obj2 = Result.constructor-impl((jSONObject14 == null || (jSONObject2 = jSONObject14.getJSONObject("videoPlayInfo")) == null) ? null : jSONObject2.getString("androidPhoneUrl"));
            } catch (Throwable th2) {
                obj2 = Result.constructor-impl(kotlin.g.a(th2));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            String str16 = (String) obj2;
            if (str16 != null && str16.length() != 0) {
                if (arrayList7 == null || (str = (String) kotlin.collections.y.I(arrayList7)) == null) {
                    str = InitSecurityBridge.BLANK_STRING;
                }
                arrayList8.add(new a60.c.j(str, str16));
            }
        }
        ISurgeon iSurgeon17 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon17, "65220134")) {
            iSurgeon17.surgeon$dispatch("65220134", new Object[]{this, arrayList7, arrayList8});
        } else if (arrayList7 != null) {
            for (String str17 : arrayList7) {
                if (str17 != null && str17.length() != 0) {
                    arrayList8.add(new a60.c.C0001c(str17));
                }
            }
        }
        ISurgeon iSurgeon18 = $surgeonFlag;
        String str18 = "buyerFeedback";
        String str19 = "type";
        try {
            try {
                try {
                    try {
                        if (!InstrumentAPI.support(iSurgeon18, "751364639")) {
                            try {
                                obj3 = Result.constructor-impl(jSONObject.getJSONObject("reviewSummary"));
                            } catch (Throwable th3) {
                                obj3 = Result.constructor-impl(kotlin.g.a(th3));
                            }
                            if (Result.isFailure-impl(obj3)) {
                                obj3 = null;
                            }
                            JSONObject jSONObject15 = (JSONObject) obj3;
                            if (jSONObject15 != null) {
                                ArrayList arrayList9 = new ArrayList();
                                try {
                                    obj4 = Result.constructor-impl(jSONObject15.getJSONArray("statistics"));
                                } catch (Throwable th4) {
                                    obj4 = Result.constructor-impl(kotlin.g.a(th4));
                                }
                                if (Result.isFailure-impl(obj4)) {
                                    obj4 = null;
                                }
                                JSONArray jSONArray10 = (JSONArray) obj4;
                                if (jSONArray10 != null) {
                                    c = 0;
                                    for (int size5 = jSONArray10.size(); i5 < size5; size5 = size5) {
                                        try {
                                            obj12 = Result.constructor-impl(jSONArray10.getJSONObject(i5));
                                        } catch (Throwable th5) {
                                            obj12 = Result.constructor-impl(kotlin.g.a(th5));
                                        }
                                        if (Result.isFailure-impl(obj12)) {
                                            obj12 = null;
                                        }
                                        JSONObject jSONObject16 = (JSONObject) obj12;
                                        if (jSONObject16 != null) {
                                            String string28 = jSONObject16.getString("value");
                                            if (string28 == null) {
                                                string28 = InitSecurityBridge.BLANK_STRING;
                                            }
                                            String string29 = jSONObject16.getString("label");
                                            if (string29 == null) {
                                                string29 = InitSecurityBridge.BLANK_STRING;
                                            }
                                            String string30 = jSONObject16.getString("type");
                                            if (string30 == null) {
                                                string30 = InitSecurityBridge.BLANK_STRING;
                                            }
                                            arrayList9.add(new a60.c.g.e(string28, string29, string30));
                                        }
                                        i5++;
                                    }
                                } else {
                                    c = 0;
                                }
                                ArrayList arrayList10 = new ArrayList();
                                try {
                                    obj5 = Result.constructor-impl(jSONObject15.getJSONArray("impressionDTOList"));
                                } catch (Throwable th6) {
                                    obj5 = Result.constructor-impl(kotlin.g.a(th6));
                                }
                                if (Result.isFailure-impl(obj5)) {
                                    obj5 = null;
                                }
                                JSONArray jSONArray11 = (JSONArray) obj5;
                                if (jSONArray11 != null) {
                                    int size6 = jSONArray11.size();
                                    for (int i6 = 0; i6 < size6; i6++) {
                                        try {
                                            obj11 = Result.constructor-impl(jSONArray11.getJSONObject(i6));
                                        } catch (Throwable th7) {
                                            obj11 = Result.constructor-impl(kotlin.g.a(th7));
                                        }
                                        if (Result.isFailure-impl(obj11)) {
                                            obj11 = null;
                                        }
                                        JSONObject jSONObject17 = (JSONObject) obj11;
                                        if (jSONObject17 != null) {
                                            String string31 = jSONObject17.getString("content");
                                            String str20 = string31 == null ? InitSecurityBridge.BLANK_STRING : string31;
                                            String string32 = jSONObject17.getString("id");
                                            String str21 = string32 == null ? InitSecurityBridge.BLANK_STRING : string32;
                                            String string33 = jSONObject17.getString("num");
                                            String str22 = string33 == null ? InitSecurityBridge.BLANK_STRING : string33;
                                            String string34 = jSONObject17.getString("emotion");
                                            String str23 = string34 == null ? InitSecurityBridge.BLANK_STRING : string34;
                                            String string35 = jSONObject17.getString("highlight");
                                            String str24 = string35 == null ? InitSecurityBridge.BLANK_STRING : string35;
                                            String string36 = jSONObject17.getString("type");
                                            arrayList10.add(new a60.c.g.d(str20, str21, str22, str23, str24, string36 == null ? InitSecurityBridge.BLANK_STRING : string36));
                                        }
                                    }
                                }
                                ArrayList arrayList11 = new ArrayList();
                                try {
                                    obj6 = Result.constructor-impl(jSONObject15.getJSONArray("reviewGalleryList"));
                                } catch (Throwable th8) {
                                    obj6 = Result.constructor-impl(kotlin.g.a(th8));
                                }
                                if (Result.isFailure-impl(obj6)) {
                                    obj6 = null;
                                }
                                JSONArray jSONArray12 = (JSONArray) obj6;
                                if (jSONArray12 != null) {
                                    int size7 = jSONArray12.size();
                                    int i7 = 0;
                                    while (i7 < size7) {
                                        try {
                                            obj10 = Result.constructor-impl(jSONArray12.getJSONObject(i7));
                                        } catch (Throwable th9) {
                                            obj10 = Result.constructor-impl(kotlin.g.a(th9));
                                        }
                                        if (Result.isFailure-impl(obj10)) {
                                            obj10 = null;
                                        }
                                        JSONObject jSONObject18 = (JSONObject) obj10;
                                        if (jSONObject18 == null) {
                                            arrayList2 = arrayList10;
                                        } else {
                                            arrayList2 = arrayList10;
                                            String string37 = jSONObject18.getString("postUrl");
                                            if (string37 == null) {
                                                string37 = InitSecurityBridge.BLANK_STRING;
                                            }
                                            if (string37.length() != 0) {
                                                String string38 = jSONObject18.getString("mediaType");
                                                if (string38 == null) {
                                                    string38 = InitSecurityBridge.BLANK_STRING;
                                                }
                                                arrayList11.add(new a60.c.g.C0002c(string38, string37));
                                            }
                                            i7++;
                                            jSONArray12 = jSONArray12;
                                            size7 = size7;
                                            arrayList10 = arrayList2;
                                        }
                                        i7++;
                                        jSONArray12 = jSONArray12;
                                        size7 = size7;
                                        arrayList10 = arrayList2;
                                    }
                                }
                                ArrayList arrayList12 = arrayList10;
                                ArrayList arrayList13 = new ArrayList();
                                try {
                                    obj7 = Result.constructor-impl(jSONObject15.getJSONArray("evaList"));
                                } catch (Throwable th10) {
                                    obj7 = Result.constructor-impl(kotlin.g.a(th10));
                                }
                                if (Result.isFailure-impl(obj7)) {
                                    obj7 = null;
                                }
                                JSONArray jSONArray13 = (JSONArray) obj7;
                                if (jSONArray13 != null) {
                                    int size8 = jSONArray13.size();
                                    int i8 = 0;
                                    while (i8 < size8) {
                                        try {
                                            obj9 = Result.constructor-impl(jSONArray13.getJSONObject(i8));
                                        } catch (Throwable th11) {
                                            obj9 = Result.constructor-impl(kotlin.g.a(th11));
                                        }
                                        if (Result.isFailure-impl(obj9)) {
                                            obj9 = null;
                                        }
                                        JSONObject jSONObject19 = (JSONObject) obj9;
                                        if (jSONObject19 != null) {
                                            String string39 = jSONObject19.getString("evaluationId");
                                            String str25 = string39 == null ? InitSecurityBridge.BLANK_STRING : string39;
                                            String string40 = jSONObject19.getString("buyerName");
                                            String str26 = string40 == null ? InitSecurityBridge.BLANK_STRING : string40;
                                            String string41 = jSONObject19.getString("buyerCountry");
                                            String str27 = string41 == null ? InitSecurityBridge.BLANK_STRING : string41;
                                            String string42 = jSONObject19.getString("buyerEval");
                                            String str28 = string42 == null ? InitSecurityBridge.BLANK_STRING : string42;
                                            String string43 = jSONObject19.getString("buyerFeedback");
                                            String str29 = string43 == null ? InitSecurityBridge.BLANK_STRING : string43;
                                            String string44 = jSONObject19.getString("buyerTranslationFeedback");
                                            String str30 = string44 == null ? InitSecurityBridge.BLANK_STRING : string44;
                                            String string45 = jSONObject19.getString("evalDate");
                                            String str31 = string45 == null ? InitSecurityBridge.BLANK_STRING : string45;
                                            String string46 = jSONObject19.getString("skuInfo");
                                            String str32 = string46 == null ? InitSecurityBridge.BLANK_STRING : string46;
                                            String string47 = jSONObject19.getString("upVoteCount");
                                            String str33 = string47 == null ? InitSecurityBridge.BLANK_STRING : string47;
                                            String string48 = jSONObject19.getString("downVoteCount");
                                            arrayList13.add(new a60.c.g.b(str25, str26, str27, str28, str29, str30, str31, str32, str33, string48 == null ? InitSecurityBridge.BLANK_STRING : string48));
                                        }
                                        i8++;
                                        arrayList11 = arrayList11;
                                    }
                                }
                                ArrayList arrayList14 = arrayList11;
                                try {
                                    obj8 = Result.constructor-impl(jSONObject15.getJSONObject("action"));
                                } catch (Throwable th12) {
                                    obj8 = Result.constructor-impl(kotlin.g.a(th12));
                                }
                                if (Result.isFailure-impl(obj8)) {
                                    obj8 = null;
                                }
                                JSONObject jSONObject20 = (JSONObject) obj8;
                                if (jSONObject20 != null) {
                                    String string49 = jSONObject20.getString("name");
                                    if (string49 == null) {
                                        string49 = InitSecurityBridge.BLANK_STRING;
                                    }
                                    String string50 = jSONObject20.getString("target");
                                    if (string50 == null) {
                                        string50 = InitSecurityBridge.BLANK_STRING;
                                    }
                                    aVar = new a60.c.g.a(string49, string50);
                                } else {
                                    aVar = null;
                                }
                                arrayList8.add(new a60.c.g(arrayList9, arrayList12, arrayList14, arrayList13, aVar));
                            }
                            iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1452226659")) {
                                Object[] objArr = new Object[2];
                                objArr[c] = this;
                                objArr[1] = jSONObject;
                                aVar2 = (a60.c.a) iSurgeon.surgeon$dispatch("1452226659", objArr);
                                zEquals = zEquals;
                                str5 = "buyerFeedback";
                            } else {
                                try {
                                    obj13 = Result.constructor-impl(jSONObject.getJSONObject("aiGuideSummary"));
                                } catch (Throwable th13) {
                                    obj13 = Result.constructor-impl(kotlin.g.a(th13));
                                }
                                if (Result.isFailure-impl(obj13)) {
                                    obj13 = null;
                                }
                                jSONObject3 = (JSONObject) obj13;
                                arrayList3 = new ArrayList();
                                if (jSONObject3 != null) {
                                    string = jSONObject3.getString("title");
                                } else {
                                    string = null;
                                }
                                if (string == null) {
                                    str2 = InitSecurityBridge.BLANK_STRING;
                                } else {
                                    str2 = string;
                                }
                                if (jSONObject3 != null) {
                                    string2 = jSONObject3.getString("subTitle");
                                } else {
                                    string2 = null;
                                }
                                if (string2 == null) {
                                    str3 = InitSecurityBridge.BLANK_STRING;
                                } else {
                                    str3 = string2;
                                }
                                if (jSONObject3 != null) {
                                    string3 = jSONObject3.getString("actionTarget");
                                } else {
                                    string3 = null;
                                }
                                if (string3 == null) {
                                    str4 = InitSecurityBridge.BLANK_STRING;
                                } else {
                                    str4 = string3;
                                }
                                if (jSONObject3 != null) {
                                    try {
                                        jSONArray = jSONObject3.getJSONArray("factors");
                                    } catch (Throwable th14) {
                                        obj14 = Result.constructor-impl(kotlin.g.a(th14));
                                    }
                                } else {
                                    jSONArray = null;
                                }
                                obj14 = Result.constructor-impl(jSONArray);
                                if (Result.isFailure-impl(obj14)) {
                                    obj14 = null;
                                }
                                jSONArray2 = (JSONArray) obj14;
                                if (jSONArray2 != null) {
                                    size = jSONArray2.size();
                                    i = 0;
                                    while (i < size) {
                                        try {
                                            obj15 = Result.constructor-impl(jSONArray2.getJSONObject(i));
                                        } catch (Throwable th15) {
                                            obj15 = Result.constructor-impl(kotlin.g.a(th15));
                                        }
                                        if (Result.isFailure-impl(obj15)) {
                                            obj15 = null;
                                        }
                                        jSONObject4 = (JSONObject) obj15;
                                        if (jSONObject4 != null) {
                                            string4 = jSONObject4.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
                                            if (string4 == null) {
                                                string4 = InitSecurityBridge.BLANK_STRING;
                                            }
                                            string5 = jSONObject4.getString("rawText");
                                            if (string5 == null) {
                                                string5 = InitSecurityBridge.BLANK_STRING;
                                            }
                                            string6 = jSONObject4.getString(str19);
                                            if (string6 == null) {
                                                str6 = InitSecurityBridge.BLANK_STRING;
                                            } else {
                                                str6 = string6;
                                            }
                                            string7 = jSONObject4.getString(AEDetailRichTextBannerItem.TYPE_ICON);
                                            if (string7 == null) {
                                                string7 = InitSecurityBridge.BLANK_STRING;
                                            }
                                            arrayList3.add(new a60.c.a.C0000a(string4, string5, str6, string7));
                                        }
                                        i++;
                                        size = size;
                                        jSONArray2 = jSONArray2;
                                        str18 = str18;
                                        str19 = str19;
                                    }
                                }
                                str5 = str18;
                                a aVar3 = E;
                                List listA = aVar3.a(arrayList3, aVar3.c("true".equals(jSONObject.getString("showLongImage"))));
                                if (jSONObject3 != null || listA.isEmpty()) {
                                    aVar2 = null;
                                } else {
                                    aVar2 = new a60.c.a(str2, str3, str4, listA);
                                }
                            }
                            if (aVar2 != null) {
                                arrayList8.add(aVar2);
                            }
                            iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "428032134")) {
                                Object[] objArr2 = new Object[3];
                                objArr2[c] = this;
                                objArr2[1] = jSONObject;
                                objArr2[2] = arrayList8;
                                iSurgeon2.surgeon$dispatch("428032134", objArr2);
                            } else {
                                try {
                                    obj16 = Result.constructor-impl(jSONObject.getJSONObject("itemDescSummaryData"));
                                } catch (Throwable th16) {
                                    obj16 = Result.constructor-impl(kotlin.g.a(th16));
                                }
                                if (Result.isFailure-impl(obj16)) {
                                    obj16 = null;
                                }
                                jSONObject5 = (JSONObject) obj16;
                                if (jSONObject5 != null) {
                                    string8 = jSONObject5.getString("titleText");
                                    if (string8 == null) {
                                        string8 = InitSecurityBridge.BLANK_STRING;
                                    }
                                    string9 = jSONObject5.getString("subTitleText");
                                    if (string9 == null) {
                                        string9 = InitSecurityBridge.BLANK_STRING;
                                    }
                                    string10 = jSONObject5.getString("viewMoreText");
                                    if (string10 == null) {
                                        string10 = InitSecurityBridge.BLANK_STRING;
                                    }
                                    try {
                                        jSONArray3 = jSONObject5.getJSONArray("summaryList");
                                        if (jSONArray3 == null) {
                                            string11 = InitSecurityBridge.BLANK_STRING;
                                        } else {
                                            sb = new StringBuilder();
                                            size2 = jSONArray3.size();
                                            for (i2 = 0; i2 < size2; i2++) {
                                                try {
                                                    obj18 = Result.constructor-impl(jSONArray3.getString(i2));
                                                } catch (Throwable th17) {
                                                    obj18 = Result.constructor-impl(kotlin.g.a(th17));
                                                }
                                                if (Result.isFailure-impl(obj18)) {
                                                    obj18 = null;
                                                }
                                                str7 = (String) obj18;
                                                if (str7 != null && str7.length() != 0) {
                                                    if (sb.length() > 0) {
                                                        sb.append("\n");
                                                    }
                                                    sb.append(str7);
                                                }
                                            }
                                            string11 = sb.toString();
                                            kotlin.jvm.internal.i.e(string11, "sb.toString()");
                                        }
                                        obj17 = Result.constructor-impl(string11);
                                    } catch (Throwable th18) {
                                        obj17 = Result.constructor-impl(kotlin.g.a(th18));
                                    }
                                    if (Result.isFailure-impl(obj17)) {
                                        obj17 = InitSecurityBridge.BLANK_STRING;
                                    }
                                    arrayList8.add(new a60.c.b(string8, string9, (String) obj17, string10));
                                }
                            }
                            iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-1562096470")) {
                                Object[] objArr3 = new Object[3];
                                objArr3[c] = this;
                                objArr3[1] = jSONObject;
                                objArr3[2] = arrayList8;
                                iSurgeon3.surgeon$dispatch("-1562096470", objArr3);
                            } else {
                                jSONArray4 = jSONObject.getJSONArray("sizeChartList");
                                if (jSONArray4 == null) {
                                    iSurgeon7 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon7, "-263064305")) {
                                        Object[] objArr4 = new Object[2];
                                        objArr4[c] = this;
                                        objArr4[1] = jSONObject;
                                        jSONArray4 = (JSONArray) iSurgeon7.surgeon$dispatch("-263064305", objArr4);
                                    } else {
                                        jSONObject7 = jSONObject.getJSONObject("sizeChart");
                                        if (jSONObject7 == null) {
                                            jSONArray4 = null;
                                        } else {
                                            jSONArray4 = new JSONArray(kotlin.collections.q.b(jSONObject7));
                                        }
                                    }
                                    if (jSONArray4 != null) {
                                        size3 = jSONArray4.size();
                                        i3 = 0;
                                        while (i3 < size3) {
                                            jSONObject6 = jSONArray4.getJSONObject(i3);
                                            if (jSONObject6 == null) {
                                                iSurgeon4 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon4, "1691729446")) {
                                                    Object[] objArr5 = new Object[2];
                                                    objArr5[c] = this;
                                                    objArr5[1] = jSONObject6;
                                                    hVar = (a60.c.h) iSurgeon4.surgeon$dispatch("1691729446", objArr5);
                                                } else {
                                                    jSONArray5 = jSONObject6.getJSONArray("columns");
                                                    iSurgeon5 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon5, "-2002741193")) {
                                                        Object[] objArr6 = new Object[2];
                                                        objArr6[c] = this;
                                                        objArr6[1] = jSONArray5;
                                                        emptyList2 = (List) iSurgeon5.surgeon$dispatch("-2002741193", objArr6);
                                                    } else {
                                                        if (jSONArray5 == null) {
                                                            emptyList2 = EmptyList.INSTANCE;
                                                        } else {
                                                            IntRange intRangeE = kotlin.ranges.h.e(0, jSONArray5.size());
                                                            arrayList4 = new ArrayList(kotlin.collections.s.m(intRangeE));
                                                            it = intRangeE.iterator();
                                                            while (it.hasNext()) {
                                                                string12 = jSONArray5.getString(it.c());
                                                                if (string12 == null) {
                                                                    string12 = InitSecurityBridge.BLANK_STRING;
                                                                }
                                                                arrayList4.add(string12);
                                                            }
                                                            emptyList = arrayList4;
                                                        }
                                                        jSONArray6 = jSONObject6.getJSONArray("rows");
                                                        iSurgeon6 = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon6, "1704929967")) {
                                                            emptyList4 = (List) iSurgeon6.surgeon$dispatch("1704929967", new Object[]{this, jSONArray6});
                                                        } else {
                                                            if (jSONArray6 == null) {
                                                                emptyList4 = EmptyList.INSTANCE;
                                                            } else {
                                                                IntRange intRangeE2 = kotlin.ranges.h.e(0, jSONArray6.size());
                                                                arrayList5 = new ArrayList(kotlin.collections.s.m(intRangeE2));
                                                                it2 = intRangeE2.iterator();
                                                                while (it2.hasNext()) {
                                                                    jSONArray7 = jSONArray6.getJSONArray(it2.c());
                                                                    if (jSONArray7 != null) {
                                                                        IntRange intRangeE3 = kotlin.ranges.h.e(0, jSONArray7.size());
                                                                        arrayList6 = new ArrayList(kotlin.collections.s.m(intRangeE3));
                                                                        it3 = intRangeE3.iterator();
                                                                        while (it3.hasNext()) {
                                                                            string13 = jSONArray7.getString(it3.c());
                                                                            if (string13 == null) {
                                                                                string13 = InitSecurityBridge.BLANK_STRING;
                                                                            }
                                                                            arrayList6.add(string13);
                                                                        }
                                                                    } else {
                                                                        arrayList6 = EmptyList.INSTANCE;
                                                                    }
                                                                    arrayList5.add(arrayList6);
                                                                }
                                                                emptyList3 = arrayList5;
                                                            }
                                                            string14 = jSONObject6.getString("title");
                                                            if (string14 == null) {
                                                                string14 = "Size chart";
                                                            }
                                                            String str34 = string14;
                                                            string15 = jSONObject6.getString("subtitle");
                                                            if (string15 == null) {
                                                                str8 = InitSecurityBridge.BLANK_STRING;
                                                            } else {
                                                                str8 = string15;
                                                            }
                                                            string16 = jSONObject6.getString("fullChartUrl");
                                                            if (string16 == null) {
                                                                str9 = InitSecurityBridge.BLANK_STRING;
                                                            } else {
                                                                str9 = string16;
                                                            }
                                                            hVar = new a60.c.h(str34, str8, emptyList, str9, emptyList3);
                                                        }
                                                        emptyList3 = emptyList4;
                                                        string14 = jSONObject6.getString("title");
                                                        if (string14 == null) {
                                                            string14 = "Size chart";
                                                        }
                                                        String str35 = string14;
                                                        string15 = jSONObject6.getString("subtitle");
                                                        if (string15 == null) {
                                                            str8 = InitSecurityBridge.BLANK_STRING;
                                                        } else {
                                                            str8 = string15;
                                                        }
                                                        string16 = jSONObject6.getString("fullChartUrl");
                                                        if (string16 == null) {
                                                            str9 = InitSecurityBridge.BLANK_STRING;
                                                        } else {
                                                            str9 = string16;
                                                        }
                                                        hVar = new a60.c.h(str35, str8, emptyList, str9, emptyList3);
                                                    }
                                                    emptyList = emptyList2;
                                                    jSONArray6 = jSONObject6.getJSONArray("rows");
                                                    iSurgeon6 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon6, "1704929967")) {
                                                        emptyList4 = (List) iSurgeon6.surgeon$dispatch("1704929967", new Object[]{this, jSONArray6});
                                                    } else {
                                                        if (jSONArray6 == null) {
                                                            emptyList4 = EmptyList.INSTANCE;
                                                        } else {
                                                            IntRange intRangeE4 = kotlin.ranges.h.e(0, jSONArray6.size());
                                                            arrayList5 = new ArrayList(kotlin.collections.s.m(intRangeE4));
                                                            it2 = intRangeE4.iterator();
                                                            while (it2.hasNext()) {
                                                                jSONArray7 = jSONArray6.getJSONArray(it2.c());
                                                                if (jSONArray7 != null) {
                                                                    IntRange intRangeE5 = kotlin.ranges.h.e(0, jSONArray7.size());
                                                                    arrayList6 = new ArrayList(kotlin.collections.s.m(intRangeE5));
                                                                    it3 = intRangeE5.iterator();
                                                                    while (it3.hasNext()) {
                                                                        string13 = jSONArray7.getString(it3.c());
                                                                        if (string13 == null) {
                                                                            string13 = InitSecurityBridge.BLANK_STRING;
                                                                        }
                                                                        arrayList6.add(string13);
                                                                    }
                                                                } else {
                                                                    arrayList6 = EmptyList.INSTANCE;
                                                                }
                                                                arrayList5.add(arrayList6);
                                                            }
                                                            emptyList3 = arrayList5;
                                                        }
                                                        string14 = jSONObject6.getString("title");
                                                        if (string14 == null) {
                                                            string14 = "Size chart";
                                                        }
                                                        String str36 = string14;
                                                        string15 = jSONObject6.getString("subtitle");
                                                        if (string15 == null) {
                                                            str8 = InitSecurityBridge.BLANK_STRING;
                                                        } else {
                                                            str8 = string15;
                                                        }
                                                        string16 = jSONObject6.getString("fullChartUrl");
                                                        if (string16 == null) {
                                                            str9 = InitSecurityBridge.BLANK_STRING;
                                                        } else {
                                                            str9 = string16;
                                                        }
                                                        hVar = new a60.c.h(str36, str8, emptyList, str9, emptyList3);
                                                    }
                                                    emptyList3 = emptyList4;
                                                    string14 = jSONObject6.getString("title");
                                                    if (string14 == null) {
                                                        string14 = "Size chart";
                                                    }
                                                    String str37 = string14;
                                                    string15 = jSONObject6.getString("subtitle");
                                                    if (string15 == null) {
                                                        str8 = InitSecurityBridge.BLANK_STRING;
                                                    } else {
                                                        str8 = string15;
                                                    }
                                                    string16 = jSONObject6.getString("fullChartUrl");
                                                    if (string16 == null) {
                                                        str9 = InitSecurityBridge.BLANK_STRING;
                                                    } else {
                                                        str9 = string16;
                                                    }
                                                    hVar = new a60.c.h(str37, str8, emptyList, str9, emptyList3);
                                                }
                                                arrayList8.add(hVar);
                                            }
                                            i3++;
                                            c = 0;
                                        }
                                    }
                                } else {
                                    size3 = jSONArray4.size();
                                    i3 = 0;
                                    while (i3 < size3) {
                                        jSONObject6 = jSONArray4.getJSONObject(i3);
                                        if (jSONObject6 == null) {
                                            iSurgeon4 = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon4, "1691729446")) {
                                                Object[] objArr7 = new Object[2];
                                                objArr7[c] = this;
                                                objArr7[1] = jSONObject6;
                                                hVar = (a60.c.h) iSurgeon4.surgeon$dispatch("1691729446", objArr7);
                                            } else {
                                                jSONArray5 = jSONObject6.getJSONArray("columns");
                                                iSurgeon5 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon5, "-2002741193")) {
                                                    Object[] objArr8 = new Object[2];
                                                    objArr8[c] = this;
                                                    objArr8[1] = jSONArray5;
                                                    emptyList2 = (List) iSurgeon5.surgeon$dispatch("-2002741193", objArr8);
                                                } else {
                                                    if (jSONArray5 == null) {
                                                        emptyList2 = EmptyList.INSTANCE;
                                                    } else {
                                                        IntRange intRangeE6 = kotlin.ranges.h.e(0, jSONArray5.size());
                                                        arrayList4 = new ArrayList(kotlin.collections.s.m(intRangeE6));
                                                        it = intRangeE6.iterator();
                                                        while (it.hasNext()) {
                                                            string12 = jSONArray5.getString(it.c());
                                                            if (string12 == null) {
                                                                string12 = InitSecurityBridge.BLANK_STRING;
                                                            }
                                                            arrayList4.add(string12);
                                                        }
                                                        emptyList = arrayList4;
                                                    }
                                                    jSONArray6 = jSONObject6.getJSONArray("rows");
                                                    iSurgeon6 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon6, "1704929967")) {
                                                        emptyList4 = (List) iSurgeon6.surgeon$dispatch("1704929967", new Object[]{this, jSONArray6});
                                                    } else {
                                                        if (jSONArray6 == null) {
                                                            emptyList4 = EmptyList.INSTANCE;
                                                        } else {
                                                            IntRange intRangeE7 = kotlin.ranges.h.e(0, jSONArray6.size());
                                                            arrayList5 = new ArrayList(kotlin.collections.s.m(intRangeE7));
                                                            it2 = intRangeE7.iterator();
                                                            while (it2.hasNext()) {
                                                                jSONArray7 = jSONArray6.getJSONArray(it2.c());
                                                                if (jSONArray7 != null) {
                                                                    IntRange intRangeE8 = kotlin.ranges.h.e(0, jSONArray7.size());
                                                                    arrayList6 = new ArrayList(kotlin.collections.s.m(intRangeE8));
                                                                    it3 = intRangeE8.iterator();
                                                                    while (it3.hasNext()) {
                                                                        string13 = jSONArray7.getString(it3.c());
                                                                        if (string13 == null) {
                                                                            string13 = InitSecurityBridge.BLANK_STRING;
                                                                        }
                                                                        arrayList6.add(string13);
                                                                    }
                                                                } else {
                                                                    arrayList6 = EmptyList.INSTANCE;
                                                                }
                                                                arrayList5.add(arrayList6);
                                                            }
                                                            emptyList3 = arrayList5;
                                                        }
                                                        string14 = jSONObject6.getString("title");
                                                        if (string14 == null) {
                                                            string14 = "Size chart";
                                                        }
                                                        String str38 = string14;
                                                        string15 = jSONObject6.getString("subtitle");
                                                        if (string15 == null) {
                                                            str8 = InitSecurityBridge.BLANK_STRING;
                                                        } else {
                                                            str8 = string15;
                                                        }
                                                        string16 = jSONObject6.getString("fullChartUrl");
                                                        if (string16 == null) {
                                                            str9 = InitSecurityBridge.BLANK_STRING;
                                                        } else {
                                                            str9 = string16;
                                                        }
                                                        hVar = new a60.c.h(str38, str8, emptyList, str9, emptyList3);
                                                    }
                                                    emptyList3 = emptyList4;
                                                    string14 = jSONObject6.getString("title");
                                                    if (string14 == null) {
                                                        string14 = "Size chart";
                                                    }
                                                    String str39 = string14;
                                                    string15 = jSONObject6.getString("subtitle");
                                                    if (string15 == null) {
                                                        str8 = InitSecurityBridge.BLANK_STRING;
                                                    } else {
                                                        str8 = string15;
                                                    }
                                                    string16 = jSONObject6.getString("fullChartUrl");
                                                    if (string16 == null) {
                                                        str9 = InitSecurityBridge.BLANK_STRING;
                                                    } else {
                                                        str9 = string16;
                                                    }
                                                    hVar = new a60.c.h(str39, str8, emptyList, str9, emptyList3);
                                                }
                                                emptyList = emptyList2;
                                                jSONArray6 = jSONObject6.getJSONArray("rows");
                                                iSurgeon6 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon6, "1704929967")) {
                                                    emptyList4 = (List) iSurgeon6.surgeon$dispatch("1704929967", new Object[]{this, jSONArray6});
                                                } else {
                                                    if (jSONArray6 == null) {
                                                        emptyList4 = EmptyList.INSTANCE;
                                                    } else {
                                                        IntRange intRangeE9 = kotlin.ranges.h.e(0, jSONArray6.size());
                                                        arrayList5 = new ArrayList(kotlin.collections.s.m(intRangeE9));
                                                        it2 = intRangeE9.iterator();
                                                        while (it2.hasNext()) {
                                                            jSONArray7 = jSONArray6.getJSONArray(it2.c());
                                                            if (jSONArray7 != null) {
                                                                IntRange intRangeE10 = kotlin.ranges.h.e(0, jSONArray7.size());
                                                                arrayList6 = new ArrayList(kotlin.collections.s.m(intRangeE10));
                                                                it3 = intRangeE10.iterator();
                                                                while (it3.hasNext()) {
                                                                    string13 = jSONArray7.getString(it3.c());
                                                                    if (string13 == null) {
                                                                        string13 = InitSecurityBridge.BLANK_STRING;
                                                                    }
                                                                    arrayList6.add(string13);
                                                                }
                                                            } else {
                                                                arrayList6 = EmptyList.INSTANCE;
                                                            }
                                                            arrayList5.add(arrayList6);
                                                        }
                                                        emptyList3 = arrayList5;
                                                    }
                                                    string14 = jSONObject6.getString("title");
                                                    if (string14 == null) {
                                                        string14 = "Size chart";
                                                    }
                                                    String str310 = string14;
                                                    string15 = jSONObject6.getString("subtitle");
                                                    if (string15 == null) {
                                                        str8 = InitSecurityBridge.BLANK_STRING;
                                                    } else {
                                                        str8 = string15;
                                                    }
                                                    string16 = jSONObject6.getString("fullChartUrl");
                                                    if (string16 == null) {
                                                        str9 = InitSecurityBridge.BLANK_STRING;
                                                    } else {
                                                        str9 = string16;
                                                    }
                                                    hVar = new a60.c.h(str310, str8, emptyList, str9, emptyList3);
                                                }
                                                emptyList3 = emptyList4;
                                                string14 = jSONObject6.getString("title");
                                                if (string14 == null) {
                                                    string14 = "Size chart";
                                                }
                                                String str311 = string14;
                                                string15 = jSONObject6.getString("subtitle");
                                                if (string15 == null) {
                                                    str8 = InitSecurityBridge.BLANK_STRING;
                                                } else {
                                                    str8 = string15;
                                                }
                                                string16 = jSONObject6.getString("fullChartUrl");
                                                if (string16 == null) {
                                                    str9 = InitSecurityBridge.BLANK_STRING;
                                                } else {
                                                    str9 = string16;
                                                }
                                                hVar = new a60.c.h(str311, str8, emptyList, str9, emptyList3);
                                            }
                                            arrayList8.add(hVar);
                                        }
                                        i3++;
                                        c = 0;
                                    }
                                }
                            }
                            obj19 = Result.constructor-impl((List) N0().X2().j().d());
                            if (Result.isFailure-impl(obj19)) {
                                obj19 = null;
                            }
                            emptyList5 = (List) obj19;
                            if (emptyList5 == null) {
                                emptyList5 = EmptyList.INSTANCE;
                            }
                            this.y = emptyList5;
                            iSurgeon8 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon8, "-997137808")) {
                                iSurgeon8.surgeon$dispatch("-997137808", new Object[]{this, emptyList5, arrayList8});
                            } else {
                                for (c60.f fVar : emptyList5) {
                                    if (fVar.h().isEmpty()) {
                                        strG = fVar.g();
                                        if (strG != null) {
                                            arrayList8.add(new a60.c.i(strG, fVar.k(), fVar.i()));
                                        }
                                    } else {
                                        it4 = fVar.h().iterator();
                                        while (it4.hasNext()) {
                                            arrayList8.add(new a60.c.i(it4.next(), fVar.k(), fVar.i()));
                                        }
                                    }
                                }
                            }
                            iSurgeon9 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon9, "-670129099")) {
                                str11 = (String) iSurgeon9.surgeon$dispatch("-670129099", new Object[]{this, jSONObject});
                            } else {
                                try {
                                    jSONObject8 = jSONObject.getJSONObject("selectedSKUPrice");
                                    if (jSONObject8 != null) {
                                        string17 = jSONObject8.getString("skuPropertyIds");
                                    } else {
                                        string17 = null;
                                    }
                                    obj20 = Result.constructor-impl(string17);
                                } catch (Throwable th19) {
                                    obj20 = Result.constructor-impl(kotlin.g.a(th19));
                                }
                                if (Result.isFailure-impl(obj20)) {
                                    obj20 = null;
                                }
                                str10 = (String) obj20;
                                if (str10 != null) {
                                    it5 = kotlin.text.w.M(str10, new String[]{","}, 0, 6).iterator();
                                    loop1: while (true) {
                                        if (it5.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it5.next();
                                        str12 = (String) next;
                                        list = this.y;
                                        if ((list instanceof Collection) || !list.isEmpty()) {
                                            it6 = list.iterator();
                                            while (it6.hasNext()) {
                                                if (kotlin.jvm.internal.i.a(((c60.f) it6.next()).k(), str12)) {
                                                    break loop1;
                                                }
                                            }
                                        }
                                    }
                                    str11 = (String) next;
                                } else {
                                    str11 = null;
                                }
                            }
                            this.z = str11;
                            iSurgeon10 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon10, "-1735825287")) {
                                iSurgeon10.surgeon$dispatch("-1735825287", new Object[]{this, jSONObject, arrayList8});
                            } else {
                                jSONArray8 = jSONObject.getJSONArray("reviews");
                                if (jSONArray8 != null) {
                                    size4 = jSONArray8.size();
                                    i4 = 0;
                                    while (i4 < size4) {
                                        try {
                                            obj21 = Result.constructor-impl(jSONArray8.getJSONObject(i4));
                                        } catch (Throwable th20) {
                                            obj21 = Result.constructor-impl(kotlin.g.a(th20));
                                        }
                                        if (Result.isFailure-impl(obj21)) {
                                            obj21 = null;
                                        }
                                        jSONObject9 = (JSONObject) obj21;
                                        if (jSONObject9 == null) {
                                            str13 = str5;
                                        } else {
                                            string18 = jSONObject9.getString("imgUrl");
                                            if (string18 == null) {
                                                string18 = InitSecurityBridge.BLANK_STRING;
                                            }
                                            str13 = str5;
                                            string19 = jSONObject9.getString(str13);
                                            if (string19 == null) {
                                                string19 = InitSecurityBridge.BLANK_STRING;
                                            }
                                            try {
                                                obj22 = Result.constructor-impl(jSONObject9.getFloat("rating"));
                                            } catch (Throwable th21) {
                                                obj22 = Result.constructor-impl(kotlin.g.a(th21));
                                            }
                                            if (Result.isFailure-impl(obj22)) {
                                                obj22 = null;
                                            }
                                            f = (Float) obj22;
                                            if (f != null) {
                                                fFloatValue = f.floatValue();
                                            } else {
                                                fFloatValue = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
                                            }
                                            arrayList8.add(new a60.c.f(string18, string19, fFloatValue));
                                        }
                                        i4++;
                                        str5 = str13;
                                    }
                                }
                            }
                            iSurgeon11 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon11, "1732281566")) {
                                iSurgeon11.surgeon$dispatch("1732281566", new Object[]{this, jSONObject, Boolean.valueOf(zEquals), arrayList8});
                            } else {
                                iSurgeon12 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon12, "-414031036")) {
                                    str15 = (String) iSurgeon12.surgeon$dispatch("-414031036", new Object[]{this, jSONObject, Boolean.valueOf(zEquals)});
                                } else {
                                    try {
                                        obj23 = Result.constructor-impl(jSONObject.getJSONObject("postSkuImages"));
                                    } catch (Throwable th22) {
                                        obj23 = Result.constructor-impl(kotlin.g.a(th22));
                                    }
                                    if (Result.isFailure-impl(obj23)) {
                                        obj23 = null;
                                    }
                                    jSONObject10 = (JSONObject) obj23;
                                    if (jSONObject10 == null) {
                                        str15 = null;
                                    } else {
                                        if (zEquals) {
                                            str14 = "long";
                                        } else {
                                            str14 = "standard";
                                        }
                                        try {
                                            jSONArray9 = jSONObject10.getJSONArray(str14);
                                            if (jSONArray9 != null) {
                                                string20 = jSONArray9.getString(0);
                                            } else {
                                                string20 = null;
                                            }
                                            obj24 = Result.constructor-impl(string20);
                                        } catch (Throwable th23) {
                                            obj24 = Result.constructor-impl(kotlin.g.a(th23));
                                        }
                                        if (Result.isFailure-impl(obj24)) {
                                            obj24 = null;
                                        }
                                        str15 = (String) obj24;
                                    }
                                }
                                if (str15 != null && str15.length() != 0) {
                                    arrayList8.add(new a60.c.d(str15));
                                }
                            }
                            iSurgeon13 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon13, "-808397582")) {
                                iSurgeon13.surgeon$dispatch("-808397582", new Object[]{this, arrayList8});
                            } else {
                                try {
                                    obj25 = Result.constructor-impl(OrangeConfig.getInstance().getConfig("detail_head_recommend_switch", "enable_recommend", "true"));
                                } catch (Throwable th24) {
                                    obj25 = Result.constructor-impl(kotlin.g.a(th24));
                                }
                                if (Result.isFailure-impl(obj25)) {
                                    obj25 = null;
                                }
                                if (kotlin.jvm.internal.i.a(obj25, "true") && !N0().o3() && !N0().s3() && !N0().t3() && !N0().n3()) {
                                    arrayList8.add(new a60.c.e(N0().c3().b()));
                                }
                            }
                            this.g = arrayList8;
                            this.h = zEquals;
                            this.j = jSONObject.getString("energyLabelImageUrl");
                            this.k = jSONObject.getString("energyPopupUrl");
                            obj26 = Result.constructor-impl(jSONObject.getJSONArray("pushOrderPoints"));
                            if (Result.isFailure-impl(obj26)) {
                                obj26 = null;
                            }
                            this.l = (JSONArray) obj26;
                            integer = jSONObject.getInteger("sellPointFlipDuration");
                            if (integer != null) {
                                iIntValue = integer.intValue();
                            } else {
                                iIntValue = SecExceptionCode.SEC_ERROR_ORANGE;
                            }
                            this.m = iIntValue;
                            kotlin.jvm.internal.i.a(jSONObject.getString("showColorTab"), "true");
                            obj27 = Result.constructor-impl((String) N0().X2().z().d());
                            if (Result.isFailure-impl(obj27)) {
                                obj27 = null;
                            }
                            string21 = (String) obj27;
                            if (string21 == null) {
                                string21 = jSONObject.getString("skuPropertyName");
                            }
                            this.i = string21;
                            this.t = string21;
                            obj28 = Result.constructor-impl((JSONObject) N0().r2().d());
                            if (Result.isFailure-impl(obj28)) {
                                obj28 = null;
                            }
                            jSONObject11 = (JSONObject) obj28;
                            if (jSONObject11 != null) {
                                try {
                                    jSONObject12 = jSONObject11.getJSONObject("i18n");
                                } catch (Throwable th25) {
                                    obj29 = Result.constructor-impl(kotlin.g.a(th25));
                                }
                            } else {
                                jSONObject12 = null;
                            }
                            obj29 = Result.constructor-impl(jSONObject12);
                            if (Result.isFailure-impl(obj29)) {
                                obj29 = null;
                            }
                            jSONObject13 = (JSONObject) obj29;
                            if (jSONObject13 != null) {
                                string22 = jSONObject13.getString("items_text");
                            } else {
                                string22 = null;
                            }
                            this.n = string22;
                            if (jSONObject13 != null) {
                                string23 = jSONObject13.getString("summary_text");
                            } else {
                                string23 = null;
                            }
                            this.o = string23;
                            if (jSONObject13 != null) {
                                string24 = jSONObject13.getString("size_text");
                            } else {
                                string24 = null;
                            }
                            this.p = string24;
                            if (jSONObject13 != null) {
                                string25 = jSONObject13.getString("outfit_text");
                            } else {
                                string25 = null;
                            }
                            this.q = string25;
                            if (jSONObject13 != null) {
                                string26 = jSONObject13.getString("reviews_text");
                            } else {
                                string26 = null;
                            }
                            this.r = string26;
                            if (jSONObject13 != null) {
                                string27 = jSONObject13.getString("headerPic@ReviewTag");
                            } else {
                                string27 = null;
                            }
                            this.s = string27;
                            this.u = 0;
                            this.v = HeaderTabType.Items;
                            this.w = null;
                            this.x = false;
                        }
                        iSurgeon18.surgeon$dispatch("751364639", new Object[]{this, jSONObject, arrayList8});
                        obj27 = Result.constructor-impl((String) N0().X2().z().d());
                    } catch (Throwable th26) {
                        obj27 = Result.constructor-impl(kotlin.g.a(th26));
                    }
                    obj26 = Result.constructor-impl(jSONObject.getJSONArray("pushOrderPoints"));
                } catch (Throwable th27) {
                    obj26 = Result.constructor-impl(kotlin.g.a(th27));
                }
                obj19 = Result.constructor-impl((List) N0().X2().j().d());
            } catch (Throwable th28) {
                obj19 = Result.constructor-impl(kotlin.g.a(th28));
            }
            obj28 = Result.constructor-impl((JSONObject) N0().r2().d());
        } catch (Throwable th29) {
            obj28 = Result.constructor-impl(kotlin.g.a(th29));
        }
        c = 0;
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1452226659")) {
            Object[] objArr9 = new Object[2];
            objArr9[c] = this;
            objArr9[1] = jSONObject;
            aVar2 = (a60.c.a) iSurgeon.surgeon$dispatch("1452226659", objArr9);
            zEquals = zEquals;
            str5 = "buyerFeedback";
        } else {
            obj13 = Result.constructor-impl(jSONObject.getJSONObject("aiGuideSummary"));
            if (Result.isFailure-impl(obj13)) {
                obj13 = null;
            }
            jSONObject3 = (JSONObject) obj13;
            arrayList3 = new ArrayList();
            if (jSONObject3 != null) {
                string = jSONObject3.getString("title");
            } else {
                string = null;
            }
            if (string == null) {
                str2 = InitSecurityBridge.BLANK_STRING;
            } else {
                str2 = string;
            }
            if (jSONObject3 != null) {
                string2 = jSONObject3.getString("subTitle");
            } else {
                string2 = null;
            }
            if (string2 == null) {
                str3 = InitSecurityBridge.BLANK_STRING;
            } else {
                str3 = string2;
            }
            if (jSONObject3 != null) {
                string3 = jSONObject3.getString("actionTarget");
            } else {
                string3 = null;
            }
            if (string3 == null) {
                str4 = InitSecurityBridge.BLANK_STRING;
            } else {
                str4 = string3;
            }
            if (jSONObject3 != null) {
                jSONArray = jSONObject3.getJSONArray("factors");
            } else {
                jSONArray = null;
            }
            obj14 = Result.constructor-impl(jSONArray);
            if (Result.isFailure-impl(obj14)) {
                obj14 = null;
            }
            jSONArray2 = (JSONArray) obj14;
            if (jSONArray2 != null) {
                size = jSONArray2.size();
                i = 0;
                while (i < size) {
                    obj15 = Result.constructor-impl(jSONArray2.getJSONObject(i));
                    if (Result.isFailure-impl(obj15)) {
                        obj15 = null;
                    }
                    jSONObject4 = (JSONObject) obj15;
                    if (jSONObject4 != null) {
                        string4 = jSONObject4.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
                        if (string4 == null) {
                            string4 = InitSecurityBridge.BLANK_STRING;
                        }
                        string5 = jSONObject4.getString("rawText");
                        if (string5 == null) {
                            string5 = InitSecurityBridge.BLANK_STRING;
                        }
                        string6 = jSONObject4.getString(str19);
                        if (string6 == null) {
                            str6 = InitSecurityBridge.BLANK_STRING;
                        } else {
                            str6 = string6;
                        }
                        string7 = jSONObject4.getString(AEDetailRichTextBannerItem.TYPE_ICON);
                        if (string7 == null) {
                            string7 = InitSecurityBridge.BLANK_STRING;
                        }
                        arrayList3.add(new a60.c.a.C0000a(string4, string5, str6, string7));
                    }
                    i++;
                    size = size;
                    jSONArray2 = jSONArray2;
                    str18 = str18;
                    str19 = str19;
                }
            }
            str5 = str18;
            a aVar4 = E;
            List listA2 = aVar4.a(arrayList3, aVar4.c("true".equals(jSONObject.getString("showLongImage"))));
            if (jSONObject3 != null) {
                aVar2 = null;
            } else {
                aVar2 = null;
            }
        }
        if (aVar2 != null) {
            arrayList8.add(aVar2);
        }
        iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "428032134")) {
            Object[] objArr10 = new Object[3];
            objArr10[c] = this;
            objArr10[1] = jSONObject;
            objArr10[2] = arrayList8;
            iSurgeon2.surgeon$dispatch("428032134", objArr10);
        } else {
            obj16 = Result.constructor-impl(jSONObject.getJSONObject("itemDescSummaryData"));
            if (Result.isFailure-impl(obj16)) {
                obj16 = null;
            }
            jSONObject5 = (JSONObject) obj16;
            if (jSONObject5 != null) {
                string8 = jSONObject5.getString("titleText");
                if (string8 == null) {
                    string8 = InitSecurityBridge.BLANK_STRING;
                }
                string9 = jSONObject5.getString("subTitleText");
                if (string9 == null) {
                    string9 = InitSecurityBridge.BLANK_STRING;
                }
                string10 = jSONObject5.getString("viewMoreText");
                if (string10 == null) {
                    string10 = InitSecurityBridge.BLANK_STRING;
                }
                jSONArray3 = jSONObject5.getJSONArray("summaryList");
                if (jSONArray3 == null) {
                    string11 = InitSecurityBridge.BLANK_STRING;
                } else {
                    sb = new StringBuilder();
                    size2 = jSONArray3.size();
                    while (i2 < size2) {
                        obj18 = Result.constructor-impl(jSONArray3.getString(i2));
                        if (Result.isFailure-impl(obj18)) {
                            obj18 = null;
                        }
                        str7 = (String) obj18;
                        if (str7 != null) {
                            if (sb.length() > 0) {
                                sb.append("\n");
                            }
                            sb.append(str7);
                        }
                    }
                    string11 = sb.toString();
                    kotlin.jvm.internal.i.e(string11, "sb.toString()");
                }
                obj17 = Result.constructor-impl(string11);
                if (Result.isFailure-impl(obj17)) {
                    obj17 = InitSecurityBridge.BLANK_STRING;
                }
                arrayList8.add(new a60.c.b(string8, string9, (String) obj17, string10));
            }
        }
        iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1562096470")) {
            Object[] objArr11 = new Object[3];
            objArr11[c] = this;
            objArr11[1] = jSONObject;
            objArr11[2] = arrayList8;
            iSurgeon3.surgeon$dispatch("-1562096470", objArr11);
        } else {
            jSONArray4 = jSONObject.getJSONArray("sizeChartList");
            if (jSONArray4 == null) {
                iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-263064305")) {
                    Object[] objArr12 = new Object[2];
                    objArr12[c] = this;
                    objArr12[1] = jSONObject;
                    jSONArray4 = (JSONArray) iSurgeon7.surgeon$dispatch("-263064305", objArr12);
                } else {
                    jSONObject7 = jSONObject.getJSONObject("sizeChart");
                    if (jSONObject7 == null) {
                        jSONArray4 = null;
                    } else {
                        jSONArray4 = new JSONArray(kotlin.collections.q.b(jSONObject7));
                    }
                }
                if (jSONArray4 != null) {
                    size3 = jSONArray4.size();
                    i3 = 0;
                    while (i3 < size3) {
                        jSONObject6 = jSONArray4.getJSONObject(i3);
                        if (jSONObject6 == null) {
                            iSurgeon4 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon4, "1691729446")) {
                                Object[] objArr13 = new Object[2];
                                objArr13[c] = this;
                                objArr13[1] = jSONObject6;
                                hVar = (a60.c.h) iSurgeon4.surgeon$dispatch("1691729446", objArr13);
                            } else {
                                jSONArray5 = jSONObject6.getJSONArray("columns");
                                iSurgeon5 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon5, "-2002741193")) {
                                    Object[] objArr14 = new Object[2];
                                    objArr14[c] = this;
                                    objArr14[1] = jSONArray5;
                                    emptyList2 = (List) iSurgeon5.surgeon$dispatch("-2002741193", objArr14);
                                } else {
                                    if (jSONArray5 == null) {
                                        emptyList2 = EmptyList.INSTANCE;
                                    } else {
                                        IntRange intRangeE11 = kotlin.ranges.h.e(0, jSONArray5.size());
                                        arrayList4 = new ArrayList(kotlin.collections.s.m(intRangeE11));
                                        it = intRangeE11.iterator();
                                        while (it.hasNext()) {
                                            string12 = jSONArray5.getString(it.c());
                                            if (string12 == null) {
                                                string12 = InitSecurityBridge.BLANK_STRING;
                                            }
                                            arrayList4.add(string12);
                                        }
                                        emptyList = arrayList4;
                                    }
                                    jSONArray6 = jSONObject6.getJSONArray("rows");
                                    iSurgeon6 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon6, "1704929967")) {
                                        emptyList4 = (List) iSurgeon6.surgeon$dispatch("1704929967", new Object[]{this, jSONArray6});
                                    } else {
                                        if (jSONArray6 == null) {
                                            emptyList4 = EmptyList.INSTANCE;
                                        } else {
                                            IntRange intRangeE12 = kotlin.ranges.h.e(0, jSONArray6.size());
                                            arrayList5 = new ArrayList(kotlin.collections.s.m(intRangeE12));
                                            it2 = intRangeE12.iterator();
                                            while (it2.hasNext()) {
                                                jSONArray7 = jSONArray6.getJSONArray(it2.c());
                                                if (jSONArray7 != null) {
                                                    IntRange intRangeE13 = kotlin.ranges.h.e(0, jSONArray7.size());
                                                    arrayList6 = new ArrayList(kotlin.collections.s.m(intRangeE13));
                                                    it3 = intRangeE13.iterator();
                                                    while (it3.hasNext()) {
                                                        string13 = jSONArray7.getString(it3.c());
                                                        if (string13 == null) {
                                                            string13 = InitSecurityBridge.BLANK_STRING;
                                                        }
                                                        arrayList6.add(string13);
                                                    }
                                                } else {
                                                    arrayList6 = EmptyList.INSTANCE;
                                                }
                                                arrayList5.add(arrayList6);
                                            }
                                            emptyList3 = arrayList5;
                                        }
                                        string14 = jSONObject6.getString("title");
                                        if (string14 == null) {
                                            string14 = "Size chart";
                                        }
                                        String str312 = string14;
                                        string15 = jSONObject6.getString("subtitle");
                                        if (string15 == null) {
                                            str8 = InitSecurityBridge.BLANK_STRING;
                                        } else {
                                            str8 = string15;
                                        }
                                        string16 = jSONObject6.getString("fullChartUrl");
                                        if (string16 == null) {
                                            str9 = InitSecurityBridge.BLANK_STRING;
                                        } else {
                                            str9 = string16;
                                        }
                                        hVar = new a60.c.h(str312, str8, emptyList, str9, emptyList3);
                                    }
                                    emptyList3 = emptyList4;
                                    string14 = jSONObject6.getString("title");
                                    if (string14 == null) {
                                        string14 = "Size chart";
                                    }
                                    String str313 = string14;
                                    string15 = jSONObject6.getString("subtitle");
                                    if (string15 == null) {
                                        str8 = InitSecurityBridge.BLANK_STRING;
                                    } else {
                                        str8 = string15;
                                    }
                                    string16 = jSONObject6.getString("fullChartUrl");
                                    if (string16 == null) {
                                        str9 = InitSecurityBridge.BLANK_STRING;
                                    } else {
                                        str9 = string16;
                                    }
                                    hVar = new a60.c.h(str313, str8, emptyList, str9, emptyList3);
                                }
                                emptyList = emptyList2;
                                jSONArray6 = jSONObject6.getJSONArray("rows");
                                iSurgeon6 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon6, "1704929967")) {
                                    emptyList4 = (List) iSurgeon6.surgeon$dispatch("1704929967", new Object[]{this, jSONArray6});
                                } else {
                                    if (jSONArray6 == null) {
                                        emptyList4 = EmptyList.INSTANCE;
                                    } else {
                                        IntRange intRangeE14 = kotlin.ranges.h.e(0, jSONArray6.size());
                                        arrayList5 = new ArrayList(kotlin.collections.s.m(intRangeE14));
                                        it2 = intRangeE14.iterator();
                                        while (it2.hasNext()) {
                                            jSONArray7 = jSONArray6.getJSONArray(it2.c());
                                            if (jSONArray7 != null) {
                                                IntRange intRangeE15 = kotlin.ranges.h.e(0, jSONArray7.size());
                                                arrayList6 = new ArrayList(kotlin.collections.s.m(intRangeE15));
                                                it3 = intRangeE15.iterator();
                                                while (it3.hasNext()) {
                                                    string13 = jSONArray7.getString(it3.c());
                                                    if (string13 == null) {
                                                        string13 = InitSecurityBridge.BLANK_STRING;
                                                    }
                                                    arrayList6.add(string13);
                                                }
                                            } else {
                                                arrayList6 = EmptyList.INSTANCE;
                                            }
                                            arrayList5.add(arrayList6);
                                        }
                                        emptyList3 = arrayList5;
                                    }
                                    string14 = jSONObject6.getString("title");
                                    if (string14 == null) {
                                        string14 = "Size chart";
                                    }
                                    String str314 = string14;
                                    string15 = jSONObject6.getString("subtitle");
                                    if (string15 == null) {
                                        str8 = InitSecurityBridge.BLANK_STRING;
                                    } else {
                                        str8 = string15;
                                    }
                                    string16 = jSONObject6.getString("fullChartUrl");
                                    if (string16 == null) {
                                        str9 = InitSecurityBridge.BLANK_STRING;
                                    } else {
                                        str9 = string16;
                                    }
                                    hVar = new a60.c.h(str314, str8, emptyList, str9, emptyList3);
                                }
                                emptyList3 = emptyList4;
                                string14 = jSONObject6.getString("title");
                                if (string14 == null) {
                                    string14 = "Size chart";
                                }
                                String str315 = string14;
                                string15 = jSONObject6.getString("subtitle");
                                if (string15 == null) {
                                    str8 = InitSecurityBridge.BLANK_STRING;
                                } else {
                                    str8 = string15;
                                }
                                string16 = jSONObject6.getString("fullChartUrl");
                                if (string16 == null) {
                                    str9 = InitSecurityBridge.BLANK_STRING;
                                } else {
                                    str9 = string16;
                                }
                                hVar = new a60.c.h(str315, str8, emptyList, str9, emptyList3);
                            }
                            arrayList8.add(hVar);
                        }
                        i3++;
                        c = 0;
                    }
                }
            } else {
                size3 = jSONArray4.size();
                i3 = 0;
                while (i3 < size3) {
                    jSONObject6 = jSONArray4.getJSONObject(i3);
                    if (jSONObject6 == null) {
                        iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "1691729446")) {
                            Object[] objArr15 = new Object[2];
                            objArr15[c] = this;
                            objArr15[1] = jSONObject6;
                            hVar = (a60.c.h) iSurgeon4.surgeon$dispatch("1691729446", objArr15);
                        } else {
                            jSONArray5 = jSONObject6.getJSONArray("columns");
                            iSurgeon5 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon5, "-2002741193")) {
                                Object[] objArr16 = new Object[2];
                                objArr16[c] = this;
                                objArr16[1] = jSONArray5;
                                emptyList2 = (List) iSurgeon5.surgeon$dispatch("-2002741193", objArr16);
                            } else {
                                if (jSONArray5 == null) {
                                    emptyList2 = EmptyList.INSTANCE;
                                } else {
                                    IntRange intRangeE16 = kotlin.ranges.h.e(0, jSONArray5.size());
                                    arrayList4 = new ArrayList(kotlin.collections.s.m(intRangeE16));
                                    it = intRangeE16.iterator();
                                    while (it.hasNext()) {
                                        string12 = jSONArray5.getString(it.c());
                                        if (string12 == null) {
                                            string12 = InitSecurityBridge.BLANK_STRING;
                                        }
                                        arrayList4.add(string12);
                                    }
                                    emptyList = arrayList4;
                                }
                                jSONArray6 = jSONObject6.getJSONArray("rows");
                                iSurgeon6 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon6, "1704929967")) {
                                    emptyList4 = (List) iSurgeon6.surgeon$dispatch("1704929967", new Object[]{this, jSONArray6});
                                } else {
                                    if (jSONArray6 == null) {
                                        emptyList4 = EmptyList.INSTANCE;
                                    } else {
                                        IntRange intRangeE17 = kotlin.ranges.h.e(0, jSONArray6.size());
                                        arrayList5 = new ArrayList(kotlin.collections.s.m(intRangeE17));
                                        it2 = intRangeE17.iterator();
                                        while (it2.hasNext()) {
                                            jSONArray7 = jSONArray6.getJSONArray(it2.c());
                                            if (jSONArray7 != null) {
                                                IntRange intRangeE18 = kotlin.ranges.h.e(0, jSONArray7.size());
                                                arrayList6 = new ArrayList(kotlin.collections.s.m(intRangeE18));
                                                it3 = intRangeE18.iterator();
                                                while (it3.hasNext()) {
                                                    string13 = jSONArray7.getString(it3.c());
                                                    if (string13 == null) {
                                                        string13 = InitSecurityBridge.BLANK_STRING;
                                                    }
                                                    arrayList6.add(string13);
                                                }
                                            } else {
                                                arrayList6 = EmptyList.INSTANCE;
                                            }
                                            arrayList5.add(arrayList6);
                                        }
                                        emptyList3 = arrayList5;
                                    }
                                    string14 = jSONObject6.getString("title");
                                    if (string14 == null) {
                                        string14 = "Size chart";
                                    }
                                    String str316 = string14;
                                    string15 = jSONObject6.getString("subtitle");
                                    if (string15 == null) {
                                        str8 = InitSecurityBridge.BLANK_STRING;
                                    } else {
                                        str8 = string15;
                                    }
                                    string16 = jSONObject6.getString("fullChartUrl");
                                    if (string16 == null) {
                                        str9 = InitSecurityBridge.BLANK_STRING;
                                    } else {
                                        str9 = string16;
                                    }
                                    hVar = new a60.c.h(str316, str8, emptyList, str9, emptyList3);
                                }
                                emptyList3 = emptyList4;
                                string14 = jSONObject6.getString("title");
                                if (string14 == null) {
                                    string14 = "Size chart";
                                }
                                String str317 = string14;
                                string15 = jSONObject6.getString("subtitle");
                                if (string15 == null) {
                                    str8 = InitSecurityBridge.BLANK_STRING;
                                } else {
                                    str8 = string15;
                                }
                                string16 = jSONObject6.getString("fullChartUrl");
                                if (string16 == null) {
                                    str9 = InitSecurityBridge.BLANK_STRING;
                                } else {
                                    str9 = string16;
                                }
                                hVar = new a60.c.h(str317, str8, emptyList, str9, emptyList3);
                            }
                            emptyList = emptyList2;
                            jSONArray6 = jSONObject6.getJSONArray("rows");
                            iSurgeon6 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon6, "1704929967")) {
                                emptyList4 = (List) iSurgeon6.surgeon$dispatch("1704929967", new Object[]{this, jSONArray6});
                            } else {
                                if (jSONArray6 == null) {
                                    emptyList4 = EmptyList.INSTANCE;
                                } else {
                                    IntRange intRangeE19 = kotlin.ranges.h.e(0, jSONArray6.size());
                                    arrayList5 = new ArrayList(kotlin.collections.s.m(intRangeE19));
                                    it2 = intRangeE19.iterator();
                                    while (it2.hasNext()) {
                                        jSONArray7 = jSONArray6.getJSONArray(it2.c());
                                        if (jSONArray7 != null) {
                                            IntRange intRangeE110 = kotlin.ranges.h.e(0, jSONArray7.size());
                                            arrayList6 = new ArrayList(kotlin.collections.s.m(intRangeE110));
                                            it3 = intRangeE110.iterator();
                                            while (it3.hasNext()) {
                                                string13 = jSONArray7.getString(it3.c());
                                                if (string13 == null) {
                                                    string13 = InitSecurityBridge.BLANK_STRING;
                                                }
                                                arrayList6.add(string13);
                                            }
                                        } else {
                                            arrayList6 = EmptyList.INSTANCE;
                                        }
                                        arrayList5.add(arrayList6);
                                    }
                                    emptyList3 = arrayList5;
                                }
                                string14 = jSONObject6.getString("title");
                                if (string14 == null) {
                                    string14 = "Size chart";
                                }
                                String str318 = string14;
                                string15 = jSONObject6.getString("subtitle");
                                if (string15 == null) {
                                    str8 = InitSecurityBridge.BLANK_STRING;
                                } else {
                                    str8 = string15;
                                }
                                string16 = jSONObject6.getString("fullChartUrl");
                                if (string16 == null) {
                                    str9 = InitSecurityBridge.BLANK_STRING;
                                } else {
                                    str9 = string16;
                                }
                                hVar = new a60.c.h(str318, str8, emptyList, str9, emptyList3);
                            }
                            emptyList3 = emptyList4;
                            string14 = jSONObject6.getString("title");
                            if (string14 == null) {
                                string14 = "Size chart";
                            }
                            String str319 = string14;
                            string15 = jSONObject6.getString("subtitle");
                            if (string15 == null) {
                                str8 = InitSecurityBridge.BLANK_STRING;
                            } else {
                                str8 = string15;
                            }
                            string16 = jSONObject6.getString("fullChartUrl");
                            if (string16 == null) {
                                str9 = InitSecurityBridge.BLANK_STRING;
                            } else {
                                str9 = string16;
                            }
                            hVar = new a60.c.h(str319, str8, emptyList, str9, emptyList3);
                        }
                        arrayList8.add(hVar);
                    }
                    i3++;
                    c = 0;
                }
            }
        }
        if (Result.isFailure-impl(obj19)) {
            obj19 = null;
        }
        emptyList5 = (List) obj19;
        if (emptyList5 == null) {
            emptyList5 = EmptyList.INSTANCE;
        }
        this.y = emptyList5;
        iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "-997137808")) {
            iSurgeon8.surgeon$dispatch("-997137808", new Object[]{this, emptyList5, arrayList8});
        } else {
            while (r0.hasNext()) {
                if (fVar.h().isEmpty()) {
                    it4 = fVar.h().iterator();
                    while (it4.hasNext()) {
                        arrayList8.add(new a60.c.i(it4.next(), fVar.k(), fVar.i()));
                    }
                } else {
                    strG = fVar.g();
                    if (strG != null) {
                        arrayList8.add(new a60.c.i(strG, fVar.k(), fVar.i()));
                    }
                }
            }
        }
        iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "-670129099")) {
            str11 = (String) iSurgeon9.surgeon$dispatch("-670129099", new Object[]{this, jSONObject});
        } else {
            jSONObject8 = jSONObject.getJSONObject("selectedSKUPrice");
            if (jSONObject8 != null) {
                string17 = jSONObject8.getString("skuPropertyIds");
            } else {
                string17 = null;
            }
            obj20 = Result.constructor-impl(string17);
            if (Result.isFailure-impl(obj20)) {
                obj20 = null;
            }
            str10 = (String) obj20;
            if (str10 != null) {
                it5 = kotlin.text.w.M(str10, new String[]{","}, 0, 6).iterator();
                loop1: while (true) {
                    if (it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                    str12 = (String) next;
                    list = this.y;
                    if (list instanceof Collection) {
                    }
                    it6 = list.iterator();
                    while (it6.hasNext()) {
                        if (kotlin.jvm.internal.i.a(((c60.f) it6.next()).k(), str12)) {
                            break loop1;
                            break loop1;
                        }
                    }
                }
                str11 = (String) next;
            } else {
                str11 = null;
            }
        }
        this.z = str11;
        iSurgeon10 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon10, "-1735825287")) {
            iSurgeon10.surgeon$dispatch("-1735825287", new Object[]{this, jSONObject, arrayList8});
        } else {
            jSONArray8 = jSONObject.getJSONArray("reviews");
            if (jSONArray8 != null) {
                size4 = jSONArray8.size();
                i4 = 0;
                while (i4 < size4) {
                    obj21 = Result.constructor-impl(jSONArray8.getJSONObject(i4));
                    if (Result.isFailure-impl(obj21)) {
                        obj21 = null;
                    }
                    jSONObject9 = (JSONObject) obj21;
                    if (jSONObject9 == null) {
                        str13 = str5;
                    } else {
                        string18 = jSONObject9.getString("imgUrl");
                        if (string18 == null) {
                            string18 = InitSecurityBridge.BLANK_STRING;
                        }
                        str13 = str5;
                        string19 = jSONObject9.getString(str13);
                        if (string19 == null) {
                            string19 = InitSecurityBridge.BLANK_STRING;
                        }
                        obj22 = Result.constructor-impl(jSONObject9.getFloat("rating"));
                        if (Result.isFailure-impl(obj22)) {
                            obj22 = null;
                        }
                        f = (Float) obj22;
                        if (f != null) {
                            fFloatValue = f.floatValue();
                        } else {
                            fFloatValue = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
                        }
                        arrayList8.add(new a60.c.f(string18, string19, fFloatValue));
                    }
                    i4++;
                    str5 = str13;
                }
            }
        }
        iSurgeon11 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon11, "1732281566")) {
            iSurgeon11.surgeon$dispatch("1732281566", new Object[]{this, jSONObject, Boolean.valueOf(zEquals), arrayList8});
        } else {
            iSurgeon12 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon12, "-414031036")) {
                str15 = (String) iSurgeon12.surgeon$dispatch("-414031036", new Object[]{this, jSONObject, Boolean.valueOf(zEquals)});
            } else {
                obj23 = Result.constructor-impl(jSONObject.getJSONObject("postSkuImages"));
                if (Result.isFailure-impl(obj23)) {
                    obj23 = null;
                }
                jSONObject10 = (JSONObject) obj23;
                if (jSONObject10 == null) {
                    str15 = null;
                } else {
                    if (zEquals) {
                        str14 = "long";
                    } else {
                        str14 = "standard";
                    }
                    jSONArray9 = jSONObject10.getJSONArray(str14);
                    if (jSONArray9 != null) {
                        string20 = jSONArray9.getString(0);
                    } else {
                        string20 = null;
                    }
                    obj24 = Result.constructor-impl(string20);
                    if (Result.isFailure-impl(obj24)) {
                        obj24 = null;
                    }
                    str15 = (String) obj24;
                }
            }
            if (str15 != null) {
                arrayList8.add(new a60.c.d(str15));
            }
        }
        iSurgeon13 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon13, "-808397582")) {
            iSurgeon13.surgeon$dispatch("-808397582", new Object[]{this, arrayList8});
        } else {
            obj25 = Result.constructor-impl(OrangeConfig.getInstance().getConfig("detail_head_recommend_switch", "enable_recommend", "true"));
            if (Result.isFailure-impl(obj25)) {
                obj25 = null;
            }
            if (kotlin.jvm.internal.i.a(obj25, "true")) {
                arrayList8.add(new a60.c.e(N0().c3().b()));
            }
        }
        this.g = arrayList8;
        this.h = zEquals;
        this.j = jSONObject.getString("energyLabelImageUrl");
        this.k = jSONObject.getString("energyPopupUrl");
        if (Result.isFailure-impl(obj26)) {
            obj26 = null;
        }
        this.l = (JSONArray) obj26;
        integer = jSONObject.getInteger("sellPointFlipDuration");
        if (integer != null) {
            iIntValue = integer.intValue();
        } else {
            iIntValue = SecExceptionCode.SEC_ERROR_ORANGE;
        }
        this.m = iIntValue;
        kotlin.jvm.internal.i.a(jSONObject.getString("showColorTab"), "true");
        if (Result.isFailure-impl(obj27)) {
            obj27 = null;
        }
        string21 = (String) obj27;
        if (string21 == null) {
            string21 = jSONObject.getString("skuPropertyName");
        }
        this.i = string21;
        this.t = string21;
        if (Result.isFailure-impl(obj28)) {
            obj28 = null;
        }
        jSONObject11 = (JSONObject) obj28;
        if (jSONObject11 != null) {
            jSONObject12 = jSONObject11.getJSONObject("i18n");
        } else {
            jSONObject12 = null;
        }
        obj29 = Result.constructor-impl(jSONObject12);
        if (Result.isFailure-impl(obj29)) {
            obj29 = null;
        }
        jSONObject13 = (JSONObject) obj29;
        if (jSONObject13 != null) {
            string22 = jSONObject13.getString("items_text");
        } else {
            string22 = null;
        }
        this.n = string22;
        if (jSONObject13 != null) {
            string23 = jSONObject13.getString("summary_text");
        } else {
            string23 = null;
        }
        this.o = string23;
        if (jSONObject13 != null) {
            string24 = jSONObject13.getString("size_text");
        } else {
            string24 = null;
        }
        this.p = string24;
        if (jSONObject13 != null) {
            string25 = jSONObject13.getString("outfit_text");
        } else {
            string25 = null;
        }
        this.q = string25;
        if (jSONObject13 != null) {
            string26 = jSONObject13.getString("reviews_text");
        } else {
            string26 = null;
        }
        this.r = string26;
        if (jSONObject13 != null) {
            string27 = jSONObject13.getString("headerPic@ReviewTag");
        } else {
            string27 = null;
        }
        this.s = string27;
        this.u = 0;
        this.v = HeaderTabType.Items;
        this.w = null;
        this.x = false;
    }

    public final void B1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1461230198")) {
            iSurgeon.surgeon$dispatch("-1461230198", new Object[]{this});
        } else {
            this.B = true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.List] */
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
    public final Integer C1(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1574937765")) {
            return (Integer) iSurgeon.surgeon$dispatch("-1574937765", new Object[]{this, Integer.valueOf(i)});
        }
        String str = this.z;
        int i2 = -1;
        if (str != null) {
            int i3 = 0;
            for (a60.c cVar : this.g) {
                if ((cVar instanceof a60.c.i) && kotlin.jvm.internal.i.a(((a60.c.i) cVar).a(), str)) {
                    i2 = i3;
                    break;
                }
                i3++;
            }
        }
        int size = this.g.size() - 1;
        if (size < 0) {
            size = 0;
        }
        this.u = kotlin.ranges.h.b(i, 0, size);
        if (i2 >= 0) {
            this.u = i2;
        }
        this.v = V0(this.u, this.g);
        this.w = U0(this.w, this.u, this.g);
        T0(kotlin.collections.y.J(this.u, (List) this.g) instanceof a60.c.e);
        if (i2 < 0 || i2 == i) {
            return null;
        }
        return Integer.valueOf(i2);
    }

    public final void D1(@Nullable kv1.l<? super kv1.a<kotlin.l>, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2132238749")) {
            iSurgeon.surgeon$dispatch("2132238749", new Object[]{this, lVar});
        } else {
            N0().x4(lVar);
        }
    }

    public final void T0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1868407950")) {
            iSurgeon.surgeon$dispatch("-1868407950", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        boolean z2 = this.x;
        this.x = z;
        if (z != z2) {
            DetailStoreRcmdManager detailStoreRcmdManagerA = N0().c3().a(null);
            if (z) {
                if (detailStoreRcmdManagerA != null) {
                    detailStoreRcmdManagerA.onShowTopStoreRcmd();
                }
            } else if (detailStoreRcmdManagerA != null) {
                detailStoreRcmdManagerA.onHideTopStoreRcmd();
            }
        }
        if (N0().c3().b()) {
            N0().T3(z);
        }
    }

    public final String U0(String str, int i, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1681113167")) {
            return (String) iSurgeon.surgeon$dispatch("-1681113167", new Object[]{this, list, Integer.valueOf(i), str});
        }
        a60.c cVar = (a60.c) kotlin.collections.y.J(i, list);
        return cVar instanceof a60.c.i ? ((a60.c.i) cVar).b() : str;
    }

    public final HeaderTabType V0(int i, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1695599442")) {
            return (HeaderTabType) iSurgeon.surgeon$dispatch("-1695599442", new Object[]{this, list, Integer.valueOf(i)});
        }
        a60.c cVar = (a60.c) kotlin.collections.y.J(i, list);
        if (cVar instanceof a60.c.b) {
            return HeaderTabType.DescSummary;
        }
        if (cVar instanceof a60.c.h) {
            return HeaderTabType.Size;
        }
        if (cVar instanceof a60.c.i) {
            return HeaderTabType.Sku;
        }
        if (cVar instanceof a60.c.f) {
            return HeaderTabType.Reviews;
        }
        if (cVar instanceof a60.c.g) {
            return HeaderTabType.ReviewSummary;
        }
        return cVar instanceof a60.c.a ? HeaderTabType.AIGuideSummary : HeaderTabType.Items;
    }

    @NotNull
    public final List<c60.f> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2004823808") ? (List) iSurgeon.surgeon$dispatch("2004823808", new Object[]{this}) : this.y;
    }

    @Nullable
    public final String X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-192990855") ? (String) iSurgeon.surgeon$dispatch("-192990855", new Object[]{this}) : this.t;
    }

    public final int Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "459124062") ? ((Integer) iSurgeon.surgeon$dispatch("459124062", new Object[]{this})).intValue() : this.u;
    }

    @Nullable
    public final String Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "392252303") ? (String) iSurgeon.surgeon$dispatch("392252303", new Object[]{this}) : this.o;
    }

    @Nullable
    public final String a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1258555501") ? (String) iSurgeon.surgeon$dispatch("1258555501", new Object[]{this}) : this.j;
    }

    @Nullable
    public final String b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2129813068") ? (String) iSurgeon.surgeon$dispatch("-2129813068", new Object[]{this}) : this.k;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<a60.c>] */
    @NotNull
    public final List<a60.c> c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1788380436") ? (List) iSurgeon.surgeon$dispatch("1788380436", new Object[]{this}) : this.g;
    }

    @Nullable
    public final String d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "15218682") ? (String) iSurgeon.surgeon$dispatch("15218682", new Object[]{this}) : this.n;
    }

    @Nullable
    public final String e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1198015033") ? (String) iSurgeon.surgeon$dispatch("1198015033", new Object[]{this}) : this.q;
    }

    @Nullable
    public final String f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1672051048") ? (String) iSurgeon.surgeon$dispatch("1672051048", new Object[]{this}) : this.s;
    }

    @Nullable
    public final String g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "538755797") ? (String) iSurgeon.surgeon$dispatch("538755797", new Object[]{this}) : this.r;
    }

    @Nullable
    public final String h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1146247847") ? (String) iSurgeon.surgeon$dispatch("-1146247847", new Object[]{this}) : this.w;
    }

    @NotNull
    public final HeaderTabType i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1186655712") ? (HeaderTabType) iSurgeon.surgeon$dispatch("-1186655712", new Object[]{this}) : this.v;
    }

    public final long j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-704032120") ? ((Long) iSurgeon.surgeon$dispatch("-704032120", new Object[]{this})).longValue() : this.m;
    }

    @Nullable
    public final JSONArray m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-144865316") ? (JSONArray) iSurgeon.surgeon$dispatch("-144865316", new Object[]{this}) : this.l;
    }

    @Nullable
    public final String n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-12606025") ? (String) iSurgeon.surgeon$dispatch("-12606025", new Object[]{this}) : this.p;
    }

    @Nullable
    public final String o1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "587801898") ? (String) iSurgeon.surgeon$dispatch("587801898", new Object[]{this}) : this.i;
    }

    @NotNull
    public final LiveData<Boolean> p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "500258723") ? (LiveData) iSurgeon.surgeon$dispatch("500258723", new Object[]{this}) : N0().i3();
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, java.util.List] */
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
    public final boolean q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-626981057")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-626981057", new Object[]{this})).booleanValue();
        }
        if (this.u == 0) {
            return false;
        }
        this.u = 0;
        this.v = V0(0, this.g);
        this.w = U0(this.w, 0, this.g);
        return true;
    }

    /* JADX WARN: Type inference failed for: r9v23, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v25, types: [java.lang.Object, java.util.List] */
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
    public final boolean r1(@Nullable a60.d dVar) {
        Object obj;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1760576966")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1760576966", new Object[]{this, dVar})).booleanValue();
        }
        if (dVar == null || dVar.a() <= this.D) {
            return false;
        }
        this.D = dVar.a();
        int iB = dVar.b();
        boolean zC = dVar.c();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-70857919")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("-70857919", new Object[]{this, Integer.valueOf(iB), Boolean.valueOf(zC)})).booleanValue();
        }
        Integer numValueOf = null;
        try {
            if (zC) {
                kotlin.collections.a0 a0Var = (kotlin.collections.a0) kotlin.sequences.v.h(kotlin.sequences.v.e(kotlin.sequences.v.f(new kotlin.sequences.h(kotlin.collections.y.y((Iterable) this.g)), new kv1.l<kotlin.collections.a0<? extends a60.c>, Boolean>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageFloorViewModel$scrollToPosition$1$targetAbsolute$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @NotNull
                    public final Boolean invoke(@NotNull kotlin.collections.a0<? extends a60.c> a0Var2) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-635054072")) {
                            return (Boolean) iSurgeon3.surgeon$dispatch("-635054072", new Object[]{this, a0Var2});
                        }
                        kotlin.jvm.internal.i.f(a0Var2, "it");
                        return Boolean.valueOf(a0Var2.b instanceof a60.c.i);
                    }
                }), iB));
                if (a0Var != null) {
                    numValueOf = Integer.valueOf(a0Var.a);
                }
            } else {
                kotlin.collections.a0 a0Var2 = (kotlin.collections.a0) kotlin.sequences.v.h(kotlin.sequences.v.e(kotlin.sequences.v.f(new kotlin.sequences.h(kotlin.collections.y.y((Iterable) this.g)), new kv1.l<kotlin.collections.a0<? extends a60.c>, Boolean>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImageFloorViewModel$scrollToPosition$1$targetAbsolute$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @NotNull
                    public final Boolean invoke(@NotNull kotlin.collections.a0<? extends a60.c> a0Var3) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-843752375")) {
                            return (Boolean) iSurgeon3.surgeon$dispatch("-843752375", new Object[]{this, a0Var3});
                        }
                        kotlin.jvm.internal.i.f(a0Var3, "it");
                        return Boolean.valueOf(a0Var3.b instanceof a60.c.C0001c);
                    }
                }), iB));
                if (a0Var2 != null) {
                    numValueOf = Integer.valueOf(a0Var2.a);
                }
            }
            if (numValueOf == null || this.u == numValueOf.intValue()) {
                z = false;
            } else {
                this.u = numValueOf.intValue();
                this.v = V0(numValueOf.intValue(), this.g);
                this.w = U0(this.w, numValueOf.intValue(), this.g);
            }
            obj = Result.constructor-impl(Boolean.valueOf(z));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, java.util.List] */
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
    public final boolean s1(@Nullable a60.g gVar) {
        int iNextIndex;
        Pair pair;
        int iIntValue = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-479071032")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-479071032", new Object[]{this, gVar})).booleanValue();
        }
        String strA = gVar != null ? gVar.a() : null;
        boolean zG = N0().X2().g();
        boolean z = this.B;
        if (!z || zG) {
            if (z) {
                this.B = false;
            }
            if (!kotlin.jvm.internal.i.a(strA, this.A) || zG) {
                ?? r6 = this.g;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1522139210")) {
                    pair = (Pair) iSurgeon2.surgeon$dispatch("1522139210", new Object[]{this, r6, strA});
                } else if (strA == null) {
                    pair = null;
                } else {
                    Iterator it = r6.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                            break;
                        }
                        a60.c cVar = (a60.c) it.next();
                        if ((cVar instanceof a60.c.i) && kotlin.jvm.internal.i.a(((a60.c.i) cVar).a(), strA)) {
                            break;
                        }
                        i++;
                    }
                    if (i < 0) {
                        pair = null;
                    } else {
                        ListIterator listIterator = r6.listIterator(r6.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                iNextIndex = -1;
                                break;
                            }
                            a60.c cVar2 = (a60.c) listIterator.previous();
                            if ((cVar2 instanceof a60.c.i) && kotlin.jvm.internal.i.a(((a60.c.i) cVar2).a(), strA)) {
                                iNextIndex = listIterator.nextIndex();
                                break;
                            }
                        }
                        pair = new Pair(Integer.valueOf(i), Integer.valueOf(iNextIndex));
                    }
                }
                if (pair != null) {
                    int iIntValue2 = ((Number) pair.getFirst()).intValue();
                    int iIntValue3 = ((Number) pair.getSecond()).intValue();
                    int i2 = this.u;
                    if (iIntValue2 <= i2 && i2 <= iIntValue3) {
                        this.w = gVar != null ? gVar.b() : null;
                        this.v = V0(this.u, this.g);
                        this.A = strA;
                        return false;
                    }
                }
                ?? r7 = this.g;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "531318629")) {
                    iIntValue = ((Integer) iSurgeon3.surgeon$dispatch("531318629", new Object[]{this, r7, gVar})).intValue();
                } else if (gVar != null) {
                    Iterator it2 = r7.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            iIntValue = -1;
                            break;
                        }
                        a60.c cVar3 = (a60.c) it2.next();
                        if ((cVar3 instanceof a60.c.i) && kotlin.jvm.internal.i.a(((a60.c.i) cVar3).a(), gVar.a())) {
                            break;
                        }
                        iIntValue++;
                    }
                    if (iIntValue < 0) {
                        iIntValue = this.u;
                    }
                }
                this.u = iIntValue;
                this.w = gVar != null ? gVar.b() : null;
                this.v = V0(iIntValue, this.g);
                T0(kotlin.collections.y.J(iIntValue, (List) this.g) instanceof a60.c.e);
                this.A = strA;
                return true;
            }
            if (!kotlin.jvm.internal.i.a(this.w, gVar != null ? gVar.b() : null)) {
                this.w = gVar != null ? gVar.b() : null;
            }
        } else if (gVar != null) {
            this.A = strA;
            this.w = gVar.b();
            N0().f4(true);
            if (this.u != 0) {
                this.u = 0;
                this.v = V0(0, this.g);
                this.w = null;
                T0(false);
                return true;
            }
        }
        return false;
    }

    public final boolean t1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1851997308") ? ((Boolean) iSurgeon.surgeon$dispatch("1851997308", new Object[]{this})).booleanValue() : this.h;
    }

    public final boolean u1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "7288039") ? ((Boolean) iSurgeon.surgeon$dispatch("7288039", new Object[]{this})).booleanValue() : this.x;
    }

    public final void v1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1879904231")) {
            iSurgeon.surgeon$dispatch("-1879904231", new Object[]{this});
        } else {
            this.B = false;
        }
    }

    public final void x1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1390684134")) {
            iSurgeon.surgeon$dispatch("1390684134", new Object[]{this});
        } else {
            N0().S3();
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.List] */
    public final void y1(int i, boolean z) {
        boolean z2 = true;
        boolean z3 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "930065336")) {
            iSurgeon.surgeon$dispatch("930065336", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
            return;
        }
        if (this.u == i) {
            return;
        }
        a60.c cVar = (a60.c) kotlin.collections.y.J(i, (List) this.g);
        if (cVar instanceof a60.c.C0001c ? true : cVar instanceof a60.c.j) {
            this.v = HeaderTabType.Items;
        } else {
            if (cVar instanceof a60.c.i) {
                this.v = HeaderTabType.Sku;
                a60.c.i iVar = (a60.c.i) cVar;
                this.w = iVar.b();
                String strA = iVar.a();
                if (z && !kotlin.jvm.internal.i.a(strA, this.C)) {
                    this.C = strA;
                    N0().y3(strA);
                }
            } else if (cVar instanceof a60.c.f) {
                this.v = HeaderTabType.Reviews;
            } else if (cVar instanceof a60.c.g) {
                this.v = HeaderTabType.ReviewSummary;
            } else if (cVar instanceof a60.c.b) {
                this.v = HeaderTabType.DescSummary;
            } else if (cVar instanceof a60.c.a) {
                this.v = HeaderTabType.AIGuideSummary;
            } else if (cVar instanceof a60.c.h) {
                this.v = HeaderTabType.Size;
            } else {
                boolean z4 = cVar instanceof a60.c.e;
                if (z4 ? true : cVar instanceof a60.c.d) {
                    this.v = HeaderTabType.Items;
                    z3 = z4;
                } else if (cVar == null) {
                    this.v = HeaderTabType.Items;
                }
            }
            z2 = false;
        }
        N0().f4(z2);
        this.u = i;
        T0(z3);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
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
    public final int z1(@NotNull HeaderTabType headerTabType) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-297746312")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-297746312", new Object[]{this, headerTabType})).intValue();
        }
        kotlin.jvm.internal.i.f(headerTabType, "tab");
        int iB = E.b(this.g, headerTabType);
        if (iB < 0) {
            return -1;
        }
        return iB;
    }
}
