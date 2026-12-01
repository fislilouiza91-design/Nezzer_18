package com.aliexpress.detailbase.data.pageflash.model.channeldatafetcher;

import com.aliexpress.aepageflash.model.LocalWebData;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/aliexpress/detailbase/data/pageflash/model/channeldatafetcher/IWebFetcherGetter;", "", "getFetchers", "", "Lcom/aliexpress/detailbase/data/pageflash/model/channeldatafetcher/IWebHookSSRLocalFlashDataFetcher;", "localWebData", "Lcom/aliexpress/aepageflash/model/LocalWebData;", "getFromTag", "", "module-detail_release"}, k = 1, mv = {1, 4, 1})
public interface IWebFetcherGetter {
    @Nullable
    List<IWebHookSSRLocalFlashDataFetcher> getFetchers(@Nullable LocalWebData localWebData);

    @Nullable
    String getFromTag();
}
