package com.aliexpress.module.view.settings.model;

import android.content.Context;
import com.lazada.msg.ui.model.TypeData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0007\u001a\u00020\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/aliexpress/module/view/settings/model/NormItem;", "Lcom/lazada/msg/ui/model/TypeData;", "getDescription", "", "context", "Landroid/content/Context;", "getTitle", "showDivider", "", "m-message_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface NormItem extends TypeData {
    @NotNull
    String getDescription();

    @NotNull
    String getDescription(@Nullable Context context);

    @NotNull
    String getTitle();

    @NotNull
    String getTitle(@Nullable Context context);

    boolean showDivider();
}
