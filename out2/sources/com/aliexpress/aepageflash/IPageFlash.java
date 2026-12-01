package com.aliexpress.aepageflash;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.cache.f;
import com.aliexpress.aepageflash.model.CustomLocalPageFlashProcessor;
import com.aliexpress.aepageflash.model.LocalNetData;
import com.aliexpress.aepageflash.model.LocalWebData;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.task.task.BusinessResult;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u00002\u00020\u0001:\u0001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ)\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001a\u001a\u0004\u0018\u00010\u00012\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001d\u001a\u0004\u0018\u00010\u00012\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\"\u0010#J\u001b\u0010%\u001a\u0004\u0018\u00010\u00042\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b%\u0010&J+\u0010)\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001f\"\b\b\u0000\u0010(*\u00020'2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b)\u0010*J!\u0010,\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010+\"\b\b\u0000\u0010(*\u00020'H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\u001fH\u0016¢\u0006\u0004\b/\u0010!J\u0011\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u0002032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b4\u00105J!\u00108\u001a\u0002032\u0006\u00107\u001a\u0002062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b8\u00109J-\u0010>\u001a\u0002032\b\u0010:\u001a\u0004\u0018\u00010\n2\b\u0010;\u001a\u0004\u0018\u00010\u00042\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b>\u0010?J-\u0010B\u001a\u0002032\b\u0010:\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bB\u0010CJ\u0011\u0010D\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bD\u0010\u0006J\u0019\u0010E\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\bE\u0010!J\u000f\u0010F\u001a\u00020\u0007H\u0016¢\u0006\u0004\bF\u0010\tJ\u000f\u0010G\u001a\u00020\u0007H\u0016¢\u0006\u0004\bG\u0010\tJ\u0015\u0010J\u001a\u00020\u00072\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020HH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\bN\u0010!J\u000f\u0010O\u001a\u00020\u0007H\u0016¢\u0006\u0004\bO\u0010\tJ\u001b\u0010Q\u001a\u0004\u0018\u00010\u00012\b\u0010P\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\bQ\u0010RJ\u001d\u0010V\u001a\u0004\u0018\u00010U2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010SH\u0016¢\u0006\u0004\bV\u0010WJ?\u0010Z\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e2\b\u0010X\u001a\u0004\u0018\u00010\n2\u0016\u0010Y\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\\\u0010\tR$\u0010]\u001a\u0004\u0018\u00010U8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010b¨\u0006d"}, d2 = {"Lcom/aliexpress/aepageflash/IPageFlash;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", InitSecurityBridge.BLANK_STRING, "getBizCode", "()Ljava/lang/String;", InitSecurityBridge.BLANK_STRING, "enableFlash", "()Z", "Lcom/alibaba/fastjson/JSONObject;", "params", "enableBatchPreload", "(Lcom/alibaba/fastjson/JSONObject;)Z", InitSecurityBridge.BLANK_STRING, "parseParams", "(Ljava/lang/Object;)Ljava/util/Map;", "Ljs/c;", "requestInfo", "interceptRequest", "(Ljs/c;Ljava/lang/Object;)Z", "getRequestInfo", "()Ljs/c;", "Lcom/aliexpress/aepageflash/cache/a;", "getCacheConfig", "()Lcom/aliexpress/aepageflash/cache/a;", "preLoadData", "(Ljava/util/Map;)Ljava/lang/Object;", DialogData.ActionBtn.ACTION_URL, "preLoadByRouter", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Object;", InitSecurityBridge.BLANK_STRING, "excludeParamsForGenerateCacheKey", "()Ljava/util/List;", "additionalParamsForGenerateCacheKey", "()Ljava/util/Map;", AHEWrapperView.DATA, "getLocalDataKey", "(Ljava/lang/Object;)Ljava/lang/String;", "Lcom/taobao/android/ultron/common/model/IDMComponent;", "T", "processLocalData", "(Ljava/lang/Object;)Ljava/util/List;", "Lcom/aliexpress/aepageflash/model/CustomLocalPageFlashProcessor;", "getCustomLocalDataProcessor", "()Lcom/aliexpress/aepageflash/model/CustomLocalPageFlashProcessor;", "Lcom/aliexpress/service/eventcenter/EventType;", "events4clearCache", InitSecurityBridge.BLANK_STRING, "getExactMinus", "()Ljava/lang/Integer;", "Lkotlin/l;", "onStartRequest", "(Ljava/lang/Object;)V", "Lcom/aliexpress/service/task/task/BusinessResult;", "res", "onReceiveResponse", "(Lcom/aliexpress/service/task/task/BusinessResult;Ljava/lang/Object;)V", "oriData", "traceId", "Lcom/aliexpress/aepageflash/model/LocalNetData;", "localNetData", "saveNeededLocalDataFromNet", "(Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;Lcom/aliexpress/aepageflash/model/LocalNetData;)V", "Lcom/aliexpress/aepageflash/model/LocalWebData;", "localWebData", "saveNeededLocalDataFromWeb", "(Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;Lcom/aliexpress/aepageflash/model/LocalWebData;)V", "getSourceCacheNetApi", "getSourceCacheNetApis", "enableFlashDataFromNet", "enableFlashDataFromWeb", "Lcom/aliexpress/aepageflash/IPageFlash$ShareCacheLevel;", "targetLevel", "enableShareCache", "(Lcom/aliexpress/aepageflash/IPageFlash$ShareCacheLevel;)Z", "getShareCacheLevel", "()Lcom/aliexpress/aepageflash/IPageFlash$ShareCacheLevel;", "getShareCacheBizCode", "enableConvertData", "originData", "convertData", "(Ljava/lang/Object;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "Lcom/aliexpress/aepageflash/cache/f;", "getLruDiskCacheWrapper", "(Landroid/content/Context;)Lcom/aliexpress/aepageflash/cache/f;", "chunkData", "requestParams", "parseBatchChunkData", "(Lcom/alibaba/fastjson/JSONObject;Ljava/util/Map;)Ljava/util/Map;", "enableBatchPreLoadThreadOpt", "diskCacheWrapper", "Lcom/aliexpress/aepageflash/cache/f;", "getDiskCacheWrapper", "()Lcom/aliexpress/aepageflash/cache/f;", "setDiskCacheWrapper", "(Lcom/aliexpress/aepageflash/cache/f;)V", "ShareCacheLevel", "ae_page_flash_release"}, k = 1, mv = {1, 4, 1})
public abstract class IPageFlash {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private volatile f diskCacheWrapper;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/aepageflash/IPageFlash$ShareCacheLevel;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "NONE", "MEMORY", "DISK", "ALL", "ae_page_flash_release"}, k = 1, mv = {1, 4, 1})
    public enum ShareCacheLevel {
        NONE,
        MEMORY,
        DISK,
        ALL
    }

    public static /* synthetic */ f getLruDiskCacheWrapper$default(IPageFlash iPageFlash, Context context, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLruDiskCacheWrapper");
        }
        if ((i & 1) != 0) {
            context = null;
        }
        return iPageFlash.getLruDiskCacheWrapper(context);
    }

    @Nullable
    public Map<String, String> additionalParamsForGenerateCacheKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "755725989")) {
            return (Map) iSurgeon.surgeon$dispatch("755725989", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public Object convertData(@Nullable Object originData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1081357557")) {
            return iSurgeon.surgeon$dispatch("1081357557", new Object[]{this, originData});
        }
        return null;
    }

    public boolean enableBatchPreLoadThreadOpt() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018353077")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2018353077", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public boolean enableBatchPreload(@NotNull JSONObject params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1246031206")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1246031206", new Object[]{this, params})).booleanValue();
        }
        i.f(params, "params");
        return true;
    }

    public boolean enableConvertData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2122583064")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2122583064", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public abstract boolean enableFlash();

    public boolean enableFlashDataFromNet() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1117252012")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1117252012", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public boolean enableFlashDataFromWeb() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-860125891")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-860125891", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean enableShareCache(@NotNull ShareCacheLevel targetLevel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "443963945")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("443963945", new Object[]{this, targetLevel})).booleanValue();
        }
        i.f(targetLevel, "targetLevel");
        try {
            ShareCacheLevel shareCacheLevel = getShareCacheLevel();
            return shareCacheLevel == ShareCacheLevel.ALL || shareCacheLevel == targetLevel;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    @Nullable
    public List<EventType> events4clearCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1373148263")) {
            return (List) iSurgeon.surgeon$dispatch("-1373148263", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public List<String> excludeParamsForGenerateCacheKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1406986314")) {
            return (List) iSurgeon.surgeon$dispatch("-1406986314", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public abstract String getBizCode();

    @NotNull
    public com.aliexpress.aepageflash.cache.a getCacheConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "945708081") ? (com.aliexpress.aepageflash.cache.a) iSurgeon.surgeon$dispatch("945708081", new Object[]{this}) : new com.aliexpress.aepageflash.cache.a(null, null, 15);
    }

    @Nullable
    public <T extends IDMComponent> CustomLocalPageFlashProcessor<T> getCustomLocalDataProcessor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1201134809")) {
            return (CustomLocalPageFlashProcessor) iSurgeon.surgeon$dispatch("-1201134809", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final f getDiskCacheWrapper() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "621568283") ? (f) iSurgeon.surgeon$dispatch("621568283", new Object[]{this}) : this.diskCacheWrapper;
    }

    @Nullable
    public Integer getExactMinus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879078786")) {
            return (Integer) iSurgeon.surgeon$dispatch("-879078786", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public String getLocalDataKey(@Nullable Object data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "638785414")) {
            return (String) iSurgeon.surgeon$dispatch("638785414", new Object[]{this, data});
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v5, types: [android.content.Context, java.lang.Object] */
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
    @Nullable
    public f getLruDiskCacheWrapper(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1790299204")) {
            return (f) iSurgeon.surgeon$dispatch("1790299204", new Object[]{this, context});
        }
        if (this.diskCacheWrapper == null) {
            synchronized (this) {
                try {
                    if (this.diskCacheWrapper == null) {
                        f.a aVar = f.d;
                        ?? r6 = context != null ? context : com.aidc.immortal.a.a;
                        i.e((Object) r6, "(context ?: ApplicationContext.getContext())");
                        this.diskCacheWrapper = aVar.a(new File(r6.getCacheDir(), "page_flash_lru_cache" + getBizCode()), getCacheConfig().c());
                    }
                    l lVar = l.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.diskCacheWrapper;
    }

    @Nullable
    public js.c getRequestInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1748345780")) {
            return (js.c) iSurgeon.surgeon$dispatch("1748345780", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public List<String> getShareCacheBizCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1137456158")) {
            return (List) iSurgeon.surgeon$dispatch("-1137456158", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public ShareCacheLevel getShareCacheLevel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1957309604") ? (ShareCacheLevel) iSurgeon.surgeon$dispatch("-1957309604", new Object[]{this}) : ShareCacheLevel.NONE;
    }

    @Nullable
    public String getSourceCacheNetApi() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1506547966")) {
            return (String) iSurgeon.surgeon$dispatch("-1506547966", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public List<String> getSourceCacheNetApis() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "246435790")) {
            return (List) iSurgeon.surgeon$dispatch("246435790", new Object[]{this});
        }
        return null;
    }

    public boolean interceptRequest(@Nullable js.c requestInfo, @Nullable Object params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1824049954")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1824049954", new Object[]{this, requestInfo, params})).booleanValue();
        }
        return false;
    }

    public void onReceiveResponse(@NotNull BusinessResult res, @Nullable Object params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1490518242")) {
            iSurgeon.surgeon$dispatch("-1490518242", new Object[]{this, res, params});
        } else {
            i.f(res, "res");
        }
    }

    public void onStartRequest(@Nullable Object params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1917621244")) {
            iSurgeon.surgeon$dispatch("1917621244", new Object[]{this, params});
        }
    }

    @Nullable
    public Map<String, Object> parseBatchChunkData(@Nullable JSONObject chunkData, @Nullable Map<String, String> requestParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1769883832")) {
            return (Map) iSurgeon.surgeon$dispatch("1769883832", new Object[]{this, chunkData, requestParams});
        }
        return null;
    }

    @Nullable
    public abstract Map<String, String> parseParams(@Nullable Object params);

    @Nullable
    public final Object preLoadByRouter(@Nullable Map<String, String> params, @NotNull String url) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "174114872")) {
            return iSurgeon.surgeon$dispatch("174114872", new Object[]{this, params, url});
        }
        i.f(url, DialogData.ActionBtn.ACTION_URL);
        return null;
    }

    @Nullable
    public final Object preLoadData(@Nullable Map<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1446687912")) {
            return iSurgeon.surgeon$dispatch("-1446687912", new Object[]{this, params});
        }
        return null;
    }

    @Nullable
    public <T extends IDMComponent> List<T> processLocalData(@Nullable Object data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1931223109")) {
            return (List) iSurgeon.surgeon$dispatch("1931223109", new Object[]{this, data});
        }
        return null;
    }

    public void saveNeededLocalDataFromNet(@Nullable JSONObject oriData, @Nullable String traceId, @Nullable LocalNetData localNetData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-564229696")) {
            iSurgeon.surgeon$dispatch("-564229696", new Object[]{this, oriData, traceId, localNetData});
        }
    }

    public void saveNeededLocalDataFromWeb(@Nullable JSONObject oriData, @Nullable String url, @Nullable LocalWebData localWebData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2061301550")) {
            iSurgeon.surgeon$dispatch("-2061301550", new Object[]{this, oriData, url, localWebData});
        }
    }

    public final void setDiskCacheWrapper(@Nullable f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-744162621")) {
            iSurgeon.surgeon$dispatch("-744162621", new Object[]{this, fVar});
        } else {
            this.diskCacheWrapper = fVar;
        }
    }
}
