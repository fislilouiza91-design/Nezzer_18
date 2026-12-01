package com.taobao.android.abilitykit.ability;

import android.view.View;
import com.alibaba.ability.a;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityEngineConfig;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityExecutingResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.utils.AbilityUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p7.c;
import r7.b;
import r7.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0002`\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/taobao/android/abilitykit/ability/AkHubAbility;", "Lcom/alibaba/ability/a;", "<init>", "()V", "", "api", "Lp7/c;", "context", "", "", "Lcom/alibaba/ability/AbilityData;", "params", "Lo7/a;", "callback", "Lr7/b;", "execute", "(Ljava/lang/String;Lp7/c;Ljava/util/Map;Lo7/a;)Lr7/b;", "Lcom/taobao/android/abilitykit/AKAbilityEngine;", "akEngine", "Lcom/taobao/android/abilitykit/AKAbilityEngine;", "Companion", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
public final class AkHubAbility implements a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private AKAbilityEngine akEngine;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/taobao/android/abilitykit/ability/AkHubAbility$Companion;", "", "<init>", "()V", "Lp7/c;", "megaCtx", "Lcom/taobao/android/abilitykit/AKUIAbilityRuntimeContext;", "toAkCtx", "(Lp7/c;)Lcom/taobao/android/abilitykit/AKUIAbilityRuntimeContext;", "Lcom/taobao/android/abilitykit/AKAbilityExecuteResult;", "akRet", "", "type", "Lr7/b;", "toMegaResult", "(Lcom/taobao/android/abilitykit/AKAbilityExecuteResult;Ljava/lang/String;)Lr7/b;", "Lo7/a;", "callback", "Lcom/taobao/android/abilitykit/AKIAbilityCallback;", "genMega2AkCallback", "(Lo7/a;)Lcom/taobao/android/abilitykit/AKIAbilityCallback;", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public static /* bridge */ /* synthetic */ b toMegaResult$default(Companion companion, AKAbilityExecuteResult aKAbilityExecuteResult, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            return companion.toMegaResult(aKAbilityExecuteResult, str);
        }

        @JvmStatic
        @NotNull
        public final AKIAbilityCallback genMega2AkCallback(@NotNull final o7.a callback) {
            i.g(callback, "callback");
            return new AKIAbilityCallback() { // from class: com.taobao.android.abilitykit.ability.AkHubAbility$Companion$genMega2AkCallback$1
                @Override // com.taobao.android.abilitykit.AKIAbilityCallback
                public final void callback(String str, AKAbilityExecuteResult<Object> aKAbilityExecuteResult) {
                    r7.a megaResult = AkHubAbility.INSTANCE.toMegaResult(aKAbilityExecuteResult, str);
                    if (megaResult instanceof r7.a) {
                        o7.a aVar = callback;
                        r7.a aVar2 = megaResult;
                        aVar.getClass();
                        i.g(aVar2, "result");
                        aVar.a.onErrorCallback(aVar2);
                        return;
                    }
                    if (megaResult instanceof d) {
                        o7.a aVar3 = callback;
                        d dVar = (d) megaResult;
                        aVar3.getClass();
                        i.g(dVar, "result");
                        aVar3.a.onCallback(dVar);
                    }
                }
            };
        }

        @JvmStatic
        @NotNull
        public final AKUIAbilityRuntimeContext toAkCtx(@NotNull c megaCtx) {
            i.g(megaCtx, "megaCtx");
            p7.a aVar = (p7.a) megaCtx;
            AKAbilityRuntimeContext aKAbilityRuntimeContext = aVar.c;
            if (!(aKAbilityRuntimeContext instanceof AKUIAbilityRuntimeContext)) {
                aKAbilityRuntimeContext = null;
            }
            AKUIAbilityRuntimeContext aKUIAbilityRuntimeContext = (AKUIAbilityRuntimeContext) aKAbilityRuntimeContext;
            if (aKUIAbilityRuntimeContext != null) {
                return aKUIAbilityRuntimeContext;
            }
            AKUIAbilityRuntimeContext aKUIAbilityRuntimeContext2 = new AKUIAbilityRuntimeContext();
            aKUIAbilityRuntimeContext2.setContext(aVar.a().a());
            WeakReference weakReference = aVar.b;
            aKUIAbilityRuntimeContext2.setView(weakReference != null ? (View) weakReference.get() : null);
            aVar.c = aKUIAbilityRuntimeContext2;
            return aKUIAbilityRuntimeContext2;
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final b toMegaResult(@Nullable AKAbilityExecuteResult<?> aKAbilityExecuteResult) {
            return toMegaResult$default(this, aKAbilityExecuteResult, null, 2, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final b toMegaResult(@Nullable AKAbilityExecuteResult<?> akRet, @Nullable String type) {
            if (!(akRet instanceof AKAbilityErrorResult)) {
                if (akRet instanceof AKAbilityExecutingResult) {
                    return new r7.c(2, ((AKAbilityExecutingResult) akRet).getResult());
                }
                if (akRet instanceof AKAbilityFinishedResult) {
                    return type == null ? new d(2, ((AKAbilityFinishedResult) akRet).getResult()) : new d(((AKAbilityFinishedResult) akRet).getResult(), type);
                }
                return new r7.c(3, (Map) null);
            }
            AKAbilityErrorResult aKAbilityErrorResult = (AKAbilityErrorResult) akRet;
            AKAbilityError result = aKAbilityErrorResult.getResult();
            i.b(result, "akRet.result");
            String strValueOf = String.valueOf(result.getErrorId());
            AKAbilityError result2 = aKAbilityErrorResult.getResult();
            i.b(result2, "akRet.result");
            String errorMsg = result2.getErrorMsg();
            i.b(errorMsg, "akRet.result.errorMsg");
            return new r7.a(strValueOf, errorMsg, 4);
        }
    }

    @JvmStatic
    @NotNull
    public static final AKIAbilityCallback genMega2AkCallback(@NotNull o7.a aVar) {
        i.g(aVar, "callback");
        return INSTANCE.genMega2AkCallback(aVar);
    }

    @JvmStatic
    @NotNull
    public static final AKUIAbilityRuntimeContext toAkCtx(@NotNull c cVar) {
        i.g(cVar, "megaCtx");
        return INSTANCE.toAkCtx(cVar);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final b toMegaResult(@Nullable AKAbilityExecuteResult<?> aKAbilityExecuteResult) {
        return Companion.toMegaResult$default(INSTANCE, aKAbilityExecuteResult, null, 2, null);
    }

    @NotNull
    public b execute(@NotNull String api, @NotNull c context, @NotNull Map<String, ? extends Object> params, @NotNull o7.a callback) {
        i.g(api, "api");
        i.g(context, "context");
        i.g(params, "params");
        i.g(callback, "callback");
        if (this.akEngine == null) {
            this.akEngine = new AKAbilityEngine(((p7.a) context).a(), (AKAbilityEngineConfig) null);
        }
        Companion companion = INSTANCE;
        JSONObject jSONObject = new JSONObject(params);
        AKUIAbilityRuntimeContext akCtx = companion.toAkCtx(context);
        akCtx.setAbilityEngine(this.akEngine);
        return Companion.toMegaResult$default(companion, AbilityUtils.exeAbility$default(api, jSONObject, akCtx, companion.genMega2AkCallback(callback), false, 16, null), null, 2, null);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final b toMegaResult(@Nullable AKAbilityExecuteResult<?> aKAbilityExecuteResult, @Nullable String str) {
        return INSTANCE.toMegaResult(aKAbilityExecuteResult, str);
    }
}
