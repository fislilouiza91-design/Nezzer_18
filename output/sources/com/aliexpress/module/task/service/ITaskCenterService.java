package com.aliexpress.module.task.service;

import android.content.Context;
import com.alibaba.aliexpress.android.search.core.net.datasource.bean.TabBeanV2;
import com.alibaba.droid.ripper.c;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006H&¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/module/task/service/ITaskCenterService;", "Lcom/alibaba/droid/ripper/c;", "<init>", "()V", "", "url", "", "params", "", "isFromWebview", "shouldShowTaskIcon", "(Ljava/lang/String;Ljava/util/Map;Z)Z", "Lkotlin/l;", "initTaskIcon", "(Ljava/lang/String;Ljava/util/Map;)V", "Landroid/content/Context;", "context", "title", "content", TabBeanV2.TYPE_IMAGE, "showNotification", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "module-task_release"}, k = 1, mv = {1, 4, 0})
public abstract class ITaskCenterService extends c {
    public abstract void initTaskIcon(@NotNull String url, @NotNull Map<String, String> params);

    public abstract boolean shouldShowTaskIcon(@NotNull String url, @NotNull Map<String, String> params, boolean isFromWebview);

    public abstract void showNotification(@NotNull Context context, @NotNull String title, @NotNull String content, @NotNull String img, @NotNull String url);
}
