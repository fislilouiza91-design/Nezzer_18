package sv;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.aehome.widget.aheevent.getcoupon.CouponCodeMsgMergeResult;
import com.aliexpress.android.aehome.widget.aheevent.getcoupon.PublicCodeResult;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.BatchCollectionConfig;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.PublicCodeSendByStrategyApiConfig;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.framework.base.h;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.x;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @Nullable
    public final WeakReference<f> b;

    @NotNull
    public final HashMap<String, String> c;

    @NotNull
    public final AHERuntimeContext d;

    @NotNull
    public final CouponCodeMsgMergeResult e;

    @NotNull
    public final String[] f;

    @Nullable
    public final String g;
    public boolean h;
    public boolean i;

    @NotNull
    public final String j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull String str, @Nullable WeakReference<f> weakReference, @NotNull HashMap<String, String> map, @NotNull AHERuntimeContext aHERuntimeContext, @NotNull CouponCodeMsgMergeResult couponCodeMsgMergeResult, @NotNull String[] strArr, @Nullable String str2) {
        super((cb0.b) null);
        i.f(str, "bizExtension");
        i.f(map, "params");
        i.f(aHERuntimeContext, "runtimeContext");
        i.f(couponCodeMsgMergeResult, "couponCodeResult");
        this.a = str;
        this.b = weakReference;
        this.c = map;
        this.d = aHERuntimeContext;
        this.e = couponCodeMsgMergeResult;
        this.f = strArr;
        this.g = str2;
        this.j = "showCollected";
    }

    public static void a(b bVar, BusinessResult businessResult) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "782086591")) {
            iSurgeon.surgeon$dispatch("782086591", new Object[]{bVar, businessResult});
            return;
        }
        i.f(bVar, "this$0");
        if (businessResult != null) {
            try {
                bVar.handleResult(businessResult);
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                bVar.h = false;
                ke.i.u("PopGetCouponException", i0.k(new Pair[]{new Pair("msg", th2.getMessage())}));
            }
        }
    }

    public final void getResult() {
        f fVar;
        f fVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1555501002")) {
            iSurgeon.surgeon$dispatch("1555501002", new Object[]{this});
            return;
        }
        String str = this.a;
        boolean zC = x.c(str);
        WeakReference<f> weakReference = this.b;
        if (zC) {
            if (weakReference == null || (fVar2 = weakReference.get()) == null) {
                return;
            }
            fVar2.onNetRequestCompleted();
            return;
        }
        if (this.h) {
            return;
        }
        if (weakReference != null && (fVar = weakReference.get()) != null) {
            fVar.onNetRequestStarted();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1972022976")) {
            iSurgeon2.surgeon$dispatch("1972022976", new Object[]{this, str});
            return;
        }
        this.h = true;
        b61.b bVar = new b61.b() { // from class: sv.a
            public final void onBusinessResult(BusinessResult businessResult) {
                b.a(this.a, businessResult);
            }
        };
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1662560045")) {
            iSurgeon3.surgeon$dispatch("-1662560045", new Object[]{this, str, bVar});
            return;
        }
        i.f(str, "bizExtension");
        String[] strArr = this.f;
        g gVar = new g(strArr[0], strArr[1], strArr[2], strArr[3]);
        gVar.a = null;
        gVar.putRequest("bizExtension", str);
        String str2 = this.g;
        if (str2 != null && str2.length() != 0) {
            gVar.b(str2);
        }
        hc.f fVar3 = new hc.f(Arrays.equals(strArr, c.a) ? BatchCollectionConfig.ID_PUBLIC_CODE_SEND_FACADE : PublicCodeSendByStrategyApiConfig.ID_PUBLIC_CODE_SEND_FACADE);
        fVar3.l(((h) this).taskManager).k(gVar).g(bVar);
        execute(fVar3.f());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void handleResult(@NotNull BusinessResult businessResult) {
        JSONArray jSONArray;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "610556435")) {
            iSurgeon.surgeon$dispatch("610556435", new Object[]{this, businessResult});
            return;
        }
        i.f(businessResult, "result");
        boolean zIsSuccessful = businessResult.isSuccessful();
        d dVar = d.a;
        if (zIsSuccessful) {
            Object data = businessResult.getData();
            if (data instanceof PublicCodeResult) {
                PublicCodeResult publicCodeResult = (PublicCodeResult) data;
                if (publicCodeResult.resultFlag) {
                    this.i = true;
                    if (x40.c.a.i("isEnableHomeCouponEvent", true)) {
                        b.b.b("myae_coupon_event", 2, EventCenter.b());
                    }
                } else {
                    String str = publicCodeResult.resultCode;
                    Pair pair = new Pair("resultCode", str != null ? str.toString() : null);
                    String str2 = publicCodeResult.resultMSG;
                    dVar.a(i0.g(new Pair[]{pair, new Pair("resultMsg", str2 != null ? str2.toString() : null)}));
                }
            }
        } else {
            Pair pair2 = new Pair("resultCode", String.valueOf(businessResult.mResultCode));
            String resultMsg = businessResult.getResultMsg();
            dVar.a(i0.g(new Pair[]{pair2, new Pair("resultMsg", resultMsg != null ? resultMsg.toString() : null)}));
        }
        this.h = false;
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-2013426001");
        CouponCodeMsgMergeResult couponCodeMsgMergeResult = this.e;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-2013426001", new Object[]{this, couponCodeMsgMergeResult});
        } else if (this.i) {
            ToastUtil.b(com.aidc.immortal.a.a, 1, couponCodeMsgMergeResult.mergedSuccessMsg);
        } else {
            ToastUtil.b(com.aidc.immortal.a.a, 1, couponCodeMsgMergeResult.mergedErrorMsg);
        }
        if (this.i) {
            AHERuntimeContext aHERuntimeContext = this.d;
            JSONObject jSONObjectT = aHERuntimeContext.t();
            i.e(jSONObjectT, "runtimeContext.data");
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1840771081")) {
                iSurgeon3.surgeon$dispatch("-1840771081", new Object[]{this, jSONObjectT, aHERuntimeContext});
                return;
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-972305580")) {
                iSurgeon4.surgeon$dispatch("-972305580", new Object[]{this, jSONObjectT});
            } else {
                JSONObject jSONObject3 = jSONObjectT.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                if (jSONObject3 != null && (jSONArray = jSONObject3.getJSONArray("couponList")) != null) {
                    boolean zEquals = Arrays.equals(this.f, c.a);
                    String str3 = this.c.get("index");
                    int iIntValue = (str3 == null || (numH = s.h(str3)) == null) ? 0 : numH.intValue();
                    int size = jSONArray.size();
                    for (int i = 0; i < size; i++) {
                        if ((zEquals || i == iIntValue) && (jSONObject = jSONArray.getJSONObject(i)) != null && (jSONObject2 = jSONObject.getJSONObject("campaignViewAction")) != null) {
                            jSONObject2.put("buttonAction", this.j);
                        }
                    }
                }
            }
            jSONObjectT.remove("width");
            jSONObjectT.remove("height");
            jSONObjectT.put("aheNeedRefresh", "true");
            if (aHERuntimeContext.v() == null || aHERuntimeContext.v().e() == null) {
                return;
            }
            aHERuntimeContext.v().e().Z(aHERuntimeContext.T(), new JSONObject(jSONObjectT));
        }
    }

    public final void onBusinessResultImpl(@Nullable BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "952747050")) {
            iSurgeon.surgeon$dispatch("952747050", new Object[]{this, businessResult});
        }
    }
}
