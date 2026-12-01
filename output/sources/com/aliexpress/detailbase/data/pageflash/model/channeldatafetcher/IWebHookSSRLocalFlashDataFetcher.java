package com.aliexpress.detailbase.data.pageflash.model.channeldatafetcher;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.aepageflash.model.LocalWebData;
import com.aliexpress.module.smart.sku.data.pageflash.model.FirstScreenSavingFlashData;
import java.util.List;
import kotlin.Metadata;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J*\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH&¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/detailbase/data/pageflash/model/channeldatafetcher/IWebHookSSRLocalFlashDataFetcher;", "", "getSavingPath", "", "", "getSavingTarget", "needParseData", "", "data", "Lcom/alibaba/fastjson/JSONObject;", "localWebData", "Lcom/aliexpress/aepageflash/model/LocalWebData;", "parseSavingDataToObject", "Lcom/aliexpress/module/smart/sku/data/pageflash/model/FirstScreenSavingFlashData;", AgooConstants.MESSAGE_ORI, "module-detail_release"}, k = 1, mv = {1, 4, 1})
public interface IWebHookSSRLocalFlashDataFetcher {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public static final class DefaultImpls {
        public static /* synthetic */ FirstScreenSavingFlashData parseSavingDataToObject$default(IWebHookSSRLocalFlashDataFetcher iWebHookSSRLocalFlashDataFetcher, JSONObject jSONObject, JSONObject jSONObject2, LocalWebData localWebData, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: parseSavingDataToObject");
            }
            if ((i12 & 4) != 0) {
                localWebData = null;
            }
            return iWebHookSSRLocalFlashDataFetcher.parseSavingDataToObject(jSONObject, jSONObject2, localWebData);
        }
    }

    @NotNull
    List<String> getSavingPath();

    @NotNull
    List<String> getSavingTarget();

    boolean needParseData(@Nullable JSONObject data, @Nullable LocalWebData localWebData);

    @Nullable
    FirstScreenSavingFlashData parseSavingDataToObject(@Nullable JSONObject oriData, @Nullable JSONObject data, @Nullable LocalWebData localWebData);
}
