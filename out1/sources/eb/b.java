package eb;

import android.graphics.RectF;
import android.taobao.windvane.extra.uc.u;
import android.util.Log;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.android.hybridengine.x0;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.alibaba.aliexpress.android.search.core.ahe.CommonAHEModsBean;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.header.ahe.AHEModsBean;
import com.alibaba.aliexpress.android.search.core.header.forbidden.SrpForbiddenBean;
import com.alibaba.aliexpress.android.search.core.header.suggest.SrpSuggestBarBean;
import com.alibaba.aliexpress.android.search.core.net.bean.SparkDesc;
import com.alibaba.aliexpress.android.search.core.net.bean.error.ResultError;
import com.alibaba.aliexpress.android.search.core.pop.couponfloor.CouponFloorFatigueManager;
import com.alibaba.aliexpress.android.search.core.pop.redpacket.PopRedPacketBean;
import com.alibaba.aliexpress.android.search.core.sheet.empty.SrpNoItemFoundBean;
import com.alibaba.aliexpress.android.search.image.bean.CompareTips;
import com.alibaba.aliexpress.android.search.image.parser.ImageSearchParse$parseSingleResult$1$2;
import com.alibaba.aliexpress.android.search.image.similar.ImageSearchSimilarBeanV3;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import gd0.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nImageSearchParse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSearchParse.kt\ncom/alibaba/aliexpress/android/search/image/parser/ImageSearchParse\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,806:1\n24#2,4:807\n24#2,4:811\n24#2,4:815\n24#2,4:819\n24#2,4:823\n24#2,4:827\n24#2,4:834\n24#2,4:838\n24#2,4:842\n24#2,4:846\n24#2,4:850\n24#2,4:854\n24#2,4:859\n24#2,4:863\n24#2,4:869\n24#2,4:874\n24#2,4:878\n24#2,4:882\n24#2,4:886\n1#3:831\n1855#4,2:832\n1855#4:858\n1855#4,2:867\n1856#4:873\n1747#4,3:890\n1747#4,3:893\n*S KotlinDebug\n*F\n+ 1 ImageSearchParse.kt\ncom/alibaba/aliexpress/android/search/image/parser/ImageSearchParse\n*L\n152#1:807,4\n158#1:811,4\n165#1:815,4\n175#1:819,4\n204#1:823,4\n208#1:827,4\n431#1:834,4\n439#1:838,4\n449#1:842,4\n510#1:846,4\n529#1:850,4\n534#1:854,4\n540#1:859,4\n546#1:863,4\n556#1:869,4\n571#1:874,4\n578#1:878,4\n586#1:882,4\n599#1:886,4\n317#1:832,2\n537#1:858\n553#1:867,2\n537#1:873\n607#1:890,3\n618#1:893,3\n*E\n"})
public final class b extends ga.a<cb.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f13094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final com.alibaba.aliexpress.android.search.image.presenter.b f13095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final l8.b f13096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Set<String> f13098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap f13099i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull c cVar, @Nullable String str, @Nullable com.alibaba.aliexpress.android.search.image.presenter.b bVar, @NotNull l8.b bVar2) {
        super(cVar);
        i.f(bVar2, "searchAdapter");
        this.f13094d = str;
        this.f13095e = bVar;
        this.f13096f = bVar2;
        this.f13097g = true;
        Set<String> setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        i.e(setNewSetFromMap, "newSetFromMap(Concurrent…shMap<String, Boolean>())");
        this.f13098h = setNewSetFromMap;
        this.f13099i = new ConcurrentHashMap();
    }

    @Override // ga.a
    public final void a(@NotNull Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1514829875")) {
            iSurgeon.surgeon$dispatch("-1514829875", new Object[]{this, exc});
        } else {
            super.a(exc);
            sb.a.C0186a.b(30001, 2, this.f13094d, String.valueOf(exc.getMessage()), i0.g(new Pair[]{new Pair("message", String.valueOf(exc.getMessage())), new Pair("scenario", "imageSearch")}));
        }
    }

    @Override // ga.a
    public final w9.b e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1566297829")) {
            return (cb.a) iSurgeon.surgeon$dispatch("-1566297829", new Object[]{this});
        }
        cb.a aVar = new cb.a();
        aVar.setPageName(this.f13094d);
        aVar.setDataSource(this.f13095e);
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:164:0x0364  */
    /* JADX WARN: Code duplicated, block: B:165:0x0386  */
    /* JADX WARN: Code duplicated, block: B:167:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:168:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:172:0x0401  */
    /* JADX WARN: Code duplicated, block: B:230:0x04df  */
    /* JADX WARN: Code duplicated, block: B:231:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:235:0x0522  */
    /* JADX WARN: Code duplicated, block: B:240:0x053b  */
    /* JADX WARN: Code duplicated, block: B:243:0x0546  */
    /* JADX WARN: Code duplicated, block: B:245:0x0553  */
    /* JADX WARN: Code duplicated, block: B:247:0x057a  */
    /* JADX WARN: Code duplicated, block: B:250:0x0586  */
    /* JADX WARN: Code duplicated, block: B:252:0x058e  */
    /* JADX WARN: Code duplicated, block: B:253:0x0593  */
    /* JADX WARN: Code duplicated, block: B:256:0x0598  */
    /* JADX WARN: Code duplicated, block: B:259:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:261:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:269:0x0621  */
    /* JADX WARN: Code duplicated, block: B:272:0x064b  */
    /* JADX WARN: Code duplicated, block: B:275:0x0652  */
    /* JADX WARN: Code duplicated, block: B:278:0x065b  */
    /* JADX WARN: Code duplicated, block: B:281:0x0668  */
    /* JADX WARN: Code duplicated, block: B:285:0x0677  */
    /* JADX WARN: Code duplicated, block: B:287:0x067f  */
    /* JADX WARN: Code duplicated, block: B:288:0x0684  */
    /* JADX WARN: Code duplicated, block: B:292:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:295:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:297:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:298:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:300:0x06e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:301:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:304:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:305:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:307:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:309:0x0709  */
    /* JADX WARN: Code duplicated, block: B:312:0x071b  */
    /* JADX WARN: Code duplicated, block: B:314:0x0720  */
    /* JADX WARN: Code duplicated, block: B:317:0x0733  */
    /* JADX WARN: Code duplicated, block: B:319:0x073b  */
    /* JADX WARN: Code duplicated, block: B:321:0x0741  */
    /* JADX WARN: Code duplicated, block: B:322:0x0746  */
    /* JADX WARN: Code duplicated, block: B:324:0x0749  */
    /* JADX WARN: Code duplicated, block: B:327:0x0762  */
    /* JADX WARN: Code duplicated, block: B:329:0x076a  */
    /* JADX WARN: Code duplicated, block: B:330:0x076f  */
    /* JADX WARN: Code duplicated, block: B:332:0x0772  */
    /* JADX WARN: Code duplicated, block: B:347:0x0820  */
    /* JADX WARN: Code duplicated, block: B:349:0x0847  */
    /* JADX WARN: Code duplicated, block: B:352:0x084e  */
    /* JADX WARN: Code duplicated, block: B:354:0x0867  */
    /* JADX WARN: Code duplicated, block: B:355:0x086a  */
    /* JADX WARN: Code duplicated, block: B:357:0x086e  */
    /* JADX WARN: Code duplicated, block: B:365:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:366:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:368:0x08e6  */
    /* JADX WARN: Code duplicated, block: B:372:0x0944  */
    /* JADX WARN: Code duplicated, block: B:373:0x0952  */
    /* JADX WARN: Code duplicated, block: B:375:0x095f  */
    /* JADX WARN: Code duplicated, block: B:377:0x0981  */
    /* JADX WARN: Code duplicated, block: B:379:0x0987  */
    /* JADX WARN: Code duplicated, block: B:416:0x0a9a  */
    /* JADX WARN: Code duplicated, block: B:417:0x0aa6  */
    /* JADX WARN: Code duplicated, block: B:419:0x0ab3  */
    /* JADX WARN: Code duplicated, block: B:421:0x0ad9  */
    /* JADX WARN: Code duplicated, block: B:423:0x0add  */
    /* JADX WARN: Code duplicated, block: B:424:0x0ae3  */
    /* JADX WARN: Code duplicated, block: B:426:0x0af0  */
    /* JADX WARN: Code duplicated, block: B:428:0x0af6  */
    /* JADX WARN: Code duplicated, block: B:430:0x0afb  */
    /* JADX WARN: Code duplicated, block: B:431:0x0b01  */
    /* JADX WARN: Code duplicated, block: B:433:0x0b24  */
    /* JADX WARN: Code duplicated, block: B:436:0x0b33  */
    /* JADX WARN: Code duplicated, block: B:437:0x0b37  */
    /* JADX WARN: Code duplicated, block: B:439:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:440:0x0b47  */
    /* JADX WARN: Code duplicated, block: B:445:0x0b90  */
    /* JADX WARN: Code duplicated, block: B:446:0x0b94  */
    /* JADX WARN: Code duplicated, block: B:448:0x0ba5  */
    /* JADX WARN: Code duplicated, block: B:450:0x0bca  */
    /* JADX WARN: Code duplicated, block: B:453:0x0bcf  */
    /* JADX WARN: Code duplicated, block: B:454:0x0bd1  */
    /* JADX WARN: Code duplicated, block: B:456:0x0be0  */
    /* JADX WARN: Code duplicated, block: B:457:0x0be7  */
    /* JADX WARN: Code duplicated, block: B:458:0x0bf0  */
    /* JADX WARN: Code duplicated, block: B:461:0x0c03  */
    /* JADX WARN: Code duplicated, block: B:462:0x0c07  */
    /* JADX WARN: Code duplicated, block: B:464:0x0c0b  */
    /* JADX WARN: Code duplicated, block: B:469:0x0c34  */
    /* JADX WARN: Code duplicated, block: B:470:0x0c56  */
    /* JADX WARN: Code duplicated, block: B:472:0x0c5b  */
    /* JADX WARN: Code duplicated, block: B:495:0x0cd4  */
    /* JADX WARN: Code duplicated, block: B:500:0x0d10  */
    /* JADX WARN: Code duplicated, block: B:501:0x0d38 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:502:0x0d3a  */
    /* JADX WARN: Code duplicated, block: B:503:0x0d43  */
    /* JADX WARN: Code duplicated, block: B:505:0x0d47  */
    /* JADX WARN: Code duplicated, block: B:507:0x0d50  */
    /* JADX WARN: Code duplicated, block: B:512:0x0d63  */
    /* JADX WARN: Code duplicated, block: B:513:0x0d6c  */
    /* JADX WARN: Code duplicated, block: B:515:0x0d77  */
    /* JADX WARN: Code duplicated, block: B:517:0x0d7d  */
    /* JADX WARN: Code duplicated, block: B:521:0x0d94  */
    /* JADX WARN: Code duplicated, block: B:523:0x0d9c  */
    /* JADX WARN: Code duplicated, block: B:524:0x0da1  */
    /* JADX WARN: Code duplicated, block: B:526:0x0da5  */
    /* JADX WARN: Code duplicated, block: B:528:0x0dad  */
    /* JADX WARN: Code duplicated, block: B:530:0x0dbe  */
    /* JADX WARN: Code duplicated, block: B:532:0x0dc4  */
    /* JADX WARN: Code duplicated, block: B:534:0x0dcc  */
    /* JADX WARN: Code duplicated, block: B:535:0x0dd2  */
    /* JADX WARN: Code duplicated, block: B:537:0x0dda  */
    /* JADX WARN: Code duplicated, block: B:539:0x0ded  */
    /* JADX WARN: Code duplicated, block: B:541:0x0dfa  */
    /* JADX WARN: Code duplicated, block: B:544:0x0e06  */
    /* JADX WARN: Code duplicated, block: B:546:0x0e0e  */
    /* JADX WARN: Code duplicated, block: B:547:0x0e12  */
    /* JADX WARN: Code duplicated, block: B:551:0x0e1c  */
    /* JADX WARN: Code duplicated, block: B:553:0x0e26  */
    /* JADX WARN: Code duplicated, block: B:555:0x0e37  */
    /* JADX WARN: Code duplicated, block: B:558:0x0e4d  */
    /* JADX WARN: Code duplicated, block: B:561:0x0e69  */
    /* JADX WARN: Code duplicated, block: B:565:0x0e77  */
    /* JADX WARN: Code duplicated, block: B:571:0x0eb0  */
    /* JADX WARN: Code duplicated, block: B:572:0x0ec1  */
    /* JADX WARN: Code duplicated, block: B:574:0x0ec7  */
    /* JADX WARN: Code duplicated, block: B:575:0x0ecc  */
    /* JADX WARN: Code duplicated, block: B:583:0x0ef3  */
    /* JADX WARN: Code duplicated, block: B:584:0x0f04  */
    /* JADX WARN: Code duplicated, block: B:592:0x0f22  */
    /* JADX WARN: Code duplicated, block: B:593:0x0f35 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:594:0x0f37  */
    /* JADX WARN: Code duplicated, block: B:596:0x0f42  */
    /* JADX WARN: Code duplicated, block: B:597:0x0f46  */
    /* JADX WARN: Code duplicated, block: B:616:0x0f92  */
    /* JADX WARN: Code duplicated, block: B:617:0x0fa3  */
    /* JADX WARN: Code duplicated, block: B:626:0x0fca  */
    /* JADX WARN: Code duplicated, block: B:627:0x0fdd  */
    /* JADX WARN: Code duplicated, block: B:629:0x0feb  */
    /* JADX WARN: Code duplicated, block: B:630:0x0ff3  */
    /* JADX WARN: Code duplicated, block: B:633:0x0ff8  */
    /* JADX WARN: Code duplicated, block: B:643:0x1020  */
    /* JADX WARN: Code duplicated, block: B:645:0x1033  */
    /* JADX WARN: Code duplicated, block: B:647:0x1039  */
    /* JADX WARN: Code duplicated, block: B:648:0x1040  */
    /* JADX WARN: Code duplicated, block: B:699:0x1045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:701:0x0cf9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:0x0614 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:703:0x0809 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:704:0x08c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:705:0x0c1e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:706:0x05e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:707:0x07ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:708:0x0891 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:709:0x091f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:710:0x0a6f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:711:0x0b65 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:712:0x07c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:713:0x060a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:714:0x0804 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:715:0x08ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:727:0x0e2b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:728:0x0e18 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:731:0x0e00 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // ga.a
    public final w9.b i(JSONObject jSONObject) {
        JSONObject jSONObject2;
        com.alibaba.aliexpress.android.search.image.presenter.b bVar;
        com.alibaba.aliexpress.android.search.image.presenter.b bVar2;
        char c10;
        char c11;
        String str;
        Object obj;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        String str2;
        String str3;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        JSONObject jSONObject8;
        l lVar;
        ISurgeon iSurgeon;
        JSONObject jSONObject9;
        Object obj2;
        ISurgeon iSurgeon2;
        JSONObject jSONObject10;
        String str4;
        String str5;
        String str6;
        JSONArray jSONArray;
        JSONObject jSONObject11;
        String str7;
        String str8;
        cb.a aVarD;
        String strP;
        ConcurrentHashMap concurrentHashMap;
        l8.b bVar3;
        ConcurrentHashMap<String, AHETemplateItem> aheTemplateMap;
        x0 x0VarC;
        JSONArray jSONArray2;
        int i10;
        String str9;
        int i11;
        JSONArray jSONArray3;
        JSONObject jSONObject12;
        JSONObject jSONObject13;
        String str10;
        JSONObject jSONObject14;
        String str11;
        String str12;
        JSONObject jSONObject15;
        JSONObject jSONObject16;
        String str13;
        JSONObject jSONObject17;
        JSONObject jSONObject18;
        JSONObject jSONObject19;
        JSONObject jSONObject20;
        String str14;
        char c12;
        String str15;
        JSONObject jSONObject21;
        Object objRemove;
        Object objRemove2;
        Iterator<Map.Entry<String, Object>> it;
        b bVar4;
        JSONObject jSONObject22;
        JSONObject jSONObject23;
        JSONObject jSONObject24;
        ISurgeon iSurgeon3;
        JSONArray jSONArray4;
        String str16;
        Object obj3;
        JSONObject jSONObject25;
        JSONObject jSONObject26;
        JSONObject jSONObject27;
        String str17;
        JSONObject jSONObject28;
        String str18;
        b bVar5;
        JSONObject jSONObject29;
        String key;
        Object value;
        String str19;
        String str20;
        JSONObject jSONObject30;
        JSONObject jSONObject31;
        JSONArray jSONArray5;
        String str21;
        String str22;
        JSONObject jSONObject32;
        JSONObject jSONObject33;
        c cVar;
        String str23;
        String str24;
        b bVar6;
        JSONObject jSONObject34;
        JSONObject jSONObject35;
        Object obj4;
        ISurgeon iSurgeon4;
        String str25;
        JSONObject jSONObject36;
        String string;
        Object obj5;
        Object obj6;
        JSONObject jSONObject37;
        ISurgeon iSurgeon5;
        cb.a aVarD2;
        String str26;
        JSONArray jSONArray6;
        cb.a aVarD3;
        String strP2;
        JSONArray jSONArray7;
        JSONObject jSONObject38;
        JSONObject jSONObject39;
        Iterator<Object> it2;
        Object next;
        JSONObject jSONObject40;
        String string2;
        JSONObject jSONObject41;
        Object obj7;
        Object obj8;
        String string3;
        Object obj9;
        String string4;
        JSONArray jSONArray8;
        JSONObject jSONObject42;
        Object obj10;
        String string5;
        boolean z10;
        boolean zO;
        ISurgeon iSurgeon6;
        Object obj11;
        ga.b bVarC;
        c cVar2;
        JSONObject jSONObject43;
        String str27;
        ISurgeon iSurgeon7;
        JSONObject jSONObject44;
        JSONObject jSONObject45;
        boolean zN;
        JSONObject jSONObject46;
        ga.b bVarC2;
        c cVar3;
        JSONObject jSONObject47;
        Object obj12;
        String str28;
        ISurgeon iSurgeon8;
        Object obj13;
        JSONObject jSONObject48;
        JSONObject jSONObject49;
        JSONObject jSONObject50;
        JSONObject jSONObject51;
        String str29;
        String str30;
        String str31;
        ISurgeon iSurgeon9;
        String str32;
        boolean zO2;
        ISurgeon iSurgeon10;
        JSONArray jSONArray9;
        JSONObject jSONObject52;
        ga.b bVarC3;
        c cVar4;
        cb.a aVarD4;
        String errorMsg;
        cb.a aVarD5;
        String strP3;
        ResultError resultError;
        ISurgeon iSurgeon11;
        JSONObject jSONObject53;
        String string6;
        cb.a aVar;
        SparkDesc sparkDescL;
        int i12;
        ISurgeon iSurgeon12;
        JSONObject jSONObject54;
        String string7;
        ISurgeon iSurgeon13;
        Boolean bool;
        Integer integer;
        String string8;
        String string9;
        String string10;
        ISurgeon iSurgeon14;
        JSONObject jSONObject55;
        JSONObject jSONObject56;
        String str33;
        JSONObject jSONObject57;
        ISurgeon iSurgeon15;
        JSONObject jSONObject58;
        String str34;
        JSONObject jSONObject59;
        JSONObject jSONObject60;
        JSONObject jSONObject61;
        ISurgeon iSurgeon16;
        JSONObject jSONObject62;
        JSONObject jSONObject63;
        String string11;
        JSONObject jSONObject64;
        JSONArray jSONArray10;
        ResultError resultError2;
        ResultError resultError3;
        cb.a aVarD6;
        ResultError resultError4;
        ResultError resultError5;
        ResultError resultError6;
        JSONObject extraError;
        b bVar7 = this;
        String str35 = "mods";
        ISurgeon iSurgeon17 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon17, "1055956616")) {
            return (cb.a) iSurgeon17.surgeon$dispatch("1055956616", new Object[]{bVar7, jSONObject});
        }
        String str36 = bVar7.f13094d;
        String str37 = "imageSearch";
        String str38 = "scenario";
        if (jSONObject == null || jSONObject.size() == 0) {
            sb.a.C0186a.b(10000, 2, str36, "originData is null", i0.g(new Pair[]{new Pair("scenario", "imageSearch")}));
        }
        cb.a aVarD7 = bVar7.d();
        if (aVarD7 != null && (resultError4 = aVarD7.getResultError()) != null && resultError4.isNetError()) {
            StringBuilder sb2 = new StringBuilder("code = ");
            cb.a aVarD8 = bVar7.d();
            Integer integer2 = (aVarD8 == null || (resultError6 = aVarD8.getResultError()) == null || (extraError = resultError6.getExtraError()) == null) ? null : extraError.getInteger("netCode");
            sb2.append(integer2 == null ? 3 : integer2.intValue());
            sb2.append(" , msg = ");
            cb.a aVarD9 = bVar7.d();
            sb2.append((aVarD9 == null || (resultError5 = aVarD9.getResultError()) == null) ? null : resultError5.getErrorMsg());
            sb.a.C0186a.b(10000, 2, str36, sb2.toString(), i0.g(new Pair[]{new Pair("scenario", "imageSearch")}));
            return bVar7.d();
        }
        if (jSONObject != null) {
            bVar7.k();
            cb.a aVarD10 = bVar7.d();
            if (aVarD10 != null) {
                aVarD10.setLastResult(bVar7.b());
            }
            cb.a aVarD11 = bVar7.d();
            if (aVarD11 != null) {
                Boolean bool2 = jSONObject.getBoolean("isNew");
                aVarD11.B(bool2 == null ? true : bool2.booleanValue());
            }
            cb.a aVarD12 = bVar7.d();
            if (aVarD12 != null) {
                Boolean bool3 = jSONObject.getBoolean("isCache");
                aVarD12.x(bool3 == null ? false : bool3.booleanValue());
            }
            JSONObject jSONObject65 = jSONObject.getJSONObject("body");
            if (jSONObject65 == null) {
                jSONObject65 = jSONObject;
            }
            if (jSONObject65.size() == 0) {
                sb.a.C0186a.b(10000, 2, str36, "body is null", i0.g(new Pair[]{new Pair("scenario", "imageSearch")}));
                cb.a aVarD13 = bVar7.d();
                if (aVarD13 != null) {
                    aVarD13.setResultError(new ResultError(0, CodeInputView.EMPTY_TEXT));
                }
                bVar7.f13097g = false;
                return bVar7.d();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string12 = jSONObject65.getString("tpp_trace");
            if (string12 != null && (aVarD6 = bVar7.d()) != null) {
                aVarD6.L(string12);
            }
            JSONObject jSONObject66 = jSONObject65.getJSONObject("mods");
            String str39 = "traceId";
            if (jSONObject66 == null) {
                cb.a aVarD14 = bVar7.d();
                c10 = 3;
                c11 = 0;
                sb.a.C0186a.b(10002, 2, str36, (aVarD14 == null || (resultError3 = aVarD14.getResultError()) == null) ? null : resultError3.getErrorMsg(), i0.g(new Pair[]{new Pair("traceId", string12), new Pair("scenario", "imageSearch")}));
            } else {
                c10 = 3;
                c11 = 0;
            }
            String str40 = "pageInfo";
            JSONObject jSONObject67 = jSONObject65.getJSONObject("pageInfo");
            if (jSONObject67 == null) {
                cb.a aVarD15 = bVar7.d();
                String errorMsg2 = (aVarD15 == null || (resultError2 = aVarD15.getResultError()) == null) ? null : resultError2.getErrorMsg();
                Pair pair = new Pair("traceId", string12);
                Pair pair2 = new Pair("scenario", "imageSearch");
                Pair[] pairArr = new Pair[2];
                pairArr[c11] = pair;
                pairArr[1] = pair2;
                sb.a.C0186a.b(10004, 2, str36, errorMsg2, i0.g(pairArr));
            }
            bVar7.c().e(bVar7.d(), jSONObject65);
            if (jSONObject67 != null && (string11 = jSONObject67.getString("finished")) != null && string11.equals("false") && jSONObject66 != null && (jSONObject64 = jSONObject66.getJSONObject("itemList")) != null && (jSONArray10 = jSONObject64.getJSONArray("content")) != null && jSONArray10.size() == 0) {
                cb.a aVarD16 = bVar7.d();
                if (aVarD16 != null) {
                    aVarD16.setResultError(new ResultError(0, CodeInputView.EMPTY_TEXT));
                }
                return bVar7.d();
            }
            JSONObject jSONObject68 = jSONObject65.getJSONObject("modsStyle");
            ImageSearchParse$parseSingleResult$1$2 imageSearchParse$parseSingleResult$1$2 = new p<JSONObject, JSONObject, Object>() { // from class: com.alibaba.aliexpress.android.search.image.parser.ImageSearchParse$parseSingleResult$1$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Nullable
                public final Object invoke(@NotNull JSONObject jSONObject69, @NotNull JSONObject jSONObject70) {
                    ISurgeon iSurgeon18 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon18, "-179252777")) {
                        return iSurgeon18.surgeon$dispatch("-179252777", new Object[]{this, jSONObject69, jSONObject70});
                    }
                    i.f(jSONObject69, "info");
                    i.f(jSONObject70, "style");
                    return jSONObject69.put("modsStyle", (Object) jSONObject70);
                }
            };
            ISurgeon iSurgeon18 = $surgeonFlag;
            Object obj14 = "false";
            if (InstrumentAPI.support(iSurgeon18, "1352673691")) {
                str = "content";
                obj = "itemList";
                Object[] objArr = new Object[4];
                objArr[0] = bVar7;
                objArr[1] = jSONObject67;
                objArr[2] = jSONObject68;
                objArr[c10] = imageSearchParse$parseSingleResult$1$2;
                iSurgeon18.surgeon$dispatch("1352673691", objArr);
            } else {
                str = "content";
                obj = "itemList";
                if (jSONObject67 != null && jSONObject68 != null) {
                    imageSearchParse$parseSingleResult$1$2.invoke(jSONObject67, jSONObject68);
                }
            }
            cb.a aVarD17 = bVar7.d();
            if (aVarD17 != null) {
                ISurgeon iSurgeon19 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon19, "-914575871")) {
                    iSurgeon19.surgeon$dispatch("-914575871", new Object[]{bVar7, aVarD17, jSONObject66});
                } else if (jSONObject66 != null && (jSONObject6 = jSONObject66.getJSONObject("searchTips")) != null) {
                    aVarD17.K(jSONObject6);
                }
                ISurgeon iSurgeon20 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon20, "-1331542339")) {
                    iSurgeon20.surgeon$dispatch("-1331542339", new Object[]{bVar7, aVarD17, jSONObject65});
                } else {
                    JSONObject jSONObject69 = jSONObject65.getJSONObject("region");
                    if (jSONObject69 != null) {
                        try {
                            aVarD17.D(bVar7.r(jSONObject69));
                            JSONArray jSONArray11 = jSONObject69.getJSONArray("allRegionList");
                            if (jSONArray11 != null) {
                                ArrayList arrayList = new ArrayList();
                                int size = jSONArray11.size();
                                int i13 = 0;
                                while (i13 < size) {
                                    int i14 = size;
                                    RectF rectFR = bVar7.r(jSONArray11.getJSONObject(i13));
                                    if (rectFR != null) {
                                        arrayList.add(rectFR);
                                    }
                                    i13++;
                                    size = i14;
                                }
                                if (arrayList.isEmpty()) {
                                    jSONObject7 = jSONObject67;
                                    jSONObject8 = jSONObject66;
                                } else {
                                    aVarD17.E(arrayList);
                                    jSONObject8 = jSONObject66;
                                    try {
                                        jSONObject7 = jSONObject67;
                                        try {
                                            aVarD17.D(new RectF(((RectF) arrayList.get(0)).left, ((RectF) arrayList.get(0)).top, ((RectF) arrayList.get(0)).right, ((RectF) arrayList.get(0)).bottom));
                                        } catch (Throwable th2) {
                                            th = th2;
                                            Result.constructor-impl(g.a(th));
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        jSONObject7 = jSONObject67;
                                        Result.constructor-impl(g.a(th));
                                    }
                                }
                                lVar = l.a;
                            } else {
                                jSONObject7 = jSONObject67;
                                jSONObject8 = jSONObject66;
                                lVar = null;
                            }
                            Result.constructor-impl(lVar);
                        } catch (Throwable th4) {
                            th = th4;
                            jSONObject7 = jSONObject67;
                            jSONObject8 = jSONObject66;
                        }
                    }
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "383443133")) {
                        jSONObject21 = (JSONObject) iSurgeon.surgeon$dispatch("383443133", new Object[]{bVar7, jSONObject65});
                        jSONObject3 = jSONObject65;
                        str35 = "mods";
                        str12 = "utLogMap";
                        str13 = "trace";
                        str15 = "extInfo";
                        str2 = str36;
                        str3 = string12;
                        c12 = 0;
                        jSONObject2 = null;
                    } else {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        JSONObject jSONObject70 = new JSONObject();
                        jSONObject9 = new JSONObject();
                        JSONObject jSONObject71 = new JSONObject();
                        jSONObject70.put("mods", jSONObject9);
                        obj2 = "searchTips";
                        jSONObject70.put("layoutInfo", new JSONObject());
                        jSONObject70.put("pageInfo", jSONObject71);
                        jSONObject70.put("extMod", new JSONObject());
                        jSONObject70.put("extInfo", new JSONObject());
                        String str41 = "version";
                        iSurgeon2 = $surgeonFlag;
                        jSONObject10 = jSONObject70;
                        str4 = "templateName";
                        str5 = "ahe_";
                        if (InstrumentAPI.support(iSurgeon2, "-701029998")) {
                            str6 = "trace";
                            jSONObject11 = jSONObject65;
                            str7 = "layoutInfo";
                            str8 = "pageInfo";
                        } else {
                            str6 = "trace";
                            jSONArray = jSONObject65.getJSONArray("templates");
                            if (jSONArray != null || jSONArray.isEmpty()) {
                                jSONObject11 = jSONObject65;
                                str7 = "layoutInfo";
                                str8 = "pageInfo";
                                aVarD = bVar7.d();
                                if (aVarD != null) {
                                    strP = aVarD.p();
                                } else {
                                    strP = null;
                                }
                                sb.a.C0186a.b(AHECallBackContext.STATUS_FAIL_USER, 10, str36, null, i0.g(new Pair[]{new Pair("traceId", strP), new Pair("scenario", "imageSearch")}));
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                str7 = "layoutInfo";
                                int size2 = jSONArray.size();
                                str8 = "pageInfo";
                                int i15 = 0;
                                while (true) {
                                    concurrentHashMap = bVar7.f13099i;
                                    jSONObject11 = jSONObject65;
                                    bVar3 = bVar7.f13096f;
                                    if (i15 >= size2) {
                                        break;
                                    }
                                    try {
                                        JSONObject jSONObject72 = jSONArray.getJSONObject(i15);
                                        if (jSONObject72 == null) {
                                            jSONArray2 = jSONArray;
                                            i10 = size2;
                                        } else {
                                            jSONArray2 = jSONArray;
                                            try {
                                                String string13 = jSONObject72.getString("templateName");
                                                i10 = size2;
                                                try {
                                                    String string14 = jSONObject72.getString("url");
                                                    String string15 = jSONObject72.getString(str41);
                                                    if (string13 != null) {
                                                        i11 = i15;
                                                        try {
                                                            if (t.t(string13, "ahe_", false) && x.f(string14) && x.f(string15)) {
                                                                AHETemplateItem aHETemplateItem = new AHETemplateItem();
                                                                aHETemplateItem.name = string13;
                                                                aHETemplateItem.templateUrl = string14;
                                                                i.e(string15, str41);
                                                                str9 = str41;
                                                                try {
                                                                    aHETemplateItem.version = Long.parseLong(string15);
                                                                    x0 x0VarC2 = bVar3.c();
                                                                    AHETemplateItem aHETemplateItemF = x0VarC2 != null ? x0VarC2.f(aHETemplateItem) : null;
                                                                    if (aHETemplateItemF == null || aHETemplateItemF.version != aHETemplateItem.version) {
                                                                        arrayList2.add(aHETemplateItem);
                                                                    }
                                                                    concurrentHashMap.put(string13, aHETemplateItem);
                                                                } catch (Exception e10) {
                                                                    e = e10;
                                                                    e.printStackTrace();
                                                                }
                                                            } else {
                                                                str9 = str41;
                                                            }
                                                        } catch (Exception e11) {
                                                            e = e11;
                                                            str9 = str41;
                                                        }
                                                    }
                                                } catch (Exception e12) {
                                                    e = e12;
                                                    str9 = str41;
                                                    i11 = i15;
                                                    e.printStackTrace();
                                                    i15 = i11 + 1;
                                                    jSONObject65 = jSONObject11;
                                                    jSONArray = jSONArray2;
                                                    size2 = i10;
                                                    str41 = str9;
                                                }
                                            } catch (Exception e13) {
                                                e = e13;
                                                i10 = size2;
                                                str9 = str41;
                                                i11 = i15;
                                                e.printStackTrace();
                                                i15 = i11 + 1;
                                                jSONObject65 = jSONObject11;
                                                jSONArray = jSONArray2;
                                                size2 = i10;
                                                str41 = str9;
                                            }
                                            i15 = i11 + 1;
                                            jSONObject65 = jSONObject11;
                                            jSONArray = jSONArray2;
                                            size2 = i10;
                                            str41 = str9;
                                        }
                                        str9 = str41;
                                        i11 = i15;
                                    } catch (Exception e14) {
                                        e = e14;
                                        jSONArray2 = jSONArray;
                                    }
                                    i15 = i11 + 1;
                                    jSONObject65 = jSONObject11;
                                    jSONArray = jSONArray2;
                                    size2 = i10;
                                    str41 = str9;
                                }
                                if (!arrayList2.isEmpty() && (x0VarC = bVar3.c()) != null) {
                                    x0VarC.u(arrayList2);
                                }
                                cb.a aVarD18 = bVar7.d();
                                if (aVarD18 != null && (aheTemplateMap = aVarD18.getAheTemplateMap()) != null) {
                                    aheTemplateMap.putAll(concurrentHashMap);
                                }
                            }
                        }
                        jSONArray3 = new JSONArray();
                        jSONObject9.put("listItems", jSONArray3);
                        jSONObject3 = jSONObject11;
                        jSONObject12 = jSONObject3.getJSONObject("mods");
                        str40 = str8;
                        jSONObject13 = jSONObject3.getJSONObject(str40);
                        str10 = str7;
                        jSONObject14 = jSONObject3.getJSONObject(str10);
                        if (jSONObject14 == null) {
                            aVarD4 = bVar7.d();
                            if (aVarD4 != null || (resultError = aVarD4.getResultError()) == null) {
                                errorMsg = null;
                            } else {
                                errorMsg = resultError.getErrorMsg();
                            }
                            aVarD5 = bVar7.d();
                            if (aVarD5 != null) {
                                strP3 = aVarD5.p();
                            } else {
                                strP3 = null;
                            }
                            sb.a.C0186a.b(10003, 2, str36, errorMsg, i0.g(new Pair[]{new Pair("traceId", strP3), new Pair("scenario", "imageSearch")}));
                        } else {
                            str10 = str10;
                            str35 = "mods";
                        }
                        str11 = str6;
                        if (jSONObject13 != null) {
                            JSONObject jSONObject73 = jSONObject13.getJSONObject(str11);
                            str12 = "utLogMap";
                            jSONObject15 = jSONObject73 != null ? jSONObject73.getJSONObject(str12) : null;
                            if (jSONObject12 != 0) {
                                it = jSONObject12.entrySet().iterator();
                                while (true) {
                                    str12 = str12;
                                    if (it.hasNext()) {
                                        Map.Entry<String, Object> next2 = it.next();
                                        it = it;
                                        key = next2.getKey();
                                        str11 = str11;
                                        value = next2.getValue();
                                        str19 = "SearchFlowLog";
                                        str20 = AHEModsBean.TYPE_NAME;
                                        jSONObject30 = jSONObject14;
                                        jSONObject31 = jSONObject3;
                                        if (key != null) {
                                            jSONArray5 = jSONArray3;
                                            switch (key.hashCode()) {
                                                case -2024619627:
                                                    jSONObject33 = jSONObject15;
                                                    str24 = str39;
                                                    str5 = str5;
                                                    str37 = str37;
                                                    str21 = str;
                                                    obj2 = obj2;
                                                    str19 = str19;
                                                    jSONObject34 = jSONObject31;
                                                    cVar = null;
                                                    obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                    str22 = str38;
                                                    str36 = str36;
                                                    jSONObject32 = jSONObject9;
                                                    jSONObject30 = jSONObject30;
                                                    str20 = AHEModsBean.TYPE_NAME;
                                                    str23 = str4;
                                                    bVar6 = this;
                                                    jSONObject35 = jSONObject13;
                                                    if (key.equals("sortBar")) {
                                                        i.e(value, "value");
                                                        zO = bVar6.o(jSONObject30, key);
                                                        iSurgeon6 = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon6, "-110570834")) {
                                                            if (!(value instanceof JSONObject)) {
                                                                if (jSONObject35 == null) {
                                                                    obj11 = obj14;
                                                                } else if (i.a(jSONObject35.get("filterSelected"), "true")) {
                                                                    ((JSONObject) value).put("filterSelected", (Object) "true");
                                                                    obj11 = obj14;
                                                                } else {
                                                                    obj11 = obj14;
                                                                    ((JSONObject) value).put("filterSelected", obj11);
                                                                }
                                                                ((Map) value).put(str40, jSONObject35);
                                                                jSONObject32.put(key, value);
                                                                bVarC = bVar6.c();
                                                                if (bVarC instanceof c) {
                                                                    cVar2 = (c) bVarC;
                                                                } else {
                                                                    cVar2 = null;
                                                                }
                                                                if (cVar2 != null) {
                                                                    cVar2.k(bVar6.d(), (JSONObject) value, jSONObject34, zO);
                                                                }
                                                            }
                                                            jSONObject13 = jSONObject35;
                                                            jSONObject3 = jSONObject34;
                                                            bVar7 = bVar6;
                                                            jSONObject14 = jSONObject30;
                                                            obj14 = obj11;
                                                            str39 = str24;
                                                            str36 = str36;
                                                            str4 = str23;
                                                            str37 = str37;
                                                            jSONArray3 = jSONArray5;
                                                            obj2 = obj2;
                                                            jSONObject15 = jSONObject33;
                                                            str5 = str5;
                                                            jSONObject9 = jSONObject32;
                                                            str38 = str22;
                                                            str = str21;
                                                        } else {
                                                            iSurgeon6.surgeon$dispatch("-110570834", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, Boolean.valueOf(zO)});
                                                        }
                                                        obj11 = obj14;
                                                        jSONObject13 = jSONObject35;
                                                        jSONObject3 = jSONObject34;
                                                        bVar7 = bVar6;
                                                        jSONObject14 = jSONObject30;
                                                        obj14 = obj11;
                                                        str39 = str24;
                                                        str36 = str36;
                                                        str4 = str23;
                                                        str37 = str37;
                                                        jSONArray3 = jSONArray5;
                                                        obj2 = obj2;
                                                        jSONObject15 = jSONObject33;
                                                        str5 = str5;
                                                        jSONObject9 = jSONObject32;
                                                        str38 = str22;
                                                        str = str21;
                                                    } else {
                                                        obj14 = obj14;
                                                        i.e(key, "key");
                                                        i.e(value, "value");
                                                        iSurgeon4 = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                            iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                            str25 = str5;
                                                        } else {
                                                            if ((value instanceof JSONObject) || !bVar6.o(jSONObject30, key) || (string = (jSONObject36 = (JSONObject) value).getString("tItemType")) == null) {
                                                                str25 = str5;
                                                            } else {
                                                                str25 = str5;
                                                                if (t.t(string, str25, false)) {
                                                                    Map map = (Map) value;
                                                                    map.put(obj4, string);
                                                                    map.put("tItemType", str20);
                                                                    map.put(str40, jSONObject35);
                                                                    jSONObject32.put(key, value);
                                                                    if (tb.a.f16105a.a() || Log.isLoggable(str19, 2)) {
                                                                        ISurgeon iSurgeon21 = $surgeonFlag;
                                                                        if (InstrumentAPI.support(iSurgeon21, "29496130")) {
                                                                        } else if (!bVar6.n(jSONObject30, key)) {
                                                                            bVar6.m(jSONObject30, key);
                                                                        }
                                                                    }
                                                                    ga.b bVarC4 = bVar6.c();
                                                                    c cVar5 = bVarC4 instanceof c ? (c) bVarC4 : cVar;
                                                                    if (cVar5 != null) {
                                                                        cVar5.l(bVar6.d(), jSONObject36, jSONObject34);
                                                                    }
                                                                }
                                                            }
                                                            jSONObject32.put(key, value);
                                                        }
                                                        JSONObject jSONObject74 = jSONObject34;
                                                        str5 = str25;
                                                        jSONObject3 = jSONObject74;
                                                        jSONObject13 = jSONObject35;
                                                        bVar7 = bVar6;
                                                        jSONObject14 = jSONObject30;
                                                        obj14 = obj14;
                                                        str39 = str24;
                                                        str36 = str36;
                                                        str4 = str23;
                                                        str37 = str37;
                                                        jSONArray3 = jSONArray5;
                                                        obj2 = obj2;
                                                        jSONObject15 = jSONObject33;
                                                        jSONObject9 = jSONObject32;
                                                        str38 = str22;
                                                        str = str21;
                                                    }
                                                    break;
                                                case -1293490450:
                                                    jSONObject43 = jSONObject13;
                                                    jSONObject33 = jSONObject15;
                                                    str24 = str39;
                                                    str27 = str40;
                                                    str5 = str5;
                                                    str37 = str37;
                                                    str21 = str;
                                                    obj2 = obj2;
                                                    cVar = null;
                                                    obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                    str22 = str38;
                                                    str36 = str36;
                                                    jSONObject32 = jSONObject9;
                                                    jSONObject30 = jSONObject30;
                                                    str20 = AHEModsBean.TYPE_NAME;
                                                    str23 = str4;
                                                    bVar6 = this;
                                                    if (key.equals("atmosphereBanner")) {
                                                        i.e(value, "value");
                                                        iSurgeon7 = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon7, "-2027234515")) {
                                                            iSurgeon7.surgeon$dispatch("-2027234515", new Object[]{bVar6, key, value, jSONObject32, jSONObject43, jSONObject31, jSONObject30});
                                                        } else if (!(value instanceof JSONObject)) {
                                                            jSONObject44 = (JSONObject) value;
                                                            jSONObject45 = jSONObject44.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data);
                                                            if (jSONObject45 != null || jSONObject45.getString("atmosphereType") == null) {
                                                                jSONObject44.getString("atmosphereType");
                                                            }
                                                            if (jSONObject30 == null) {
                                                                tb.a.f16105a.a();
                                                            } else {
                                                                zN = bVar6.n(jSONObject30, key);
                                                                Map map2 = (Map) value;
                                                                jSONObject46 = jSONObject43;
                                                                str40 = str27;
                                                                map2.put(str40, jSONObject46);
                                                                map2.put("tItemType", CommonAHEModsBean.TYPE_NAME);
                                                                map2.put(obj4, "ahe_image_search_gold_bar");
                                                                jSONObject32.put(key, value);
                                                                if (!tb.a.f16105a.a()) {
                                                                    Log.isLoggable(str19, 2);
                                                                }
                                                                bVarC2 = bVar6.c();
                                                                if (bVarC2 instanceof c) {
                                                                    cVar3 = (c) bVarC2;
                                                                } else {
                                                                    cVar3 = null;
                                                                }
                                                                if (cVar3 != null) {
                                                                    jSONObject47 = jSONObject31;
                                                                    cVar3.h(bVar6.d(), jSONObject44, jSONObject47, zN);
                                                                } else {
                                                                    jSONObject47 = jSONObject31;
                                                                }
                                                            }
                                                            jSONObject13 = jSONObject46;
                                                            jSONObject3 = jSONObject47;
                                                            bVar7 = bVar6;
                                                            jSONObject14 = jSONObject30;
                                                            str39 = str24;
                                                            str36 = str36;
                                                            str4 = str23;
                                                            str37 = str37;
                                                            jSONArray3 = jSONArray5;
                                                            obj2 = obj2;
                                                            jSONObject15 = jSONObject33;
                                                            str5 = str5;
                                                            jSONObject9 = jSONObject32;
                                                            str38 = str22;
                                                            str = str21;
                                                        } else {
                                                            tb.a.f16105a.a();
                                                        }
                                                        jSONObject47 = jSONObject31;
                                                        jSONObject46 = jSONObject43;
                                                        str40 = str27;
                                                        jSONObject13 = jSONObject46;
                                                        jSONObject3 = jSONObject47;
                                                        bVar7 = bVar6;
                                                        jSONObject14 = jSONObject30;
                                                        str39 = str24;
                                                        str36 = str36;
                                                        str4 = str23;
                                                        str37 = str37;
                                                        jSONArray3 = jSONArray5;
                                                        obj2 = obj2;
                                                        jSONObject15 = jSONObject33;
                                                        str5 = str5;
                                                        jSONObject9 = jSONObject32;
                                                        str38 = str22;
                                                        str = str21;
                                                    } else {
                                                        obj14 = obj14;
                                                        str19 = str19;
                                                        jSONObject34 = jSONObject31;
                                                        jSONObject35 = jSONObject43;
                                                        str40 = str27;
                                                        i.e(key, "key");
                                                        i.e(value, "value");
                                                        iSurgeon4 = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                            iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                            str25 = str5;
                                                        } else if (value instanceof JSONObject) {
                                                            str25 = str5;
                                                            jSONObject32.put(key, value);
                                                        } else {
                                                            str25 = str5;
                                                            jSONObject32.put(key, value);
                                                        }
                                                        JSONObject jSONObject75 = jSONObject34;
                                                        str5 = str25;
                                                        jSONObject3 = jSONObject75;
                                                        jSONObject13 = jSONObject35;
                                                        bVar7 = bVar6;
                                                        jSONObject14 = jSONObject30;
                                                        obj14 = obj14;
                                                        str39 = str24;
                                                        str36 = str36;
                                                        str4 = str23;
                                                        str37 = str37;
                                                        jSONArray3 = jSONArray5;
                                                        obj2 = obj2;
                                                        jSONObject15 = jSONObject33;
                                                        jSONObject9 = jSONObject32;
                                                        str38 = str22;
                                                        str = str21;
                                                    }
                                                    break;
                                                case -710469376:
                                                    jSONObject33 = jSONObject15;
                                                    str24 = str39;
                                                    str37 = str37;
                                                    obj12 = obj2;
                                                    cVar = null;
                                                    obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                    str36 = str36;
                                                    str28 = str;
                                                    jSONObject30 = jSONObject30;
                                                    str22 = str38;
                                                    str20 = AHEModsBean.TYPE_NAME;
                                                    jSONObject32 = jSONObject9;
                                                    str23 = str4;
                                                    bVar6 = this;
                                                    if (key.equals(obj12)) {
                                                        i.e(value, "value");
                                                        iSurgeon8 = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon8, "1001985781")) {
                                                            obj13 = obj12;
                                                            iSurgeon8.surgeon$dispatch("1001985781", new Object[]{bVar6, key, value, jSONObject32});
                                                        } else {
                                                            obj13 = obj12;
                                                            if (!(value instanceof JSONObject) && (jSONObject49 = (jSONObject48 = (JSONObject) value).getJSONObject(str28)) != null) {
                                                                String string16 = jSONObject49.getString("tipsType");
                                                                str21 = str28;
                                                                if (string16 != null) {
                                                                    int iHashCode = string16.hashCode();
                                                                    str30 = str5;
                                                                    jSONObject51 = jSONObject31;
                                                                    if (iHashCode != -1750619650) {
                                                                        jSONObject50 = jSONObject13;
                                                                        str29 = str40;
                                                                        if (iHashCode != -811426512) {
                                                                            if (iHashCode == 995615941 && string16.equals("no_items_found")) {
                                                                                Object objRemove3 = jSONObject49.remove("tipsMessage");
                                                                                if (objRemove3 != null) {
                                                                                    ((Map) value).put("tips", objRemove3);
                                                                                }
                                                                                Map map3 = (Map) value;
                                                                                map3.put("type", SrpNoItemFoundBean.ITEM_TYPE_NAME);
                                                                                map3.put("guideImageSearch", Boolean.TRUE);
                                                                                map3.put("tItemType", SrpNoItemFoundBean.TYPE_NAME);
                                                                                jSONObject32.put(SrpNoItemFoundBean.ITEM_TYPE_NAME, value);
                                                                            }
                                                                        } else if (string16.equals("forbidden_keywords")) {
                                                                            Object objRemove4 = jSONObject49.remove("tipsMessage");
                                                                            if (objRemove4 != null) {
                                                                                ((Map) value).put("tips", objRemove4);
                                                                            }
                                                                            Map map4 = (Map) value;
                                                                            map4.put("type", SrpNoItemFoundBean.ITEM_TYPE_NAME);
                                                                            map4.put("guideImageSearch", Boolean.FALSE);
                                                                            map4.put("tItemType", SrpNoItemFoundBean.TYPE_NAME);
                                                                            jSONObject32.put(SrpNoItemFoundBean.ITEM_TYPE_NAME, value);
                                                                        }
                                                                    } else {
                                                                        jSONObject50 = jSONObject13;
                                                                        str29 = str40;
                                                                        if (string16.equals("splcheck_suggest")) {
                                                                            Object objRemove5 = jSONObject49.remove("tipsMessage");
                                                                            if (objRemove5 != null) {
                                                                                ((Map) value).put("leftText", objRemove5);
                                                                            }
                                                                            jSONObject48.putAll(jSONObject49);
                                                                            ((Map) value).put("tItemType", SrpSuggestBarBean.TYPE_NAME);
                                                                            jSONObject32.put(key, value);
                                                                        }
                                                                    }
                                                                } else {
                                                                    jSONObject50 = jSONObject13;
                                                                    jSONObject51 = jSONObject31;
                                                                    str29 = str40;
                                                                    str30 = str5;
                                                                }
                                                                jSONObject32.put(key, value);
                                                            }
                                                            bVar7 = bVar6;
                                                            jSONObject14 = jSONObject30;
                                                            str39 = str24;
                                                            str36 = str36;
                                                            str4 = str23;
                                                            str37 = str37;
                                                            jSONArray3 = jSONArray5;
                                                            obj2 = obj13;
                                                            jSONObject15 = jSONObject33;
                                                            str5 = str30;
                                                            jSONObject3 = jSONObject51;
                                                            jSONObject13 = jSONObject50;
                                                            str40 = str29;
                                                        }
                                                        str21 = str28;
                                                        jSONObject50 = jSONObject13;
                                                        jSONObject51 = jSONObject31;
                                                        str29 = str40;
                                                        str30 = str5;
                                                        bVar7 = bVar6;
                                                        jSONObject14 = jSONObject30;
                                                        str39 = str24;
                                                        str36 = str36;
                                                        str4 = str23;
                                                        str37 = str37;
                                                        jSONArray3 = jSONArray5;
                                                        obj2 = obj13;
                                                        jSONObject15 = jSONObject33;
                                                        str5 = str30;
                                                        jSONObject3 = jSONObject51;
                                                        jSONObject13 = jSONObject50;
                                                        str40 = str29;
                                                    } else {
                                                        str21 = str28;
                                                        jSONObject35 = jSONObject13;
                                                        str5 = str5;
                                                        obj2 = obj12;
                                                        obj14 = obj14;
                                                        jSONObject34 = jSONObject31;
                                                        str19 = str19;
                                                        i.e(key, "key");
                                                        i.e(value, "value");
                                                        iSurgeon4 = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                            iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                            str25 = str5;
                                                        } else if (value instanceof JSONObject) {
                                                            str25 = str5;
                                                            jSONObject32.put(key, value);
                                                        } else {
                                                            str25 = str5;
                                                            jSONObject32.put(key, value);
                                                        }
                                                        JSONObject jSONObject76 = jSONObject34;
                                                        str5 = str25;
                                                        jSONObject3 = jSONObject76;
                                                        jSONObject13 = jSONObject35;
                                                        bVar7 = bVar6;
                                                        jSONObject14 = jSONObject30;
                                                        obj14 = obj14;
                                                        str39 = str24;
                                                        str36 = str36;
                                                        str4 = str23;
                                                        str37 = str37;
                                                        jSONArray3 = jSONArray5;
                                                        obj2 = obj2;
                                                        jSONObject15 = jSONObject33;
                                                    }
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    str = str21;
                                                    break;
                                                case -553229340:
                                                    jSONObject33 = jSONObject15;
                                                    str24 = str39;
                                                    cVar = null;
                                                    obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                    str31 = str;
                                                    str22 = str38;
                                                    jSONObject32 = jSONObject9;
                                                    str23 = str4;
                                                    bVar6 = this;
                                                    if (key.equals("searchPopup")) {
                                                        i.e(value, "value");
                                                        iSurgeon9 = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon9, "-1453134247")) {
                                                            iSurgeon9.surgeon$dispatch("-1453134247", new Object[]{bVar6, key, value, jSONObject32});
                                                        } else if (value instanceof JSONObject) {
                                                            JSONObject jSONObjectA = u.a("type", "forbidden", "tItemType", SrpForbiddenBean.TYPE_NAME);
                                                            jSONObjectA.put("resource", ((JSONObject) value).getJSONObject(str31));
                                                            jSONObject32.put(d9.a.f12892a.a(), jSONObjectA);
                                                        }
                                                        str = str31;
                                                        bVar7 = bVar6;
                                                        str4 = str23;
                                                        jSONObject9 = jSONObject32;
                                                        str38 = str22;
                                                        jSONObject3 = jSONObject31;
                                                        str39 = str24;
                                                        jSONObject14 = jSONObject30;
                                                        jSONArray3 = jSONArray5;
                                                        jSONObject15 = jSONObject33;
                                                    } else {
                                                        str21 = str31;
                                                        jSONObject34 = jSONObject31;
                                                        jSONObject35 = jSONObject13;
                                                        i.e(key, "key");
                                                        i.e(value, "value");
                                                        iSurgeon4 = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                            iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                            str25 = str5;
                                                        } else if (value instanceof JSONObject) {
                                                            str25 = str5;
                                                            jSONObject32.put(key, value);
                                                        } else {
                                                            str25 = str5;
                                                            jSONObject32.put(key, value);
                                                        }
                                                        JSONObject jSONObject77 = jSONObject34;
                                                        str5 = str25;
                                                        jSONObject3 = jSONObject77;
                                                        jSONObject13 = jSONObject35;
                                                        bVar7 = bVar6;
                                                        jSONObject14 = jSONObject30;
                                                        obj14 = obj14;
                                                        str39 = str24;
                                                        str36 = str36;
                                                        str4 = str23;
                                                        str37 = str37;
                                                        jSONArray3 = jSONArray5;
                                                        obj2 = obj2;
                                                        jSONObject15 = jSONObject33;
                                                        jSONObject9 = jSONObject32;
                                                        str38 = str22;
                                                        str = str21;
                                                    }
                                                    break;
                                                case 814196007:
                                                    jSONObject33 = jSONObject15;
                                                    str24 = str39;
                                                    jSONObject37 = jSONObject31;
                                                    cVar = null;
                                                    obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                    str32 = str;
                                                    str22 = str38;
                                                    if (key.equals("searchRapidFilters")) {
                                                        i.e(value, "value");
                                                        zO2 = o(jSONObject30, key);
                                                        iSurgeon10 = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon10, "1846815976")) {
                                                            if (!(value instanceof JSONObject)) {
                                                                Map map5 = (Map) value;
                                                                map5.put("tItemType", "nt_rapid_filters");
                                                                map5.put(str40, jSONObject13);
                                                                jSONObject52 = jSONObject9;
                                                                jSONObject52.put(key, value);
                                                                bVarC3 = c();
                                                                if (bVarC3 instanceof c) {
                                                                    cVar4 = (c) bVarC3;
                                                                } else {
                                                                    cVar4 = null;
                                                                }
                                                                if (cVar4 != null) {
                                                                    jSONArray9 = jSONArray5;
                                                                    jSONArray9 = jSONArray5;
                                                                    cVar4.j(d(), (JSONObject) value, jSONObject37, zO2);
                                                                }
                                                            }
                                                            jSONArray9 = jSONArray5;
                                                            jSONArray9 = jSONArray5;
                                                            jSONObject9 = jSONObject52;
                                                            jSONObject3 = jSONObject37;
                                                            str39 = str24;
                                                            str38 = str22;
                                                            jSONObject14 = jSONObject30;
                                                            jSONArray3 = jSONArray9;
                                                            str = str32;
                                                            bVar7 = this;
                                                            jSONObject15 = jSONObject33;
                                                        } else {
                                                            jSONArray9 = jSONArray5;
                                                            iSurgeon10.surgeon$dispatch("1846815976", new Object[]{this, key, value, jSONObject9, jSONObject13, jSONObject37, Boolean.valueOf(zO2)});
                                                        }
                                                        jSONArray9 = jSONArray5;
                                                        jSONObject52 = jSONObject9;
                                                        jSONArray9 = jSONArray5;
                                                        jSONArray9 = jSONArray5;
                                                        jSONObject9 = jSONObject52;
                                                        jSONObject3 = jSONObject37;
                                                        str39 = str24;
                                                        str38 = str22;
                                                        jSONObject14 = jSONObject30;
                                                        jSONArray3 = jSONArray9;
                                                        str = str32;
                                                        bVar7 = this;
                                                        jSONObject15 = jSONObject33;
                                                    } else {
                                                        str21 = str32;
                                                        jSONArray5 = jSONArray5;
                                                        jSONObject32 = jSONObject9;
                                                        jSONObject34 = jSONObject37;
                                                        str23 = str4;
                                                        bVar6 = this;
                                                        jSONObject35 = jSONObject13;
                                                        i.e(key, "key");
                                                        i.e(value, "value");
                                                        iSurgeon4 = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                            iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                            str25 = str5;
                                                        } else if (value instanceof JSONObject) {
                                                            str25 = str5;
                                                            jSONObject32.put(key, value);
                                                        } else {
                                                            str25 = str5;
                                                            jSONObject32.put(key, value);
                                                        }
                                                        JSONObject jSONObject78 = jSONObject34;
                                                        str5 = str25;
                                                        jSONObject3 = jSONObject78;
                                                        jSONObject13 = jSONObject35;
                                                        bVar7 = bVar6;
                                                        jSONObject14 = jSONObject30;
                                                        obj14 = obj14;
                                                        str39 = str24;
                                                        str36 = str36;
                                                        str4 = str23;
                                                        str37 = str37;
                                                        jSONArray3 = jSONArray5;
                                                        obj2 = obj2;
                                                        jSONObject15 = jSONObject33;
                                                        jSONObject9 = jSONObject32;
                                                        str38 = str22;
                                                        str = str21;
                                                    }
                                                    break;
                                                case 1177280081:
                                                    obj5 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                    obj6 = obj;
                                                    if (key.equals(obj6)) {
                                                        i.e(value, "value");
                                                        iSurgeon5 = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon5, "678638632")) {
                                                            obj = obj6;
                                                            if (!(value instanceof JSONObject)) {
                                                                aVarD2 = d();
                                                                if (aVarD2 != null) {
                                                                    aVarD2.setBizType(str37);
                                                                }
                                                                JSONObject jSONObject79 = (JSONObject) value;
                                                                str26 = str;
                                                                jSONArray6 = jSONObject79.getJSONArray(str26);
                                                                if (jSONArray6 != null || jSONArray6.size() <= 0) {
                                                                    aVarD3 = d();
                                                                    if (aVarD3 != null) {
                                                                        strP2 = aVarD3.p();
                                                                    } else {
                                                                        strP2 = null;
                                                                    }
                                                                    sb.a.C0186a.b(10005, 10, str36, null, i0.g(new Pair[]{new Pair(str39, strP2), new Pair(str38, str37)}));
                                                                }
                                                                jSONArray7 = jSONObject79.getJSONArray(str26);
                                                                if (jSONArray7 != null) {
                                                                    it2 = jSONArray7.iterator();
                                                                    while (it2.hasNext()) {
                                                                        next = it2.next();
                                                                        if (next instanceof JSONObject) {
                                                                            jSONObject40 = (JSONObject) next;
                                                                            string2 = jSONObject40.getString("itemType");
                                                                            if (i.a(string2, "productV3")) {
                                                                                if (jSONObject15 != null) {
                                                                                    ((Map) next).put("descriptionUtLogMap", jSONObject15);
                                                                                }
                                                                                obj10 = jSONObject40.get("tItemType");
                                                                                if (obj10 != null) {
                                                                                    string5 = obj10.toString();
                                                                                } else {
                                                                                    string5 = null;
                                                                                }
                                                                                if (string5 != null) {
                                                                                    jSONObject41 = jSONObject15;
                                                                                    z10 = false;
                                                                                    if (t.t(string5, "nj_", false)) {
                                                                                        Map map6 = (Map) next;
                                                                                        map6.put("tItemType", AHEListBean.TYPE_NAME);
                                                                                        map6.put(str4, string5);
                                                                                        map6.put(str40, jSONObject13);
                                                                                    }
                                                                                } else {
                                                                                    jSONObject41 = jSONObject15;
                                                                                    z10 = false;
                                                                                }
                                                                                if (string5 != null && t.t(string5, str5, z10)) {
                                                                                    Map map7 = (Map) next;
                                                                                    map7.put("tItemType", AHEListBean.TYPE_NAME);
                                                                                    map7.put(str4, string5);
                                                                                    map7.put(str40, jSONObject13);
                                                                                }
                                                                            } else {
                                                                                jSONObject41 = jSONObject15;
                                                                                if (i.a(string2, "tips")) {
                                                                                    obj9 = jSONObject40.get("tItemType");
                                                                                    if (obj9 != null) {
                                                                                        string4 = obj9.toString();
                                                                                    } else {
                                                                                        string4 = null;
                                                                                    }
                                                                                    if (string4 == null && t.t(string4, str5, false)) {
                                                                                        Map map8 = (Map) next;
                                                                                        map8.put("tItemType", AHEModsBean.TYPE_NAME);
                                                                                        map8.put(str4, string4);
                                                                                        obj7 = obj5;
                                                                                        map8.put(obj7, string4);
                                                                                        map8.put(str40, jSONObject13);
                                                                                    }
                                                                                } else {
                                                                                    obj7 = obj5;
                                                                                    obj8 = jSONObject40.get("tItemType");
                                                                                    if (obj8 != null) {
                                                                                        string3 = obj8.toString();
                                                                                    } else {
                                                                                        string3 = null;
                                                                                    }
                                                                                    if (string3 != null && t.t(string3, str5, false)) {
                                                                                        Map map9 = (Map) next;
                                                                                        map9.put("tItemType", AHEListBean.TYPE_NAME);
                                                                                        map9.put(str4, string3);
                                                                                        map9.put(str40, jSONObject13);
                                                                                    }
                                                                                }
                                                                                jSONArray8 = jSONArray5;
                                                                                jSONArray8.add(next);
                                                                                jSONObject42 = jSONObject31;
                                                                                c().c(jSONObject40, jSONObject42, d());
                                                                            }
                                                                            obj7 = obj5;
                                                                            jSONArray8 = jSONArray5;
                                                                            jSONArray8.add(next);
                                                                            jSONObject42 = jSONObject31;
                                                                            c().c(jSONObject40, jSONObject42, d());
                                                                        } else {
                                                                            jSONObject41 = jSONObject15;
                                                                            jSONObject42 = jSONObject31;
                                                                            obj7 = obj5;
                                                                            jSONArray8 = jSONArray5;
                                                                        }
                                                                        jSONArray5 = jSONArray8;
                                                                        obj5 = obj7;
                                                                        jSONObject31 = jSONObject42;
                                                                        it2 = it2;
                                                                        jSONObject15 = jSONObject41;
                                                                    }
                                                                }
                                                                jSONObject38 = jSONObject15;
                                                                jSONObject39 = jSONObject31;
                                                            }
                                                            jSONArray3 = jSONArray5;
                                                            jSONObject3 = jSONObject39;
                                                            str39 = str39;
                                                            str38 = str38;
                                                            str12 = str12;
                                                            str11 = str11;
                                                            it = it;
                                                            jSONObject14 = jSONObject30;
                                                            jSONObject15 = jSONObject38;
                                                            str = str26;
                                                            bVar7 = this;
                                                        } else {
                                                            obj = obj6;
                                                            iSurgeon5.surgeon$dispatch("678638632", new Object[]{this, value, jSONArray5, jSONObject15, jSONObject13, jSONObject31});
                                                        }
                                                        jSONObject38 = jSONObject15;
                                                        str39 = str39;
                                                        str26 = str;
                                                        jSONObject39 = jSONObject31;
                                                        str38 = str38;
                                                        jSONArray3 = jSONArray5;
                                                        jSONObject3 = jSONObject39;
                                                        str39 = str39;
                                                        str38 = str38;
                                                        str12 = str12;
                                                        str11 = str11;
                                                        it = it;
                                                        jSONObject14 = jSONObject30;
                                                        jSONObject15 = jSONObject38;
                                                        str = str26;
                                                        bVar7 = this;
                                                    } else {
                                                        obj = obj6;
                                                        jSONObject33 = jSONObject15;
                                                        str24 = str39;
                                                        String str42 = str;
                                                        jSONObject37 = jSONObject31;
                                                        obj4 = obj5;
                                                        cVar = null;
                                                        str22 = str38;
                                                        str21 = str42;
                                                        jSONObject32 = jSONObject9;
                                                        jSONObject34 = jSONObject37;
                                                        str23 = str4;
                                                        bVar6 = this;
                                                        jSONObject35 = jSONObject13;
                                                        i.e(key, "key");
                                                        i.e(value, "value");
                                                        iSurgeon4 = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                            iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                            str25 = str5;
                                                        } else if (value instanceof JSONObject) {
                                                            str25 = str5;
                                                            jSONObject32.put(key, value);
                                                        } else {
                                                            str25 = str5;
                                                            jSONObject32.put(key, value);
                                                        }
                                                        JSONObject jSONObject710 = jSONObject34;
                                                        str5 = str25;
                                                        jSONObject3 = jSONObject710;
                                                        jSONObject13 = jSONObject35;
                                                        bVar7 = bVar6;
                                                        jSONObject14 = jSONObject30;
                                                        obj14 = obj14;
                                                        str39 = str24;
                                                        str36 = str36;
                                                        str4 = str23;
                                                        str37 = str37;
                                                        jSONArray3 = jSONArray5;
                                                        obj2 = obj2;
                                                        jSONObject15 = jSONObject33;
                                                        jSONObject9 = jSONObject32;
                                                        str38 = str22;
                                                        str = str21;
                                                    }
                                                    break;
                                                default:
                                                    break;
                                            }
                                        } else {
                                            jSONArray5 = jSONArray3;
                                        }
                                        jSONObject33 = jSONObject15;
                                        str24 = str39;
                                        str5 = str5;
                                        str37 = str37;
                                        str21 = str;
                                        obj2 = obj2;
                                        str19 = str19;
                                        jSONObject34 = jSONObject31;
                                        cVar = null;
                                        obj14 = obj14;
                                        obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                        str22 = str38;
                                        str36 = str36;
                                        jSONObject32 = jSONObject9;
                                        jSONObject30 = jSONObject30;
                                        str23 = str4;
                                        bVar6 = this;
                                        jSONObject35 = jSONObject13;
                                        i.e(key, "key");
                                        i.e(value, "value");
                                        iSurgeon4 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                            iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                            str25 = str5;
                                        } else if (value instanceof JSONObject) {
                                            str25 = str5;
                                            jSONObject32.put(key, value);
                                        } else {
                                            str25 = str5;
                                            jSONObject32.put(key, value);
                                        }
                                        JSONObject jSONObject711 = jSONObject34;
                                        str5 = str25;
                                        jSONObject3 = jSONObject711;
                                        jSONObject13 = jSONObject35;
                                        bVar7 = bVar6;
                                        jSONObject14 = jSONObject30;
                                        obj14 = obj14;
                                        str39 = str24;
                                        str36 = str36;
                                        str4 = str23;
                                        str37 = str37;
                                        jSONArray3 = jSONArray5;
                                        obj2 = obj2;
                                        jSONObject15 = jSONObject33;
                                        jSONObject9 = jSONObject32;
                                        str38 = str22;
                                        str = str21;
                                    } else {
                                        bVar4 = bVar7;
                                        jSONObject22 = jSONObject3;
                                        str13 = str11;
                                        str2 = str36;
                                        jSONObject23 = jSONObject9;
                                        jSONObject2 = null;
                                        jSONObject24 = jSONObject13;
                                        jSONObject20 = jSONObject14;
                                        iSurgeon3 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon3, "2069081571")) {
                                            iSurgeon3.surgeon$dispatch("2069081571", new Object[]{bVar4, jSONObject20, jSONObject12, jSONObject23, jSONObject24, jSONObject22});
                                            jSONObject19 = jSONObject23;
                                            jSONObject16 = jSONObject24;
                                            jSONObject3 = jSONObject22;
                                            bVar7 = bVar4;
                                            str3 = string12;
                                            jSONObject17 = jSONObject10;
                                            str14 = str10;
                                        } else {
                                            if (jSONObject20 != null) {
                                                jSONArray4 = jSONObject20.getJSONArray("listHeader");
                                            } else {
                                                jSONArray4 = null;
                                            }
                                            if (jSONArray4 == null) {
                                                if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                                                    jSONObject18 = jSONObject12;
                                                    jSONObject18 = jSONObject12;
                                                    y.N(jSONArray4, (String) null, (String) null, (String) null, (kv1.l) null, 63);
                                                }
                                                jSONObject18 = jSONObject12;
                                                for (Object obj15 : jSONArray4) {
                                                    if (obj15 instanceof String) {
                                                        str16 = (String) obj15;
                                                    } else {
                                                        str16 = null;
                                                    }
                                                    if (str16 == null) {
                                                        if (bVar4.o(jSONObject20, str16)) {
                                                            obj3 = jSONObject18.get(str16);
                                                            if (obj3 instanceof JSONObject) {
                                                                jSONObject25 = jSONObject23;
                                                                jSONObject26 = jSONObject24;
                                                                jSONObject27 = jSONObject22;
                                                                str17 = string12;
                                                                jSONObject28 = jSONObject10;
                                                                str18 = str10;
                                                                bVar4.p(str16, (JSONObject) obj3, jSONObject25, jSONObject26, jSONObject27);
                                                            } else {
                                                                jSONObject25 = jSONObject23;
                                                                jSONObject26 = jSONObject24;
                                                                jSONObject27 = jSONObject22;
                                                                str17 = string12;
                                                                jSONObject28 = jSONObject10;
                                                                str18 = str10;
                                                                if (obj3 instanceof JSONArray) {
                                                                    for (Object obj16 : (Iterable) obj3) {
                                                                        if (obj16 instanceof JSONObject) {
                                                                            jSONObject29 = (JSONObject) obj16;
                                                                        } else {
                                                                            jSONObject29 = null;
                                                                        }
                                                                        if (jSONObject29 != null) {
                                                                            p(str16, jSONObject29, jSONObject25, jSONObject26, jSONObject27);
                                                                        }
                                                                    }
                                                                } else {
                                                                    bVar5 = this;
                                                                    if (!tb.a.f16105a.a()) {
                                                                        Log.isLoggable("SearchFlowLog", 2);
                                                                    }
                                                                }
                                                            }
                                                            bVar5 = this;
                                                        } else if (!tb.a.f16105a.a()) {
                                                            Log.isLoggable("SearchFlowLog", 2);
                                                        }
                                                        bVar4 = bVar5;
                                                        jSONObject23 = jSONObject25;
                                                        string12 = str17;
                                                        jSONObject10 = jSONObject28;
                                                        str10 = str18;
                                                        jSONObject24 = jSONObject26;
                                                        jSONObject22 = jSONObject27;
                                                    } else if (!tb.a.f16105a.a()) {
                                                        Log.isLoggable("SearchFlowLog", 2);
                                                    }
                                                    jSONObject25 = jSONObject23;
                                                    jSONObject26 = jSONObject24;
                                                    jSONObject27 = jSONObject22;
                                                    bVar5 = bVar4;
                                                    str17 = string12;
                                                    jSONObject28 = jSONObject10;
                                                    str18 = str10;
                                                    bVar4 = bVar5;
                                                    jSONObject23 = jSONObject25;
                                                    string12 = str17;
                                                    jSONObject10 = jSONObject28;
                                                    str10 = str18;
                                                    jSONObject24 = jSONObject26;
                                                    jSONObject22 = jSONObject27;
                                                }
                                            } else if (!tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                                                jSONObject18 = jSONObject12;
                                                jSONObject18.containsKey("marketingFloorChoice");
                                            } else {
                                                jSONObject18 = jSONObject12;
                                            }
                                            jSONObject19 = jSONObject23;
                                            jSONObject16 = jSONObject24;
                                            jSONObject3 = jSONObject22;
                                            bVar7 = bVar4;
                                            str3 = string12;
                                            jSONObject17 = jSONObject10;
                                        }
                                        if (jSONObject16 != null) {
                                            jSONObject18 = jSONObject12;
                                            jSONObject17.put(str40, jSONObject16);
                                        }
                                        jSONObject18 = jSONObject12;
                                        com.aliexpress.service.utils.l.e("ImageRequestAdapterV3", "newPageInfo = " + jSONObject16, new Object[0]);
                                        if (jSONObject18 != null && (objRemove2 = jSONObject18.remove("sceneHeader")) != null) {
                                            jSONObject19.put("sceneHeader", objRemove2);
                                        }
                                        if (jSONObject18 != null && (objRemove = jSONObject18.remove("oneSearchDirect")) != null) {
                                            jSONObject19.put("oneSearchDirect", objRemove);
                                        }
                                        jSONObject17.put(str14, jSONObject20);
                                        c12 = 0;
                                        com.aliexpress.service.utils.l.e("ImageRequestAdapterV3", "ParseTime = " + (System.currentTimeMillis() - jCurrentTimeMillis2), new Object[0]);
                                        str15 = "extInfo";
                                        jSONObject17.put(str15, jSONObject16);
                                        jSONObject21 = jSONObject17;
                                    }
                                }
                            } else {
                                jSONObject16 = jSONObject13;
                                str13 = str11;
                                str12 = str12;
                                str2 = str36;
                                str3 = string12;
                                jSONObject17 = jSONObject10;
                                jSONObject18 = jSONObject12;
                                jSONObject19 = jSONObject9;
                                jSONObject2 = null;
                                jSONObject20 = jSONObject14;
                            }
                            str14 = str10;
                            if (jSONObject16 != null) {
                                jSONObject18 = jSONObject12;
                                jSONObject17.put(str40, jSONObject16);
                            }
                            jSONObject18 = jSONObject12;
                            com.aliexpress.service.utils.l.e("ImageRequestAdapterV3", "newPageInfo = " + jSONObject16, new Object[0]);
                            if (jSONObject18 != null) {
                                jSONObject19.put("sceneHeader", objRemove2);
                            }
                            if (jSONObject18 != null) {
                                jSONObject19.put("oneSearchDirect", objRemove);
                            }
                            jSONObject17.put(str14, jSONObject20);
                            c12 = 0;
                            com.aliexpress.service.utils.l.e("ImageRequestAdapterV3", "ParseTime = " + (System.currentTimeMillis() - jCurrentTimeMillis2), new Object[0]);
                            str15 = "extInfo";
                            jSONObject17.put(str15, jSONObject16);
                            jSONObject21 = jSONObject17;
                        } else {
                            str12 = "utLogMap";
                        }
                        if (jSONObject12 != 0) {
                            it = jSONObject12.entrySet().iterator();
                            while (true) {
                                str12 = str12;
                                if (it.hasNext()) {
                                    Map.Entry<String, Object> next3 = it.next();
                                    it = it;
                                    key = next3.getKey();
                                    str11 = str11;
                                    value = next3.getValue();
                                    str19 = "SearchFlowLog";
                                    str20 = AHEModsBean.TYPE_NAME;
                                    jSONObject30 = jSONObject14;
                                    jSONObject31 = jSONObject3;
                                    if (key != null) {
                                        jSONArray5 = jSONArray3;
                                        switch (key.hashCode()) {
                                            case -2024619627:
                                                jSONObject33 = jSONObject15;
                                                str24 = str39;
                                                str5 = str5;
                                                str37 = str37;
                                                str21 = str;
                                                obj2 = obj2;
                                                str19 = str19;
                                                jSONObject34 = jSONObject31;
                                                cVar = null;
                                                obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                str22 = str38;
                                                str36 = str36;
                                                jSONObject32 = jSONObject9;
                                                jSONObject30 = jSONObject30;
                                                str20 = AHEModsBean.TYPE_NAME;
                                                str23 = str4;
                                                bVar6 = this;
                                                jSONObject35 = jSONObject13;
                                                if (key.equals("sortBar")) {
                                                    obj14 = obj14;
                                                    i.e(key, "key");
                                                    i.e(value, "value");
                                                    iSurgeon4 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                        iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                        str25 = str5;
                                                    } else if (value instanceof JSONObject) {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    } else {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    }
                                                    JSONObject jSONObject712 = jSONObject34;
                                                    str5 = str25;
                                                    jSONObject3 = jSONObject712;
                                                    jSONObject13 = jSONObject35;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    obj14 = obj14;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    str = str21;
                                                } else {
                                                    i.e(value, "value");
                                                    zO = bVar6.o(jSONObject30, key);
                                                    iSurgeon6 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon6, "-110570834")) {
                                                        if (!(value instanceof JSONObject)) {
                                                            if (jSONObject35 == null) {
                                                                obj11 = obj14;
                                                            } else if (i.a(jSONObject35.get("filterSelected"), "true")) {
                                                                ((JSONObject) value).put("filterSelected", (Object) "true");
                                                                obj11 = obj14;
                                                            } else {
                                                                obj11 = obj14;
                                                                ((JSONObject) value).put("filterSelected", obj11);
                                                            }
                                                            ((Map) value).put(str40, jSONObject35);
                                                            jSONObject32.put(key, value);
                                                            bVarC = bVar6.c();
                                                            if (bVarC instanceof c) {
                                                                cVar2 = (c) bVarC;
                                                            } else {
                                                                cVar2 = null;
                                                            }
                                                            if (cVar2 != null) {
                                                                cVar2.k(bVar6.d(), (JSONObject) value, jSONObject34, zO);
                                                            }
                                                        }
                                                        jSONObject13 = jSONObject35;
                                                        jSONObject3 = jSONObject34;
                                                        bVar7 = bVar6;
                                                        jSONObject14 = jSONObject30;
                                                        obj14 = obj11;
                                                        str39 = str24;
                                                        str36 = str36;
                                                        str4 = str23;
                                                        str37 = str37;
                                                        jSONArray3 = jSONArray5;
                                                        obj2 = obj2;
                                                        jSONObject15 = jSONObject33;
                                                        str5 = str5;
                                                        jSONObject9 = jSONObject32;
                                                        str38 = str22;
                                                        str = str21;
                                                    } else {
                                                        iSurgeon6.surgeon$dispatch("-110570834", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, Boolean.valueOf(zO)});
                                                    }
                                                    obj11 = obj14;
                                                    jSONObject13 = jSONObject35;
                                                    jSONObject3 = jSONObject34;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    obj14 = obj11;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                    str5 = str5;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    str = str21;
                                                }
                                                break;
                                            case -1293490450:
                                                jSONObject43 = jSONObject13;
                                                jSONObject33 = jSONObject15;
                                                str24 = str39;
                                                str27 = str40;
                                                str5 = str5;
                                                str37 = str37;
                                                str21 = str;
                                                obj2 = obj2;
                                                cVar = null;
                                                obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                str22 = str38;
                                                str36 = str36;
                                                jSONObject32 = jSONObject9;
                                                jSONObject30 = jSONObject30;
                                                str20 = AHEModsBean.TYPE_NAME;
                                                str23 = str4;
                                                bVar6 = this;
                                                if (key.equals("atmosphereBanner")) {
                                                    obj14 = obj14;
                                                    str19 = str19;
                                                    jSONObject34 = jSONObject31;
                                                    jSONObject35 = jSONObject43;
                                                    str40 = str27;
                                                    i.e(key, "key");
                                                    i.e(value, "value");
                                                    iSurgeon4 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                        iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                        str25 = str5;
                                                    } else if (value instanceof JSONObject) {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    } else {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    }
                                                    JSONObject jSONObject713 = jSONObject34;
                                                    str5 = str25;
                                                    jSONObject3 = jSONObject713;
                                                    jSONObject13 = jSONObject35;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    obj14 = obj14;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    str = str21;
                                                } else {
                                                    i.e(value, "value");
                                                    iSurgeon7 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon7, "-2027234515")) {
                                                        iSurgeon7.surgeon$dispatch("-2027234515", new Object[]{bVar6, key, value, jSONObject32, jSONObject43, jSONObject31, jSONObject30});
                                                    } else if (!(value instanceof JSONObject)) {
                                                        jSONObject44 = (JSONObject) value;
                                                        jSONObject45 = jSONObject44.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data);
                                                        if (jSONObject45 != null) {
                                                            jSONObject44.getString("atmosphereType");
                                                        } else {
                                                            jSONObject44.getString("atmosphereType");
                                                        }
                                                        if (jSONObject30 == null) {
                                                            tb.a.f16105a.a();
                                                        } else {
                                                            zN = bVar6.n(jSONObject30, key);
                                                            Map map10 = (Map) value;
                                                            jSONObject46 = jSONObject43;
                                                            str40 = str27;
                                                            map10.put(str40, jSONObject46);
                                                            map10.put("tItemType", CommonAHEModsBean.TYPE_NAME);
                                                            map10.put(obj4, "ahe_image_search_gold_bar");
                                                            jSONObject32.put(key, value);
                                                            if (!tb.a.f16105a.a()) {
                                                                Log.isLoggable(str19, 2);
                                                            }
                                                            bVarC2 = bVar6.c();
                                                            if (bVarC2 instanceof c) {
                                                                cVar3 = (c) bVarC2;
                                                            } else {
                                                                cVar3 = null;
                                                            }
                                                            if (cVar3 != null) {
                                                                jSONObject47 = jSONObject31;
                                                                cVar3.h(bVar6.d(), jSONObject44, jSONObject47, zN);
                                                            } else {
                                                                jSONObject47 = jSONObject31;
                                                            }
                                                        }
                                                        jSONObject13 = jSONObject46;
                                                        jSONObject3 = jSONObject47;
                                                        bVar7 = bVar6;
                                                        jSONObject14 = jSONObject30;
                                                        str39 = str24;
                                                        str36 = str36;
                                                        str4 = str23;
                                                        str37 = str37;
                                                        jSONArray3 = jSONArray5;
                                                        obj2 = obj2;
                                                        jSONObject15 = jSONObject33;
                                                        str5 = str5;
                                                        jSONObject9 = jSONObject32;
                                                        str38 = str22;
                                                        str = str21;
                                                    } else {
                                                        tb.a.f16105a.a();
                                                    }
                                                    jSONObject47 = jSONObject31;
                                                    jSONObject46 = jSONObject43;
                                                    str40 = str27;
                                                    jSONObject13 = jSONObject46;
                                                    jSONObject3 = jSONObject47;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                    str5 = str5;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    str = str21;
                                                }
                                                break;
                                            case -710469376:
                                                jSONObject33 = jSONObject15;
                                                str24 = str39;
                                                str37 = str37;
                                                obj12 = obj2;
                                                cVar = null;
                                                obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                str36 = str36;
                                                str28 = str;
                                                jSONObject30 = jSONObject30;
                                                str22 = str38;
                                                str20 = AHEModsBean.TYPE_NAME;
                                                jSONObject32 = jSONObject9;
                                                str23 = str4;
                                                bVar6 = this;
                                                if (key.equals(obj12)) {
                                                    str21 = str28;
                                                    jSONObject35 = jSONObject13;
                                                    str5 = str5;
                                                    obj2 = obj12;
                                                    obj14 = obj14;
                                                    jSONObject34 = jSONObject31;
                                                    str19 = str19;
                                                    i.e(key, "key");
                                                    i.e(value, "value");
                                                    iSurgeon4 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                        iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                        str25 = str5;
                                                    } else if (value instanceof JSONObject) {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    } else {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    }
                                                    JSONObject jSONObject714 = jSONObject34;
                                                    str5 = str25;
                                                    jSONObject3 = jSONObject714;
                                                    jSONObject13 = jSONObject35;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    obj14 = obj14;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                } else {
                                                    i.e(value, "value");
                                                    iSurgeon8 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon8, "1001985781")) {
                                                        obj13 = obj12;
                                                        iSurgeon8.surgeon$dispatch("1001985781", new Object[]{bVar6, key, value, jSONObject32});
                                                    } else {
                                                        obj13 = obj12;
                                                        if (!(value instanceof JSONObject)) {
                                                        }
                                                        bVar7 = bVar6;
                                                        jSONObject14 = jSONObject30;
                                                        str39 = str24;
                                                        str36 = str36;
                                                        str4 = str23;
                                                        str37 = str37;
                                                        jSONArray3 = jSONArray5;
                                                        obj2 = obj13;
                                                        jSONObject15 = jSONObject33;
                                                        str5 = str30;
                                                        jSONObject3 = jSONObject51;
                                                        jSONObject13 = jSONObject50;
                                                        str40 = str29;
                                                    }
                                                    str21 = str28;
                                                    jSONObject50 = jSONObject13;
                                                    jSONObject51 = jSONObject31;
                                                    str29 = str40;
                                                    str30 = str5;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj13;
                                                    jSONObject15 = jSONObject33;
                                                    str5 = str30;
                                                    jSONObject3 = jSONObject51;
                                                    jSONObject13 = jSONObject50;
                                                    str40 = str29;
                                                }
                                                jSONObject9 = jSONObject32;
                                                str38 = str22;
                                                str = str21;
                                                break;
                                            case -553229340:
                                                jSONObject33 = jSONObject15;
                                                str24 = str39;
                                                cVar = null;
                                                obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                str31 = str;
                                                str22 = str38;
                                                jSONObject32 = jSONObject9;
                                                str23 = str4;
                                                bVar6 = this;
                                                if (key.equals("searchPopup")) {
                                                    str21 = str31;
                                                    jSONObject34 = jSONObject31;
                                                    jSONObject35 = jSONObject13;
                                                    i.e(key, "key");
                                                    i.e(value, "value");
                                                    iSurgeon4 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                        iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                        str25 = str5;
                                                    } else if (value instanceof JSONObject) {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    } else {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    }
                                                    JSONObject jSONObject715 = jSONObject34;
                                                    str5 = str25;
                                                    jSONObject3 = jSONObject715;
                                                    jSONObject13 = jSONObject35;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    obj14 = obj14;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    str = str21;
                                                } else {
                                                    i.e(value, "value");
                                                    iSurgeon9 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon9, "-1453134247")) {
                                                        iSurgeon9.surgeon$dispatch("-1453134247", new Object[]{bVar6, key, value, jSONObject32});
                                                    } else if (value instanceof JSONObject) {
                                                        JSONObject jSONObjectA2 = u.a("type", "forbidden", "tItemType", SrpForbiddenBean.TYPE_NAME);
                                                        jSONObjectA2.put("resource", ((JSONObject) value).getJSONObject(str31));
                                                        jSONObject32.put(d9.a.f12892a.a(), jSONObjectA2);
                                                    }
                                                    str = str31;
                                                    bVar7 = bVar6;
                                                    str4 = str23;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    jSONObject3 = jSONObject31;
                                                    str39 = str24;
                                                    jSONObject14 = jSONObject30;
                                                    jSONArray3 = jSONArray5;
                                                    jSONObject15 = jSONObject33;
                                                }
                                                break;
                                            case 814196007:
                                                jSONObject33 = jSONObject15;
                                                str24 = str39;
                                                jSONObject37 = jSONObject31;
                                                cVar = null;
                                                obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                str32 = str;
                                                str22 = str38;
                                                if (key.equals("searchRapidFilters")) {
                                                    str21 = str32;
                                                    jSONArray5 = jSONArray5;
                                                    jSONObject32 = jSONObject9;
                                                    jSONObject34 = jSONObject37;
                                                    str23 = str4;
                                                    bVar6 = this;
                                                    jSONObject35 = jSONObject13;
                                                    i.e(key, "key");
                                                    i.e(value, "value");
                                                    iSurgeon4 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                        iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                        str25 = str5;
                                                    } else if (value instanceof JSONObject) {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    } else {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    }
                                                    JSONObject jSONObject716 = jSONObject34;
                                                    str5 = str25;
                                                    jSONObject3 = jSONObject716;
                                                    jSONObject13 = jSONObject35;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    obj14 = obj14;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    str = str21;
                                                } else {
                                                    i.e(value, "value");
                                                    zO2 = o(jSONObject30, key);
                                                    iSurgeon10 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon10, "1846815976")) {
                                                        if (!(value instanceof JSONObject)) {
                                                            Map map11 = (Map) value;
                                                            map11.put("tItemType", "nt_rapid_filters");
                                                            map11.put(str40, jSONObject13);
                                                            jSONObject52 = jSONObject9;
                                                            jSONObject52.put(key, value);
                                                            bVarC3 = c();
                                                            if (bVarC3 instanceof c) {
                                                                cVar4 = (c) bVarC3;
                                                            } else {
                                                                cVar4 = null;
                                                            }
                                                            if (cVar4 != null) {
                                                                jSONArray9 = jSONArray5;
                                                                jSONArray9 = jSONArray5;
                                                                cVar4.j(d(), (JSONObject) value, jSONObject37, zO2);
                                                            }
                                                        }
                                                        jSONArray9 = jSONArray5;
                                                        jSONArray9 = jSONArray5;
                                                        jSONObject9 = jSONObject52;
                                                        jSONObject3 = jSONObject37;
                                                        str39 = str24;
                                                        str38 = str22;
                                                        jSONObject14 = jSONObject30;
                                                        jSONArray3 = jSONArray9;
                                                        str = str32;
                                                        bVar7 = this;
                                                        jSONObject15 = jSONObject33;
                                                    } else {
                                                        jSONArray9 = jSONArray5;
                                                        iSurgeon10.surgeon$dispatch("1846815976", new Object[]{this, key, value, jSONObject9, jSONObject13, jSONObject37, Boolean.valueOf(zO2)});
                                                    }
                                                    jSONArray9 = jSONArray5;
                                                    jSONObject52 = jSONObject9;
                                                    jSONArray9 = jSONArray5;
                                                    jSONArray9 = jSONArray5;
                                                    jSONObject9 = jSONObject52;
                                                    jSONObject3 = jSONObject37;
                                                    str39 = str24;
                                                    str38 = str22;
                                                    jSONObject14 = jSONObject30;
                                                    jSONArray3 = jSONArray9;
                                                    str = str32;
                                                    bVar7 = this;
                                                    jSONObject15 = jSONObject33;
                                                }
                                                break;
                                            case 1177280081:
                                                obj5 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                obj6 = obj;
                                                if (key.equals(obj6)) {
                                                    i.e(value, "value");
                                                    iSurgeon5 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon5, "678638632")) {
                                                        obj = obj6;
                                                        if (!(value instanceof JSONObject)) {
                                                            aVarD2 = d();
                                                            if (aVarD2 != null) {
                                                                aVarD2.setBizType(str37);
                                                            }
                                                            JSONObject jSONObject717 = (JSONObject) value;
                                                            str26 = str;
                                                            jSONArray6 = jSONObject717.getJSONArray(str26);
                                                            if (jSONArray6 != null) {
                                                                aVarD3 = d();
                                                                if (aVarD3 != null) {
                                                                    strP2 = aVarD3.p();
                                                                } else {
                                                                    strP2 = null;
                                                                }
                                                                sb.a.C0186a.b(10005, 10, str36, null, i0.g(new Pair[]{new Pair(str39, strP2), new Pair(str38, str37)}));
                                                            } else {
                                                                aVarD3 = d();
                                                                if (aVarD3 != null) {
                                                                    strP2 = aVarD3.p();
                                                                } else {
                                                                    strP2 = null;
                                                                }
                                                                sb.a.C0186a.b(10005, 10, str36, null, i0.g(new Pair[]{new Pair(str39, strP2), new Pair(str38, str37)}));
                                                            }
                                                            jSONArray7 = jSONObject717.getJSONArray(str26);
                                                            if (jSONArray7 != null) {
                                                                it2 = jSONArray7.iterator();
                                                                while (it2.hasNext()) {
                                                                    next = it2.next();
                                                                    if (next instanceof JSONObject) {
                                                                        jSONObject41 = jSONObject15;
                                                                        jSONObject42 = jSONObject31;
                                                                        obj7 = obj5;
                                                                        jSONArray8 = jSONArray5;
                                                                    } else {
                                                                        jSONObject40 = (JSONObject) next;
                                                                        string2 = jSONObject40.getString("itemType");
                                                                        if (i.a(string2, "productV3")) {
                                                                            if (jSONObject15 != null) {
                                                                                ((Map) next).put("descriptionUtLogMap", jSONObject15);
                                                                            }
                                                                            obj10 = jSONObject40.get("tItemType");
                                                                            if (obj10 != null) {
                                                                                string5 = obj10.toString();
                                                                            } else {
                                                                                string5 = null;
                                                                            }
                                                                            if (string5 != null) {
                                                                                jSONObject41 = jSONObject15;
                                                                                z10 = false;
                                                                                if (t.t(string5, "nj_", false)) {
                                                                                    Map map12 = (Map) next;
                                                                                    map12.put("tItemType", AHEListBean.TYPE_NAME);
                                                                                    map12.put(str4, string5);
                                                                                    map12.put(str40, jSONObject13);
                                                                                }
                                                                            } else {
                                                                                jSONObject41 = jSONObject15;
                                                                                z10 = false;
                                                                            }
                                                                            if (string5 != null) {
                                                                                Map map13 = (Map) next;
                                                                                map13.put("tItemType", AHEListBean.TYPE_NAME);
                                                                                map13.put(str4, string5);
                                                                                map13.put(str40, jSONObject13);
                                                                            }
                                                                        } else {
                                                                            jSONObject41 = jSONObject15;
                                                                            if (i.a(string2, "tips")) {
                                                                                obj9 = jSONObject40.get("tItemType");
                                                                                if (obj9 != null) {
                                                                                    string4 = obj9.toString();
                                                                                } else {
                                                                                    string4 = null;
                                                                                }
                                                                                if (string4 == null) {
                                                                                }
                                                                            } else {
                                                                                obj7 = obj5;
                                                                                obj8 = jSONObject40.get("tItemType");
                                                                                if (obj8 != null) {
                                                                                    string3 = obj8.toString();
                                                                                } else {
                                                                                    string3 = null;
                                                                                }
                                                                                if (string3 != null) {
                                                                                    Map map14 = (Map) next;
                                                                                    map14.put("tItemType", AHEListBean.TYPE_NAME);
                                                                                    map14.put(str4, string3);
                                                                                    map14.put(str40, jSONObject13);
                                                                                }
                                                                            }
                                                                            jSONArray8 = jSONArray5;
                                                                            jSONArray8.add(next);
                                                                            jSONObject42 = jSONObject31;
                                                                            c().c(jSONObject40, jSONObject42, d());
                                                                        }
                                                                        obj7 = obj5;
                                                                        jSONArray8 = jSONArray5;
                                                                        jSONArray8.add(next);
                                                                        jSONObject42 = jSONObject31;
                                                                        c().c(jSONObject40, jSONObject42, d());
                                                                    }
                                                                    jSONArray5 = jSONArray8;
                                                                    obj5 = obj7;
                                                                    jSONObject31 = jSONObject42;
                                                                    it2 = it2;
                                                                    jSONObject15 = jSONObject41;
                                                                }
                                                            }
                                                            jSONObject38 = jSONObject15;
                                                            jSONObject39 = jSONObject31;
                                                            break;
                                                        }
                                                        jSONArray3 = jSONArray5;
                                                        jSONObject3 = jSONObject39;
                                                        str39 = str39;
                                                        str38 = str38;
                                                        str12 = str12;
                                                        str11 = str11;
                                                        it = it;
                                                        jSONObject14 = jSONObject30;
                                                        jSONObject15 = jSONObject38;
                                                        str = str26;
                                                        bVar7 = this;
                                                    } else {
                                                        obj = obj6;
                                                        iSurgeon5.surgeon$dispatch("678638632", new Object[]{this, value, jSONArray5, jSONObject15, jSONObject13, jSONObject31});
                                                    }
                                                    jSONObject38 = jSONObject15;
                                                    str39 = str39;
                                                    str26 = str;
                                                    jSONObject39 = jSONObject31;
                                                    str38 = str38;
                                                    jSONArray3 = jSONArray5;
                                                    jSONObject3 = jSONObject39;
                                                    str39 = str39;
                                                    str38 = str38;
                                                    str12 = str12;
                                                    str11 = str11;
                                                    it = it;
                                                    jSONObject14 = jSONObject30;
                                                    jSONObject15 = jSONObject38;
                                                    str = str26;
                                                    bVar7 = this;
                                                } else {
                                                    obj = obj6;
                                                    jSONObject33 = jSONObject15;
                                                    str24 = str39;
                                                    String str43 = str;
                                                    jSONObject37 = jSONObject31;
                                                    obj4 = obj5;
                                                    cVar = null;
                                                    str22 = str38;
                                                    str21 = str43;
                                                    jSONObject32 = jSONObject9;
                                                    jSONObject34 = jSONObject37;
                                                    str23 = str4;
                                                    bVar6 = this;
                                                    jSONObject35 = jSONObject13;
                                                    i.e(key, "key");
                                                    i.e(value, "value");
                                                    iSurgeon4 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                        iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                        str25 = str5;
                                                    } else if (value instanceof JSONObject) {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    } else {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    }
                                                    JSONObject jSONObject718 = jSONObject34;
                                                    str5 = str25;
                                                    jSONObject3 = jSONObject718;
                                                    jSONObject13 = jSONObject35;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    obj14 = obj14;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    str = str21;
                                                }
                                                break;
                                            default:
                                                break;
                                        }
                                    } else {
                                        jSONArray5 = jSONArray3;
                                    }
                                    jSONObject33 = jSONObject15;
                                    str24 = str39;
                                    str5 = str5;
                                    str37 = str37;
                                    str21 = str;
                                    obj2 = obj2;
                                    str19 = str19;
                                    jSONObject34 = jSONObject31;
                                    cVar = null;
                                    obj14 = obj14;
                                    obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                    str22 = str38;
                                    str36 = str36;
                                    jSONObject32 = jSONObject9;
                                    jSONObject30 = jSONObject30;
                                    str23 = str4;
                                    bVar6 = this;
                                    jSONObject35 = jSONObject13;
                                    i.e(key, "key");
                                    i.e(value, "value");
                                    iSurgeon4 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                        iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                        str25 = str5;
                                    } else if (value instanceof JSONObject) {
                                        str25 = str5;
                                        jSONObject32.put(key, value);
                                    } else {
                                        str25 = str5;
                                        jSONObject32.put(key, value);
                                    }
                                    JSONObject jSONObject719 = jSONObject34;
                                    str5 = str25;
                                    jSONObject3 = jSONObject719;
                                    jSONObject13 = jSONObject35;
                                    bVar7 = bVar6;
                                    jSONObject14 = jSONObject30;
                                    obj14 = obj14;
                                    str39 = str24;
                                    str36 = str36;
                                    str4 = str23;
                                    str37 = str37;
                                    jSONArray3 = jSONArray5;
                                    obj2 = obj2;
                                    jSONObject15 = jSONObject33;
                                    jSONObject9 = jSONObject32;
                                    str38 = str22;
                                    str = str21;
                                } else {
                                    bVar4 = bVar7;
                                    jSONObject22 = jSONObject3;
                                    str13 = str11;
                                    str2 = str36;
                                    jSONObject23 = jSONObject9;
                                    jSONObject2 = null;
                                    jSONObject24 = jSONObject13;
                                    jSONObject20 = jSONObject14;
                                    iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "2069081571")) {
                                        iSurgeon3.surgeon$dispatch("2069081571", new Object[]{bVar4, jSONObject20, jSONObject12, jSONObject23, jSONObject24, jSONObject22});
                                        jSONObject19 = jSONObject23;
                                        jSONObject16 = jSONObject24;
                                        jSONObject3 = jSONObject22;
                                        bVar7 = bVar4;
                                        str3 = string12;
                                        jSONObject17 = jSONObject10;
                                        str14 = str10;
                                    } else {
                                        if (jSONObject20 != null) {
                                            jSONArray4 = jSONObject20.getJSONArray("listHeader");
                                        } else {
                                            jSONArray4 = null;
                                        }
                                        if (jSONArray4 == null) {
                                            if (tb.a.f16105a.a()) {
                                                jSONObject18 = jSONObject12;
                                                jSONObject18 = jSONObject12;
                                                y.N(jSONArray4, (String) null, (String) null, (String) null, (kv1.l) null, 63);
                                            } else {
                                                jSONObject18 = jSONObject12;
                                                jSONObject18 = jSONObject12;
                                                y.N(jSONArray4, (String) null, (String) null, (String) null, (kv1.l) null, 63);
                                            }
                                            jSONObject18 = jSONObject12;
                                            while (r0.hasNext()) {
                                                if (obj15 instanceof String) {
                                                    str16 = (String) obj15;
                                                } else {
                                                    str16 = null;
                                                }
                                                if (str16 == null) {
                                                    if (bVar4.o(jSONObject20, str16)) {
                                                        obj3 = jSONObject18.get(str16);
                                                        if (obj3 instanceof JSONObject) {
                                                            jSONObject25 = jSONObject23;
                                                            jSONObject26 = jSONObject24;
                                                            jSONObject27 = jSONObject22;
                                                            str17 = string12;
                                                            jSONObject28 = jSONObject10;
                                                            str18 = str10;
                                                            bVar4.p(str16, (JSONObject) obj3, jSONObject25, jSONObject26, jSONObject27);
                                                        } else {
                                                            jSONObject25 = jSONObject23;
                                                            jSONObject26 = jSONObject24;
                                                            jSONObject27 = jSONObject22;
                                                            str17 = string12;
                                                            jSONObject28 = jSONObject10;
                                                            str18 = str10;
                                                            if (obj3 instanceof JSONArray) {
                                                                while (r13.hasNext()) {
                                                                    if (obj16 instanceof JSONObject) {
                                                                        jSONObject29 = (JSONObject) obj16;
                                                                    } else {
                                                                        jSONObject29 = null;
                                                                    }
                                                                    if (jSONObject29 != null) {
                                                                        p(str16, jSONObject29, jSONObject25, jSONObject26, jSONObject27);
                                                                    }
                                                                }
                                                            } else {
                                                                bVar5 = this;
                                                                if (!tb.a.f16105a.a()) {
                                                                    Log.isLoggable("SearchFlowLog", 2);
                                                                }
                                                            }
                                                        }
                                                        bVar5 = this;
                                                    } else if (!tb.a.f16105a.a()) {
                                                        Log.isLoggable("SearchFlowLog", 2);
                                                    }
                                                    bVar4 = bVar5;
                                                    jSONObject23 = jSONObject25;
                                                    string12 = str17;
                                                    jSONObject10 = jSONObject28;
                                                    str10 = str18;
                                                    jSONObject24 = jSONObject26;
                                                    jSONObject22 = jSONObject27;
                                                } else if (!tb.a.f16105a.a()) {
                                                    Log.isLoggable("SearchFlowLog", 2);
                                                }
                                                jSONObject25 = jSONObject23;
                                                jSONObject26 = jSONObject24;
                                                jSONObject27 = jSONObject22;
                                                bVar5 = bVar4;
                                                str17 = string12;
                                                jSONObject28 = jSONObject10;
                                                str18 = str10;
                                                bVar4 = bVar5;
                                                jSONObject23 = jSONObject25;
                                                string12 = str17;
                                                jSONObject10 = jSONObject28;
                                                str10 = str18;
                                                jSONObject24 = jSONObject26;
                                                jSONObject22 = jSONObject27;
                                            }
                                        } else if (tb.a.f16105a.a()) {
                                            jSONObject18 = jSONObject12;
                                            jSONObject18.containsKey("marketingFloorChoice");
                                        } else {
                                            jSONObject18 = jSONObject12;
                                            jSONObject18.containsKey("marketingFloorChoice");
                                        }
                                        jSONObject19 = jSONObject23;
                                        jSONObject16 = jSONObject24;
                                        jSONObject3 = jSONObject22;
                                        bVar7 = bVar4;
                                        str3 = string12;
                                        jSONObject17 = jSONObject10;
                                    }
                                    if (jSONObject16 != null) {
                                        jSONObject18 = jSONObject12;
                                        jSONObject17.put(str40, jSONObject16);
                                    }
                                    jSONObject18 = jSONObject12;
                                    com.aliexpress.service.utils.l.e("ImageRequestAdapterV3", "newPageInfo = " + jSONObject16, new Object[0]);
                                    if (jSONObject18 != null) {
                                        jSONObject19.put("sceneHeader", objRemove2);
                                    }
                                    if (jSONObject18 != null) {
                                        jSONObject19.put("oneSearchDirect", objRemove);
                                    }
                                    jSONObject17.put(str14, jSONObject20);
                                    c12 = 0;
                                    com.aliexpress.service.utils.l.e("ImageRequestAdapterV3", "ParseTime = " + (System.currentTimeMillis() - jCurrentTimeMillis2), new Object[0]);
                                    str15 = "extInfo";
                                    jSONObject17.put(str15, jSONObject16);
                                    jSONObject21 = jSONObject17;
                                }
                            }
                        } else {
                            jSONObject16 = jSONObject13;
                            str13 = str11;
                            str12 = str12;
                            str2 = str36;
                            str3 = string12;
                            jSONObject17 = jSONObject10;
                            jSONObject18 = jSONObject12;
                            jSONObject19 = jSONObject9;
                            jSONObject2 = null;
                            jSONObject20 = jSONObject14;
                        }
                        str14 = str10;
                        if (jSONObject16 != null) {
                            jSONObject18 = jSONObject12;
                            jSONObject17.put(str40, jSONObject16);
                        }
                        jSONObject18 = jSONObject12;
                        com.aliexpress.service.utils.l.e("ImageRequestAdapterV3", "newPageInfo = " + jSONObject16, new Object[0]);
                        if (jSONObject18 != null) {
                            jSONObject19.put("sceneHeader", objRemove2);
                        }
                        if (jSONObject18 != null) {
                            jSONObject19.put("oneSearchDirect", objRemove);
                        }
                        jSONObject17.put(str14, jSONObject20);
                        c12 = 0;
                        com.aliexpress.service.utils.l.e("ImageRequestAdapterV3", "ParseTime = " + (System.currentTimeMillis() - jCurrentTimeMillis2), new Object[0]);
                        str15 = "extInfo";
                        jSONObject17.put(str15, jSONObject16);
                        jSONObject21 = jSONObject17;
                    }
                    iSurgeon11 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon11, "1895733496")) {
                        Object[] objArr2 = new Object[3];
                        objArr2[c12] = bVar7;
                        objArr2[1] = aVarD17;
                        objArr2[2] = jSONObject21;
                        iSurgeon11.surgeon$dispatch("1895733496", objArr2);
                        aVar = aVarD17;
                    } else {
                        jSONObject53 = jSONObject21.getJSONObject(str15);
                        if (jSONObject53 != null) {
                            string6 = jSONObject53.toString();
                        } else {
                            string6 = jSONObject2;
                        }
                        int i16 = ie.a.f14040a;
                        aVar = aVarD17;
                        aVar.I((SparkDesc) JSON.parseObject(string6, SparkDesc.class));
                        sparkDescL = aVar.l();
                        if (sparkDescL != null && (i12 = sparkDescL.pageSize) > 0) {
                            com.alibaba.aliexpress.featuremanager.t.f7700a = i12;
                        }
                    }
                    iSurgeon12 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon12, "991152068")) {
                        iSurgeon12.surgeon$dispatch("991152068", new Object[]{bVar7, aVar, jSONObject21});
                    } else if (jSONObject21 != null && (jSONObject54 = jSONObject21.getJSONObject(str40)) != null && (string7 = jSONObject54.getString("streamId")) != null) {
                        aVar.J(string7);
                    }
                    iSurgeon13 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon13, "455860195")) {
                        iSurgeon13.surgeon$dispatch("455860195", new Object[]{bVar7, aVar, jSONObject7});
                        jSONObject4 = jSONObject7;
                    } else {
                        if (jSONObject7 != null) {
                            jSONObject4 = jSONObject7;
                            string10 = jSONObject4.getString("selectedStyleTab");
                            if (string10 != null) {
                                aVar.G(string10);
                            }
                        } else {
                            jSONObject4 = jSONObject7;
                        }
                        if (jSONObject4 != null && (string9 = jSONObject4.getString("viewMoreTitle")) != null) {
                            aVar.P(string9);
                        }
                        if (jSONObject4 != null && (string8 = jSONObject4.getString("viewMoreFailedTitle")) != null) {
                            aVar.M(string8);
                        }
                        if (jSONObject4 != null && (integer = jSONObject4.getInteger("viewMoreIndex")) != null) {
                            aVar.O(integer.intValue());
                        }
                        if (jSONObject4 != null && (bool = jSONObject4.getBoolean("viewMoreFinished")) != null) {
                            aVar.N(bool.booleanValue());
                        }
                    }
                    iSurgeon14 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon14, "-1850687744")) {
                        iSurgeon14.surgeon$dispatch("-1850687744", new Object[]{bVar7, aVar, jSONObject21});
                    } else {
                        jSONObject55 = jSONObject21.getJSONObject(str40);
                        if (jSONObject55 != null && (jSONObject56 = jSONObject55.getJSONObject(str13)) != null && (jSONObject57 = jSONObject56.getJSONObject((str33 = str12))) != null) {
                            aVar.b().put(str33, (Object) jSONObject57);
                        }
                    }
                    iSurgeon15 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon15, "882270959")) {
                        iSurgeon15.surgeon$dispatch("882270959", new Object[]{bVar7, jSONObject3, aVar});
                        str34 = str35;
                    } else {
                        jSONObject58 = jSONObject3.getJSONObject("modsStyle");
                        str34 = str35;
                        jSONObject59 = jSONObject3.getJSONObject(str34);
                        if (jSONObject59 != null) {
                            jSONObject60 = jSONObject59.getJSONObject("topHeader");
                        } else {
                            jSONObject60 = jSONObject2;
                        }
                        if (jSONObject60 != null) {
                            jSONObject61 = jSONObject60.getJSONObject("prices");
                            if (jSONObject61 != null && jSONObject58 != null) {
                                jSONObject61.put("modsStyle", jSONObject58);
                            }
                            try {
                                aVar.z((ImageSearchSimilarBeanV3) jSONObject60.toJavaObject(ImageSearchSimilarBeanV3.class));
                            } catch (Exception e15) {
                                e15.printStackTrace();
                            }
                        }
                    }
                    iSurgeon16 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon16, "1831239338")) {
                        iSurgeon16.surgeon$dispatch("1831239338", new Object[]{bVar7, jSONObject3, aVar});
                    } else {
                        jSONObject62 = jSONObject3.getJSONObject(str34);
                        if (jSONObject62 != null) {
                            jSONObject63 = jSONObject62.getJSONObject("comparePriceTips");
                        } else {
                            jSONObject63 = jSONObject2;
                        }
                        if (jSONObject63 != null) {
                            try {
                                aVar.y((CompareTips) jSONObject63.toJavaObject(CompareTips.class));
                            } catch (Exception e16) {
                                e16.printStackTrace();
                            }
                        }
                    }
                    jSONObject5 = jSONObject8;
                    bVar7.q(aVar, jSONObject5);
                }
                jSONObject7 = jSONObject67;
                jSONObject8 = jSONObject66;
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "383443133")) {
                    jSONObject21 = (JSONObject) iSurgeon.surgeon$dispatch("383443133", new Object[]{bVar7, jSONObject65});
                    jSONObject3 = jSONObject65;
                    str35 = "mods";
                    str12 = "utLogMap";
                    str13 = "trace";
                    str15 = "extInfo";
                    str2 = str36;
                    str3 = string12;
                    c12 = 0;
                    jSONObject2 = null;
                } else {
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    JSONObject jSONObject720 = new JSONObject();
                    jSONObject9 = new JSONObject();
                    JSONObject jSONObject721 = new JSONObject();
                    jSONObject720.put("mods", jSONObject9);
                    obj2 = "searchTips";
                    jSONObject720.put("layoutInfo", new JSONObject());
                    jSONObject720.put("pageInfo", jSONObject721);
                    jSONObject720.put("extMod", new JSONObject());
                    jSONObject720.put("extInfo", new JSONObject());
                    String str44 = "version";
                    iSurgeon2 = $surgeonFlag;
                    jSONObject10 = jSONObject720;
                    str4 = "templateName";
                    str5 = "ahe_";
                    if (InstrumentAPI.support(iSurgeon2, "-701029998")) {
                        str6 = "trace";
                        jSONObject11 = jSONObject65;
                        str7 = "layoutInfo";
                        str8 = "pageInfo";
                    } else {
                        str6 = "trace";
                        jSONArray = jSONObject65.getJSONArray("templates");
                        if (jSONArray != null) {
                            jSONObject11 = jSONObject65;
                            str7 = "layoutInfo";
                            str8 = "pageInfo";
                            aVarD = bVar7.d();
                            if (aVarD != null) {
                                strP = aVarD.p();
                            } else {
                                strP = null;
                            }
                            sb.a.C0186a.b(AHECallBackContext.STATUS_FAIL_USER, 10, str36, null, i0.g(new Pair[]{new Pair("traceId", strP), new Pair("scenario", "imageSearch")}));
                        } else {
                            jSONObject11 = jSONObject65;
                            str7 = "layoutInfo";
                            str8 = "pageInfo";
                            aVarD = bVar7.d();
                            if (aVarD != null) {
                                strP = aVarD.p();
                            } else {
                                strP = null;
                            }
                            sb.a.C0186a.b(AHECallBackContext.STATUS_FAIL_USER, 10, str36, null, i0.g(new Pair[]{new Pair("traceId", strP), new Pair("scenario", "imageSearch")}));
                        }
                    }
                    jSONArray3 = new JSONArray();
                    jSONObject9.put("listItems", jSONArray3);
                    jSONObject3 = jSONObject11;
                    jSONObject12 = jSONObject3.getJSONObject("mods");
                    str40 = str8;
                    jSONObject13 = jSONObject3.getJSONObject(str40);
                    str10 = str7;
                    jSONObject14 = jSONObject3.getJSONObject(str10);
                    if (jSONObject14 == null) {
                        aVarD4 = bVar7.d();
                        if (aVarD4 != null) {
                            errorMsg = null;
                        } else {
                            errorMsg = null;
                        }
                        aVarD5 = bVar7.d();
                        if (aVarD5 != null) {
                            strP3 = aVarD5.p();
                        } else {
                            strP3 = null;
                        }
                        sb.a.C0186a.b(10003, 2, str36, errorMsg, i0.g(new Pair[]{new Pair("traceId", strP3), new Pair("scenario", "imageSearch")}));
                    } else {
                        str10 = str10;
                        str35 = "mods";
                    }
                    str11 = str6;
                    if (jSONObject13 != null) {
                        JSONObject jSONObject722 = jSONObject13.getJSONObject(str11);
                        str12 = "utLogMap";
                        if (jSONObject722 != null) {
                        }
                        if (jSONObject12 != 0) {
                            it = jSONObject12.entrySet().iterator();
                            while (true) {
                                str12 = str12;
                                if (it.hasNext()) {
                                    Map.Entry<String, Object> next4 = it.next();
                                    it = it;
                                    key = next4.getKey();
                                    str11 = str11;
                                    value = next4.getValue();
                                    str19 = "SearchFlowLog";
                                    str20 = AHEModsBean.TYPE_NAME;
                                    jSONObject30 = jSONObject14;
                                    jSONObject31 = jSONObject3;
                                    if (key != null) {
                                        jSONArray5 = jSONArray3;
                                        switch (key.hashCode()) {
                                            case -2024619627:
                                                jSONObject33 = jSONObject15;
                                                str24 = str39;
                                                str5 = str5;
                                                str37 = str37;
                                                str21 = str;
                                                obj2 = obj2;
                                                str19 = str19;
                                                jSONObject34 = jSONObject31;
                                                cVar = null;
                                                obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                str22 = str38;
                                                str36 = str36;
                                                jSONObject32 = jSONObject9;
                                                jSONObject30 = jSONObject30;
                                                str20 = AHEModsBean.TYPE_NAME;
                                                str23 = str4;
                                                bVar6 = this;
                                                jSONObject35 = jSONObject13;
                                                if (key.equals("sortBar")) {
                                                    obj14 = obj14;
                                                    i.e(key, "key");
                                                    i.e(value, "value");
                                                    iSurgeon4 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                        iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                        str25 = str5;
                                                    } else if (value instanceof JSONObject) {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    } else {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    }
                                                    JSONObject jSONObject7110 = jSONObject34;
                                                    str5 = str25;
                                                    jSONObject3 = jSONObject7110;
                                                    jSONObject13 = jSONObject35;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    obj14 = obj14;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    str = str21;
                                                } else {
                                                    i.e(value, "value");
                                                    zO = bVar6.o(jSONObject30, key);
                                                    iSurgeon6 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon6, "-110570834")) {
                                                        if (!(value instanceof JSONObject)) {
                                                            if (jSONObject35 == null) {
                                                                obj11 = obj14;
                                                            } else if (i.a(jSONObject35.get("filterSelected"), "true")) {
                                                                ((JSONObject) value).put("filterSelected", (Object) "true");
                                                                obj11 = obj14;
                                                            } else {
                                                                obj11 = obj14;
                                                                ((JSONObject) value).put("filterSelected", obj11);
                                                            }
                                                            ((Map) value).put(str40, jSONObject35);
                                                            jSONObject32.put(key, value);
                                                            bVarC = bVar6.c();
                                                            if (bVarC instanceof c) {
                                                                cVar2 = (c) bVarC;
                                                            } else {
                                                                cVar2 = null;
                                                            }
                                                            if (cVar2 != null) {
                                                                cVar2.k(bVar6.d(), (JSONObject) value, jSONObject34, zO);
                                                            }
                                                        }
                                                        jSONObject13 = jSONObject35;
                                                        jSONObject3 = jSONObject34;
                                                        bVar7 = bVar6;
                                                        jSONObject14 = jSONObject30;
                                                        obj14 = obj11;
                                                        str39 = str24;
                                                        str36 = str36;
                                                        str4 = str23;
                                                        str37 = str37;
                                                        jSONArray3 = jSONArray5;
                                                        obj2 = obj2;
                                                        jSONObject15 = jSONObject33;
                                                        str5 = str5;
                                                        jSONObject9 = jSONObject32;
                                                        str38 = str22;
                                                        str = str21;
                                                    } else {
                                                        iSurgeon6.surgeon$dispatch("-110570834", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, Boolean.valueOf(zO)});
                                                    }
                                                    obj11 = obj14;
                                                    jSONObject13 = jSONObject35;
                                                    jSONObject3 = jSONObject34;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    obj14 = obj11;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                    str5 = str5;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    str = str21;
                                                }
                                                break;
                                            case -1293490450:
                                                jSONObject43 = jSONObject13;
                                                jSONObject33 = jSONObject15;
                                                str24 = str39;
                                                str27 = str40;
                                                str5 = str5;
                                                str37 = str37;
                                                str21 = str;
                                                obj2 = obj2;
                                                cVar = null;
                                                obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                str22 = str38;
                                                str36 = str36;
                                                jSONObject32 = jSONObject9;
                                                jSONObject30 = jSONObject30;
                                                str20 = AHEModsBean.TYPE_NAME;
                                                str23 = str4;
                                                bVar6 = this;
                                                if (key.equals("atmosphereBanner")) {
                                                    obj14 = obj14;
                                                    str19 = str19;
                                                    jSONObject34 = jSONObject31;
                                                    jSONObject35 = jSONObject43;
                                                    str40 = str27;
                                                    i.e(key, "key");
                                                    i.e(value, "value");
                                                    iSurgeon4 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                        iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                        str25 = str5;
                                                    } else if (value instanceof JSONObject) {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    } else {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    }
                                                    JSONObject jSONObject7111 = jSONObject34;
                                                    str5 = str25;
                                                    jSONObject3 = jSONObject7111;
                                                    jSONObject13 = jSONObject35;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    obj14 = obj14;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    str = str21;
                                                } else {
                                                    i.e(value, "value");
                                                    iSurgeon7 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon7, "-2027234515")) {
                                                        iSurgeon7.surgeon$dispatch("-2027234515", new Object[]{bVar6, key, value, jSONObject32, jSONObject43, jSONObject31, jSONObject30});
                                                    } else if (!(value instanceof JSONObject)) {
                                                        jSONObject44 = (JSONObject) value;
                                                        jSONObject45 = jSONObject44.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data);
                                                        if (jSONObject45 != null) {
                                                            jSONObject44.getString("atmosphereType");
                                                        } else {
                                                            jSONObject44.getString("atmosphereType");
                                                        }
                                                        if (jSONObject30 == null) {
                                                            tb.a.f16105a.a();
                                                        } else {
                                                            zN = bVar6.n(jSONObject30, key);
                                                            Map map15 = (Map) value;
                                                            jSONObject46 = jSONObject43;
                                                            str40 = str27;
                                                            map15.put(str40, jSONObject46);
                                                            map15.put("tItemType", CommonAHEModsBean.TYPE_NAME);
                                                            map15.put(obj4, "ahe_image_search_gold_bar");
                                                            jSONObject32.put(key, value);
                                                            if (!tb.a.f16105a.a()) {
                                                                Log.isLoggable(str19, 2);
                                                            }
                                                            bVarC2 = bVar6.c();
                                                            if (bVarC2 instanceof c) {
                                                                cVar3 = (c) bVarC2;
                                                            } else {
                                                                cVar3 = null;
                                                            }
                                                            if (cVar3 != null) {
                                                                jSONObject47 = jSONObject31;
                                                                cVar3.h(bVar6.d(), jSONObject44, jSONObject47, zN);
                                                            } else {
                                                                jSONObject47 = jSONObject31;
                                                            }
                                                        }
                                                        jSONObject13 = jSONObject46;
                                                        jSONObject3 = jSONObject47;
                                                        bVar7 = bVar6;
                                                        jSONObject14 = jSONObject30;
                                                        str39 = str24;
                                                        str36 = str36;
                                                        str4 = str23;
                                                        str37 = str37;
                                                        jSONArray3 = jSONArray5;
                                                        obj2 = obj2;
                                                        jSONObject15 = jSONObject33;
                                                        str5 = str5;
                                                        jSONObject9 = jSONObject32;
                                                        str38 = str22;
                                                        str = str21;
                                                    } else {
                                                        tb.a.f16105a.a();
                                                    }
                                                    jSONObject47 = jSONObject31;
                                                    jSONObject46 = jSONObject43;
                                                    str40 = str27;
                                                    jSONObject13 = jSONObject46;
                                                    jSONObject3 = jSONObject47;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                    str5 = str5;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    str = str21;
                                                }
                                                break;
                                            case -710469376:
                                                jSONObject33 = jSONObject15;
                                                str24 = str39;
                                                str37 = str37;
                                                obj12 = obj2;
                                                cVar = null;
                                                obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                str36 = str36;
                                                str28 = str;
                                                jSONObject30 = jSONObject30;
                                                str22 = str38;
                                                str20 = AHEModsBean.TYPE_NAME;
                                                jSONObject32 = jSONObject9;
                                                str23 = str4;
                                                bVar6 = this;
                                                if (key.equals(obj12)) {
                                                    str21 = str28;
                                                    jSONObject35 = jSONObject13;
                                                    str5 = str5;
                                                    obj2 = obj12;
                                                    obj14 = obj14;
                                                    jSONObject34 = jSONObject31;
                                                    str19 = str19;
                                                    i.e(key, "key");
                                                    i.e(value, "value");
                                                    iSurgeon4 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                        iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                        str25 = str5;
                                                    } else if (value instanceof JSONObject) {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    } else {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    }
                                                    JSONObject jSONObject7112 = jSONObject34;
                                                    str5 = str25;
                                                    jSONObject3 = jSONObject7112;
                                                    jSONObject13 = jSONObject35;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    obj14 = obj14;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                } else {
                                                    i.e(value, "value");
                                                    iSurgeon8 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon8, "1001985781")) {
                                                        obj13 = obj12;
                                                        iSurgeon8.surgeon$dispatch("1001985781", new Object[]{bVar6, key, value, jSONObject32});
                                                    } else {
                                                        obj13 = obj12;
                                                        if (!(value instanceof JSONObject)) {
                                                        }
                                                        bVar7 = bVar6;
                                                        jSONObject14 = jSONObject30;
                                                        str39 = str24;
                                                        str36 = str36;
                                                        str4 = str23;
                                                        str37 = str37;
                                                        jSONArray3 = jSONArray5;
                                                        obj2 = obj13;
                                                        jSONObject15 = jSONObject33;
                                                        str5 = str30;
                                                        jSONObject3 = jSONObject51;
                                                        jSONObject13 = jSONObject50;
                                                        str40 = str29;
                                                    }
                                                    str21 = str28;
                                                    jSONObject50 = jSONObject13;
                                                    jSONObject51 = jSONObject31;
                                                    str29 = str40;
                                                    str30 = str5;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj13;
                                                    jSONObject15 = jSONObject33;
                                                    str5 = str30;
                                                    jSONObject3 = jSONObject51;
                                                    jSONObject13 = jSONObject50;
                                                    str40 = str29;
                                                }
                                                jSONObject9 = jSONObject32;
                                                str38 = str22;
                                                str = str21;
                                                break;
                                            case -553229340:
                                                jSONObject33 = jSONObject15;
                                                str24 = str39;
                                                cVar = null;
                                                obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                str31 = str;
                                                str22 = str38;
                                                jSONObject32 = jSONObject9;
                                                str23 = str4;
                                                bVar6 = this;
                                                if (key.equals("searchPopup")) {
                                                    str21 = str31;
                                                    jSONObject34 = jSONObject31;
                                                    jSONObject35 = jSONObject13;
                                                    i.e(key, "key");
                                                    i.e(value, "value");
                                                    iSurgeon4 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                        iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                        str25 = str5;
                                                    } else if (value instanceof JSONObject) {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    } else {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    }
                                                    JSONObject jSONObject7113 = jSONObject34;
                                                    str5 = str25;
                                                    jSONObject3 = jSONObject7113;
                                                    jSONObject13 = jSONObject35;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    obj14 = obj14;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    str = str21;
                                                } else {
                                                    i.e(value, "value");
                                                    iSurgeon9 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon9, "-1453134247")) {
                                                        iSurgeon9.surgeon$dispatch("-1453134247", new Object[]{bVar6, key, value, jSONObject32});
                                                    } else if (value instanceof JSONObject) {
                                                        JSONObject jSONObjectA3 = u.a("type", "forbidden", "tItemType", SrpForbiddenBean.TYPE_NAME);
                                                        jSONObjectA3.put("resource", ((JSONObject) value).getJSONObject(str31));
                                                        jSONObject32.put(d9.a.f12892a.a(), jSONObjectA3);
                                                    }
                                                    str = str31;
                                                    bVar7 = bVar6;
                                                    str4 = str23;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    jSONObject3 = jSONObject31;
                                                    str39 = str24;
                                                    jSONObject14 = jSONObject30;
                                                    jSONArray3 = jSONArray5;
                                                    jSONObject15 = jSONObject33;
                                                }
                                                break;
                                            case 814196007:
                                                jSONObject33 = jSONObject15;
                                                str24 = str39;
                                                jSONObject37 = jSONObject31;
                                                cVar = null;
                                                obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                str32 = str;
                                                str22 = str38;
                                                if (key.equals("searchRapidFilters")) {
                                                    str21 = str32;
                                                    jSONArray5 = jSONArray5;
                                                    jSONObject32 = jSONObject9;
                                                    jSONObject34 = jSONObject37;
                                                    str23 = str4;
                                                    bVar6 = this;
                                                    jSONObject35 = jSONObject13;
                                                    i.e(key, "key");
                                                    i.e(value, "value");
                                                    iSurgeon4 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                        iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                        str25 = str5;
                                                    } else if (value instanceof JSONObject) {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    } else {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    }
                                                    JSONObject jSONObject7114 = jSONObject34;
                                                    str5 = str25;
                                                    jSONObject3 = jSONObject7114;
                                                    jSONObject13 = jSONObject35;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    obj14 = obj14;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    str = str21;
                                                } else {
                                                    i.e(value, "value");
                                                    zO2 = o(jSONObject30, key);
                                                    iSurgeon10 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon10, "1846815976")) {
                                                        if (!(value instanceof JSONObject)) {
                                                            Map map16 = (Map) value;
                                                            map16.put("tItemType", "nt_rapid_filters");
                                                            map16.put(str40, jSONObject13);
                                                            jSONObject52 = jSONObject9;
                                                            jSONObject52.put(key, value);
                                                            bVarC3 = c();
                                                            if (bVarC3 instanceof c) {
                                                                cVar4 = (c) bVarC3;
                                                            } else {
                                                                cVar4 = null;
                                                            }
                                                            if (cVar4 != null) {
                                                                jSONArray9 = jSONArray5;
                                                                jSONArray9 = jSONArray5;
                                                                cVar4.j(d(), (JSONObject) value, jSONObject37, zO2);
                                                            }
                                                        }
                                                        jSONArray9 = jSONArray5;
                                                        jSONArray9 = jSONArray5;
                                                        jSONObject9 = jSONObject52;
                                                        jSONObject3 = jSONObject37;
                                                        str39 = str24;
                                                        str38 = str22;
                                                        jSONObject14 = jSONObject30;
                                                        jSONArray3 = jSONArray9;
                                                        str = str32;
                                                        bVar7 = this;
                                                        jSONObject15 = jSONObject33;
                                                    } else {
                                                        jSONArray9 = jSONArray5;
                                                        iSurgeon10.surgeon$dispatch("1846815976", new Object[]{this, key, value, jSONObject9, jSONObject13, jSONObject37, Boolean.valueOf(zO2)});
                                                    }
                                                    jSONArray9 = jSONArray5;
                                                    jSONObject52 = jSONObject9;
                                                    jSONArray9 = jSONArray5;
                                                    jSONArray9 = jSONArray5;
                                                    jSONObject9 = jSONObject52;
                                                    jSONObject3 = jSONObject37;
                                                    str39 = str24;
                                                    str38 = str22;
                                                    jSONObject14 = jSONObject30;
                                                    jSONArray3 = jSONArray9;
                                                    str = str32;
                                                    bVar7 = this;
                                                    jSONObject15 = jSONObject33;
                                                }
                                                break;
                                            case 1177280081:
                                                obj5 = AHEListBean.ORIGIN_ITEM_TYPE;
                                                obj6 = obj;
                                                if (key.equals(obj6)) {
                                                    i.e(value, "value");
                                                    iSurgeon5 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon5, "678638632")) {
                                                        obj = obj6;
                                                        if (!(value instanceof JSONObject)) {
                                                            aVarD2 = d();
                                                            if (aVarD2 != null) {
                                                                aVarD2.setBizType(str37);
                                                            }
                                                            JSONObject jSONObject7115 = (JSONObject) value;
                                                            str26 = str;
                                                            jSONArray6 = jSONObject7115.getJSONArray(str26);
                                                            if (jSONArray6 != null) {
                                                                aVarD3 = d();
                                                                if (aVarD3 != null) {
                                                                    strP2 = aVarD3.p();
                                                                } else {
                                                                    strP2 = null;
                                                                }
                                                                sb.a.C0186a.b(10005, 10, str36, null, i0.g(new Pair[]{new Pair(str39, strP2), new Pair(str38, str37)}));
                                                            } else {
                                                                aVarD3 = d();
                                                                if (aVarD3 != null) {
                                                                    strP2 = aVarD3.p();
                                                                } else {
                                                                    strP2 = null;
                                                                }
                                                                sb.a.C0186a.b(10005, 10, str36, null, i0.g(new Pair[]{new Pair(str39, strP2), new Pair(str38, str37)}));
                                                            }
                                                            jSONArray7 = jSONObject7115.getJSONArray(str26);
                                                            if (jSONArray7 != null) {
                                                                it2 = jSONArray7.iterator();
                                                                while (it2.hasNext()) {
                                                                    next = it2.next();
                                                                    if (next instanceof JSONObject) {
                                                                        jSONObject41 = jSONObject15;
                                                                        jSONObject42 = jSONObject31;
                                                                        obj7 = obj5;
                                                                        jSONArray8 = jSONArray5;
                                                                    } else {
                                                                        jSONObject40 = (JSONObject) next;
                                                                        string2 = jSONObject40.getString("itemType");
                                                                        if (i.a(string2, "productV3")) {
                                                                            if (jSONObject15 != null) {
                                                                                ((Map) next).put("descriptionUtLogMap", jSONObject15);
                                                                            }
                                                                            obj10 = jSONObject40.get("tItemType");
                                                                            if (obj10 != null) {
                                                                                string5 = obj10.toString();
                                                                            } else {
                                                                                string5 = null;
                                                                            }
                                                                            if (string5 != null) {
                                                                                jSONObject41 = jSONObject15;
                                                                                z10 = false;
                                                                                if (t.t(string5, "nj_", false)) {
                                                                                    Map map17 = (Map) next;
                                                                                    map17.put("tItemType", AHEListBean.TYPE_NAME);
                                                                                    map17.put(str4, string5);
                                                                                    map17.put(str40, jSONObject13);
                                                                                }
                                                                            } else {
                                                                                jSONObject41 = jSONObject15;
                                                                                z10 = false;
                                                                            }
                                                                            if (string5 != null) {
                                                                                Map map18 = (Map) next;
                                                                                map18.put("tItemType", AHEListBean.TYPE_NAME);
                                                                                map18.put(str4, string5);
                                                                                map18.put(str40, jSONObject13);
                                                                            }
                                                                        } else {
                                                                            jSONObject41 = jSONObject15;
                                                                            if (i.a(string2, "tips")) {
                                                                                obj9 = jSONObject40.get("tItemType");
                                                                                if (obj9 != null) {
                                                                                    string4 = obj9.toString();
                                                                                } else {
                                                                                    string4 = null;
                                                                                }
                                                                                if (string4 == null) {
                                                                                }
                                                                            } else {
                                                                                obj7 = obj5;
                                                                                obj8 = jSONObject40.get("tItemType");
                                                                                if (obj8 != null) {
                                                                                    string3 = obj8.toString();
                                                                                } else {
                                                                                    string3 = null;
                                                                                }
                                                                                if (string3 != null) {
                                                                                    Map map19 = (Map) next;
                                                                                    map19.put("tItemType", AHEListBean.TYPE_NAME);
                                                                                    map19.put(str4, string3);
                                                                                    map19.put(str40, jSONObject13);
                                                                                }
                                                                            }
                                                                            jSONArray8 = jSONArray5;
                                                                            jSONArray8.add(next);
                                                                            jSONObject42 = jSONObject31;
                                                                            c().c(jSONObject40, jSONObject42, d());
                                                                        }
                                                                        obj7 = obj5;
                                                                        jSONArray8 = jSONArray5;
                                                                        jSONArray8.add(next);
                                                                        jSONObject42 = jSONObject31;
                                                                        c().c(jSONObject40, jSONObject42, d());
                                                                    }
                                                                    jSONArray5 = jSONArray8;
                                                                    obj5 = obj7;
                                                                    jSONObject31 = jSONObject42;
                                                                    it2 = it2;
                                                                    jSONObject15 = jSONObject41;
                                                                }
                                                            }
                                                            jSONObject38 = jSONObject15;
                                                            jSONObject39 = jSONObject31;
                                                            break;
                                                        }
                                                        jSONArray3 = jSONArray5;
                                                        jSONObject3 = jSONObject39;
                                                        str39 = str39;
                                                        str38 = str38;
                                                        str12 = str12;
                                                        str11 = str11;
                                                        it = it;
                                                        jSONObject14 = jSONObject30;
                                                        jSONObject15 = jSONObject38;
                                                        str = str26;
                                                        bVar7 = this;
                                                    } else {
                                                        obj = obj6;
                                                        iSurgeon5.surgeon$dispatch("678638632", new Object[]{this, value, jSONArray5, jSONObject15, jSONObject13, jSONObject31});
                                                    }
                                                    jSONObject38 = jSONObject15;
                                                    str39 = str39;
                                                    str26 = str;
                                                    jSONObject39 = jSONObject31;
                                                    str38 = str38;
                                                    jSONArray3 = jSONArray5;
                                                    jSONObject3 = jSONObject39;
                                                    str39 = str39;
                                                    str38 = str38;
                                                    str12 = str12;
                                                    str11 = str11;
                                                    it = it;
                                                    jSONObject14 = jSONObject30;
                                                    jSONObject15 = jSONObject38;
                                                    str = str26;
                                                    bVar7 = this;
                                                } else {
                                                    obj = obj6;
                                                    jSONObject33 = jSONObject15;
                                                    str24 = str39;
                                                    String str45 = str;
                                                    jSONObject37 = jSONObject31;
                                                    obj4 = obj5;
                                                    cVar = null;
                                                    str22 = str38;
                                                    str21 = str45;
                                                    jSONObject32 = jSONObject9;
                                                    jSONObject34 = jSONObject37;
                                                    str23 = str4;
                                                    bVar6 = this;
                                                    jSONObject35 = jSONObject13;
                                                    i.e(key, "key");
                                                    i.e(value, "value");
                                                    iSurgeon4 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                        iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                        str25 = str5;
                                                    } else if (value instanceof JSONObject) {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    } else {
                                                        str25 = str5;
                                                        jSONObject32.put(key, value);
                                                    }
                                                    JSONObject jSONObject7116 = jSONObject34;
                                                    str5 = str25;
                                                    jSONObject3 = jSONObject7116;
                                                    jSONObject13 = jSONObject35;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    obj14 = obj14;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    str = str21;
                                                }
                                                break;
                                            default:
                                                break;
                                        }
                                    } else {
                                        jSONArray5 = jSONArray3;
                                    }
                                    jSONObject33 = jSONObject15;
                                    str24 = str39;
                                    str5 = str5;
                                    str37 = str37;
                                    str21 = str;
                                    obj2 = obj2;
                                    str19 = str19;
                                    jSONObject34 = jSONObject31;
                                    cVar = null;
                                    obj14 = obj14;
                                    obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                    str22 = str38;
                                    str36 = str36;
                                    jSONObject32 = jSONObject9;
                                    jSONObject30 = jSONObject30;
                                    str23 = str4;
                                    bVar6 = this;
                                    jSONObject35 = jSONObject13;
                                    i.e(key, "key");
                                    i.e(value, "value");
                                    iSurgeon4 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                        iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                        str25 = str5;
                                    } else if (value instanceof JSONObject) {
                                        str25 = str5;
                                        jSONObject32.put(key, value);
                                    } else {
                                        str25 = str5;
                                        jSONObject32.put(key, value);
                                    }
                                    JSONObject jSONObject7117 = jSONObject34;
                                    str5 = str25;
                                    jSONObject3 = jSONObject7117;
                                    jSONObject13 = jSONObject35;
                                    bVar7 = bVar6;
                                    jSONObject14 = jSONObject30;
                                    obj14 = obj14;
                                    str39 = str24;
                                    str36 = str36;
                                    str4 = str23;
                                    str37 = str37;
                                    jSONArray3 = jSONArray5;
                                    obj2 = obj2;
                                    jSONObject15 = jSONObject33;
                                    jSONObject9 = jSONObject32;
                                    str38 = str22;
                                    str = str21;
                                } else {
                                    bVar4 = bVar7;
                                    jSONObject22 = jSONObject3;
                                    str13 = str11;
                                    str2 = str36;
                                    jSONObject23 = jSONObject9;
                                    jSONObject2 = null;
                                    jSONObject24 = jSONObject13;
                                    jSONObject20 = jSONObject14;
                                    iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "2069081571")) {
                                        iSurgeon3.surgeon$dispatch("2069081571", new Object[]{bVar4, jSONObject20, jSONObject12, jSONObject23, jSONObject24, jSONObject22});
                                        jSONObject19 = jSONObject23;
                                        jSONObject16 = jSONObject24;
                                        jSONObject3 = jSONObject22;
                                        bVar7 = bVar4;
                                        str3 = string12;
                                        jSONObject17 = jSONObject10;
                                        str14 = str10;
                                    } else {
                                        if (jSONObject20 != null) {
                                            jSONArray4 = jSONObject20.getJSONArray("listHeader");
                                        } else {
                                            jSONArray4 = null;
                                        }
                                        if (jSONArray4 == null) {
                                            if (tb.a.f16105a.a()) {
                                                jSONObject18 = jSONObject12;
                                                jSONObject18 = jSONObject12;
                                                y.N(jSONArray4, (String) null, (String) null, (String) null, (kv1.l) null, 63);
                                            } else {
                                                jSONObject18 = jSONObject12;
                                                jSONObject18 = jSONObject12;
                                                y.N(jSONArray4, (String) null, (String) null, (String) null, (kv1.l) null, 63);
                                            }
                                            jSONObject18 = jSONObject12;
                                            while (r0.hasNext()) {
                                                if (obj15 instanceof String) {
                                                    str16 = (String) obj15;
                                                } else {
                                                    str16 = null;
                                                }
                                                if (str16 == null) {
                                                    if (bVar4.o(jSONObject20, str16)) {
                                                        obj3 = jSONObject18.get(str16);
                                                        if (obj3 instanceof JSONObject) {
                                                            jSONObject25 = jSONObject23;
                                                            jSONObject26 = jSONObject24;
                                                            jSONObject27 = jSONObject22;
                                                            str17 = string12;
                                                            jSONObject28 = jSONObject10;
                                                            str18 = str10;
                                                            bVar4.p(str16, (JSONObject) obj3, jSONObject25, jSONObject26, jSONObject27);
                                                        } else {
                                                            jSONObject25 = jSONObject23;
                                                            jSONObject26 = jSONObject24;
                                                            jSONObject27 = jSONObject22;
                                                            str17 = string12;
                                                            jSONObject28 = jSONObject10;
                                                            str18 = str10;
                                                            if (obj3 instanceof JSONArray) {
                                                                while (r13.hasNext()) {
                                                                    if (obj16 instanceof JSONObject) {
                                                                        jSONObject29 = (JSONObject) obj16;
                                                                    } else {
                                                                        jSONObject29 = null;
                                                                    }
                                                                    if (jSONObject29 != null) {
                                                                        p(str16, jSONObject29, jSONObject25, jSONObject26, jSONObject27);
                                                                    }
                                                                }
                                                            } else {
                                                                bVar5 = this;
                                                                if (!tb.a.f16105a.a()) {
                                                                    Log.isLoggable("SearchFlowLog", 2);
                                                                }
                                                            }
                                                        }
                                                        bVar5 = this;
                                                    } else if (!tb.a.f16105a.a()) {
                                                        Log.isLoggable("SearchFlowLog", 2);
                                                    }
                                                    bVar4 = bVar5;
                                                    jSONObject23 = jSONObject25;
                                                    string12 = str17;
                                                    jSONObject10 = jSONObject28;
                                                    str10 = str18;
                                                    jSONObject24 = jSONObject26;
                                                    jSONObject22 = jSONObject27;
                                                } else if (!tb.a.f16105a.a()) {
                                                    Log.isLoggable("SearchFlowLog", 2);
                                                }
                                                jSONObject25 = jSONObject23;
                                                jSONObject26 = jSONObject24;
                                                jSONObject27 = jSONObject22;
                                                bVar5 = bVar4;
                                                str17 = string12;
                                                jSONObject28 = jSONObject10;
                                                str18 = str10;
                                                bVar4 = bVar5;
                                                jSONObject23 = jSONObject25;
                                                string12 = str17;
                                                jSONObject10 = jSONObject28;
                                                str10 = str18;
                                                jSONObject24 = jSONObject26;
                                                jSONObject22 = jSONObject27;
                                            }
                                        } else if (tb.a.f16105a.a()) {
                                            jSONObject18 = jSONObject12;
                                            jSONObject18.containsKey("marketingFloorChoice");
                                        } else {
                                            jSONObject18 = jSONObject12;
                                            jSONObject18.containsKey("marketingFloorChoice");
                                        }
                                        jSONObject19 = jSONObject23;
                                        jSONObject16 = jSONObject24;
                                        jSONObject3 = jSONObject22;
                                        bVar7 = bVar4;
                                        str3 = string12;
                                        jSONObject17 = jSONObject10;
                                    }
                                    if (jSONObject16 != null) {
                                        jSONObject18 = jSONObject12;
                                        jSONObject17.put(str40, jSONObject16);
                                    }
                                    jSONObject18 = jSONObject12;
                                    com.aliexpress.service.utils.l.e("ImageRequestAdapterV3", "newPageInfo = " + jSONObject16, new Object[0]);
                                    if (jSONObject18 != null) {
                                        jSONObject19.put("sceneHeader", objRemove2);
                                    }
                                    if (jSONObject18 != null) {
                                        jSONObject19.put("oneSearchDirect", objRemove);
                                    }
                                    jSONObject17.put(str14, jSONObject20);
                                    c12 = 0;
                                    com.aliexpress.service.utils.l.e("ImageRequestAdapterV3", "ParseTime = " + (System.currentTimeMillis() - jCurrentTimeMillis3), new Object[0]);
                                    str15 = "extInfo";
                                    jSONObject17.put(str15, jSONObject16);
                                    jSONObject21 = jSONObject17;
                                }
                            }
                        } else {
                            jSONObject16 = jSONObject13;
                            str13 = str11;
                            str12 = str12;
                            str2 = str36;
                            str3 = string12;
                            jSONObject17 = jSONObject10;
                            jSONObject18 = jSONObject12;
                            jSONObject19 = jSONObject9;
                            jSONObject2 = null;
                            jSONObject20 = jSONObject14;
                        }
                        str14 = str10;
                        if (jSONObject16 != null) {
                            jSONObject18 = jSONObject12;
                            jSONObject17.put(str40, jSONObject16);
                        }
                        jSONObject18 = jSONObject12;
                        com.aliexpress.service.utils.l.e("ImageRequestAdapterV3", "newPageInfo = " + jSONObject16, new Object[0]);
                        if (jSONObject18 != null) {
                            jSONObject19.put("sceneHeader", objRemove2);
                        }
                        if (jSONObject18 != null) {
                            jSONObject19.put("oneSearchDirect", objRemove);
                        }
                        jSONObject17.put(str14, jSONObject20);
                        c12 = 0;
                        com.aliexpress.service.utils.l.e("ImageRequestAdapterV3", "ParseTime = " + (System.currentTimeMillis() - jCurrentTimeMillis3), new Object[0]);
                        str15 = "extInfo";
                        jSONObject17.put(str15, jSONObject16);
                        jSONObject21 = jSONObject17;
                    } else {
                        str12 = "utLogMap";
                    }
                    if (jSONObject12 != 0) {
                        it = jSONObject12.entrySet().iterator();
                        while (true) {
                            str12 = str12;
                            if (it.hasNext()) {
                                Map.Entry<String, Object> next5 = it.next();
                                it = it;
                                key = next5.getKey();
                                str11 = str11;
                                value = next5.getValue();
                                str19 = "SearchFlowLog";
                                str20 = AHEModsBean.TYPE_NAME;
                                jSONObject30 = jSONObject14;
                                jSONObject31 = jSONObject3;
                                if (key != null) {
                                    jSONArray5 = jSONArray3;
                                    switch (key.hashCode()) {
                                        case -2024619627:
                                            jSONObject33 = jSONObject15;
                                            str24 = str39;
                                            str5 = str5;
                                            str37 = str37;
                                            str21 = str;
                                            obj2 = obj2;
                                            str19 = str19;
                                            jSONObject34 = jSONObject31;
                                            cVar = null;
                                            obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                            str22 = str38;
                                            str36 = str36;
                                            jSONObject32 = jSONObject9;
                                            jSONObject30 = jSONObject30;
                                            str20 = AHEModsBean.TYPE_NAME;
                                            str23 = str4;
                                            bVar6 = this;
                                            jSONObject35 = jSONObject13;
                                            if (key.equals("sortBar")) {
                                                obj14 = obj14;
                                                i.e(key, "key");
                                                i.e(value, "value");
                                                iSurgeon4 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                    iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                    str25 = str5;
                                                } else if (value instanceof JSONObject) {
                                                    str25 = str5;
                                                    jSONObject32.put(key, value);
                                                } else {
                                                    str25 = str5;
                                                    jSONObject32.put(key, value);
                                                }
                                                JSONObject jSONObject7118 = jSONObject34;
                                                str5 = str25;
                                                jSONObject3 = jSONObject7118;
                                                jSONObject13 = jSONObject35;
                                                bVar7 = bVar6;
                                                jSONObject14 = jSONObject30;
                                                obj14 = obj14;
                                                str39 = str24;
                                                str36 = str36;
                                                str4 = str23;
                                                str37 = str37;
                                                jSONArray3 = jSONArray5;
                                                obj2 = obj2;
                                                jSONObject15 = jSONObject33;
                                                jSONObject9 = jSONObject32;
                                                str38 = str22;
                                                str = str21;
                                            } else {
                                                i.e(value, "value");
                                                zO = bVar6.o(jSONObject30, key);
                                                iSurgeon6 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon6, "-110570834")) {
                                                    if (!(value instanceof JSONObject)) {
                                                        if (jSONObject35 == null) {
                                                            obj11 = obj14;
                                                        } else if (i.a(jSONObject35.get("filterSelected"), "true")) {
                                                            ((JSONObject) value).put("filterSelected", (Object) "true");
                                                            obj11 = obj14;
                                                        } else {
                                                            obj11 = obj14;
                                                            ((JSONObject) value).put("filterSelected", obj11);
                                                        }
                                                        ((Map) value).put(str40, jSONObject35);
                                                        jSONObject32.put(key, value);
                                                        bVarC = bVar6.c();
                                                        if (bVarC instanceof c) {
                                                            cVar2 = (c) bVarC;
                                                        } else {
                                                            cVar2 = null;
                                                        }
                                                        if (cVar2 != null) {
                                                            cVar2.k(bVar6.d(), (JSONObject) value, jSONObject34, zO);
                                                        }
                                                    }
                                                    jSONObject13 = jSONObject35;
                                                    jSONObject3 = jSONObject34;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    obj14 = obj11;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                    str5 = str5;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    str = str21;
                                                } else {
                                                    iSurgeon6.surgeon$dispatch("-110570834", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, Boolean.valueOf(zO)});
                                                }
                                                obj11 = obj14;
                                                jSONObject13 = jSONObject35;
                                                jSONObject3 = jSONObject34;
                                                bVar7 = bVar6;
                                                jSONObject14 = jSONObject30;
                                                obj14 = obj11;
                                                str39 = str24;
                                                str36 = str36;
                                                str4 = str23;
                                                str37 = str37;
                                                jSONArray3 = jSONArray5;
                                                obj2 = obj2;
                                                jSONObject15 = jSONObject33;
                                                str5 = str5;
                                                jSONObject9 = jSONObject32;
                                                str38 = str22;
                                                str = str21;
                                            }
                                            break;
                                        case -1293490450:
                                            jSONObject43 = jSONObject13;
                                            jSONObject33 = jSONObject15;
                                            str24 = str39;
                                            str27 = str40;
                                            str5 = str5;
                                            str37 = str37;
                                            str21 = str;
                                            obj2 = obj2;
                                            cVar = null;
                                            obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                            str22 = str38;
                                            str36 = str36;
                                            jSONObject32 = jSONObject9;
                                            jSONObject30 = jSONObject30;
                                            str20 = AHEModsBean.TYPE_NAME;
                                            str23 = str4;
                                            bVar6 = this;
                                            if (key.equals("atmosphereBanner")) {
                                                obj14 = obj14;
                                                str19 = str19;
                                                jSONObject34 = jSONObject31;
                                                jSONObject35 = jSONObject43;
                                                str40 = str27;
                                                i.e(key, "key");
                                                i.e(value, "value");
                                                iSurgeon4 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                    iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                    str25 = str5;
                                                } else if (value instanceof JSONObject) {
                                                    str25 = str5;
                                                    jSONObject32.put(key, value);
                                                } else {
                                                    str25 = str5;
                                                    jSONObject32.put(key, value);
                                                }
                                                JSONObject jSONObject7119 = jSONObject34;
                                                str5 = str25;
                                                jSONObject3 = jSONObject7119;
                                                jSONObject13 = jSONObject35;
                                                bVar7 = bVar6;
                                                jSONObject14 = jSONObject30;
                                                obj14 = obj14;
                                                str39 = str24;
                                                str36 = str36;
                                                str4 = str23;
                                                str37 = str37;
                                                jSONArray3 = jSONArray5;
                                                obj2 = obj2;
                                                jSONObject15 = jSONObject33;
                                                jSONObject9 = jSONObject32;
                                                str38 = str22;
                                                str = str21;
                                            } else {
                                                i.e(value, "value");
                                                iSurgeon7 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon7, "-2027234515")) {
                                                    iSurgeon7.surgeon$dispatch("-2027234515", new Object[]{bVar6, key, value, jSONObject32, jSONObject43, jSONObject31, jSONObject30});
                                                } else if (!(value instanceof JSONObject)) {
                                                    jSONObject44 = (JSONObject) value;
                                                    jSONObject45 = jSONObject44.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data);
                                                    if (jSONObject45 != null) {
                                                        jSONObject44.getString("atmosphereType");
                                                    } else {
                                                        jSONObject44.getString("atmosphereType");
                                                    }
                                                    if (jSONObject30 == null) {
                                                        tb.a.f16105a.a();
                                                    } else {
                                                        zN = bVar6.n(jSONObject30, key);
                                                        Map map110 = (Map) value;
                                                        jSONObject46 = jSONObject43;
                                                        str40 = str27;
                                                        map110.put(str40, jSONObject46);
                                                        map110.put("tItemType", CommonAHEModsBean.TYPE_NAME);
                                                        map110.put(obj4, "ahe_image_search_gold_bar");
                                                        jSONObject32.put(key, value);
                                                        if (!tb.a.f16105a.a()) {
                                                            Log.isLoggable(str19, 2);
                                                        }
                                                        bVarC2 = bVar6.c();
                                                        if (bVarC2 instanceof c) {
                                                            cVar3 = (c) bVarC2;
                                                        } else {
                                                            cVar3 = null;
                                                        }
                                                        if (cVar3 != null) {
                                                            jSONObject47 = jSONObject31;
                                                            cVar3.h(bVar6.d(), jSONObject44, jSONObject47, zN);
                                                        } else {
                                                            jSONObject47 = jSONObject31;
                                                        }
                                                    }
                                                    jSONObject13 = jSONObject46;
                                                    jSONObject3 = jSONObject47;
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj2;
                                                    jSONObject15 = jSONObject33;
                                                    str5 = str5;
                                                    jSONObject9 = jSONObject32;
                                                    str38 = str22;
                                                    str = str21;
                                                } else {
                                                    tb.a.f16105a.a();
                                                }
                                                jSONObject47 = jSONObject31;
                                                jSONObject46 = jSONObject43;
                                                str40 = str27;
                                                jSONObject13 = jSONObject46;
                                                jSONObject3 = jSONObject47;
                                                bVar7 = bVar6;
                                                jSONObject14 = jSONObject30;
                                                str39 = str24;
                                                str36 = str36;
                                                str4 = str23;
                                                str37 = str37;
                                                jSONArray3 = jSONArray5;
                                                obj2 = obj2;
                                                jSONObject15 = jSONObject33;
                                                str5 = str5;
                                                jSONObject9 = jSONObject32;
                                                str38 = str22;
                                                str = str21;
                                            }
                                            break;
                                        case -710469376:
                                            jSONObject33 = jSONObject15;
                                            str24 = str39;
                                            str37 = str37;
                                            obj12 = obj2;
                                            cVar = null;
                                            obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                            str36 = str36;
                                            str28 = str;
                                            jSONObject30 = jSONObject30;
                                            str22 = str38;
                                            str20 = AHEModsBean.TYPE_NAME;
                                            jSONObject32 = jSONObject9;
                                            str23 = str4;
                                            bVar6 = this;
                                            if (key.equals(obj12)) {
                                                str21 = str28;
                                                jSONObject35 = jSONObject13;
                                                str5 = str5;
                                                obj2 = obj12;
                                                obj14 = obj14;
                                                jSONObject34 = jSONObject31;
                                                str19 = str19;
                                                i.e(key, "key");
                                                i.e(value, "value");
                                                iSurgeon4 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                    iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                    str25 = str5;
                                                } else if (value instanceof JSONObject) {
                                                    str25 = str5;
                                                    jSONObject32.put(key, value);
                                                } else {
                                                    str25 = str5;
                                                    jSONObject32.put(key, value);
                                                }
                                                JSONObject jSONObject71110 = jSONObject34;
                                                str5 = str25;
                                                jSONObject3 = jSONObject71110;
                                                jSONObject13 = jSONObject35;
                                                bVar7 = bVar6;
                                                jSONObject14 = jSONObject30;
                                                obj14 = obj14;
                                                str39 = str24;
                                                str36 = str36;
                                                str4 = str23;
                                                str37 = str37;
                                                jSONArray3 = jSONArray5;
                                                obj2 = obj2;
                                                jSONObject15 = jSONObject33;
                                            } else {
                                                i.e(value, "value");
                                                iSurgeon8 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon8, "1001985781")) {
                                                    obj13 = obj12;
                                                    iSurgeon8.surgeon$dispatch("1001985781", new Object[]{bVar6, key, value, jSONObject32});
                                                } else {
                                                    obj13 = obj12;
                                                    if (!(value instanceof JSONObject)) {
                                                    }
                                                    bVar7 = bVar6;
                                                    jSONObject14 = jSONObject30;
                                                    str39 = str24;
                                                    str36 = str36;
                                                    str4 = str23;
                                                    str37 = str37;
                                                    jSONArray3 = jSONArray5;
                                                    obj2 = obj13;
                                                    jSONObject15 = jSONObject33;
                                                    str5 = str30;
                                                    jSONObject3 = jSONObject51;
                                                    jSONObject13 = jSONObject50;
                                                    str40 = str29;
                                                }
                                                str21 = str28;
                                                jSONObject50 = jSONObject13;
                                                jSONObject51 = jSONObject31;
                                                str29 = str40;
                                                str30 = str5;
                                                bVar7 = bVar6;
                                                jSONObject14 = jSONObject30;
                                                str39 = str24;
                                                str36 = str36;
                                                str4 = str23;
                                                str37 = str37;
                                                jSONArray3 = jSONArray5;
                                                obj2 = obj13;
                                                jSONObject15 = jSONObject33;
                                                str5 = str30;
                                                jSONObject3 = jSONObject51;
                                                jSONObject13 = jSONObject50;
                                                str40 = str29;
                                            }
                                            jSONObject9 = jSONObject32;
                                            str38 = str22;
                                            str = str21;
                                            break;
                                        case -553229340:
                                            jSONObject33 = jSONObject15;
                                            str24 = str39;
                                            cVar = null;
                                            obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                            str31 = str;
                                            str22 = str38;
                                            jSONObject32 = jSONObject9;
                                            str23 = str4;
                                            bVar6 = this;
                                            if (key.equals("searchPopup")) {
                                                str21 = str31;
                                                jSONObject34 = jSONObject31;
                                                jSONObject35 = jSONObject13;
                                                i.e(key, "key");
                                                i.e(value, "value");
                                                iSurgeon4 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                    iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                    str25 = str5;
                                                } else if (value instanceof JSONObject) {
                                                    str25 = str5;
                                                    jSONObject32.put(key, value);
                                                } else {
                                                    str25 = str5;
                                                    jSONObject32.put(key, value);
                                                }
                                                JSONObject jSONObject71111 = jSONObject34;
                                                str5 = str25;
                                                jSONObject3 = jSONObject71111;
                                                jSONObject13 = jSONObject35;
                                                bVar7 = bVar6;
                                                jSONObject14 = jSONObject30;
                                                obj14 = obj14;
                                                str39 = str24;
                                                str36 = str36;
                                                str4 = str23;
                                                str37 = str37;
                                                jSONArray3 = jSONArray5;
                                                obj2 = obj2;
                                                jSONObject15 = jSONObject33;
                                                jSONObject9 = jSONObject32;
                                                str38 = str22;
                                                str = str21;
                                            } else {
                                                i.e(value, "value");
                                                iSurgeon9 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon9, "-1453134247")) {
                                                    iSurgeon9.surgeon$dispatch("-1453134247", new Object[]{bVar6, key, value, jSONObject32});
                                                } else if (value instanceof JSONObject) {
                                                    JSONObject jSONObjectA4 = u.a("type", "forbidden", "tItemType", SrpForbiddenBean.TYPE_NAME);
                                                    jSONObjectA4.put("resource", ((JSONObject) value).getJSONObject(str31));
                                                    jSONObject32.put(d9.a.f12892a.a(), jSONObjectA4);
                                                }
                                                str = str31;
                                                bVar7 = bVar6;
                                                str4 = str23;
                                                jSONObject9 = jSONObject32;
                                                str38 = str22;
                                                jSONObject3 = jSONObject31;
                                                str39 = str24;
                                                jSONObject14 = jSONObject30;
                                                jSONArray3 = jSONArray5;
                                                jSONObject15 = jSONObject33;
                                            }
                                            break;
                                        case 814196007:
                                            jSONObject33 = jSONObject15;
                                            str24 = str39;
                                            jSONObject37 = jSONObject31;
                                            cVar = null;
                                            obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                            str32 = str;
                                            str22 = str38;
                                            if (key.equals("searchRapidFilters")) {
                                                str21 = str32;
                                                jSONArray5 = jSONArray5;
                                                jSONObject32 = jSONObject9;
                                                jSONObject34 = jSONObject37;
                                                str23 = str4;
                                                bVar6 = this;
                                                jSONObject35 = jSONObject13;
                                                i.e(key, "key");
                                                i.e(value, "value");
                                                iSurgeon4 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                    iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                    str25 = str5;
                                                } else if (value instanceof JSONObject) {
                                                    str25 = str5;
                                                    jSONObject32.put(key, value);
                                                } else {
                                                    str25 = str5;
                                                    jSONObject32.put(key, value);
                                                }
                                                JSONObject jSONObject71112 = jSONObject34;
                                                str5 = str25;
                                                jSONObject3 = jSONObject71112;
                                                jSONObject13 = jSONObject35;
                                                bVar7 = bVar6;
                                                jSONObject14 = jSONObject30;
                                                obj14 = obj14;
                                                str39 = str24;
                                                str36 = str36;
                                                str4 = str23;
                                                str37 = str37;
                                                jSONArray3 = jSONArray5;
                                                obj2 = obj2;
                                                jSONObject15 = jSONObject33;
                                                jSONObject9 = jSONObject32;
                                                str38 = str22;
                                                str = str21;
                                            } else {
                                                i.e(value, "value");
                                                zO2 = o(jSONObject30, key);
                                                iSurgeon10 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon10, "1846815976")) {
                                                    if (!(value instanceof JSONObject)) {
                                                        Map map111 = (Map) value;
                                                        map111.put("tItemType", "nt_rapid_filters");
                                                        map111.put(str40, jSONObject13);
                                                        jSONObject52 = jSONObject9;
                                                        jSONObject52.put(key, value);
                                                        bVarC3 = c();
                                                        if (bVarC3 instanceof c) {
                                                            cVar4 = (c) bVarC3;
                                                        } else {
                                                            cVar4 = null;
                                                        }
                                                        if (cVar4 != null) {
                                                            jSONArray9 = jSONArray5;
                                                            jSONArray9 = jSONArray5;
                                                            cVar4.j(d(), (JSONObject) value, jSONObject37, zO2);
                                                        }
                                                    }
                                                    jSONArray9 = jSONArray5;
                                                    jSONArray9 = jSONArray5;
                                                    jSONObject9 = jSONObject52;
                                                    jSONObject3 = jSONObject37;
                                                    str39 = str24;
                                                    str38 = str22;
                                                    jSONObject14 = jSONObject30;
                                                    jSONArray3 = jSONArray9;
                                                    str = str32;
                                                    bVar7 = this;
                                                    jSONObject15 = jSONObject33;
                                                } else {
                                                    jSONArray9 = jSONArray5;
                                                    iSurgeon10.surgeon$dispatch("1846815976", new Object[]{this, key, value, jSONObject9, jSONObject13, jSONObject37, Boolean.valueOf(zO2)});
                                                }
                                                jSONArray9 = jSONArray5;
                                                jSONObject52 = jSONObject9;
                                                jSONArray9 = jSONArray5;
                                                jSONArray9 = jSONArray5;
                                                jSONObject9 = jSONObject52;
                                                jSONObject3 = jSONObject37;
                                                str39 = str24;
                                                str38 = str22;
                                                jSONObject14 = jSONObject30;
                                                jSONArray3 = jSONArray9;
                                                str = str32;
                                                bVar7 = this;
                                                jSONObject15 = jSONObject33;
                                            }
                                            break;
                                        case 1177280081:
                                            obj5 = AHEListBean.ORIGIN_ITEM_TYPE;
                                            obj6 = obj;
                                            if (key.equals(obj6)) {
                                                i.e(value, "value");
                                                iSurgeon5 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon5, "678638632")) {
                                                    obj = obj6;
                                                    if (!(value instanceof JSONObject)) {
                                                        aVarD2 = d();
                                                        if (aVarD2 != null) {
                                                            aVarD2.setBizType(str37);
                                                        }
                                                        JSONObject jSONObject71113 = (JSONObject) value;
                                                        str26 = str;
                                                        jSONArray6 = jSONObject71113.getJSONArray(str26);
                                                        if (jSONArray6 != null) {
                                                            aVarD3 = d();
                                                            if (aVarD3 != null) {
                                                                strP2 = aVarD3.p();
                                                            } else {
                                                                strP2 = null;
                                                            }
                                                            sb.a.C0186a.b(10005, 10, str36, null, i0.g(new Pair[]{new Pair(str39, strP2), new Pair(str38, str37)}));
                                                        } else {
                                                            aVarD3 = d();
                                                            if (aVarD3 != null) {
                                                                strP2 = aVarD3.p();
                                                            } else {
                                                                strP2 = null;
                                                            }
                                                            sb.a.C0186a.b(10005, 10, str36, null, i0.g(new Pair[]{new Pair(str39, strP2), new Pair(str38, str37)}));
                                                        }
                                                        jSONArray7 = jSONObject71113.getJSONArray(str26);
                                                        if (jSONArray7 != null) {
                                                            it2 = jSONArray7.iterator();
                                                            while (it2.hasNext()) {
                                                                next = it2.next();
                                                                if (next instanceof JSONObject) {
                                                                    jSONObject41 = jSONObject15;
                                                                    jSONObject42 = jSONObject31;
                                                                    obj7 = obj5;
                                                                    jSONArray8 = jSONArray5;
                                                                } else {
                                                                    jSONObject40 = (JSONObject) next;
                                                                    string2 = jSONObject40.getString("itemType");
                                                                    if (i.a(string2, "productV3")) {
                                                                        if (jSONObject15 != null) {
                                                                            ((Map) next).put("descriptionUtLogMap", jSONObject15);
                                                                        }
                                                                        obj10 = jSONObject40.get("tItemType");
                                                                        if (obj10 != null) {
                                                                            string5 = obj10.toString();
                                                                        } else {
                                                                            string5 = null;
                                                                        }
                                                                        if (string5 != null) {
                                                                            jSONObject41 = jSONObject15;
                                                                            z10 = false;
                                                                            if (t.t(string5, "nj_", false)) {
                                                                                Map map112 = (Map) next;
                                                                                map112.put("tItemType", AHEListBean.TYPE_NAME);
                                                                                map112.put(str4, string5);
                                                                                map112.put(str40, jSONObject13);
                                                                            }
                                                                        } else {
                                                                            jSONObject41 = jSONObject15;
                                                                            z10 = false;
                                                                        }
                                                                        if (string5 != null) {
                                                                            Map map113 = (Map) next;
                                                                            map113.put("tItemType", AHEListBean.TYPE_NAME);
                                                                            map113.put(str4, string5);
                                                                            map113.put(str40, jSONObject13);
                                                                        }
                                                                    } else {
                                                                        jSONObject41 = jSONObject15;
                                                                        if (i.a(string2, "tips")) {
                                                                            obj9 = jSONObject40.get("tItemType");
                                                                            if (obj9 != null) {
                                                                                string4 = obj9.toString();
                                                                            } else {
                                                                                string4 = null;
                                                                            }
                                                                            if (string4 == null) {
                                                                            }
                                                                        } else {
                                                                            obj7 = obj5;
                                                                            obj8 = jSONObject40.get("tItemType");
                                                                            if (obj8 != null) {
                                                                                string3 = obj8.toString();
                                                                            } else {
                                                                                string3 = null;
                                                                            }
                                                                            if (string3 != null) {
                                                                                Map map114 = (Map) next;
                                                                                map114.put("tItemType", AHEListBean.TYPE_NAME);
                                                                                map114.put(str4, string3);
                                                                                map114.put(str40, jSONObject13);
                                                                            }
                                                                        }
                                                                        jSONArray8 = jSONArray5;
                                                                        jSONArray8.add(next);
                                                                        jSONObject42 = jSONObject31;
                                                                        c().c(jSONObject40, jSONObject42, d());
                                                                    }
                                                                    obj7 = obj5;
                                                                    jSONArray8 = jSONArray5;
                                                                    jSONArray8.add(next);
                                                                    jSONObject42 = jSONObject31;
                                                                    c().c(jSONObject40, jSONObject42, d());
                                                                }
                                                                jSONArray5 = jSONArray8;
                                                                obj5 = obj7;
                                                                jSONObject31 = jSONObject42;
                                                                it2 = it2;
                                                                jSONObject15 = jSONObject41;
                                                            }
                                                        }
                                                        jSONObject38 = jSONObject15;
                                                        jSONObject39 = jSONObject31;
                                                        break;
                                                    }
                                                    jSONArray3 = jSONArray5;
                                                    jSONObject3 = jSONObject39;
                                                    str39 = str39;
                                                    str38 = str38;
                                                    str12 = str12;
                                                    str11 = str11;
                                                    it = it;
                                                    jSONObject14 = jSONObject30;
                                                    jSONObject15 = jSONObject38;
                                                    str = str26;
                                                    bVar7 = this;
                                                } else {
                                                    obj = obj6;
                                                    iSurgeon5.surgeon$dispatch("678638632", new Object[]{this, value, jSONArray5, jSONObject15, jSONObject13, jSONObject31});
                                                }
                                                jSONObject38 = jSONObject15;
                                                str39 = str39;
                                                str26 = str;
                                                jSONObject39 = jSONObject31;
                                                str38 = str38;
                                                jSONArray3 = jSONArray5;
                                                jSONObject3 = jSONObject39;
                                                str39 = str39;
                                                str38 = str38;
                                                str12 = str12;
                                                str11 = str11;
                                                it = it;
                                                jSONObject14 = jSONObject30;
                                                jSONObject15 = jSONObject38;
                                                str = str26;
                                                bVar7 = this;
                                            } else {
                                                obj = obj6;
                                                jSONObject33 = jSONObject15;
                                                str24 = str39;
                                                String str46 = str;
                                                jSONObject37 = jSONObject31;
                                                obj4 = obj5;
                                                cVar = null;
                                                str22 = str38;
                                                str21 = str46;
                                                jSONObject32 = jSONObject9;
                                                jSONObject34 = jSONObject37;
                                                str23 = str4;
                                                bVar6 = this;
                                                jSONObject35 = jSONObject13;
                                                i.e(key, "key");
                                                i.e(value, "value");
                                                iSurgeon4 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                                    iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                                    str25 = str5;
                                                } else if (value instanceof JSONObject) {
                                                    str25 = str5;
                                                    jSONObject32.put(key, value);
                                                } else {
                                                    str25 = str5;
                                                    jSONObject32.put(key, value);
                                                }
                                                JSONObject jSONObject71114 = jSONObject34;
                                                str5 = str25;
                                                jSONObject3 = jSONObject71114;
                                                jSONObject13 = jSONObject35;
                                                bVar7 = bVar6;
                                                jSONObject14 = jSONObject30;
                                                obj14 = obj14;
                                                str39 = str24;
                                                str36 = str36;
                                                str4 = str23;
                                                str37 = str37;
                                                jSONArray3 = jSONArray5;
                                                obj2 = obj2;
                                                jSONObject15 = jSONObject33;
                                                jSONObject9 = jSONObject32;
                                                str38 = str22;
                                                str = str21;
                                            }
                                            break;
                                        default:
                                            break;
                                    }
                                } else {
                                    jSONArray5 = jSONArray3;
                                }
                                jSONObject33 = jSONObject15;
                                str24 = str39;
                                str5 = str5;
                                str37 = str37;
                                str21 = str;
                                obj2 = obj2;
                                str19 = str19;
                                jSONObject34 = jSONObject31;
                                cVar = null;
                                obj14 = obj14;
                                obj4 = AHEListBean.ORIGIN_ITEM_TYPE;
                                str22 = str38;
                                str36 = str36;
                                jSONObject32 = jSONObject9;
                                jSONObject30 = jSONObject30;
                                str23 = str4;
                                bVar6 = this;
                                jSONObject35 = jSONObject13;
                                i.e(key, "key");
                                i.e(value, "value");
                                iSurgeon4 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon4, "-1370503735")) {
                                    iSurgeon4.surgeon$dispatch("-1370503735", new Object[]{bVar6, key, value, jSONObject32, jSONObject35, jSONObject34, jSONObject30});
                                    str25 = str5;
                                } else if (value instanceof JSONObject) {
                                    str25 = str5;
                                    jSONObject32.put(key, value);
                                } else {
                                    str25 = str5;
                                    jSONObject32.put(key, value);
                                }
                                JSONObject jSONObject71115 = jSONObject34;
                                str5 = str25;
                                jSONObject3 = jSONObject71115;
                                jSONObject13 = jSONObject35;
                                bVar7 = bVar6;
                                jSONObject14 = jSONObject30;
                                obj14 = obj14;
                                str39 = str24;
                                str36 = str36;
                                str4 = str23;
                                str37 = str37;
                                jSONArray3 = jSONArray5;
                                obj2 = obj2;
                                jSONObject15 = jSONObject33;
                                jSONObject9 = jSONObject32;
                                str38 = str22;
                                str = str21;
                            } else {
                                bVar4 = bVar7;
                                jSONObject22 = jSONObject3;
                                str13 = str11;
                                str2 = str36;
                                jSONObject23 = jSONObject9;
                                jSONObject2 = null;
                                jSONObject24 = jSONObject13;
                                jSONObject20 = jSONObject14;
                                iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "2069081571")) {
                                    iSurgeon3.surgeon$dispatch("2069081571", new Object[]{bVar4, jSONObject20, jSONObject12, jSONObject23, jSONObject24, jSONObject22});
                                    jSONObject19 = jSONObject23;
                                    jSONObject16 = jSONObject24;
                                    jSONObject3 = jSONObject22;
                                    bVar7 = bVar4;
                                    str3 = string12;
                                    jSONObject17 = jSONObject10;
                                    str14 = str10;
                                } else {
                                    if (jSONObject20 != null) {
                                        jSONArray4 = jSONObject20.getJSONArray("listHeader");
                                    } else {
                                        jSONArray4 = null;
                                    }
                                    if (jSONArray4 == null) {
                                        if (tb.a.f16105a.a()) {
                                            jSONObject18 = jSONObject12;
                                            jSONObject18 = jSONObject12;
                                            y.N(jSONArray4, (String) null, (String) null, (String) null, (kv1.l) null, 63);
                                        } else {
                                            jSONObject18 = jSONObject12;
                                            jSONObject18 = jSONObject12;
                                            y.N(jSONArray4, (String) null, (String) null, (String) null, (kv1.l) null, 63);
                                        }
                                        jSONObject18 = jSONObject12;
                                        while (r0.hasNext()) {
                                            if (obj15 instanceof String) {
                                                str16 = (String) obj15;
                                            } else {
                                                str16 = null;
                                            }
                                            if (str16 == null) {
                                                if (bVar4.o(jSONObject20, str16)) {
                                                    obj3 = jSONObject18.get(str16);
                                                    if (obj3 instanceof JSONObject) {
                                                        jSONObject25 = jSONObject23;
                                                        jSONObject26 = jSONObject24;
                                                        jSONObject27 = jSONObject22;
                                                        str17 = string12;
                                                        jSONObject28 = jSONObject10;
                                                        str18 = str10;
                                                        bVar4.p(str16, (JSONObject) obj3, jSONObject25, jSONObject26, jSONObject27);
                                                    } else {
                                                        jSONObject25 = jSONObject23;
                                                        jSONObject26 = jSONObject24;
                                                        jSONObject27 = jSONObject22;
                                                        str17 = string12;
                                                        jSONObject28 = jSONObject10;
                                                        str18 = str10;
                                                        if (obj3 instanceof JSONArray) {
                                                            while (r13.hasNext()) {
                                                                if (obj16 instanceof JSONObject) {
                                                                    jSONObject29 = (JSONObject) obj16;
                                                                } else {
                                                                    jSONObject29 = null;
                                                                }
                                                                if (jSONObject29 != null) {
                                                                    p(str16, jSONObject29, jSONObject25, jSONObject26, jSONObject27);
                                                                }
                                                            }
                                                        } else {
                                                            bVar5 = this;
                                                            if (!tb.a.f16105a.a()) {
                                                                Log.isLoggable("SearchFlowLog", 2);
                                                            }
                                                        }
                                                    }
                                                    bVar5 = this;
                                                } else if (!tb.a.f16105a.a()) {
                                                    Log.isLoggable("SearchFlowLog", 2);
                                                }
                                                bVar4 = bVar5;
                                                jSONObject23 = jSONObject25;
                                                string12 = str17;
                                                jSONObject10 = jSONObject28;
                                                str10 = str18;
                                                jSONObject24 = jSONObject26;
                                                jSONObject22 = jSONObject27;
                                            } else if (!tb.a.f16105a.a()) {
                                                Log.isLoggable("SearchFlowLog", 2);
                                            }
                                            jSONObject25 = jSONObject23;
                                            jSONObject26 = jSONObject24;
                                            jSONObject27 = jSONObject22;
                                            bVar5 = bVar4;
                                            str17 = string12;
                                            jSONObject28 = jSONObject10;
                                            str18 = str10;
                                            bVar4 = bVar5;
                                            jSONObject23 = jSONObject25;
                                            string12 = str17;
                                            jSONObject10 = jSONObject28;
                                            str10 = str18;
                                            jSONObject24 = jSONObject26;
                                            jSONObject22 = jSONObject27;
                                        }
                                    } else if (tb.a.f16105a.a()) {
                                        jSONObject18 = jSONObject12;
                                        jSONObject18.containsKey("marketingFloorChoice");
                                    } else {
                                        jSONObject18 = jSONObject12;
                                        jSONObject18.containsKey("marketingFloorChoice");
                                    }
                                    jSONObject19 = jSONObject23;
                                    jSONObject16 = jSONObject24;
                                    jSONObject3 = jSONObject22;
                                    bVar7 = bVar4;
                                    str3 = string12;
                                    jSONObject17 = jSONObject10;
                                }
                                if (jSONObject16 != null) {
                                    jSONObject18 = jSONObject12;
                                    jSONObject17.put(str40, jSONObject16);
                                }
                                jSONObject18 = jSONObject12;
                                com.aliexpress.service.utils.l.e("ImageRequestAdapterV3", "newPageInfo = " + jSONObject16, new Object[0]);
                                if (jSONObject18 != null) {
                                    jSONObject19.put("sceneHeader", objRemove2);
                                }
                                if (jSONObject18 != null) {
                                    jSONObject19.put("oneSearchDirect", objRemove);
                                }
                                jSONObject17.put(str14, jSONObject20);
                                c12 = 0;
                                com.aliexpress.service.utils.l.e("ImageRequestAdapterV3", "ParseTime = " + (System.currentTimeMillis() - jCurrentTimeMillis3), new Object[0]);
                                str15 = "extInfo";
                                jSONObject17.put(str15, jSONObject16);
                                jSONObject21 = jSONObject17;
                            }
                        }
                    } else {
                        jSONObject16 = jSONObject13;
                        str13 = str11;
                        str12 = str12;
                        str2 = str36;
                        str3 = string12;
                        jSONObject17 = jSONObject10;
                        jSONObject18 = jSONObject12;
                        jSONObject19 = jSONObject9;
                        jSONObject2 = null;
                        jSONObject20 = jSONObject14;
                    }
                    str14 = str10;
                    if (jSONObject16 != null) {
                        jSONObject18 = jSONObject12;
                        jSONObject17.put(str40, jSONObject16);
                    }
                    jSONObject18 = jSONObject12;
                    com.aliexpress.service.utils.l.e("ImageRequestAdapterV3", "newPageInfo = " + jSONObject16, new Object[0]);
                    if (jSONObject18 != null) {
                        jSONObject19.put("sceneHeader", objRemove2);
                    }
                    if (jSONObject18 != null) {
                        jSONObject19.put("oneSearchDirect", objRemove);
                    }
                    jSONObject17.put(str14, jSONObject20);
                    c12 = 0;
                    com.aliexpress.service.utils.l.e("ImageRequestAdapterV3", "ParseTime = " + (System.currentTimeMillis() - jCurrentTimeMillis3), new Object[0]);
                    str15 = "extInfo";
                    jSONObject17.put(str15, jSONObject16);
                    jSONObject21 = jSONObject17;
                }
                iSurgeon11 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon11, "1895733496")) {
                    Object[] objArr3 = new Object[3];
                    objArr3[c12] = bVar7;
                    objArr3[1] = aVarD17;
                    objArr3[2] = jSONObject21;
                    iSurgeon11.surgeon$dispatch("1895733496", objArr3);
                    aVar = aVarD17;
                } else {
                    jSONObject53 = jSONObject21.getJSONObject(str15);
                    if (jSONObject53 != null) {
                        string6 = jSONObject53.toString();
                    } else {
                        string6 = jSONObject2;
                    }
                    int i17 = ie.a.f14040a;
                    aVar = aVarD17;
                    aVar.I((SparkDesc) JSON.parseObject(string6, SparkDesc.class));
                    sparkDescL = aVar.l();
                    if (sparkDescL != null) {
                        com.alibaba.aliexpress.featuremanager.t.f7700a = i12;
                    }
                }
                iSurgeon12 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon12, "991152068")) {
                    iSurgeon12.surgeon$dispatch("991152068", new Object[]{bVar7, aVar, jSONObject21});
                } else if (jSONObject21 != null) {
                    aVar.J(string7);
                }
                iSurgeon13 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon13, "455860195")) {
                    iSurgeon13.surgeon$dispatch("455860195", new Object[]{bVar7, aVar, jSONObject7});
                    jSONObject4 = jSONObject7;
                } else {
                    if (jSONObject7 != null) {
                        jSONObject4 = jSONObject7;
                        string10 = jSONObject4.getString("selectedStyleTab");
                        if (string10 != null) {
                            aVar.G(string10);
                        }
                    } else {
                        jSONObject4 = jSONObject7;
                    }
                    if (jSONObject4 != null) {
                        aVar.P(string9);
                    }
                    if (jSONObject4 != null) {
                        aVar.M(string8);
                    }
                    if (jSONObject4 != null) {
                        aVar.O(integer.intValue());
                    }
                    if (jSONObject4 != null) {
                        aVar.N(bool.booleanValue());
                    }
                }
                iSurgeon14 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon14, "-1850687744")) {
                    iSurgeon14.surgeon$dispatch("-1850687744", new Object[]{bVar7, aVar, jSONObject21});
                } else {
                    jSONObject55 = jSONObject21.getJSONObject(str40);
                    if (jSONObject55 != null) {
                        aVar.b().put(str33, (Object) jSONObject57);
                    }
                }
                iSurgeon15 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon15, "882270959")) {
                    iSurgeon15.surgeon$dispatch("882270959", new Object[]{bVar7, jSONObject3, aVar});
                    str34 = str35;
                } else {
                    jSONObject58 = jSONObject3.getJSONObject("modsStyle");
                    str34 = str35;
                    jSONObject59 = jSONObject3.getJSONObject(str34);
                    if (jSONObject59 != null) {
                        jSONObject60 = jSONObject59.getJSONObject("topHeader");
                    } else {
                        jSONObject60 = jSONObject2;
                    }
                    if (jSONObject60 != null) {
                        jSONObject61 = jSONObject60.getJSONObject("prices");
                        if (jSONObject61 != null) {
                            jSONObject61.put("modsStyle", jSONObject58);
                        }
                        aVar.z((ImageSearchSimilarBeanV3) jSONObject60.toJavaObject(ImageSearchSimilarBeanV3.class));
                    }
                }
                iSurgeon16 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon16, "1831239338")) {
                    iSurgeon16.surgeon$dispatch("1831239338", new Object[]{bVar7, jSONObject3, aVar});
                } else {
                    jSONObject62 = jSONObject3.getJSONObject(str34);
                    if (jSONObject62 != null) {
                        jSONObject63 = jSONObject62.getJSONObject("comparePriceTips");
                    } else {
                        jSONObject63 = jSONObject2;
                    }
                    if (jSONObject63 != null) {
                        aVar.y((CompareTips) jSONObject63.toJavaObject(CompareTips.class));
                    }
                }
                jSONObject5 = jSONObject8;
                bVar7.q(aVar, jSONObject5);
            } else {
                jSONObject3 = jSONObject65;
                jSONObject4 = jSONObject67;
                jSONObject5 = jSONObject66;
                str2 = str36;
                str3 = string12;
                jSONObject2 = null;
            }
            bVar7.s(jSONObject5, jSONObject4, str3);
            bVar7.l(System.currentTimeMillis() - jCurrentTimeMillis, bVar7.d(), jSONObject3);
            if (bVar7.f13097g) {
                e.a.a().q(str2);
                bVar7.f13097g = false;
            }
            cb.a aVarD19 = bVar7.d();
            if (aVarD19 != null) {
                aVarD19.setSuccess(jSONObject5 != null ? !jSONObject5.isEmpty() : false);
            }
        } else {
            jSONObject2 = null;
        }
        bVar7.j(bVar7.d());
        cb.a aVarD20 = bVar7.d();
        Object dataSource = aVarD20 != null ? aVarD20.getDataSource() : jSONObject2;
        if (dataSource instanceof com.alibaba.aliexpress.android.search.image.presenter.b) {
            bVar2 = (com.alibaba.aliexpress.android.search.image.presenter.b) dataSource;
        } else {
            bVar = jSONObject2;
        }
        if (bVar != 0) {
            bVar = bVar2;
            bVar.a0(bVar7.d());
        }
        bVar = bVar2;
        return bVar7.d();
    }

    public final void l(long j10, cb.a aVar, JSONObject jSONObject) {
        JSONObject jSONObjectE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1810854689")) {
            iSurgeon.surgeon$dispatch("-1810854689", new Object[]{this, Long.valueOf(j10), aVar, jSONObject});
            return;
        }
        if (aVar != null) {
            aVar.A(jSONObject.getJSONObject("networkPerformance"));
        }
        if (aVar == null || (jSONObjectE = aVar.e()) == null) {
            return;
        }
        jSONObjectE.put("mtopJsonParseTime", Long.valueOf(j10));
    }

    public final boolean m(JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "258658767")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("258658767", new Object[]{this, jSONObject, str})).booleanValue();
        }
        JSONArray jSONArray = jSONObject != null ? jSONObject.getJSONArray("halfStickyHeader") : null;
        if (jSONArray != null && !jSONArray.isEmpty()) {
            for (Object obj : jSONArray) {
                if (i.a(obj instanceof String ? (String) obj : null, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean n(JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-965225284")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-965225284", new Object[]{this, jSONObject, str})).booleanValue();
        }
        JSONArray jSONArray = jSONObject != null ? jSONObject.getJSONArray("stickyHeader") : null;
        if (jSONArray != null && !jSONArray.isEmpty()) {
            for (Object obj : jSONArray) {
                if (i.a(obj instanceof String ? (String) obj : null, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean o(JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1909540146")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1909540146", new Object[]{this, jSONObject, str})).booleanValue();
        }
        return n(jSONObject, str) || m(jSONObject, str);
    }

    public final void p(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1493881345")) {
            iSurgeon.surgeon$dispatch("1493881345", new Object[]{this, str, jSONObject, jSONObject2, jSONObject3, jSONObject4});
            return;
        }
        if (jSONObject.isEmpty()) {
            tb.a.f16105a.a();
            return;
        }
        JSONObject object = JSON.parseObject(jSONObject.toJSONString());
        if (object == null) {
            tb.a.f16105a.a();
            return;
        }
        String string = object.getString("tItemType");
        if (string == null) {
            string = object.getString("modName");
        }
        if (string == null) {
            tb.a.f16105a.a();
            return;
        }
        if (t.t(string, "ahe_", false)) {
            object.put(AHEListBean.ORIGIN_ITEM_TYPE, string);
            object.put("tItemType", AHEModsBean.TYPE_NAME);
        } else {
            String string2 = object.getString("tItemType");
            if (string2 == null || string2.length() == 0) {
                object.put("tItemType", string);
            }
        }
        object.put("pageInfo", jSONObject3);
        jSONObject2.put(str, object);
        if (!tb.a.f16105a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        ga.b bVarC = c();
        c cVar = bVarC instanceof c ? (c) bVarC : null;
        if (cVar != null) {
            cVar.i(d(), object, jSONObject4);
        }
    }

    public final void q(cb.a aVar, JSONObject jSONObject) {
        JSONObject jSONObject2;
        Object obj;
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-430821776")) {
            iSurgeon.surgeon$dispatch("-430821776", new Object[]{this, aVar, jSONObject});
            return;
        }
        if (jSONObject != null) {
            try {
                jSONObject2 = jSONObject.getJSONObject(PopRedPacketBean.TYPE_NAME);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(g.a(th2));
            }
        } else {
            jSONObject2 = null;
        }
        if (jSONObject2 != null && (jSONArray = jSONObject2.getJSONArray("activities")) != null) {
            JSONArray jSONArray2 = new JSONArray();
            int size = jSONArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                if (jSONObject3 != null) {
                    String string = jSONObject3.getString("positionSign");
                    if (i.a(string, "SrpPoplayerSlide") || i.a(string, "SrpPoplayerGraphSearchSlide")) {
                        jSONArray2.add(jSONObject3);
                    }
                }
            }
            if (!jSONArray2.isEmpty()) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.putAll(jSONObject2);
                jSONObject4.put("activities", jSONArray2);
                aVar.F(jSONObject4);
                if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                    jSONArray2.size();
                }
            }
        }
        obj = Result.constructor-impl(l.a);
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                th3.getMessage();
            }
        }
    }

    public final RectF r(JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1346409779")) {
            return (RectF) iSurgeon.surgeon$dispatch("-1346409779", new Object[]{this, jSONObject});
        }
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString("posBottomRightX");
            float f10 = string != null ? Float.parseFloat(string) : 0.0f;
            String string2 = jSONObject.getString("posBottomRightY");
            float f11 = string2 != null ? Float.parseFloat(string2) : 0.0f;
            String string3 = jSONObject.getString("posTopLeftX");
            float f12 = string3 != null ? Float.parseFloat(string3) : 0.0f;
            String string4 = jSONObject.getString("posTopLeftY");
            obj = Result.constructor-impl(new RectF(f12, string4 != null ? Float.parseFloat(string4) : 0.0f, f10, f11));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        return (RectF) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final void s(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1099808549")) {
            iSurgeon.surgeon$dispatch("-1099808549", new Object[]{this, jSONObject, jSONObject2, str});
            return;
        }
        cb.a aVarD = d();
        if (aVarD != null && aVarD.u()) {
            tb.a.f16105a.a();
            return;
        }
        if (jSONObject == null || !jSONObject.containsKey("couponFloor")) {
            tb.a.f16105a.a();
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        String str2 = CodeInputView.EMPTY_TEXT;
        if (str == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        sb2.append(str);
        sb2.append('#');
        String string = jSONObject2 != null ? jSONObject2.getString("page") : null;
        if (string == null) {
            string = CodeInputView.EMPTY_TEXT;
        }
        sb2.append(string);
        sb2.append('#');
        String string2 = jSONObject2 != null ? jSONObject2.getString("streamId") : null;
        if (string2 != null) {
            str2 = string2;
        }
        sb2.append(str2);
        String string3 = sb2.toString();
        Set<String> set = this.f13098h;
        if (!set.add(string3)) {
            if ((tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) && jSONObject2 != null) {
                jSONObject2.getString("page");
                return;
            }
            return;
        }
        if (set.size() > 50) {
            set.clear();
            set.add(string3);
        }
        CouponFloorFatigueManager.f7081a.c();
        if ((tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) && jSONObject2 != null) {
            jSONObject2.getString("page");
        }
    }
}
