package com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.l;
import kotlinx.coroutines.e0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.FileCacheTool$saveFile$1", f = "FileCacheTool.kt", i = {0}, l = {105}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$4"})
public final class FileCacheTool$saveFile$1 extends SuspendLambda implements p<e0, e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $dir;
    final /* synthetic */ String $fileName;
    final /* synthetic */ JSONObject $item;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileCacheTool$saveFile$1(Context context, String str, String str2, JSONObject jSONObject, e<? super FileCacheTool$saveFile$1> eVar) {
        super(2, eVar);
        this.$context = context;
        this.$dir = str;
        this.$fileName = str2;
        this.$item = jSONObject;
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2045653485") ? (e) iSurgeon.surgeon$dispatch("2045653485", new Object[]{this, obj, eVar}) : new FileCacheTool$saveFile$1(this.$context, this.$dir, this.$fileName, this.$item, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Context context;
        String str;
        String str2;
        JSONObject jSONObject;
        kotlinx.coroutines.sync.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1715068569")) {
            return iSurgeon.surgeon$dispatch("1715068569", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                g.b(obj);
                context = this.$context;
                str = this.$dir;
                str2 = this.$fileName;
                JSONObject jSONObject2 = this.$item;
                kotlinx.coroutines.sync.a aVar2 = a.b;
                this.L$0 = context;
                this.L$1 = str;
                this.L$2 = str2;
                this.L$3 = jSONObject2;
                this.L$4 = aVar2;
                this.label = 1;
                if (aVar2.a(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                jSONObject = jSONObject2;
                aVar = aVar2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (kotlinx.coroutines.sync.a) this.L$4;
                jSONObject = (JSONObject) this.L$3;
                str2 = (String) this.L$2;
                str = (String) this.L$1;
                context = (Context) this.L$0;
                g.b(obj);
            }
            try {
                File file = new File(context.getCacheDir(), str);
                if (!file.exists()) {
                    file.mkdir();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(new File(file, str2));
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
                objectOutputStream.writeObject(jSONObject);
                objectOutputStream.close();
                fileOutputStream.close();
                l lVar = l.a;
                aVar.b((Object) null);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                aVar.b((Object) null);
                throw th;
            }
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1514275560") ? iSurgeon.surgeon$dispatch("1514275560", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
