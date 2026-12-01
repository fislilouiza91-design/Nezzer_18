package com.taobao.android.abilitykit.mega;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import com.alibaba.ability.a;
import com.alibaba.fastjson.JSONObject;
import com.facebook.AuthenticationTokenClaims;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityExecutingResult;
import com.taobao.android.abilitykit.AKAbilityFinishedErrorResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p7.b;
import r7.c;
import r7.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\"\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0082\b¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/taobao/android/abilitykit/mega/MegaWrapper;", "Lcom/taobao/android/abilitykit/AKBaseAbility;", "Lcom/taobao/android/abilitykit/AKAbilityRuntimeContext;", "Lcom/alibaba/ability/a;", "megability", "", "megaName", "megaApi", "<init>", "(Lcom/alibaba/ability/a;Ljava/lang/String;Ljava/lang/String;)V", "code", "msg", "Lcom/alibaba/fastjson/JSONObject;", "toErrData", "(Ljava/lang/String;Ljava/lang/String;)Lcom/alibaba/fastjson/JSONObject;", "Lcom/taobao/android/abilitykit/AKBaseAbilityData;", "abilityData", "akCtx", "Lcom/taobao/android/abilitykit/AKIAbilityCallback;", "callback", "Lcom/taobao/android/abilitykit/AKAbilityExecuteResult;", "onExecuteWithData", "(Lcom/taobao/android/abilitykit/AKBaseAbilityData;Lcom/taobao/android/abilitykit/AKAbilityRuntimeContext;Lcom/taobao/android/abilitykit/AKIAbilityCallback;)Lcom/taobao/android/abilitykit/AKAbilityExecuteResult;", "Lcom/alibaba/ability/a;", "Ljava/lang/String;", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
public final class MegaWrapper extends AKBaseAbility<AKAbilityRuntimeContext> {
    private final String megaApi;
    private final String megaName;
    private final a megability;

    public MegaWrapper(@Nullable a aVar, @Nullable String str, @NotNull String str2) {
        i.g(str2, "megaApi");
        this.megability = aVar;
        this.megaName = str;
        this.megaApi = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject toErrData(String code, String msg) {
        JSONObject jSONObject = new JSONObject(2);
        jSONObject.put("code", code);
        jSONObject.put("msg", msg);
        return jSONObject;
    }

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    @NotNull
    public AKAbilityExecuteResult<?> onExecuteWithData(@Nullable AKBaseAbilityData abilityData, @NotNull AKAbilityRuntimeContext akCtx, @NotNull final AKIAbilityCallback callback) {
        JSONObject jSONObjectE;
        r7.a aVar;
        q7.a megaAdapter;
        i.g(akCtx, "akCtx");
        i.g(callback, "callback");
        AKAbilityEngine abilityEngine = akCtx.getAbilityEngine();
        i.b(abilityEngine, "akCtx.abilityEngine");
        b megaEnv = abilityEngine.getMegaEnv();
        Context context = akCtx.getContext();
        if (context != null) {
            megaEnv.a = new WeakReference(context);
        }
        p7.a aVar2 = new p7.a(megaEnv);
        aVar2.c = akCtx;
        AKUIAbilityRuntimeContext aKUIAbilityRuntimeContext = (AKUIAbilityRuntimeContext) (!(akCtx instanceof AKUIAbilityRuntimeContext) ? null : akCtx);
        View view = aKUIAbilityRuntimeContext != null ? aKUIAbilityRuntimeContext.getView() : null;
        if (view != null) {
            aVar2.b = new WeakReference(view);
        }
        if (abilityData == null || (jSONObjectE = abilityData.getParams()) == null) {
            jSONObjectE = i0.e();
        }
        o7.b bVar = new o7.b() { // from class: com.taobao.android.abilitykit.mega.MegaWrapper$onExecuteWithData$megaCallback$1
            public void onCallback(@NotNull d result) {
                i.g(result, "result");
                AKIAbilityCallback aKIAbilityCallback = callback;
                Map map = result.b;
                aKIAbilityCallback.callback(result.c, new AKAbilityFinishedResult(map != null ? new JSONObject(map) : null));
            }

            public void onErrorCallback(@NotNull r7.a ret) {
                i.g(ret, "ret");
                AKIAbilityCallback aKIAbilityCallback = callback;
                JSONObject jSONObject = new JSONObject(2);
                jSONObject.put("code", ret.b);
                jSONObject.put("msg", ret.c);
                aKIAbilityCallback.callback(AKBaseAbility.CALLBACK_FAILURE, new AKAbilityFinishedErrorResult(jSONObject));
            }

            public void ongoingCallback(@NotNull c result) {
                i.g(result, "result");
                AKIAbilityCallback aKIAbilityCallback = callback;
                Map map = result.b;
                aKIAbilityCallback.callback(result.c, new AKAbilityExecuteResult(map != null ? new JSONObject(map) : null));
            }
        };
        if (this.megaName != null) {
            AKAbilityEngine abilityEngine2 = akCtx.getAbilityEngine();
            if (abilityEngine2 != null && (megaAdapter = abilityEngine2.getMegaAdapter()) != null) {
                String str = this.megaName;
                String str2 = this.megaApi;
                i.g(str, AuthenticationTokenClaims.JSON_KEY_NAME);
                i.g(str2, "api");
                if (aVar2.a == null) {
                    aVar2.a = megaAdapter.a;
                }
                Thread threadCurrentThread = Thread.currentThread();
                Looper mainLooper = Looper.getMainLooper();
                i.b(mainLooper, "Looper.getMainLooper()");
                if (threadCurrentThread != mainLooper.getThread()) {
                    throw new RuntimeException("Please use asyncCall in NonMain thread");
                }
                i.o("middlewareHub");
                throw null;
            }
            aVar = new r7.a("400", "NoEngine", 4);
        } else {
            a aVar3 = this.megability;
            if (aVar3 == null || (aVar = aVar3.execute(this.megaApi, aVar2, jSONObjectE, new o7.a(bVar))) == null) {
                aVar = new r7.a("400", "NoMegability", 4);
            }
        }
        Map mapA = aVar.a();
        JSONObject jSONObject = mapA != null ? new JSONObject(mapA) : null;
        if (aVar instanceof d) {
            return new AKAbilityFinishedResult(jSONObject);
        }
        if (!(aVar instanceof r7.a)) {
            return new AKAbilityExecutingResult(jSONObject);
        }
        r7.a aVar4 = aVar;
        JSONObject jSONObject2 = new JSONObject(2);
        jSONObject2.put("code", aVar4.b);
        jSONObject2.put("msg", aVar4.c);
        return new AKAbilityErrorResult(new AKAbilityError(10000, jSONObject2.toJSONString()));
    }
}
