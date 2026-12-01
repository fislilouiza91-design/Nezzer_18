package com.aliexpress.aepageflash;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0086@¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {InitSecurityBridge.BLANK_STRING, "key", PhotoPickerActivity.BIZ_CODE, "Lkotlin/coroutines/e;", "Lcom/aliexpress/aepageflash/cache/CacheItem;", "continuation", InitSecurityBridge.BLANK_STRING, "getCacheByMemoryAndDisk", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/e;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(c = "com.aliexpress.aepageflash.PageFlashCenter", f = "PageFlashCenter.kt", i = {}, l = {995, SecExceptionCode.SEC_ERROR_ATLAS_ENC_DATA_FILE_MISMATCH}, m = "getCacheByMemoryAndDisk", n = {}, s = {})
public final class PageFlashCenter$getCacheByMemoryAndDisk$1 extends ContinuationImpl {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PageFlashCenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageFlashCenter$getCacheByMemoryAndDisk$1(PageFlashCenter pageFlashCenter, e eVar) {
        super(eVar);
        this.this$0 = pageFlashCenter;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-598439515")) {
            return iSurgeon.surgeon$dispatch("-598439515", new Object[]{this, obj});
        }
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.i(null, null, this);
    }
}
