package com.taobao.android.abilitykit.mega;

import android.content.Context;
import android.view.View;
import com.alibaba.ability.a;
import com.alibaba.fastjson.JSONObject;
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
import com.taobao.android.abilitykit.AKIBuilderAbility;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import n7.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r7.c;
import r7.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0010B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/taobao/android/abilitykit/mega/Mega2AKBuilder;", "", "DATA", "Lcom/taobao/android/abilitykit/AKIBuilderAbility;", "Ln7/b;", "megaBuilder", "", "megaApi", "<init>", "(Ln7/b;Ljava/lang/String;)V", "data", "Lcom/taobao/android/abilitykit/AKBaseAbility;", "build", "(Ljava/lang/Object;)Lcom/taobao/android/abilitykit/AKBaseAbility;", "Ln7/b;", "Ljava/lang/String;", "AKAbilityWrapper", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
public final class Mega2AKBuilder<DATA> implements AKIBuilderAbility<DATA> {
    private final String megaApi;
    private final b megaBuilder;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0082\b¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/taobao/android/abilitykit/mega/Mega2AKBuilder$AKAbilityWrapper;", "Lcom/taobao/android/abilitykit/AKBaseAbility;", "Lcom/taobao/android/abilitykit/AKAbilityRuntimeContext;", "Lcom/alibaba/ability/a;", "megability", "", "megaApi", "<init>", "(Lcom/alibaba/ability/a;Ljava/lang/String;)V", "code", "msg", "Lcom/alibaba/fastjson/JSONObject;", "toErrData", "(Ljava/lang/String;Ljava/lang/String;)Lcom/alibaba/fastjson/JSONObject;", "Lcom/taobao/android/abilitykit/AKBaseAbilityData;", "abilityData", "akContext", "Lcom/taobao/android/abilitykit/AKIAbilityCallback;", "callback", "Lcom/taobao/android/abilitykit/AKAbilityExecuteResult;", "onExecuteWithData", "(Lcom/taobao/android/abilitykit/AKBaseAbilityData;Lcom/taobao/android/abilitykit/AKAbilityRuntimeContext;Lcom/taobao/android/abilitykit/AKIAbilityCallback;)Lcom/taobao/android/abilitykit/AKAbilityExecuteResult;", "Lcom/alibaba/ability/a;", "Ljava/lang/String;", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
    public static final class AKAbilityWrapper extends AKBaseAbility<AKAbilityRuntimeContext> {
        private final String megaApi;
        private final a megability;

        public AKAbilityWrapper(@NotNull a aVar, @NotNull String str) {
            i.g(aVar, "megability");
            i.g(str, "megaApi");
            this.megability = aVar;
            this.megaApi = str;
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
        public AKAbilityExecuteResult<?> onExecuteWithData(@Nullable AKBaseAbilityData abilityData, @NotNull AKAbilityRuntimeContext akContext, @NotNull final AKIAbilityCallback callback) {
            JSONObject jSONObjectE;
            Map mapA;
            i.g(akContext, "akContext");
            i.g(callback, "callback");
            AKAbilityEngine abilityEngine = akContext.getAbilityEngine();
            i.b(abilityEngine, "akContext.abilityEngine");
            p7.b megaEnv = abilityEngine.getMegaEnv();
            Context context = akContext.getContext();
            if (context != null) {
                megaEnv.a = new WeakReference(context);
            }
            a aVar = this.megability;
            String str = this.megaApi;
            p7.a aVar2 = new p7.a(megaEnv);
            aVar2.c = akContext;
            JSONObject jSONObject = null;
            if (!(akContext instanceof AKUIAbilityRuntimeContext)) {
                akContext = null;
            }
            AKUIAbilityRuntimeContext aKUIAbilityRuntimeContext = (AKUIAbilityRuntimeContext) akContext;
            View view = aKUIAbilityRuntimeContext != null ? aKUIAbilityRuntimeContext.getView() : null;
            if (view != null) {
                aVar2.b = new WeakReference(view);
            }
            if (abilityData == null || (jSONObjectE = abilityData.getParams()) == null) {
                jSONObjectE = i0.e();
            }
            r7.a aVarExecute = aVar.execute(str, aVar2, jSONObjectE, new o7.a(new o7.b() { // from class: com.taobao.android.abilitykit.mega.Mega2AKBuilder$AKAbilityWrapper$onExecuteWithData$ret$2
                public void onCallback(@NotNull d result) {
                    i.g(result, "result");
                    AKIAbilityCallback aKIAbilityCallback = callback;
                    Map map = result.b;
                    aKIAbilityCallback.callback(result.c, new AKAbilityFinishedResult(map != null ? new JSONObject(map) : null));
                }

                public void onErrorCallback(@NotNull r7.a ret) {
                    i.g(ret, "ret");
                    AKIAbilityCallback aKIAbilityCallback = callback;
                    JSONObject jSONObject2 = new JSONObject(2);
                    jSONObject2.put("code", ret.b);
                    jSONObject2.put("msg", ret.c);
                    aKIAbilityCallback.callback(AKBaseAbility.CALLBACK_FAILURE, new AKAbilityFinishedErrorResult(jSONObject2));
                }

                public void ongoingCallback(@NotNull c result) {
                    i.g(result, "result");
                    AKIAbilityCallback aKIAbilityCallback = callback;
                    Map map = result.b;
                    aKIAbilityCallback.callback(result.c, new AKAbilityExecuteResult(map != null ? new JSONObject(map) : null));
                }
            }));
            if (aVarExecute != null && (mapA = aVarExecute.a()) != null) {
                jSONObject = new JSONObject(mapA);
            }
            if (aVarExecute instanceof d) {
                return new AKAbilityFinishedResult(jSONObject);
            }
            if (!(aVarExecute instanceof r7.a)) {
                return new AKAbilityExecutingResult(jSONObject);
            }
            r7.a aVar3 = aVarExecute;
            String str2 = aVar3.b;
            JSONObject jSONObject2 = new JSONObject(2);
            jSONObject2.put("code", str2);
            jSONObject2.put("msg", aVar3.c);
            return new AKAbilityErrorResult(new AKAbilityError(10000, jSONObject2.toJSONString()));
        }
    }

    public Mega2AKBuilder(@NotNull b bVar, @NotNull String str) {
        i.g(bVar, "megaBuilder");
        i.g(str, "megaApi");
        this.megaBuilder = bVar;
        this.megaApi = str;
    }

    @Override // com.taobao.android.abilitykit.AKIBuilderAbility
    @Nullable
    public AKBaseAbility<?> build(@Nullable DATA data) {
        a aVar;
        n7.a aVar2 = this.megaBuilder;
        aVar2.getClass();
        try {
            aVar = (a) aVar2.a.newInstance();
        } catch (Throwable unused) {
            aVar = null;
        }
        if (aVar != null) {
            return new AKAbilityWrapper(aVar, this.megaApi);
        }
        return null;
    }
}
