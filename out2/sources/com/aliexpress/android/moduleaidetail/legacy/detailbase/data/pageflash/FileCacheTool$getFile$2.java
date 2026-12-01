package com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import kotlin.Metadata;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lcom/alibaba/fastjson/JSONObject;", "<anonymous>", "(Lkotlinx/coroutines/e0;)Lcom/alibaba/fastjson/JSONObject;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.FileCacheTool$getFile$2", f = "FileCacheTool.kt", i = {0}, l = {105}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
public final class FileCacheTool$getFile$2 extends SuspendLambda implements p<e0, e<? super JSONObject>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $dir;
    final /* synthetic */ String $fileName;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileCacheTool$getFile$2(Context context, String str, String str2, e<? super FileCacheTool$getFile$2> eVar) {
        super(2, eVar);
        this.$context = context;
        this.$dir = str;
        this.$fileName = str2;
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-74384259") ? (e) iSurgeon.surgeon$dispatch("-74384259", new Object[]{this, obj, eVar}) : new FileCacheTool$getFile$2(this.$context, this.$dir, this.$fileName, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        kotlinx.coroutines.sync.a aVar;
        Context context;
        String str;
        String str2;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1914738185")) {
            return iSurgeon.surgeon$dispatch("1914738185", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                g.b(obj);
                aVar = a.b;
                context = this.$context;
                String str3 = this.$dir;
                String str4 = this.$fileName;
                this.L$0 = aVar;
                this.L$1 = context;
                this.L$2 = str3;
                this.L$3 = str4;
                this.label = 1;
                if (aVar.a(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                str = str3;
                str2 = str4;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) this.L$3;
                str = (String) this.L$2;
                context = (Context) this.L$1;
                aVar = (kotlinx.coroutines.sync.a) this.L$0;
                g.b(obj);
            }
            try {
                File file = new File(new File(context.getCacheDir(), str), str2);
                if (file.exists()) {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
                    Object object = objectInputStream.readObject();
                    jSONObject = object instanceof JSONObject ? (JSONObject) object : null;
                    objectInputStream.close();
                    fileInputStream.close();
                } else {
                    jSONObject = null;
                }
                return jSONObject;
            } finally {
                aVar.b((Object) null);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super JSONObject> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "963931736") ? iSurgeon.surgeon$dispatch("963931736", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
