package com.aliexpress.adc.prefetch.html;

import android.net.Uri;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.m0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.aliexpress.adc.prefetch.html.SnapShotUpdateHelper$processSnapshotUpdateResult$1$1", f = "SnapShotUpdateHelper.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSnapShotUpdateHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapShotUpdateHelper.kt\ncom/aliexpress/adc/prefetch/html/SnapShotUpdateHelper$processSnapshotUpdateResult$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,196:1\n1855#2,2:197\n*S KotlinDebug\n*F\n+ 1 SnapShotUpdateHelper.kt\ncom/aliexpress/adc/prefetch/html/SnapShotUpdateHelper$processSnapshotUpdateResult$1$1\n*L\n68#1:197,2\n*E\n"})
public final class SnapShotUpdateHelper$processSnapshotUpdateResult$1$1 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ Map<String, Uri> $corePageUriMap;
    final /* synthetic */ JSONObject $fccKeyList;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SnapShotUpdateHelper$processSnapshotUpdateResult$1$1(JSONObject jSONObject, Map<String, ? extends Uri> map, kotlin.coroutines.e<? super SnapShotUpdateHelper$processSnapshotUpdateResult$1$1> eVar) {
        super(2, eVar);
        this.$fccKeyList = jSONObject;
        this.$corePageUriMap = map;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1053658981") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("1053658981", new Object[]{this, obj, eVar}) : new SnapShotUpdateHelper$processSnapshotUpdateResult$1$1(this.$fccKeyList, this.$corePageUriMap, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Map<String, Uri> map;
        JSONObject jSONObject;
        Iterator it;
        Uri uri;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1646503903")) {
            return iSurgeon.surgeon$dispatch("-1646503903", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.g.b(obj);
            Set setKeySet = this.$fccKeyList.keySet();
            kotlin.jvm.internal.i.e(setKeySet, "fccKeyList.keys");
            JSONObject jSONObject2 = this.$fccKeyList;
            map = this.$corePageUriMap;
            jSONObject = jSONObject2;
            it = setKeySet.iterator();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.L$2;
            map = (Map) this.L$1;
            jSONObject = (JSONObject) this.L$0;
            kotlin.g.b(obj);
        }
        while (it.hasNext()) {
            String str = (String) it.next();
            JSONObject jSONObject3 = jSONObject.getJSONObject(str);
            Boolean bool = jSONObject3.getBoolean("needUpdate");
            String string = jSONObject3.getString("key");
            com.aliexpress.adc.utils.d.e("checkUpdateSnapshot, pageId = " + str + ", needUpdate = " + bool + ", fccKey = " + string);
            kotlin.jvm.internal.i.e(bool, "needUpdate");
            if (bool.booleanValue() && (uri = map.get(str)) != null) {
                j.a.i(uri, string);
                int iE = com.aliexpress.adc.config.e.d.e(0, "cdn_snapshot_download_delay_time");
                com.aliexpress.adc.utils.d.e("checkUpdateSnapshot, delayTime = " + iE);
                if (iE > 0) {
                    this.L$0 = jSONObject;
                    this.L$1 = map;
                    this.L$2 = it;
                    this.label = 1;
                    if (m0.a(iE, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    continue;
                }
            }
        }
        return kotlin.l.a;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1618996624") ? iSurgeon.surgeon$dispatch("-1618996624", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
