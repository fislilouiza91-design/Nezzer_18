package com.aliexpress.aepageflash.model;

import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J&\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/aliexpress/aepageflash/model/CustomLocalPageFlashProcessor;", "T", "Lcom/taobao/android/ultron/common/model/IDMComponent;", InitSecurityBridge.BLANK_STRING, "processLocalData", InitSecurityBridge.BLANK_STRING, AHEWrapperView.DATA, "extParam", "Lcom/aliexpress/aepageflash/model/PageFlashExtParam;", "ae_page_flash_release"}, k = 1, mv = {1, 4, 1})
public interface CustomLocalPageFlashProcessor<T extends IDMComponent> {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public static final class DefaultImpls {
        public static /* synthetic */ List processLocalData$default(CustomLocalPageFlashProcessor customLocalPageFlashProcessor, Object obj, PageFlashExtParam pageFlashExtParam, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processLocalData");
            }
            if ((i & 2) != 0) {
                pageFlashExtParam = null;
            }
            return customLocalPageFlashProcessor.processLocalData(obj, pageFlashExtParam);
        }
    }

    @Nullable
    List<T> processLocalData(@Nullable Object data, @Nullable PageFlashExtParam extParam);
}
