package com.aliexpress.android.aeaicart.repo.requestqueue;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.aeaicart.service.AiCartServiceImpl$addToCartForIsland$1$2;
import com.aliexpress.android.aeaicart.service.AiCartServiceImpl$addToCartForIsland$1$3;
import com.aliexpress.android.aeaicart.service.AiCartServiceImpl$addToCartForIsland$1$4;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleAsync$1;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.component.performance.DeviceEvaluateManager;
import com.aliexpress.module.coinsdk.service.account.CoinGrantCallback;
import com.aliexpress.service.utils.l;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.ExtendBlock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.i0;
import kotlin.collections.o;
import kotlin.collections.q;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import kotlin.text.t;
import kotlin.text.x;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CartRequestQueueManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Deprecated
    @NotNull
    public static final Set<String> j = o.A(new String[]{"CHECKBOX", "UPDATE_QUANTITY_CHOSEN"});

    @NotNull
    public final CartScene a;

    @Nullable
    public com.aliexpress.android.aeaicart.repo.repository.a b;

    @NotNull
    public final ArrayList c;

    @NotNull
    public final LinkedHashMap d;

    @NotNull
    public final ArrayList e;

    @NotNull
    public final ArrayList f;

    @Nullable
    public c g;

    @NotNull
    public final Handler h;

    @NotNull
    public final d i;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[CartRequestItemStatus.values().length];
            iArr[CartRequestItemStatus.Standby.ordinal()] = 1;
            iArr[CartRequestItemStatus.Requesting.ordinal()] = 2;
            iArr[CartRequestItemStatus.HoldOn.ordinal()] = 3;
            iArr[CartRequestItemStatus.Succeed.ordinal()] = 4;
            iArr[CartRequestItemStatus.Failed.ordinal()] = 5;
            a = iArr;
            int[] iArr2 = new int[CartRequestItemType.values().length];
            iArr2[CartRequestItemType.Render.ordinal()] = 1;
            iArr2[CartRequestItemType.Async.ordinal()] = 2;
            iArr2[CartRequestItemType.GlobalAsync.ordinal()] = 3;
            b = iArr2;
        }
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [com.aliexpress.android.aeaicart.repo.requestqueue.d] */
    public CartRequestQueueManager(@NotNull CartScene cartScene) {
        i.f(cartScene, "scene");
        this.a = cartScene;
        this.c = new ArrayList();
        this.d = new LinkedHashMap();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new Handler(Looper.getMainLooper());
        final int i = 0;
        this.i = new Runnable() { // from class: com.aliexpress.android.aeaicart.repo.requestqueue.d
            @Override // java.lang.Runnable
            public final void run() {
                CoinGrantCallback coinGrantCallback;
                switch (i) {
                    case 0:
                        CartRequestQueueManager.a((CartRequestQueueManager) this);
                        break;
                    case 1:
                        hs0.d.a((hs0.d.c) this);
                        break;
                    default:
                        qm0.d dVar = (qm0.d) this;
                        if (dVar.c.compareAndSet(0, 1) && (coinGrantCallback = dVar.a) != null) {
                            coinGrantCallback.onComplete(dVar.b);
                            break;
                        }
                        break;
                }
            }
        };
        new AtomicBoolean(false);
    }

    public static void a(CartRequestQueueManager cartRequestQueueManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1845460941")) {
            iSurgeon.surgeon$dispatch("1845460941", new Object[]{cartRequestQueueManager});
        } else {
            i.f(cartRequestQueueManager, "this$0");
            cartRequestQueueManager.r();
        }
    }

    public static void b(CartRequestQueueManager cartRequestQueueManager, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "269750174")) {
            iSurgeon.surgeon$dispatch("269750174", new Object[]{cartRequestQueueManager, cVar});
        } else {
            i.f(cartRequestQueueManager, "this$0");
            cartRequestQueueManager.o(cVar, new Exception("CART-ASYNC-ERROR-NO-CONTEXT"));
        }
    }

    public static final void c(CartRequestQueueManager cartRequestQueueManager, c cVar, JSONObject jSONObject) {
        List<com.aliexpress.android.aeaicart.repo.requestqueue.a> listB;
        cartRequestQueueManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1427910334")) {
            iSurgeon.surgeon$dispatch("1427910334", new Object[]{cartRequestQueueManager, cVar, jSONObject});
            return;
        }
        l.a("AICART-CartQueueMgr", "[requestSucceed] type=" + cVar.n() + ", scene=" + cVar.j() + ", resultKeys=" + y.f0(jSONObject.keySet(), 5), new Object[0]);
        try {
            wu.c.c(jSONObject);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        if (i.a(cVar.j(), CartScene.Island.INSTANCE)) {
            cVar.z(CartRequestItemStatus.Succeed);
            cVar.x(jSONObject);
            com.aliexpress.android.aeaicart.repo.repository.a aVar = cartRequestQueueManager.b;
            if (aVar != null) {
                aVar.r(cVar);
                return;
            }
            return;
        }
        Object obj = null;
        if (cVar.n() == CartRequestItemType.GlobalAsync) {
            b bVarH = cVar.h();
            LinkedHashMap linkedHashMap = cartRequestQueueManager.d;
            if (bVarH != null && (listB = bVarH.b()) != null) {
                ArrayList<com.aliexpress.android.aeaicart.repo.requestqueue.a> arrayList = new ArrayList();
                for (Object obj2 : listB) {
                    String strA = ((com.aliexpress.android.aeaicart.repo.requestqueue.a) obj2).a();
                    if (strA == null || !t.t(strA, "selectAll", false)) {
                        arrayList.add(obj2);
                    }
                }
                for (com.aliexpress.android.aeaicart.repo.requestqueue.a aVar2 : arrayList) {
                    String strA2 = aVar2.a();
                    if (strA2 != null) {
                        linkedHashMap.put(strA2, new Pair(Boolean.valueOf(aVar2.b()), aVar2.f()));
                    }
                }
            }
            b bVarH2 = cVar.h();
            ArrayList arrayList2 = cartRequestQueueManager.e;
            int iIndexOf = bVarH2 != null ? arrayList2.indexOf(bVarH2) : -1;
            if (iIndexOf == -1) {
                cVar.z(CartRequestItemStatus.Succeed);
                return;
            }
            arrayList2.subList(0, iIndexOf + 1).clear();
            b bVarH3 = cVar.h();
            com.aliexpress.android.aeaicart.repo.requestqueue.a aVarA = bVarH3 != null ? bVarH3.a() : null;
            ArrayList arrayList3 = cartRequestQueueManager.c;
            int iIndexOf2 = aVarA != null ? arrayList3.indexOf(aVarA) : -1;
            if (iIndexOf2 != -1) {
                arrayList3.subList(0, iIndexOf2 + 1).clear();
            }
            if (arrayList3.isEmpty()) {
                linkedHashMap.clear();
            }
        }
        for (Object obj3 : cartRequestQueueManager.f) {
            c cVar2 = (c) obj3;
            if (i.a(cVar2.d(), cVar.d()) && cVar2.k() == CartRequestItemStatus.Standby) {
                obj = obj3;
                break;
            }
        }
        cVar.z(obj != null ? CartRequestItemStatus.HoldOn : CartRequestItemStatus.Succeed);
        cVar.x(jSONObject);
        com.aliexpress.android.aeaicart.repo.repository.a aVar3 = cartRequestQueueManager.b;
        if (aVar3 != null) {
            aVar3.r(cVar);
        }
        cartRequestQueueManager.p();
    }

    public final void d(com.aliexpress.android.aeaicart.repo.requestqueue.a aVar, Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1944835123")) {
            iSurgeon.surgeon$dispatch("1944835123", new Object[]{this, aVar, map});
            return;
        }
        Object obj = map.get("cartId");
        Object obj2 = null;
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            aVar.g(str);
        }
        if (map.containsKey("checked")) {
            aVar.h(ju.b.a(map.get("checked")));
        }
        Object obj3 = map.get("quantity");
        Integer num = obj3 instanceof Integer ? (Integer) obj3 : null;
        if (num != null) {
            aVar.k(Integer.valueOf(num.intValue()));
        }
        for (Object obj4 : this.c) {
            if (i.a(((com.aliexpress.android.aeaicart.repo.requestqueue.a) obj4).a(), aVar.a())) {
                obj2 = obj4;
                break;
            }
        }
        com.aliexpress.android.aeaicart.repo.requestqueue.a aVar2 = (com.aliexpress.android.aeaicart.repo.requestqueue.a) obj2;
        if (aVar2 != null) {
            aVar.i(aVar2.d());
            aVar.j(aVar2.e());
        } else {
            l.j("AICART-CartQueueMgr", "[applyFormer] cartId=" + aVar.a() + " not found in operationQueue, original lost", new Object[0]);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x024f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0252  */
    /* JADX WARN: Code duplicated, block: B:105:0x0255  */
    /* JADX WARN: Code duplicated, block: B:108:0x0266  */
    /* JADX WARN: Code duplicated, block: B:111:0x0272  */
    /* JADX WARN: Code duplicated, block: B:113:0x0275  */
    /* JADX WARN: Code duplicated, block: B:117:0x0288  */
    /* JADX WARN: Code duplicated, block: B:119:0x0290  */
    /* JADX WARN: Code duplicated, block: B:120:0x0293  */
    /* JADX WARN: Code duplicated, block: B:122:0x0296  */
    /* JADX WARN: Code duplicated, block: B:123:0x029b  */
    /* JADX WARN: Code duplicated, block: B:126:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:130:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:136:0x02df  */
    /* JADX WARN: Code duplicated, block: B:139:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:143:0x0306  */
    /* JADX WARN: Code duplicated, block: B:146:0x030c  */
    /* JADX WARN: Code duplicated, block: B:147:0x030f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0312  */
    /* JADX WARN: Code duplicated, block: B:150:0x0317  */
    /* JADX WARN: Code duplicated, block: B:154:0x031f A[LOOP:13: B:137:0x02e9->B:154:0x031f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:158:0x032e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0334  */
    /* JADX WARN: Code duplicated, block: B:161:0x0339  */
    /* JADX WARN: Code duplicated, block: B:164:0x033e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0341  */
    /* JADX WARN: Code duplicated, block: B:168:0x0348  */
    /* JADX WARN: Code duplicated, block: B:169:0x034d  */
    /* JADX WARN: Code duplicated, block: B:172:0x0352  */
    /* JADX WARN: Code duplicated, block: B:173:0x0355  */
    /* JADX WARN: Code duplicated, block: B:176:0x035a  */
    /* JADX WARN: Code duplicated, block: B:177:0x035f  */
    /* JADX WARN: Code duplicated, block: B:180:0x036a  */
    /* JADX WARN: Code duplicated, block: B:181:0x036f  */
    /* JADX WARN: Code duplicated, block: B:189:0x039d  */
    /* JADX WARN: Code duplicated, block: B:190:0x03a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:193:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:195:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:198:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:199:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:201:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:202:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:205:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:206:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:208:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:209:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:212:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:213:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:215:0x03df  */
    /* JADX WARN: Code duplicated, block: B:216:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:219:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:220:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:223:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:224:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:232:0x0412  */
    /* JADX WARN: Code duplicated, block: B:235:0x0418  */
    /* JADX WARN: Code duplicated, block: B:236:0x041d  */
    /* JADX WARN: Code duplicated, block: B:244:0x0438  */
    /* JADX WARN: Code duplicated, block: B:246:0x043d  */
    /* JADX WARN: Code duplicated, block: B:391:0x069a  */
    /* JADX WARN: Code duplicated, block: B:527:0x0871  */
    /* JADX WARN: Code duplicated, block: B:528:0x087a  */
    /* JADX WARN: Code duplicated, block: B:531:0x088e  */
    /* JADX WARN: Code duplicated, block: B:532:0x0897  */
    /* JADX WARN: Code duplicated, block: B:534:0x089c  */
    /* JADX WARN: Code duplicated, block: B:536:0x08a6  */
    /* JADX WARN: Code duplicated, block: B:537:0x08bf  */
    /* JADX WARN: Code duplicated, block: B:539:0x08d9  */
    /* JADX WARN: Code duplicated, block: B:543:0x08ee  */
    /* JADX WARN: Code duplicated, block: B:545:0x0904  */
    /* JADX WARN: Code duplicated, block: B:550:0x091a  */
    /* JADX WARN: Code duplicated, block: B:555:0x0931  */
    /* JADX WARN: Code duplicated, block: B:556:0x0934  */
    /* JADX WARN: Code duplicated, block: B:558:0x0937  */
    /* JADX WARN: Code duplicated, block: B:560:0x093e  */
    /* JADX WARN: Code duplicated, block: B:563:0x0944  */
    /* JADX WARN: Code duplicated, block: B:564:0x0947  */
    /* JADX WARN: Code duplicated, block: B:567:0x094f  */
    /* JADX WARN: Code duplicated, block: B:569:0x0957  */
    /* JADX WARN: Code duplicated, block: B:570:0x095a  */
    /* JADX WARN: Code duplicated, block: B:572:0x095d  */
    /* JADX WARN: Code duplicated, block: B:573:0x0962  */
    /* JADX WARN: Code duplicated, block: B:584:0x0986  */
    /* JADX WARN: Code duplicated, block: B:592:0x09a6  */
    /* JADX WARN: Code duplicated, block: B:604:0x09d7  */
    /* JADX WARN: Code duplicated, block: B:615:0x0a05  */
    /* JADX WARN: Code duplicated, block: B:620:0x0a1a  */
    /* JADX WARN: Code duplicated, block: B:627:0x0a32  */
    /* JADX WARN: Code duplicated, block: B:628:0x0a37  */
    /* JADX WARN: Code duplicated, block: B:631:0x0a3c  */
    /* JADX WARN: Code duplicated, block: B:632:0x0a3f  */
    /* JADX WARN: Code duplicated, block: B:634:0x0a42  */
    /* JADX WARN: Code duplicated, block: B:637:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:639:0x0a5d  */
    /* JADX WARN: Code duplicated, block: B:642:0x0a66  */
    /* JADX WARN: Code duplicated, block: B:645:0x0a7a  */
    /* JADX WARN: Code duplicated, block: B:650:0x0aae  */
    /* JADX WARN: Code duplicated, block: B:658:0x0ae0  */
    /* JADX WARN: Code duplicated, block: B:661:0x0af3  */
    /* JADX WARN: Code duplicated, block: B:663:0x0afc  */
    /* JADX WARN: Code duplicated, block: B:738:0x0907 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:740:0x0927 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:742:0x0914 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:760:0x0a12 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:761:0x0a28 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:762:0x0a2a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:763:0x0a23 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:765:0x09ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:770:0x0a60 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:772:0x026e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:774:0x0260 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:777:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:779:0x02b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:784:0x0384 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:789:0x0324 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:790:0x032a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x01df  */
    /* JADX WARN: Code duplicated, block: B:82:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:84:0x020f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0219  */
    /* JADX WARN: Code duplicated, block: B:87:0x021c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0220  */
    /* JADX WARN: Code duplicated, block: B:92:0x0228  */
    /* JADX WARN: Code duplicated, block: B:93:0x022b  */
    /* JADX WARN: Instruction removed from duplicated block: B:645:0x0a7a, please report this as an issue */
    public final void e(@NotNull CartScene cartScene, @Nullable IGalaxyComponent iGalaxyComponent, @Nullable LinkedHashMap linkedHashMap, @Nullable PageViewModel$handleAsync$1 pageViewModel$handleAsync$1, @NotNull kv1.l lVar, @NotNull kv1.l lVar2) {
        ArrayList arrayList;
        CartScene cartScene2;
        String str;
        LinkedHashMap linkedHashMap2;
        String str2;
        ArrayList<com.aliexpress.android.aeaicart.repo.requestqueue.a> arrayList2;
        CartRequestQueueManager cartRequestQueueManager;
        boolean z;
        LinkedHashMap linkedHashMap3;
        List<com.aliexpress.android.aeaicart.repo.requestqueue.a> listB;
        Map<String, com.aliexpress.android.aeaicart.repo.requestqueue.a> mapE;
        IGalaxyComponent iGalaxyComponent2;
        Object obj;
        Object obj2;
        Object obj3;
        String str3;
        String str4;
        String str5;
        Object obj4;
        String str6;
        List listB2;
        Object obj5;
        String string;
        Object obj6;
        String string2;
        String str7;
        t20.a aVar;
        JSONObject fields;
        Object obj7;
        String string3;
        Object obj8;
        String string4;
        Object obj9;
        String string5;
        ISurgeon iSurgeon;
        Object obj10;
        Map map;
        Object obj11;
        String str8;
        JSONObject fields2;
        Object obj12;
        List list;
        ArrayList arrayList3;
        Object obj13;
        Map map2;
        Object obj14;
        boolean zA;
        EmptyList emptyListC;
        ArrayList arrayList4;
        ArrayList arrayList5;
        Iterator it;
        String str9;
        Iterator it2;
        Object next;
        IGalaxyComponent iGalaxyComponent3;
        Object obj15;
        String str10;
        Object obj16;
        com.aliexpress.android.aeaicart.repo.requestqueue.a aVar2;
        Map<String, Object> mapL;
        JSONObject fields3;
        Object obj17;
        Map map3;
        Object obj18;
        Map map4;
        Object obj19;
        Map map5;
        Object obj20;
        String str11;
        Object obj21;
        Integer numH;
        Object obj22;
        Integer numH2;
        Object obj23;
        String string6;
        Object obj24;
        String string7;
        JSONObject fields4;
        Object obj25;
        Map map6;
        JSONObject fields5;
        Object obj26;
        Map map7;
        Object obj27;
        boolean zA2;
        Object obj28;
        JSONObject fields6;
        Object obj29;
        Map map8;
        Object obj30;
        Object objValueOf;
        String str12;
        ISurgeon iSurgeon2;
        ArrayList arrayList6;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        EmptyList emptyListC2;
        List<IGalaxyComponent> list2;
        ArrayList arrayList7;
        Iterator it3;
        b bVar;
        Iterator it4;
        boolean z2;
        List list3;
        IGalaxyComponent iGalaxyComponent4;
        String type;
        Object obj31;
        Object obj32;
        JSONObject fields7;
        String str13;
        Object obj33;
        List list4;
        Iterator it5;
        ArrayList arrayList8;
        Set setL0;
        boolean z3;
        String strA;
        List<com.aliexpress.android.aeaicart.repo.requestqueue.a> listB3;
        String strA2;
        JSONObject fields8;
        Object obj34;
        Map map9;
        Object obj35;
        String str14;
        Object obj36;
        Map map10;
        Object obj37;
        boolean zA3;
        Object next2;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1732308603")) {
            iSurgeon3.surgeon$dispatch("-1732308603", new Object[]{this, cartScene, iGalaxyComponent, linkedHashMap, pageViewModel$handleAsync$1, lVar, lVar2});
            return;
        }
        i.f(cartScene, "scene");
        StringBuilder sb = new StringBuilder("[async] scene=");
        sb.append(cartScene);
        sb.append(", component=");
        sb.append(iGalaxyComponent != null ? iGalaxyComponent.getCompName() : null);
        sb.append(", asyncParam=");
        Object obj38 = linkedHashMap.get("asyncParam");
        Map map11 = obj38 instanceof Map ? (Map) obj38 : null;
        sb.append(map11 != null ? map11.get("operationType") : null);
        String str15 = "AICART-CartQueueMgr";
        l.a("AICART-CartQueueMgr", sb.toString(), new Object[0]);
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        ArrayList arrayList9 = new ArrayList();
        com.aliexpress.android.aeaicart.repo.repository.a aVar3 = this.b;
        CartScene cartScene3 = this.a;
        Map<String, Object> mapA = aVar3 != null ? aVar3.a(cartScene3) : null;
        Object obj39 = mapA != null ? mapA.get("ultronContext") : null;
        t20.a aVar4 = obj39 instanceof t20.a ? (t20.a) obj39 : null;
        ArrayList arrayList10 = this.e;
        long j2 = 300;
        if (mapA == null || cartScene.equals(CartScene.Island.INSTANCE) || aVar4 == null) {
            arrayList = arrayList10;
            cartScene2 = cartScene3;
            str = "selectAll";
            linkedHashMap2 = linkedHashMap4;
            str2 = "AICART-CartQueueMgr";
            arrayList2 = arrayList9;
            cartRequestQueueManager = this;
            z = false;
        } else {
            List<IGalaxyComponent> listC = aVar4.c();
            if (listC != null) {
                Iterator it6 = listC.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it6.next();
                    Iterator it7 = it6;
                    if (i.a(((IGalaxyComponent) next2).getCompName(), "cart_global_async_component")) {
                        break;
                    } else {
                        it6 = it7;
                    }
                }
                iGalaxyComponent2 = (IGalaxyComponent) next2;
            } else {
                iGalaxyComponent2 = null;
            }
            if (iGalaxyComponent2 == null) {
                arrayList = arrayList10;
                cartScene2 = cartScene3;
                str = "selectAll";
                linkedHashMap2 = linkedHashMap4;
                str2 = "AICART-CartQueueMgr";
                arrayList2 = arrayList9;
                cartRequestQueueManager = this;
                z = false;
            } else {
                JSONObject fields9 = iGalaxyComponent2.getFields();
                if (ju.b.a(fields9 != null ? fields9.get("enableGlobalAsync") : null)) {
                    JSONObject fields10 = iGalaxyComponent2.getFields();
                    long jC = ju.b.c(fields10 != null ? fields10.get("asyncGapTimeStamp") : null);
                    j2 = jC >= 0 ? jC : 300L;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    String str16 = "cartLineIds";
                    cartScene2 = cartScene3;
                    linkedHashMap2 = linkedHashMap4;
                    arrayList = arrayList10;
                    String str17 = "app_cart_product_component_group_ahe";
                    String str18 = "cartId";
                    String str19 = "selectAll";
                    String str20 = "itemView";
                    t20.a aVar5 = aVar4;
                    if (InstrumentAPI.support(iSurgeon4, "-297722182")) {
                        listB2 = (List) iSurgeon4.surgeon$dispatch("-297722182", new Object[]{this, iGalaxyComponent, aVar5, linkedHashMap});
                        obj2 = "app_cart_group_title_component_ahe";
                        str5 = "cartLineIds";
                        obj3 = "cart_group_shop_header_ahe";
                        obj = "enable";
                        obj4 = "valid";
                    } else {
                        Object obj40 = "valid";
                        String compName = iGalaxyComponent != null ? iGalaxyComponent.getCompName() : null;
                        if (compName == null) {
                            obj2 = "app_cart_group_title_component_ahe";
                            str5 = "cartLineIds";
                            obj3 = "cart_group_shop_header_ahe";
                            obj = "enable";
                            obj4 = obj40;
                            listB2 = null;
                        } else {
                            obj = "enable";
                            l.a("AICART-CartQueueMgr", "[collectItemOps] compName=".concat(compName), new Object[0]);
                            String str21 = "quantityView";
                            switch (compName.hashCode()) {
                                case -1457302493:
                                    obj2 = "app_cart_group_title_component_ahe";
                                    obj3 = "cart_group_shop_header_ahe";
                                    str3 = "itemView";
                                    str15 = "AICART-CartQueueMgr";
                                    str4 = "cartId";
                                    obj = obj;
                                    cartRequestQueueManager = this;
                                    str5 = "cartLineIds";
                                    obj4 = obj40;
                                    str17 = "app_cart_product_component_group_ahe";
                                    if (compName.equals("app_cart_summary_component")) {
                                        ISurgeon iSurgeon5 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon5, "2116855664")) {
                                            listB2 = (List) iSurgeon5.surgeon$dispatch("2116855664", new Object[]{cartRequestQueueManager, aVar5, linkedHashMap});
                                            str17 = str17;
                                            str18 = str4;
                                            str20 = str3;
                                            break;
                                        } else {
                                            aVar5 = aVar5;
                                            if (cartRequestQueueManager.h(aVar5)) {
                                                str6 = str19;
                                                str20 = str3;
                                                str19 = str6;
                                                str18 = str4;
                                            } else {
                                                Object obj41 = linkedHashMap.get("asyncParam");
                                                Map map12 = obj41 instanceof Map ? (Map) obj41 : null;
                                                if (map12 != null) {
                                                    str6 = str19;
                                                    Object obj42 = map12.get(str6);
                                                    Map map13 = obj42 instanceof Map ? (Map) obj42 : null;
                                                    if (map13 != null) {
                                                        Object obj43 = map13.get("operationType");
                                                        if (i.a(obj43 instanceof String ? (String) obj43 : null, "CHECKBOX")) {
                                                            EmptyList emptyListC3 = aVar5.c();
                                                            if (emptyListC3 == null) {
                                                                emptyListC3 = EmptyList.INSTANCE;
                                                            }
                                                            ArrayList arrayList11 = new ArrayList();
                                                            Iterator it8 = ((Iterable) emptyListC3).iterator();
                                                            while (it8.hasNext()) {
                                                                Object next3 = it8.next();
                                                                IGalaxyComponent iGalaxyComponent5 = (IGalaxyComponent) next3;
                                                                Iterator it9 = it8;
                                                                String str22 = str17;
                                                                if (i.a(iGalaxyComponent5.getType(), str22)) {
                                                                    JSONObject fields11 = iGalaxyComponent5.getFields();
                                                                    Object obj44 = fields11 != null ? fields11.get("checkbox") : null;
                                                                    Map map14 = obj44 instanceof Map ? (Map) obj44 : null;
                                                                    str7 = str3;
                                                                    Object obj45 = fields11 != null ? fields11.get(str7) : null;
                                                                    aVar = aVar5;
                                                                    Map map15 = obj45 instanceof Map ? (Map) obj45 : null;
                                                                    if (ju.b.a(map14 != null ? map14.get(obj) : null)) {
                                                                        if (ju.b.a(map15 != null ? map15.get(obj4) : null)) {
                                                                            arrayList11.add(next3);
                                                                        }
                                                                    }
                                                                } else {
                                                                    aVar = aVar5;
                                                                    str7 = str3;
                                                                }
                                                                str3 = str7;
                                                                str17 = str22;
                                                                it8 = it9;
                                                                aVar5 = aVar;
                                                            }
                                                            aVar5 = aVar5;
                                                            str17 = str17;
                                                            str20 = str3;
                                                            if (arrayList11.size() <= 10) {
                                                                Object obj46 = map13.get("checkbox");
                                                                Map map16 = obj46 instanceof Map ? (Map) obj46 : null;
                                                                boolean zA4 = ju.b.a(map16 != null ? map16.get("selected") : null);
                                                                ArrayList arrayList12 = new ArrayList();
                                                                Iterator it10 = arrayList11.iterator();
                                                                while (it10.hasNext()) {
                                                                    JSONObject fields12 = ((IGalaxyComponent) it10.next()).getFields();
                                                                    Object obj47 = fields12 != null ? fields12.get(str20) : null;
                                                                    Map map17 = obj47 instanceof Map ? (Map) obj47 : null;
                                                                    Object obj48 = fields12 != null ? fields12.get("checkbox") : null;
                                                                    Iterator it11 = it10;
                                                                    Map map18 = obj48 instanceof Map ? (Map) obj48 : null;
                                                                    Object obj49 = fields12 != null ? fields12.get(str21) : null;
                                                                    Map map19 = obj49 instanceof Map ? (Map) obj49 : null;
                                                                    String str23 = str4;
                                                                    Object obj50 = map17 != null ? map17.get(str23) : null;
                                                                    String str24 = str21;
                                                                    String str25 = obj50 instanceof String ? (String) obj50 : null;
                                                                    com.aliexpress.android.aeaicart.repo.requestqueue.a aVar6 = new com.aliexpress.android.aeaicart.repo.requestqueue.a();
                                                                    String str26 = str6;
                                                                    Map<String, Object> mapL2 = cartRequestQueueManager.l(str25);
                                                                    if (mapL2.isEmpty()) {
                                                                        aVar6.g(str25);
                                                                        aVar6.h(ju.b.a(map18 != null ? map18.get("selected") : null));
                                                                        aVar6.k((map19 == null || (obj6 = map19.get("current")) == null || (string2 = obj6.toString()) == null) ? null : s.h(string2));
                                                                        aVar6.i(ju.b.a(map18 != null ? map18.get("selected") : null));
                                                                        aVar6.j((map19 == null || (obj5 = map19.get("current")) == null || (string = obj5.toString()) == null) ? null : s.h(string));
                                                                    } else {
                                                                        cartRequestQueueManager.d(aVar6, mapL2);
                                                                    }
                                                                    aVar6.h(zA4);
                                                                    arrayList12.add(aVar6);
                                                                    str4 = str23;
                                                                    it10 = it11;
                                                                    str21 = str24;
                                                                    str6 = str26;
                                                                }
                                                                str19 = str6;
                                                                str18 = str4;
                                                                listB2 = arrayList12;
                                                            } else {
                                                                str19 = str6;
                                                                str18 = str4;
                                                            }
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    str6 = str19;
                                                }
                                                str20 = str3;
                                                str19 = str6;
                                                str18 = str4;
                                            }
                                        }
                                    } else {
                                        str17 = str17;
                                        str18 = str4;
                                        str20 = str3;
                                    }
                                    listB2 = null;
                                    break;
                                case -1273975541:
                                    obj2 = "app_cart_group_title_component_ahe";
                                    obj3 = "cart_group_shop_header_ahe";
                                    obj = obj;
                                    str5 = "cartLineIds";
                                    if (compName.equals("app_cart_product_component_group_ahe")) {
                                        ISurgeon iSurgeon6 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon6, "1654012057")) {
                                            listB2 = (List) iSurgeon6.surgeon$dispatch("1654012057", new Object[]{this, iGalaxyComponent, linkedHashMap});
                                            obj4 = obj40;
                                        } else {
                                            Object obj51 = linkedHashMap.get("asyncParam");
                                            Map map20 = obj51 instanceof Map ? (Map) obj51 : null;
                                            if (map20 != null) {
                                                Object obj52 = map20.get("operationType");
                                                String str27 = obj52 instanceof String ? (String) obj52 : null;
                                                StringBuilder sbA = androidx.appcompat.view.a.a("[collectProductOps] operationType=", str27, ", whitelist=");
                                                Set<String> set = j;
                                                sbA.append(set);
                                                str17 = "app_cart_product_component_group_ahe";
                                                l.a("AICART-CartQueueMgr", sbA.toString(), new Object[0]);
                                                if (str27 != null && str27.length() != 0 && set.contains(str27) && (fields = iGalaxyComponent.getFields()) != null) {
                                                    Object obj53 = fields.get("itemView");
                                                    Map map21 = obj53 instanceof Map ? (Map) obj53 : null;
                                                    Object obj54 = fields.get("checkbox");
                                                    Map map22 = obj54 instanceof Map ? (Map) obj54 : null;
                                                    Object obj55 = fields.get("quantityView");
                                                    Map map23 = obj55 instanceof Map ? (Map) obj55 : null;
                                                    Object obj56 = map21 != null ? map21.get("cartId") : null;
                                                    str15 = "AICART-CartQueueMgr";
                                                    String str28 = obj56 instanceof String ? (String) obj56 : null;
                                                    com.aliexpress.android.aeaicart.repo.requestqueue.a aVar7 = new com.aliexpress.android.aeaicart.repo.requestqueue.a();
                                                    str3 = "itemView";
                                                    str4 = "cartId";
                                                    cartRequestQueueManager = this;
                                                    Map<String, Object> mapL3 = cartRequestQueueManager.l(str28);
                                                    if (mapL3.isEmpty()) {
                                                        aVar7.g(str28);
                                                        aVar7.h(ju.b.a(map22 != null ? map22.get("selected") : null));
                                                        aVar7.k((map23 == null || (obj8 = map23.get("current")) == null || (string4 = obj8.toString()) == null) ? null : s.h(string4));
                                                        JSONObject stashData = iGalaxyComponent.getStashData();
                                                        JSONObject jSONObject = stashData != null ? stashData.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) : null;
                                                        Object obj57 = jSONObject != null ? jSONObject.get("checkbox") : null;
                                                        Map map24 = obj57 instanceof Map ? (Map) obj57 : null;
                                                        Object obj58 = jSONObject != null ? jSONObject.get("quantityView") : null;
                                                        Map map25 = obj58 instanceof Map ? (Map) obj58 : null;
                                                        aVar7.i(ju.b.a(map24 != null ? map24.get("selected") : null));
                                                        aVar7.j((map25 == null || (obj7 = map25.get("current")) == null || (string3 = obj7.toString()) == null) ? null : s.h(string3));
                                                    } else {
                                                        cartRequestQueueManager.d(aVar7, mapL3);
                                                    }
                                                    if (!str27.equals("CHECKBOX")) {
                                                        if (str27.equals("UPDATE_QUANTITY_CHOSEN")) {
                                                            obj4 = obj40;
                                                            aVar7.h(ju.b.a(map22 != null ? map22.get(obj) : null) && ju.b.a(map21 != null ? map21.get(obj4) : null));
                                                            Object obj59 = map20.get("quantityView");
                                                            Map map26 = obj59 instanceof Map ? (Map) obj59 : null;
                                                            aVar7.k((map26 == null || (obj9 = map26.get("current")) == null || (string5 = obj9.toString()) == null) ? null : s.h(string5));
                                                        }
                                                        listB2 = q.b(aVar7);
                                                        str17 = str17;
                                                        str18 = str4;
                                                        str20 = str3;
                                                    } else {
                                                        Object obj60 = map20.get("checkbox");
                                                        Map map27 = obj60 instanceof Map ? (Map) obj60 : null;
                                                        aVar7.h(ju.b.a(map27 != null ? map27.get("selected") : null));
                                                    }
                                                    obj4 = obj40;
                                                    listB2 = q.b(aVar7);
                                                    str17 = str17;
                                                    str18 = str4;
                                                    str20 = str3;
                                                }
                                            } else {
                                                str17 = "app_cart_product_component_group_ahe";
                                            }
                                            str3 = "itemView";
                                            str15 = "AICART-CartQueueMgr";
                                            str4 = "cartId";
                                            obj4 = obj40;
                                            cartRequestQueueManager = this;
                                        }
                                    } else {
                                        str17 = "app_cart_product_component_group_ahe";
                                        str3 = "itemView";
                                        str15 = "AICART-CartQueueMgr";
                                        str4 = "cartId";
                                        obj4 = obj40;
                                        cartRequestQueueManager = this;
                                    }
                                    str17 = str17;
                                    str18 = str4;
                                    str20 = str3;
                                    listB2 = null;
                                    break;
                                case 390907124:
                                    if (compName.equals("app_cart_group_title_component_ahe")) {
                                        iSurgeon = $surgeonFlag;
                                        obj3 = "cart_group_shop_header_ahe";
                                        if (InstrumentAPI.support(iSurgeon, "126767424")) {
                                            obj2 = "app_cart_group_title_component_ahe";
                                            listB2 = (List) iSurgeon.surgeon$dispatch("126767424", new Object[]{this, iGalaxyComponent, aVar5, linkedHashMap});
                                        } else {
                                            obj2 = "app_cart_group_title_component_ahe";
                                            obj10 = linkedHashMap.get("asyncParam");
                                            if (obj10 instanceof Map) {
                                                map = (Map) obj10;
                                            } else {
                                                map = null;
                                            }
                                            if (map != null) {
                                                obj11 = map.get("operationType");
                                                if (obj11 instanceof String) {
                                                    str8 = (String) obj11;
                                                } else {
                                                    str8 = null;
                                                }
                                                l.a("AICART-CartQueueMgr", android.taobao.windvane.embed.a.c("[collectGroupTitleOps] operationType=", str8), new Object[0]);
                                                if (i.a(str8, "CHECKBOX") && (fields2 = iGalaxyComponent.getFields()) != null) {
                                                    obj12 = fields2.get("cartLineIds");
                                                    if (obj12 instanceof List) {
                                                        list = (List) obj12;
                                                    } else {
                                                        list = null;
                                                    }
                                                    if (list != null) {
                                                        arrayList3 = new ArrayList();
                                                        for (Object obj61 : list) {
                                                            if (obj61 instanceof String) {
                                                                arrayList3.add(obj61);
                                                            }
                                                        }
                                                    } else {
                                                        arrayList3 = null;
                                                    }
                                                    if (arrayList3 == null) {
                                                        arrayList3 = EmptyList.INSTANCE;
                                                    }
                                                    if (arrayList3.size() <= 10) {
                                                        obj13 = map.get("checkbox");
                                                        if (obj13 instanceof Map) {
                                                            map2 = (Map) obj13;
                                                        } else {
                                                            map2 = null;
                                                        }
                                                        if (map2 != null) {
                                                            obj14 = map2.get("selected");
                                                        } else {
                                                            obj14 = null;
                                                        }
                                                        zA = ju.b.a(obj14);
                                                        emptyListC = aVar5.c();
                                                        if (emptyListC == null) {
                                                            emptyListC = EmptyList.INSTANCE;
                                                        }
                                                        arrayList4 = new ArrayList();
                                                        for (Object obj62 : (Iterable) emptyListC) {
                                                            if (i.a(((IGalaxyComponent) obj62).getType(), "app_cart_product_component_group_ahe")) {
                                                                arrayList4.add(obj62);
                                                            }
                                                        }
                                                        arrayList5 = new ArrayList();
                                                        it = arrayList3.iterator();
                                                        while (it.hasNext()) {
                                                            str9 = (String) it.next();
                                                            it2 = arrayList4.iterator();
                                                            while (true) {
                                                                if (it2.hasNext()) {
                                                                    next = it2.next();
                                                                    it = it;
                                                                    fields6 = ((IGalaxyComponent) next).getFields();
                                                                    if (fields6 != null) {
                                                                        obj29 = fields6.get("itemView");
                                                                    } else {
                                                                        obj29 = null;
                                                                    }
                                                                    arrayList4 = arrayList4;
                                                                    if (obj29 instanceof Map) {
                                                                        map8 = (Map) obj29;
                                                                    } else {
                                                                        map8 = null;
                                                                    }
                                                                    if (map8 != null) {
                                                                        obj30 = map8.get("cartId");
                                                                    } else {
                                                                        obj30 = null;
                                                                    }
                                                                    if (i.a(obj30, str9)) {
                                                                        arrayList4 = arrayList4;
                                                                        it = it;
                                                                    }
                                                                } else {
                                                                    it = it;
                                                                    arrayList4 = arrayList4;
                                                                    next = null;
                                                                }
                                                            }
                                                            iGalaxyComponent3 = (IGalaxyComponent) next;
                                                            if (iGalaxyComponent3 != null) {
                                                                fields4 = iGalaxyComponent3.getFields();
                                                                if (fields4 != null) {
                                                                    obj25 = fields4.get("checkbox");
                                                                } else {
                                                                    obj25 = null;
                                                                }
                                                                if (obj25 instanceof Map) {
                                                                    map6 = (Map) obj25;
                                                                } else {
                                                                    map6 = null;
                                                                }
                                                                fields5 = iGalaxyComponent3.getFields();
                                                                if (fields5 != null) {
                                                                    obj26 = fields5.get("itemView");
                                                                } else {
                                                                    obj26 = null;
                                                                }
                                                                if (obj26 instanceof Map) {
                                                                    map7 = (Map) obj26;
                                                                } else {
                                                                    map7 = null;
                                                                }
                                                                obj15 = obj;
                                                                if (map6 != null) {
                                                                    obj27 = map6.get(obj15);
                                                                } else {
                                                                    obj27 = null;
                                                                }
                                                                zA2 = ju.b.a(obj27);
                                                                str10 = str16;
                                                                obj16 = obj40;
                                                                if (map7 != null) {
                                                                    obj28 = map7.get(obj16);
                                                                } else {
                                                                    obj28 = null;
                                                                }
                                                                boolean zA5 = ju.b.a(obj28);
                                                                if (zA2 || !zA5) {
                                                                    obj40 = obj16;
                                                                    str16 = str10;
                                                                    obj = obj15;
                                                                }
                                                            } else {
                                                                obj15 = obj;
                                                                str10 = str16;
                                                                obj16 = obj40;
                                                            }
                                                            aVar2 = new com.aliexpress.android.aeaicart.repo.requestqueue.a();
                                                            Object obj63 = obj15;
                                                            mapL = l(str9);
                                                            if (!mapL.isEmpty()) {
                                                                d(aVar2, mapL);
                                                            } else if (iGalaxyComponent3 != null) {
                                                                fields3 = iGalaxyComponent3.getFields();
                                                                if (fields3 != null) {
                                                                    obj17 = fields3.get("itemView");
                                                                } else {
                                                                    obj17 = null;
                                                                }
                                                                if (obj17 instanceof Map) {
                                                                    map3 = (Map) obj17;
                                                                } else {
                                                                    map3 = null;
                                                                }
                                                                if (fields3 != null) {
                                                                    obj18 = fields3.get("checkbox");
                                                                } else {
                                                                    obj18 = null;
                                                                }
                                                                if (obj18 instanceof Map) {
                                                                    map4 = (Map) obj18;
                                                                } else {
                                                                    map4 = null;
                                                                }
                                                                if (fields3 != null) {
                                                                    obj19 = fields3.get("quantityView");
                                                                } else {
                                                                    obj19 = null;
                                                                }
                                                                if (obj19 instanceof Map) {
                                                                    map5 = (Map) obj19;
                                                                } else {
                                                                    map5 = null;
                                                                }
                                                                if (map3 != null) {
                                                                    obj20 = map3.get("cartId");
                                                                } else {
                                                                    obj20 = null;
                                                                }
                                                                if (obj20 instanceof String) {
                                                                    str11 = (String) obj20;
                                                                } else {
                                                                    str11 = null;
                                                                }
                                                                aVar2.g(str11);
                                                                if (map4 != null) {
                                                                    obj21 = map4.get("selected");
                                                                } else {
                                                                    obj21 = null;
                                                                }
                                                                aVar2.h(ju.b.a(obj21));
                                                                if (map5 != null || (obj24 = map5.get("current")) == null || (string7 = obj24.toString()) == null) {
                                                                    numH = null;
                                                                } else {
                                                                    numH = s.h(string7);
                                                                }
                                                                aVar2.k(numH);
                                                                if (map4 != null) {
                                                                    obj22 = map4.get("selected");
                                                                } else {
                                                                    obj22 = null;
                                                                }
                                                                aVar2.i(ju.b.a(obj22));
                                                                if (map5 != null || (obj23 = map5.get("current")) == null || (string6 = obj23.toString()) == null) {
                                                                    numH2 = null;
                                                                } else {
                                                                    numH2 = s.h(string6);
                                                                }
                                                                aVar2.j(numH2);
                                                            } else {
                                                                aVar2.g(str9);
                                                            }
                                                            aVar2.h(zA);
                                                            arrayList5.add(aVar2);
                                                            str16 = str10;
                                                            obj = obj63;
                                                            obj40 = obj16;
                                                        }
                                                        Object obj64 = obj40;
                                                        Object obj65 = obj;
                                                        str5 = str16;
                                                        listB2 = arrayList5;
                                                        obj4 = obj64;
                                                        obj = obj65;
                                                    }
                                                }
                                            }
                                            listB2 = null;
                                        }
                                        cartRequestQueueManager = this;
                                        str5 = "cartLineIds";
                                        obj4 = obj40;
                                    } else {
                                        obj2 = "app_cart_group_title_component_ahe";
                                        obj3 = "cart_group_shop_header_ahe";
                                        str3 = "itemView";
                                        str15 = "AICART-CartQueueMgr";
                                        str4 = "cartId";
                                        obj = obj;
                                        cartRequestQueueManager = this;
                                        str5 = "cartLineIds";
                                        obj4 = obj40;
                                        str17 = "app_cart_product_component_group_ahe";
                                        str17 = str17;
                                        str18 = str4;
                                        str20 = str3;
                                        listB2 = null;
                                    }
                                    break;
                                case 1773384630:
                                    if (compName.equals("cart_group_shop_header_ahe")) {
                                        iSurgeon = $surgeonFlag;
                                        obj3 = "cart_group_shop_header_ahe";
                                        if (InstrumentAPI.support(iSurgeon, "126767424")) {
                                            obj2 = "app_cart_group_title_component_ahe";
                                            listB2 = (List) iSurgeon.surgeon$dispatch("126767424", new Object[]{this, iGalaxyComponent, aVar5, linkedHashMap});
                                        } else {
                                            obj2 = "app_cart_group_title_component_ahe";
                                            obj10 = linkedHashMap.get("asyncParam");
                                            if (obj10 instanceof Map) {
                                                map = (Map) obj10;
                                            } else {
                                                map = null;
                                            }
                                            if (map != null) {
                                                obj11 = map.get("operationType");
                                                if (obj11 instanceof String) {
                                                    str8 = (String) obj11;
                                                } else {
                                                    str8 = null;
                                                }
                                                l.a("AICART-CartQueueMgr", android.taobao.windvane.embed.a.c("[collectGroupTitleOps] operationType=", str8), new Object[0]);
                                                if (i.a(str8, "CHECKBOX")) {
                                                    obj12 = fields2.get("cartLineIds");
                                                    if (obj12 instanceof List) {
                                                        list = (List) obj12;
                                                    } else {
                                                        list = null;
                                                    }
                                                    if (list != null) {
                                                        arrayList3 = new ArrayList();
                                                        while (r2.hasNext()) {
                                                            if (obj61 instanceof String) {
                                                                arrayList3.add(obj61);
                                                            }
                                                        }
                                                    } else {
                                                        arrayList3 = null;
                                                    }
                                                    if (arrayList3 == null) {
                                                        arrayList3 = EmptyList.INSTANCE;
                                                    }
                                                    if (arrayList3.size() <= 10) {
                                                        obj13 = map.get("checkbox");
                                                        if (obj13 instanceof Map) {
                                                            map2 = (Map) obj13;
                                                        } else {
                                                            map2 = null;
                                                        }
                                                        if (map2 != null) {
                                                            obj14 = map2.get("selected");
                                                        } else {
                                                            obj14 = null;
                                                        }
                                                        zA = ju.b.a(obj14);
                                                        emptyListC = aVar5.c();
                                                        if (emptyListC == null) {
                                                            emptyListC = EmptyList.INSTANCE;
                                                        }
                                                        arrayList4 = new ArrayList();
                                                        while (r2.hasNext()) {
                                                            if (i.a(((IGalaxyComponent) obj62).getType(), "app_cart_product_component_group_ahe")) {
                                                                arrayList4.add(obj62);
                                                            }
                                                        }
                                                        arrayList5 = new ArrayList();
                                                        it = arrayList3.iterator();
                                                        while (it.hasNext()) {
                                                            str9 = (String) it.next();
                                                            it2 = arrayList4.iterator();
                                                            while (true) {
                                                                if (it2.hasNext()) {
                                                                    next = it2.next();
                                                                    it = it;
                                                                    fields6 = ((IGalaxyComponent) next).getFields();
                                                                    if (fields6 != null) {
                                                                        obj29 = fields6.get("itemView");
                                                                    } else {
                                                                        obj29 = null;
                                                                    }
                                                                    arrayList4 = arrayList4;
                                                                    if (obj29 instanceof Map) {
                                                                        map8 = (Map) obj29;
                                                                    } else {
                                                                        map8 = null;
                                                                    }
                                                                    if (map8 != null) {
                                                                        obj30 = map8.get("cartId");
                                                                    } else {
                                                                        obj30 = null;
                                                                    }
                                                                    if (i.a(obj30, str9)) {
                                                                        arrayList4 = arrayList4;
                                                                        it = it;
                                                                    }
                                                                } else {
                                                                    it = it;
                                                                    arrayList4 = arrayList4;
                                                                    next = null;
                                                                }
                                                            }
                                                            iGalaxyComponent3 = (IGalaxyComponent) next;
                                                            if (iGalaxyComponent3 != null) {
                                                                fields4 = iGalaxyComponent3.getFields();
                                                                if (fields4 != null) {
                                                                    obj25 = fields4.get("checkbox");
                                                                } else {
                                                                    obj25 = null;
                                                                }
                                                                if (obj25 instanceof Map) {
                                                                    map6 = (Map) obj25;
                                                                } else {
                                                                    map6 = null;
                                                                }
                                                                fields5 = iGalaxyComponent3.getFields();
                                                                if (fields5 != null) {
                                                                    obj26 = fields5.get("itemView");
                                                                } else {
                                                                    obj26 = null;
                                                                }
                                                                if (obj26 instanceof Map) {
                                                                    map7 = (Map) obj26;
                                                                } else {
                                                                    map7 = null;
                                                                }
                                                                obj15 = obj;
                                                                if (map6 != null) {
                                                                    obj27 = map6.get(obj15);
                                                                } else {
                                                                    obj27 = null;
                                                                }
                                                                zA2 = ju.b.a(obj27);
                                                                str10 = str16;
                                                                obj16 = obj40;
                                                                if (map7 != null) {
                                                                    obj28 = map7.get(obj16);
                                                                } else {
                                                                    obj28 = null;
                                                                }
                                                                boolean zA6 = ju.b.a(obj28);
                                                                if (zA2) {
                                                                }
                                                                obj40 = obj16;
                                                                str16 = str10;
                                                                obj = obj15;
                                                            } else {
                                                                obj15 = obj;
                                                                str10 = str16;
                                                                obj16 = obj40;
                                                            }
                                                            aVar2 = new com.aliexpress.android.aeaicart.repo.requestqueue.a();
                                                            Object obj66 = obj15;
                                                            mapL = l(str9);
                                                            if (!mapL.isEmpty()) {
                                                                d(aVar2, mapL);
                                                            } else if (iGalaxyComponent3 != null) {
                                                                fields3 = iGalaxyComponent3.getFields();
                                                                if (fields3 != null) {
                                                                    obj17 = fields3.get("itemView");
                                                                } else {
                                                                    obj17 = null;
                                                                }
                                                                if (obj17 instanceof Map) {
                                                                    map3 = (Map) obj17;
                                                                } else {
                                                                    map3 = null;
                                                                }
                                                                if (fields3 != null) {
                                                                    obj18 = fields3.get("checkbox");
                                                                } else {
                                                                    obj18 = null;
                                                                }
                                                                if (obj18 instanceof Map) {
                                                                    map4 = (Map) obj18;
                                                                } else {
                                                                    map4 = null;
                                                                }
                                                                if (fields3 != null) {
                                                                    obj19 = fields3.get("quantityView");
                                                                } else {
                                                                    obj19 = null;
                                                                }
                                                                if (obj19 instanceof Map) {
                                                                    map5 = (Map) obj19;
                                                                } else {
                                                                    map5 = null;
                                                                }
                                                                if (map3 != null) {
                                                                    obj20 = map3.get("cartId");
                                                                } else {
                                                                    obj20 = null;
                                                                }
                                                                if (obj20 instanceof String) {
                                                                    str11 = (String) obj20;
                                                                } else {
                                                                    str11 = null;
                                                                }
                                                                aVar2.g(str11);
                                                                if (map4 != null) {
                                                                    obj21 = map4.get("selected");
                                                                } else {
                                                                    obj21 = null;
                                                                }
                                                                aVar2.h(ju.b.a(obj21));
                                                                if (map5 != null) {
                                                                    numH = null;
                                                                } else {
                                                                    numH = null;
                                                                }
                                                                aVar2.k(numH);
                                                                if (map4 != null) {
                                                                    obj22 = map4.get("selected");
                                                                } else {
                                                                    obj22 = null;
                                                                }
                                                                aVar2.i(ju.b.a(obj22));
                                                                if (map5 != null) {
                                                                    numH2 = null;
                                                                } else {
                                                                    numH2 = null;
                                                                }
                                                                aVar2.j(numH2);
                                                            } else {
                                                                aVar2.g(str9);
                                                            }
                                                            aVar2.h(zA);
                                                            arrayList5.add(aVar2);
                                                            str16 = str10;
                                                            obj = obj66;
                                                            obj40 = obj16;
                                                        }
                                                        Object obj67 = obj40;
                                                        Object obj68 = obj;
                                                        str5 = str16;
                                                        listB2 = arrayList5;
                                                        obj4 = obj67;
                                                        obj = obj68;
                                                    }
                                                }
                                            }
                                            listB2 = null;
                                        }
                                        cartRequestQueueManager = this;
                                        str5 = "cartLineIds";
                                        obj4 = obj40;
                                    } else {
                                        obj2 = "app_cart_group_title_component_ahe";
                                        obj3 = "cart_group_shop_header_ahe";
                                        str3 = "itemView";
                                        str15 = "AICART-CartQueueMgr";
                                        str4 = "cartId";
                                        obj = obj;
                                        cartRequestQueueManager = this;
                                        str5 = "cartLineIds";
                                        obj4 = obj40;
                                        str17 = "app_cart_product_component_group_ahe";
                                        str17 = str17;
                                        str18 = str4;
                                        str20 = str3;
                                        listB2 = null;
                                    }
                                    break;
                                default:
                                    obj2 = "app_cart_group_title_component_ahe";
                                    obj3 = "cart_group_shop_header_ahe";
                                    str3 = "itemView";
                                    str15 = "AICART-CartQueueMgr";
                                    str4 = "cartId";
                                    obj = obj;
                                    cartRequestQueueManager = this;
                                    str5 = "cartLineIds";
                                    obj4 = obj40;
                                    str17 = "app_cart_product_component_group_ahe";
                                    str17 = str17;
                                    str18 = str4;
                                    str20 = str3;
                                    listB2 = null;
                                    break;
                            }
                            StringBuilder sb2 = new StringBuilder("[async] collectItemOperations result: ");
                            if (listB2 != null) {
                                objValueOf = Integer.valueOf(listB2.size());
                            } else {
                                objValueOf = "null";
                            }
                            sb2.append(objValueOf);
                            str12 = str15;
                            l.a(str12, sb2.toString(), new Object[0]);
                            if (listB2 != null) {
                                arrayList2 = arrayList9;
                                arrayList2.addAll(listB2);
                                z = true;
                            } else {
                                arrayList2 = arrayList9;
                                z = false;
                            }
                            if (z) {
                                iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "-1183041390")) {
                                    list3 = (List) iSurgeon2.surgeon$dispatch("-1183041390", new Object[]{cartRequestQueueManager, aVar5, arrayList2});
                                    str2 = str12;
                                    str = str19;
                                } else {
                                    arrayList6 = new ArrayList();
                                    LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                                    linkedHashSet = new LinkedHashSet();
                                    linkedHashSet2 = new LinkedHashSet();
                                    emptyListC2 = aVar5.c();
                                    if (emptyListC2 == null) {
                                        emptyListC2 = EmptyList.INSTANCE;
                                    }
                                    list2 = (Iterable) emptyListC2;
                                    arrayList7 = new ArrayList();
                                    for (Object obj69 : list2) {
                                        List<IGalaxyComponent> list5 = list2;
                                        String str29 = str12;
                                        if (i.a(((IGalaxyComponent) obj69).getType(), str17)) {
                                            arrayList7.add(obj69);
                                        }
                                        list2 = list5;
                                        str12 = str29;
                                    }
                                    str2 = str12;
                                    List<IGalaxyComponent> list6 = list2;
                                    it3 = arrayList7.iterator();
                                    while (it3.hasNext()) {
                                        fields8 = ((IGalaxyComponent) it3.next()).getFields();
                                        if (fields8 == null) {
                                            obj34 = fields8.get(str20);
                                            ArrayList arrayList13 = arrayList7;
                                            if (obj34 instanceof Map) {
                                                map9 = (Map) obj34;
                                            } else {
                                                map9 = null;
                                            }
                                            if (map9 != null) {
                                                obj35 = map9.get(str18);
                                            } else {
                                                obj35 = null;
                                            }
                                            String str30 = str20;
                                            if (obj35 instanceof String) {
                                                str14 = (String) obj35;
                                            } else {
                                                str14 = null;
                                            }
                                            if (str14 != null) {
                                                obj36 = fields8.get("checkbox");
                                                if (obj36 instanceof Map) {
                                                    map10 = (Map) obj36;
                                                } else {
                                                    map10 = null;
                                                }
                                                if (map10 != null) {
                                                    obj37 = map10.get(obj);
                                                } else {
                                                    obj37 = null;
                                                }
                                                zA3 = ju.b.a(obj37);
                                                boolean zA7 = ju.b.a(map9.get(obj4));
                                                if (zA3 || !zA7) {
                                                    linkedHashSet.add(str14);
                                                } else if (ju.b.a(map10 != null ? map10.get("selected") : null)) {
                                                    linkedHashSet3.add(str14);
                                                }
                                            }
                                            arrayList7 = arrayList13;
                                            str20 = str30;
                                        }
                                    }
                                    ArrayList arrayList14 = arrayList7;
                                    bVar = (b) y.Q(arrayList);
                                    if (bVar != null && (listB3 = bVar.b()) != null) {
                                        for (com.aliexpress.android.aeaicart.repo.requestqueue.a aVar8 : listB3) {
                                            strA2 = aVar8.a();
                                            String str31 = str19;
                                            if (strA2 == null && !t.t(strA2, str31, false)) {
                                                if (aVar8.b()) {
                                                    linkedHashSet3.add(strA2);
                                                } else {
                                                    linkedHashSet3.remove(strA2);
                                                }
                                            }
                                            str19 = str31;
                                        }
                                    }
                                    str = str19;
                                    for (com.aliexpress.android.aeaicart.repo.requestqueue.a aVar9 : arrayList2) {
                                        strA = aVar9.a();
                                        if (strA == null && !t.t(strA, str, false)) {
                                            linkedHashSet2.add(strA);
                                            if (aVar9.b()) {
                                                linkedHashSet3.add(strA);
                                            } else {
                                                linkedHashSet3.remove(strA);
                                            }
                                        }
                                    }
                                    it4 = list6.iterator();
                                    while (it4.hasNext()) {
                                        iGalaxyComponent4 = (IGalaxyComponent) it4.next();
                                        type = iGalaxyComponent4.getType();
                                        if (type == null) {
                                            obj31 = obj2;
                                            if (type.equals(obj31)) {
                                                obj32 = obj3;
                                            } else {
                                                obj32 = obj3;
                                                if (type.equals(obj32)) {
                                                    obj2 = obj31;
                                                    obj3 = obj32;
                                                }
                                            }
                                            fields7 = iGalaxyComponent4.getFields();
                                            str13 = str5;
                                            if (fields7 != null) {
                                                obj33 = fields7.get(str13);
                                            } else {
                                                obj33 = null;
                                            }
                                            if (obj33 instanceof List) {
                                                list4 = (List) obj33;
                                            } else {
                                                list4 = null;
                                            }
                                            if (list4 != null) {
                                                arrayList8 = new ArrayList();
                                                for (Object obj70 : list4) {
                                                    Iterator it12 = it4;
                                                    if (obj70 instanceof String) {
                                                        arrayList8.add(obj70);
                                                    }
                                                    it4 = it12;
                                                }
                                                it5 = it4;
                                            } else {
                                                it5 = it4;
                                                arrayList8 = EmptyList.INSTANCE;
                                            }
                                            setL0 = y.l0(arrayList8);
                                            if (!y.K(setL0, linkedHashSet2).isEmpty()) {
                                                setL0.removeAll(linkedHashSet);
                                                com.aliexpress.android.aeaicart.repo.requestqueue.a aVar10 = new com.aliexpress.android.aeaicart.repo.requestqueue.a();
                                                aVar10.g("selectAll_" + type + '_' + iGalaxyComponent4.getKey());
                                                if (setL0.isEmpty() && linkedHashSet3.containsAll(setL0)) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                aVar10.h(z3);
                                                arrayList6.add(aVar10);
                                            }
                                            obj2 = obj31;
                                            obj3 = obj32;
                                            str5 = str13;
                                            it4 = it5;
                                        }
                                    }
                                    com.aliexpress.android.aeaicart.repo.requestqueue.a aVar11 = new com.aliexpress.android.aeaicart.repo.requestqueue.a();
                                    aVar11.g(str);
                                    if (cartRequestQueueManager.h(aVar5) && linkedHashSet.size() + linkedHashSet3.size() == arrayList14.size()) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    aVar11.h(z2);
                                    arrayList6.add(aVar11);
                                    list3 = arrayList6;
                                }
                                arrayList2.addAll(list3);
                                cartRequestQueueManager.c.addAll(arrayList2);
                            } else {
                                z = z;
                                str2 = str12;
                                str = str19;
                            }
                        }
                    }
                    cartRequestQueueManager = this;
                    StringBuilder sb3 = new StringBuilder("[async] collectItemOperations result: ");
                    if (listB2 != null) {
                        objValueOf = Integer.valueOf(listB2.size());
                    } else {
                        objValueOf = "null";
                    }
                    sb3.append(objValueOf);
                    str12 = str15;
                    l.a(str12, sb3.toString(), new Object[0]);
                    if (listB2 != null) {
                        arrayList2 = arrayList9;
                        arrayList2.addAll(listB2);
                        z = true;
                    } else {
                        arrayList2 = arrayList9;
                        z = false;
                    }
                    if (z) {
                        iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1183041390")) {
                            list3 = (List) iSurgeon2.surgeon$dispatch("-1183041390", new Object[]{cartRequestQueueManager, aVar5, arrayList2});
                            str2 = str12;
                            str = str19;
                        } else {
                            arrayList6 = new ArrayList();
                            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                            linkedHashSet = new LinkedHashSet();
                            linkedHashSet2 = new LinkedHashSet();
                            emptyListC2 = aVar5.c();
                            if (emptyListC2 == null) {
                                emptyListC2 = EmptyList.INSTANCE;
                            }
                            list2 = (Iterable) emptyListC2;
                            arrayList7 = new ArrayList();
                            while (r20.hasNext()) {
                                List<IGalaxyComponent> list7 = list2;
                                String str210 = str12;
                                if (i.a(((IGalaxyComponent) obj69).getType(), str17)) {
                                    arrayList7.add(obj69);
                                }
                                list2 = list7;
                                str12 = str210;
                            }
                            str2 = str12;
                            List<IGalaxyComponent> list8 = list2;
                            it3 = arrayList7.iterator();
                            while (it3.hasNext()) {
                                fields8 = ((IGalaxyComponent) it3.next()).getFields();
                                if (fields8 == null) {
                                    obj34 = fields8.get(str20);
                                    ArrayList arrayList15 = arrayList7;
                                    if (obj34 instanceof Map) {
                                        map9 = (Map) obj34;
                                    } else {
                                        map9 = null;
                                    }
                                    if (map9 != null) {
                                        obj35 = map9.get(str18);
                                    } else {
                                        obj35 = null;
                                    }
                                    String str32 = str20;
                                    if (obj35 instanceof String) {
                                        str14 = (String) obj35;
                                    } else {
                                        str14 = null;
                                    }
                                    if (str14 != null) {
                                        obj36 = fields8.get("checkbox");
                                        if (obj36 instanceof Map) {
                                            map10 = (Map) obj36;
                                        } else {
                                            map10 = null;
                                        }
                                        if (map10 != null) {
                                            obj37 = map10.get(obj);
                                        } else {
                                            obj37 = null;
                                        }
                                        zA3 = ju.b.a(obj37);
                                        boolean zA8 = ju.b.a(map9.get(obj4));
                                        if (zA3) {
                                            linkedHashSet.add(str14);
                                        } else {
                                            linkedHashSet.add(str14);
                                        }
                                    }
                                    arrayList7 = arrayList15;
                                    str20 = str32;
                                }
                            }
                            ArrayList arrayList16 = arrayList7;
                            bVar = (b) y.Q(arrayList);
                            if (bVar != null) {
                                while (r0.hasNext()) {
                                    strA2 = aVar8.a();
                                    String str33 = str19;
                                    if (strA2 == null) {
                                    }
                                    str19 = str33;
                                }
                            }
                            str = str19;
                            while (r0.hasNext()) {
                                strA = aVar9.a();
                                if (strA == null) {
                                }
                            }
                            it4 = list8.iterator();
                            while (it4.hasNext()) {
                                iGalaxyComponent4 = (IGalaxyComponent) it4.next();
                                type = iGalaxyComponent4.getType();
                                if (type == null) {
                                    obj31 = obj2;
                                    if (type.equals(obj31)) {
                                        obj32 = obj3;
                                        if (type.equals(obj32)) {
                                            obj2 = obj31;
                                            obj3 = obj32;
                                        }
                                    } else {
                                        obj32 = obj3;
                                    }
                                    fields7 = iGalaxyComponent4.getFields();
                                    str13 = str5;
                                    if (fields7 != null) {
                                        obj33 = fields7.get(str13);
                                    } else {
                                        obj33 = null;
                                    }
                                    if (obj33 instanceof List) {
                                        list4 = (List) obj33;
                                    } else {
                                        list4 = null;
                                    }
                                    if (list4 != null) {
                                        arrayList8 = new ArrayList();
                                        while (r5.hasNext()) {
                                            Iterator it13 = it4;
                                            if (obj70 instanceof String) {
                                                arrayList8.add(obj70);
                                            }
                                            it4 = it13;
                                        }
                                        it5 = it4;
                                    } else {
                                        it5 = it4;
                                        arrayList8 = EmptyList.INSTANCE;
                                    }
                                    setL0 = y.l0(arrayList8);
                                    if (!y.K(setL0, linkedHashSet2).isEmpty()) {
                                        setL0.removeAll(linkedHashSet);
                                        com.aliexpress.android.aeaicart.repo.requestqueue.a aVar12 = new com.aliexpress.android.aeaicart.repo.requestqueue.a();
                                        aVar12.g("selectAll_" + type + '_' + iGalaxyComponent4.getKey());
                                        if (setL0.isEmpty()) {
                                            z3 = false;
                                        } else {
                                            z3 = false;
                                        }
                                        aVar12.h(z3);
                                        arrayList6.add(aVar12);
                                    }
                                    obj2 = obj31;
                                    obj3 = obj32;
                                    str5 = str13;
                                    it4 = it5;
                                }
                            }
                            com.aliexpress.android.aeaicart.repo.requestqueue.a aVar13 = new com.aliexpress.android.aeaicart.repo.requestqueue.a();
                            aVar13.g(str);
                            if (cartRequestQueueManager.h(aVar5)) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            aVar13.h(z2);
                            arrayList6.add(aVar13);
                            list3 = arrayList6;
                        }
                        arrayList2.addAll(list3);
                        cartRequestQueueManager.c.addAll(arrayList2);
                    } else {
                        z = z;
                        str2 = str12;
                        str = str19;
                    }
                } else {
                    arrayList = arrayList10;
                    cartScene2 = cartScene3;
                    str = "selectAll";
                    linkedHashMap2 = linkedHashMap4;
                    str2 = "AICART-CartQueueMgr";
                    arrayList2 = arrayList9;
                    cartRequestQueueManager = this;
                    z = false;
                }
            }
        }
        long j3 = j2;
        if (z) {
            l.a(str2, "[async] → useGlobalAsync=true, operationData.size=" + arrayList2.size() + ", gapTime=" + j3, new Object[0]);
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "-1359966115")) {
                iSurgeon7.surgeon$dispatch("-1359966115", new Object[]{cartRequestQueueManager, arrayList2});
            } else {
                b bVar2 = (b) y.Q(arrayList);
                if (bVar2 == null || (listB = bVar2.b()) == null) {
                    listB = EmptyList.INSTANCE;
                }
                ArrayList arrayListJ0 = y.j0(listB);
                if (bVar2 == null || (mapE = bVar2.c()) == null) {
                    mapE = i0.e();
                }
                LinkedHashMap linkedHashMapS = i0.s(mapE);
                for (com.aliexpress.android.aeaicart.repo.requestqueue.a aVar14 : arrayList2) {
                    String strA3 = aVar14.a();
                    if (strA3 != null) {
                        com.aliexpress.android.aeaicart.repo.requestqueue.a aVar15 = (com.aliexpress.android.aeaicart.repo.requestqueue.a) linkedHashMapS.get(strA3);
                        if (aVar15 != null) {
                            arrayListJ0.remove(aVar15);
                        }
                        arrayListJ0.add(aVar14);
                        linkedHashMapS.put(strA3, aVar14);
                    }
                }
                if (bVar2 == null || bVar2.d()) {
                    b bVar3 = new b();
                    bVar3.f(y.i0(arrayListJ0));
                    bVar3.g(i0.q(linkedHashMapS));
                    bVar3.h(false);
                    bVar3.e((com.aliexpress.android.aeaicart.repo.requestqueue.a) y.Q(arrayList2));
                    arrayList.add(bVar3);
                } else {
                    bVar2.f(y.i0(arrayListJ0));
                    bVar2.g(i0.q(linkedHashMapS));
                    bVar2.e((com.aliexpress.android.aeaicart.repo.requestqueue.a) y.Q(arrayList2));
                }
            }
            linkedHashMap3 = linkedHashMap2;
            linkedHashMap3.put("needReload", "true");
            ArrayList arrayList17 = new ArrayList();
            Iterator it14 = arrayList2.iterator();
            while (it14.hasNext()) {
                String strA4 = ((com.aliexpress.android.aeaicart.repo.requestqueue.a) it14.next()).a();
                if (strA4 != null) {
                    arrayList17.add(strA4);
                }
            }
            ArrayList arrayList18 = new ArrayList();
            for (Object obj71 : arrayList17) {
                if (!t.t((String) obj71, str, false)) {
                    arrayList18.add(obj71);
                }
            }
            linkedHashMap3.put("affectedCartIds", y.B(arrayList18));
            c cVar = new c();
            cVar.C(CartRequestItemType.GlobalAsync);
            cVar.y(cartScene);
            cVar.r(cartScene2);
            cVar.o(iGalaxyComponent);
            cVar.t(linkedHashMap);
            cVar.B(lVar);
            cVar.q(lVar2);
            cartRequestQueueManager.g = cVar;
            Handler handler = cartRequestQueueManager.h;
            d dVar = cartRequestQueueManager.i;
            handler.removeCallbacks(dVar);
            handler.postDelayed(dVar, j3);
        } else {
            CartScene cartScene4 = cartScene2;
            linkedHashMap3 = linkedHashMap2;
            l.a(str2, "[async] → useGlobalAsync=false, fallback to normal async", new Object[0]);
            if (linkedHashMap.get("nextPage") == null) {
                linkedHashMap3.put("needLoading", "true");
            }
            cartRequestQueueManager.r();
            c cVar2 = new c();
            cVar2.C(CartRequestItemType.Async);
            cVar2.y(cartScene);
            cVar2.r(cartScene4);
            cVar2.o(iGalaxyComponent);
            cVar2.t(linkedHashMap);
            cVar2.B(lVar);
            cVar2.q(lVar2);
            if (i.a(cVar2.j(), CartScene.Island.INSTANCE)) {
                cartRequestQueueManager.g(cVar2);
                return;
            } else {
                cartRequestQueueManager.f.add(cVar2);
                cartRequestQueueManager.p();
            }
        }
        if (pageViewModel$handleAsync$1 != null) {
            pageViewModel$handleAsync$1.invoke(linkedHashMap3);
        }
    }

    public final void f(@NotNull CartScene.Island island, @Nullable IGalaxyComponent iGalaxyComponent, @Nullable LinkedHashMap linkedHashMap, @NotNull AiCartServiceImpl$addToCartForIsland$1$2 aiCartServiceImpl$addToCartForIsland$1$2, @NotNull AiCartServiceImpl$addToCartForIsland$1$3 aiCartServiceImpl$addToCartForIsland$1$3, @NotNull AiCartServiceImpl$addToCartForIsland$1$4 aiCartServiceImpl$addToCartForIsland$1$4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "221485605")) {
            iSurgeon.surgeon$dispatch("221485605", new Object[]{this, island, iGalaxyComponent, linkedHashMap, aiCartServiceImpl$addToCartForIsland$1$2, aiCartServiceImpl$addToCartForIsland$1$3, aiCartServiceImpl$addToCartForIsland$1$4});
            return;
        }
        i.f(island, "scene");
        i.f(aiCartServiceImpl$addToCartForIsland$1$3, "finish");
        c cVar = new c();
        cVar.C(CartRequestItemType.Async);
        cVar.y(island);
        cVar.r(this.a);
        cVar.o(iGalaxyComponent);
        cVar.t(linkedHashMap);
        cVar.A();
        cVar.u(aiCartServiceImpl$addToCartForIsland$1$2);
        cVar.B(aiCartServiceImpl$addToCartForIsland$1$3);
        cVar.q(aiCartServiceImpl$addToCartForIsland$1$4);
        g(cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$11] */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$8] */
    /* JADX WARN: Type inference failed for: r5v23, types: [com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$12] */
    /* JADX WARN: Type inference failed for: r5v24, types: [com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$9] */
    /* JADX WARN: Type inference failed for: r6v9, types: [com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$10] */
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
    public final void g(final c cVar) {
        Object obj;
        String string;
        com.aliexpress.android.aeaicart.repo.repository.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1979341906")) {
            iSurgeon.surgeon$dispatch("-1979341906", new Object[]{this, cVar});
            return;
        }
        StringBuilder sb = new StringBuilder("[asyncWithItem] type=");
        sb.append(cVar.n());
        sb.append(", scene=");
        sb.append(cVar.j());
        sb.append(", comp=");
        IGalaxyComponent iGalaxyComponentA = cVar.a();
        sb.append(iGalaxyComponentA != null ? iGalaxyComponentA.getCompName() : null);
        l.a("AICART-CartQueueMgr", sb.toString(), new Object[0]);
        CartScene cartSceneD = cVar.d();
        Map<String, Object> mapA = (cartSceneD == null || (aVar = this.b) == null) ? null : aVar.a(cartSceneD);
        Object obj2 = mapA != null ? mapA.get("ultronContext") : null;
        t20.a aVar2 = obj2 instanceof t20.a ? (t20.a) obj2 : null;
        if (aVar2 == null) {
            new Handler(Looper.getMainLooper()).post(new com.alibaba.aliexpresshd.home.manager.q(this, cVar, 1));
            return;
        }
        IGalaxyComponent iGalaxyComponentA2 = cVar.a();
        if (iGalaxyComponentA2 == null) {
            Map<String, Object> mapF = cVar.f();
            iGalaxyComponentA2 = i.a(mapF != null ? mapF.get("nextPage") : null, "true") ? i(aVar2) : null;
        }
        JSONObject fields = iGalaxyComponentA2 != null ? iGalaxyComponentA2.getFields() : null;
        Map<String, Object> mapF2 = cVar.f();
        Object obj3 = mapF2 != null ? mapF2.get("asyncParam") : null;
        Map map = obj3 instanceof Map ? (Map) obj3 : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (key instanceof String) {
                    linkedHashMap.put(key, fields != null ? fields.get(key) : null);
                    if (fields != null) {
                        fields.put((String) key, value);
                    }
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("[asyncWithItem] operationType=");
        sb2.append(fields != null ? fields.get("operationType") : null);
        sb2.append(", asyncParam=");
        sb2.append(map);
        l.a("AICART-CartQueueMgr", sb2.toString(), new Object[0]);
        String strA = iGalaxyComponentA2 != null ? aVar2.a(iGalaxyComponentA2) : null;
        StringBuilder sb3 = new StringBuilder("[asyncWithItem] asyncParams=");
        sb3.append(strA != null ? x.c0(SecExceptionCode.SEC_ERROR_DYN_STORE, strA) : null);
        l.a("AICART-CartQueueMgr", sb3.toString(), new Object[0]);
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str = (String) entry2.getKey();
            Object value2 = entry2.getValue();
            if (value2 != null) {
                if (fields != null) {
                    fields.put(str, value2);
                }
            } else if (fields != null) {
                fields.remove(str);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (strA != null) {
            linkedHashMap2.put("params", strA);
        }
        linkedHashMap2.put("feature", ManifestProperty.FetchType.UPDATE);
        linkedHashMap2.put("compress", "true");
        Map<String, Object> mapF3 = cVar.f();
        Object obj4 = mapF3 != null ? mapF3.get("siteType") : null;
        String str2 = obj4 instanceof String ? (String) obj4 : null;
        if (str2 != null) {
            linkedHashMap2.put("siteType", str2);
        }
        Map<String, Object> mapF4 = cVar.f();
        Object obj5 = mapF4 != null ? mapF4.get("nextPage") : null;
        String str3 = obj5 instanceof String ? (String) obj5 : null;
        if (str3 != null) {
            linkedHashMap2.put("nextPage", str3);
        }
        String strG = e.q().g();
        i.e(strG, "getInstance().countryCode");
        linkedHashMap2.put("shipToCountry", strG);
        linkedHashMap2.put("shopcartFrom", "mobile_app_android2");
        Map<String, Object> mapF5 = cVar.f();
        if (mapF5 != null && (obj = mapF5.get("bizParams")) != null && (string = obj.toString()) != null) {
            linkedHashMap2.put("bizParams", string);
        }
        linkedHashMap2.put("lowLevelDevice", DeviceEvaluateManager.a.d() <= 1 ? "false" : "true");
        cVar.z(CartRequestItemStatus.Requesting);
        com.aliexpress.android.aeaicart.repo.repository.a aVar3 = this.b;
        cVar.s(aVar3 != null ? aVar3.h() : null);
        cVar.w(System.currentTimeMillis() / 1000.0d);
        boolean zL = cVar.l();
        iu.c.a aVar4 = iu.c.a;
        if (zL) {
            aVar4.e(linkedHashMap2, new p<JSONObject, Map<String, ? extends Object>, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$8
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj6, Object obj7) {
                    invoke((JSONObject) obj6, (Map<String, ? extends Object>) obj7);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject, @NotNull Map<String, ? extends Object> map2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1878336619")) {
                        iSurgeon2.surgeon$dispatch("-1878336619", new Object[]{this, jSONObject, map2});
                        return;
                    }
                    i.f(jSONObject, "result");
                    i.f(map2, "<anonymous parameter 1>");
                    Object obj6 = jSONObject.get(ManifestProperty.FetchType.CONFIG);
                    Map map3 = obj6 instanceof Map ? (Map) obj6 : null;
                    if ((map3 != null ? map3.get("protocolVersion") : null) != null) {
                        CartRequestQueueManager.c(this.this$0, cVar, jSONObject);
                        return;
                    }
                    kv1.l<Map<String, ? extends Object>, kotlin.l> lVarG = cVar.g();
                    if (lVarG != null) {
                        lVarG.invoke(jSONObject);
                    }
                }
            }, new p<JSONObject, Map<String, ? extends Object>, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$9
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj6, Object obj7) {
                    invoke((JSONObject) obj6, (Map<String, ? extends Object>) obj7);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject, @NotNull Map<String, ? extends Object> map2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1777424652")) {
                        iSurgeon2.surgeon$dispatch("-1777424652", new Object[]{this, jSONObject, map2});
                        return;
                    }
                    i.f(jSONObject, "result");
                    i.f(map2, "<anonymous parameter 1>");
                    kv1.l<Map<String, ? extends Object>, kotlin.l> lVarM = cVar.m();
                    if (lVarM != null) {
                        lVarM.invoke(jSONObject);
                    }
                }
            }, new kv1.l<Exception, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$10
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj6) {
                    invoke((Exception) obj6);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull Exception exc) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1334045563")) {
                        iSurgeon2.surgeon$dispatch("-1334045563", new Object[]{this, exc});
                        return;
                    }
                    i.f(exc, "error");
                    CartRequestQueueManager cartRequestQueueManager = this.this$0;
                    c cVar2 = cVar;
                    Set<String> set = CartRequestQueueManager.j;
                    cartRequestQueueManager.o(cVar2, exc);
                }
            });
        } else {
            aVar4.d(linkedHashMap2, new p<JSONObject, Map<String, ? extends Object>, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$11
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj6, Object obj7) {
                    invoke((JSONObject) obj6, (Map<String, ? extends Object>) obj7);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject, @NotNull Map<String, ? extends Object> map2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-553238379")) {
                        iSurgeon2.surgeon$dispatch("-553238379", new Object[]{this, jSONObject, map2});
                        return;
                    }
                    i.f(jSONObject, "result");
                    i.f(map2, "<anonymous parameter 1>");
                    CartRequestQueueManager.c(this.this$0, cVar, jSONObject);
                }
            }, new kv1.l<Exception, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$12
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj6) {
                    invoke((Exception) obj6);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull Exception exc) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1406432121")) {
                        iSurgeon2.surgeon$dispatch("-1406432121", new Object[]{this, exc});
                        return;
                    }
                    i.f(exc, "error");
                    CartRequestQueueManager cartRequestQueueManager = this.this$0;
                    c cVar2 = cVar;
                    Set<String> set = CartRequestQueueManager.j;
                    cartRequestQueueManager.o(cVar2, exc);
                }
            });
        }
    }

    public final boolean h(t20.a aVar) {
        JSONObject data;
        JSONObject fields;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-163115366")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-163115366", new Object[]{this, aVar})).booleanValue();
        }
        IGalaxyComponent iGalaxyComponentI = i(aVar);
        Boolean bool = null;
        Boolean bool2 = (iGalaxyComponentI == null || (fields = iGalaxyComponentI.getFields()) == null) ? null : fields.getBoolean("hasMore");
        if (!(bool2 == null ? false : bool2.booleanValue())) {
            if (iGalaxyComponentI != null && (data = iGalaxyComponentI.getData()) != null) {
                bool = data.getBoolean("hasMore");
            }
            if (!(bool == null ? false : bool.booleanValue())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0070  */
    public final IGalaxyComponent i(t20.a aVar) {
        IDMComponent extendBlock;
        Collection collectionValues;
        Object next;
        IDMComponent extendBlock2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "82781583")) {
            return (IGalaxyComponent) iSurgeon.surgeon$dispatch("82781583", new Object[]{this, aVar});
        }
        Map mapB = gt.b.b(aVar);
        if (mapB == null || (collectionValues = mapB.values()) == null) {
            extendBlock = null;
        } else {
            Iterator it = collectionValues.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ExtendBlock extendBlock3 = (ExtendBlock) next;
                IDMComponent extendBlock4 = extendBlock3.getExtendBlock();
                i.e(extendBlock4, "it.extendBlock");
                if ("app_cart_pagination_container_page".equals(n20.a.a(extendBlock4))) {
                    break;
                }
                extendBlock2 = extendBlock3.getExtendBlock();
                i.e(extendBlock2, "it.extendBlock");
            } while (!"app_cart_pagination_container".equals(n20.a.a(extendBlock2)));
            ExtendBlock extendBlock5 = (ExtendBlock) next;
            if (extendBlock5 != null) {
                extendBlock = extendBlock5.getExtendBlock();
            } else {
                extendBlock = null;
            }
        }
        if (extendBlock instanceof IGalaxyComponent) {
            return (IGalaxyComponent) extendBlock;
        }
        return null;
    }

    @NotNull
    public final Pair<Boolean, Integer> j(@NotNull String str, @NotNull com.aliexpress.android.aeaicart.repo.requestqueue.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1133374554")) {
            return (Pair) iSurgeon.surgeon$dispatch("-1133374554", new Object[]{this, str, aVar});
        }
        Pair<Boolean, Integer> pair = (Pair) this.d.get(str);
        return pair == null ? new Pair<>(Boolean.valueOf(aVar.d()), aVar.e()) : pair;
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "643969061") ? ((Boolean) iSurgeon.surgeon$dispatch("643969061", new Object[]{this})).booleanValue() : true ^ this.e.isEmpty();
    }

    @NotNull
    public final Map<String, Object> l(@Nullable String str) {
        Map<String, com.aliexpress.android.aeaicart.repo.requestqueue.a> mapC;
        com.aliexpress.android.aeaicart.repo.requestqueue.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1600202028")) {
            return (Map) iSurgeon.surgeon$dispatch("1600202028", new Object[]{this, str});
        }
        if (str == null || str.length() == 0) {
            return i0.e();
        }
        b bVar = (b) y.Q(this.e);
        if (bVar == null || (mapC = bVar.c()) == null || (aVar = mapC.get(str)) == null) {
            return i0.e();
        }
        MapBuilder mapBuilder = new MapBuilder();
        String strA = aVar.a();
        if (strA != null) {
            mapBuilder.put("cartId", strA);
        }
        mapBuilder.put("checked", Boolean.valueOf(aVar.b()));
        Integer numF = aVar.f();
        if (numF != null) {
            mapBuilder.put("quantity", Integer.valueOf(numF.intValue()));
        }
        return mapBuilder.build();
    }

    public final void m(@NotNull CartScene cartScene, @Nullable Map<String, ? extends Object> map, @NotNull kv1.l<? super Map<String, ? extends Object>, kotlin.l> lVar, @NotNull kv1.l<? super Throwable, kotlin.l> lVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1858956054")) {
            iSurgeon.surgeon$dispatch("1858956054", new Object[]{this, cartScene, map, lVar, lVar2});
            return;
        }
        i.f(cartScene, "scene");
        i.f(lVar, "success");
        i.f(lVar2, "failure");
        StringBuilder sb = new StringBuilder("[render] scene=");
        sb.append(cartScene);
        sb.append(", params.keys=");
        sb.append(map != null ? map.keySet() : null);
        l.a("AICART-CartQueueMgr", sb.toString(), new Object[0]);
        r();
        c cVar = new c();
        cVar.C(CartRequestItemType.Render);
        cVar.y(cartScene);
        cVar.r(this.a);
        cVar.t(map);
        cVar.B(lVar);
        cVar.q(lVar2);
        if (i.a(cVar.j(), CartScene.Island.INSTANCE)) {
            n(cVar);
        } else {
            this.f.add(cVar);
            p();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$renderWithItem$4] */
    /* JADX WARN: Type inference failed for: r3v11, types: [com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$renderWithItem$5] */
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
    public final void n(final c cVar) {
        Object obj;
        String string;
        Object obj2;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "451169316")) {
            iSurgeon.surgeon$dispatch("451169316", new Object[]{this, cVar});
            return;
        }
        l.a("AICART-CartQueueMgr", "[renderWithItem] scene=" + cVar.j() + ", finalScene=" + cVar.d(), new Object[0]);
        Map<String, Object> mapF = cVar.f();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj3 = mapF != null ? mapF.get("siteType") : null;
        String str = obj3 instanceof String ? (String) obj3 : null;
        if (str != null) {
            linkedHashMap.put("siteType", str);
        }
        if (mapF != null && (obj2 = mapF.get("firstLoading")) != null && (string2 = obj2.toString()) != null) {
            linkedHashMap.put("firstLoading", string2);
        }
        if (mapF != null && (obj = mapF.get("bizParams")) != null && (string = obj.toString()) != null) {
            linkedHashMap.put("bizParams", string);
        }
        String strG = e.q().g();
        i.e(strG, "getInstance().countryCode");
        linkedHashMap.put("shipToCountry", strG);
        linkedHashMap.put("shopcartFrom", "mobile_app_android2");
        linkedHashMap.put("lowLevelDevice", DeviceEvaluateManager.a.d() > 1 ? "true" : "false");
        cVar.z(CartRequestItemStatus.Requesting);
        com.aliexpress.android.aeaicart.repo.repository.a aVar = this.b;
        cVar.s(aVar != null ? aVar.h() : null);
        cVar.w(System.currentTimeMillis() / 1000.0d);
        iu.c.a.j(linkedHashMap, new p<JSONObject, Map<String, ? extends Object>, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$renderWithItem$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                invoke((JSONObject) obj4, (Map<String, ? extends Object>) obj5);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull JSONObject jSONObject, @NotNull Map<String, ? extends Object> map) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "289696421")) {
                    iSurgeon2.surgeon$dispatch("289696421", new Object[]{this, jSONObject, map});
                    return;
                }
                i.f(jSONObject, "result");
                i.f(map, "<anonymous parameter 1>");
                CartRequestQueueManager.c(this.this$0, cVar, jSONObject);
            }
        }, new kv1.l<Exception, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$renderWithItem$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                invoke((Exception) obj4);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull Exception exc) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2105480073")) {
                    iSurgeon2.surgeon$dispatch("-2105480073", new Object[]{this, exc});
                    return;
                }
                i.f(exc, "error");
                CartRequestQueueManager cartRequestQueueManager = this.this$0;
                c cVar2 = cVar;
                Set<String> set = CartRequestQueueManager.j;
                cartRequestQueueManager.o(cVar2, exc);
            }
        });
    }

    public final void o(c cVar, Exception exc) {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-677463497")) {
            iSurgeon.surgeon$dispatch("-677463497", new Object[]{this, cVar, exc});
            return;
        }
        l.b("AICART-CartQueueMgr", "[requestFailed] type=" + cVar.n() + ", scene=" + cVar.j() + ", error=" + exc.getMessage(), exc, new Object[0]);
        cVar.z(CartRequestItemStatus.Failed);
        cVar.p(exc);
        if (i.a(cVar.j(), CartScene.Island.INSTANCE)) {
            com.aliexpress.android.aeaicart.repo.repository.a aVar = this.b;
            if (aVar != null) {
                aVar.r(cVar);
                return;
            }
            return;
        }
        Object obj = null;
        if (cVar.n() == CartRequestItemType.GlobalAsync) {
            this.e.clear();
            this.c.clear();
            this.d.clear();
            this.h.removeCallbacks(this.i);
            this.g = null;
        }
        ArrayList arrayList = this.f;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            c cVar2 = (c) next;
            if (i.a(cVar2.d(), cVar.d()) && cVar2.k() == CartRequestItemStatus.Standby) {
                break;
            }
        }
        if (next == null) {
            for (Object obj2 : y.X(arrayList)) {
                c cVar3 = (c) obj2;
                if (i.a(cVar3.d(), cVar.d()) && cVar3.k() == CartRequestItemStatus.HoldOn) {
                    obj = obj2;
                    break;
                }
            }
            c cVar4 = (c) obj;
            if (cVar4 != null) {
                cVar4.z(CartRequestItemStatus.Succeed);
                com.aliexpress.android.aeaicart.repo.repository.a aVar2 = this.b;
                if (aVar2 != null) {
                    aVar2.r(cVar4);
                }
            } else {
                com.aliexpress.android.aeaicart.repo.repository.a aVar3 = this.b;
                if (aVar3 != null) {
                    aVar3.r(cVar);
                }
            }
        }
        p();
    }

    public final void p() {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "638913301")) {
            iSurgeon.surgeon$dispatch("638913301", new Object[]{this});
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<c> arrayList2 = this.f;
        for (c cVar : y.X(arrayList2)) {
            if (z) {
                break;
            }
            int i = a.a[cVar.k().ordinal()];
            if (i == 1) {
                arrayList.add(cVar);
            } else if (i != 2) {
                if (i == 3) {
                    arrayList.add(cVar);
                } else if (i != 4) {
                }
                z = true;
            } else {
                arrayList.add(cVar);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(y.X(arrayList));
        CartRequestItemType cartRequestItemTypeN = null;
        for (c cVar2 : arrayList2) {
            if (cartRequestItemTypeN != null) {
                CartRequestItemType cartRequestItemType = CartRequestItemType.GlobalAsync;
                if (cartRequestItemTypeN != cartRequestItemType || cVar2.n() != cartRequestItemType || cVar2.k() != CartRequestItemStatus.Standby) {
                    return;
                } else {
                    g(cVar2);
                }
            } else if (cVar2.k() == CartRequestItemStatus.Requesting) {
                cartRequestItemTypeN = cVar2.n();
            } else if (cVar2.k() == CartRequestItemStatus.Standby) {
                cartRequestItemTypeN = cVar2.n();
                int i2 = a.b[cVar2.n().ordinal()];
                if (i2 == 1) {
                    n(cVar2);
                } else if (i2 == 2) {
                    g(cVar2);
                } else if (i2 == 3) {
                    g(cVar2);
                }
            }
        }
    }

    public final void q(@Nullable com.aliexpress.android.aeaicart.repo.repository.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-569952337")) {
            iSurgeon.surgeon$dispatch("-569952337", new Object[]{this, aVar});
        } else {
            this.b = aVar;
        }
    }

    public final void r() {
        IGalaxyComponent iGalaxyComponent;
        char c;
        ArrayList arrayList;
        List<IGalaxyComponent> listC;
        Object next;
        com.aliexpress.android.aeaicart.repo.repository.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-624521350")) {
            iSurgeon.surgeon$dispatch("-624521350", new Object[]{this});
            return;
        }
        ArrayList arrayList2 = this.e;
        b bVar = (b) y.Q(arrayList2);
        if (bVar == null || bVar.d() || this.g == null) {
            return;
        }
        l.a("AICART-CartQueueMgr", "[submitGlobalAsync] snapshotQueue.size=" + arrayList2.size() + ", operationQueue.size=" + this.c.size(), new Object[0]);
        c cVar = this.g;
        i.c(cVar);
        CartScene cartSceneD = cVar.d();
        Map<String, Object> mapA = (cartSceneD == null || (aVar = this.b) == null) ? null : aVar.a(cartSceneD);
        ArrayList arrayList3 = this.f;
        if (mapA != null) {
            Object obj = mapA.get("ultronContext");
            t20.a aVar2 = obj instanceof t20.a ? (t20.a) obj : null;
            if (aVar2 == null || (listC = aVar2.c()) == null) {
                iGalaxyComponent = null;
            } else {
                Iterator<T> it = listC.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!i.a(((IGalaxyComponent) next).getType(), "cart_global_async_component"));
                iGalaxyComponent = (IGalaxyComponent) next;
            }
            if (iGalaxyComponent != null) {
                JSONObject fields = iGalaxyComponent.getFields();
                if (ju.b.a(fields != null ? fields.get("enableGlobalAsync") : null)) {
                    List<com.aliexpress.android.aeaicart.repo.requestqueue.a> listB = bVar.b();
                    if (listB != null) {
                        ArrayList<com.aliexpress.android.aeaicart.repo.requestqueue.a> arrayList4 = new ArrayList();
                        for (Object obj2 : listB) {
                            String strA = ((com.aliexpress.android.aeaicart.repo.requestqueue.a) obj2).a();
                            if (strA == null || !t.t(strA, "selectAll", false)) {
                                arrayList4.add(obj2);
                            }
                        }
                        arrayList = new ArrayList(kotlin.collections.s.m(arrayList4));
                        for (com.aliexpress.android.aeaicart.repo.requestqueue.a aVar3 : arrayList4) {
                            arrayList.add(i0.i(new Pair[]{new Pair("cartId", aVar3.a()), new Pair("checked", Boolean.valueOf(aVar3.b())), new Pair("quantity", aVar3.f()), new Pair("deleted", Boolean.valueOf(aVar3.c()))}));
                        }
                        c = 0;
                    } else {
                        c = 0;
                        arrayList = EmptyList.INSTANCE;
                    }
                    Pair pair = new Pair("operationType", "GLOBAL_ASYNC");
                    Pair pair2 = new Pair("asyncLineVOList", arrayList);
                    Pair[] pairArr = new Pair[2];
                    pairArr[c] = pair;
                    pairArr[1] = pair2;
                    Map mapI = i0.i(pairArr);
                    Map<String, Object> mapF = cVar.f();
                    if (mapF == null) {
                        mapF = i0.e();
                    }
                    LinkedHashMap linkedHashMapS = i0.s(mapF);
                    linkedHashMapS.put("asyncParam", mapI);
                    bVar.h(true);
                    c cVar2 = new c();
                    cVar2.C(CartRequestItemType.GlobalAsync);
                    cVar2.y(cVar.j());
                    cVar2.r(cVar.d());
                    cVar2.o(iGalaxyComponent);
                    cVar2.t(linkedHashMapS);
                    cVar2.B(cVar.m());
                    cVar2.q(cVar.c());
                    cVar2.v(bVar);
                    arrayList3.add(cVar2);
                    this.g = null;
                    p();
                }
            }
        }
        c cVar3 = this.g;
        if (cVar3 != null) {
            c cVar4 = new c();
            cVar4.C(CartRequestItemType.GlobalAsync);
            cVar4.y(cVar3.j());
            cVar4.r(cVar3.d());
            cVar4.B(cVar3.m());
            cVar4.q(cVar3.c());
            cVar4.v(bVar);
            arrayList3.add(cVar4);
            this.g = null;
            o(cVar4, new Exception("CART-ASYNC-ERROR-NO-CONTEXT"));
        }
    }
}
