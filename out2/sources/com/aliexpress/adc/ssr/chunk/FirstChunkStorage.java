package com.aliexpress.adc.ssr.chunk;

import android.text.TextUtils;
import com.ahe.android.hybridengine.q;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.l;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class FirstChunkStorage {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a c = new a();

    @NotNull
    public static final wr.b d = wr.d.a.a("ssrFirstChunk");

    @Nullable
    public final String a;

    @NotNull
    public final kotlin.e b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1219766392")) {
                iSurgeon.surgeon$dispatch("-1219766392", new Object[]{this});
                return;
            }
            try {
                l.b bVar = new l.b();
                bVar.f("readFromCache");
                FirstChunkStorage.d.read("temp");
                bVar.d();
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public FirstChunkStorage(@NotNull final String str, @Nullable String str2) {
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        this.a = str2;
        this.b = kotlin.f.b(new kv1.a<String>() { // from class: com.aliexpress.adc.ssr.chunk.FirstChunkStorage$storageKey$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final String invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1691452794")) {
                    return (String) iSurgeon.surgeon$dispatch("-1691452794", new Object[]{this});
                }
                String str3 = this.this$0.a;
                return (str3 == null || str3.length() <= 0) ? FirstChunkStorage.a(this.this$0, str) : this.this$0.a;
            }
        });
    }

    public static final String a(FirstChunkStorage firstChunkStorage, String str) {
        firstChunkStorage.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1591462823") ? (String) iSurgeon.surgeon$dispatch("-1591462823", new Object[]{firstChunkStorage, str}) : com.aliexpress.adc.ssr.chunk.a.a.a(str);
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2000942928") ? (String) iSurgeon.surgeon$dispatch("2000942928", new Object[]{this}) : (String) this.b.getValue();
    }

    @Nullable
    public final ChunkCacheItem c() {
        String str = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "599229654")) {
            return (ChunkCacheItem) iSurgeon.surgeon$dispatch("599229654", new Object[]{this});
        }
        l.b bVar = new l.b();
        bVar.f("readFromCache");
        String str2 = d.read(b());
        if (str2 == null) {
            return null;
        }
        bVar.g("readFromCache");
        try {
            JSONObject object = JSON.parseObject(str2);
            ChunkCacheItem chunkCacheItem = new ChunkCacheItem(InitSecurityBridge.BLANK_STRING);
            String string = object.getString(DialogData.ActionBtn.ACTION_URL);
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            chunkCacheItem.setUrl(string);
            String string2 = object.getString("content");
            if (string2 == null) {
                string2 = InitSecurityBridge.BLANK_STRING;
            }
            chunkCacheItem.setContent(string2);
            String string3 = object.getString("version");
            if (string3 == null) {
                string3 = InitSecurityBridge.BLANK_STRING;
            }
            chunkCacheItem.setVersion(string3);
            String string4 = object.getString("cacheKey");
            if (string4 != null) {
                str = string4;
            }
            chunkCacheItem.setCacheKey(str);
            chunkCacheItem.setExpiredTime(object.getLongValue("expiredTime"));
            bVar.g("parseObject");
            bVar.d();
            return chunkCacheItem;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            bVar.d();
            return null;
        }
    }

    public final boolean d(@NotNull ChunkCacheItem chunkCacheItem) {
        l.a aVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "184638293")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("184638293", new Object[]{this, chunkCacheItem})).booleanValue();
        }
        kotlin.jvm.internal.i.f(chunkCacheItem, "item");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!(InstrumentAPI.support(iSurgeon2, "156593620") ? ((Boolean) iSurgeon2.surgeon$dispatch("156593620", new Object[]{this, chunkCacheItem})).booleanValue() : !TextUtils.isEmpty(chunkCacheItem.getContent()))) {
            l.a aVarA2 = q.a("write");
            if (aVarA2 != null && (aVarA = aVarA2.a(Boolean.FALSE, "checkValid")) != null) {
                aVarA.d();
            }
            return false;
        }
        if ("no-cache".equals(chunkCacheItem.getCacheKey())) {
            chunkCacheItem.setContent(InitSecurityBridge.BLANK_STRING);
        }
        d.a.d(b(), chunkCacheItem.getCacheKey());
        i.a.c(b(), chunkCacheItem.getVersion());
        String strB = b();
        String jSONString = JSON.toJSONString(chunkCacheItem);
        kotlin.jvm.internal.i.e(jSONString, "toJSONString(item)");
        return d.a(strB, jSONString);
    }

    public final void e(@NotNull ChunkCacheItem chunkCacheItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "806686978")) {
            ((Boolean) iSurgeon.surgeon$dispatch("806686978", new Object[]{this, chunkCacheItem})).getClass();
            return;
        }
        d.a.d(b(), chunkCacheItem.getCacheKey());
        String strB = b();
        String jSONString = JSON.toJSONString(chunkCacheItem);
        kotlin.jvm.internal.i.e(jSONString, "toJSONString(item)");
        d.a(strB, jSONString);
    }
}
