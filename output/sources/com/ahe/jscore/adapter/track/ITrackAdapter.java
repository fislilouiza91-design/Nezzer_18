package com.ahe.jscore.adapter.track;

import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.module.notification.agoo.notification.CommonNotificationOperationReceiver;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.etao.feimagesearch.model.ModelConstant;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J?\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nJ?\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H&¢\u0006\u0004\b\u000b\u0010\nJ5\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/ahe/jscore/adapter/track/ITrackAdapter;", "", "", DictionaryKeys.V2_PAGENAME, CategoryAheDispatchEventHandler.KEY_EVENT_NAME, ModelConstant.SPM, "", UTDataCollectorNodeColumn.ARGS, "Lkotlin/l;", "exposure", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", CommonNotificationOperationReceiver.TYPE_CLICK, "customEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ITrackAdapter {
    void click(@NotNull String pageName, @NotNull String eventName, @Nullable String spm, @Nullable Map<String, String> args);

    void customEvent(@NotNull String pageName, @NotNull String eventName, @Nullable Map<String, String> args);

    void exposure(@NotNull String pageName, @NotNull String eventName, @Nullable String spm, @Nullable Map<String, String> args);
}
