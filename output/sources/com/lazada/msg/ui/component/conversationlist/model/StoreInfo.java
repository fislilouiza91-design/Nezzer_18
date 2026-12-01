package com.lazada.msg.ui.component.conversationlist.model;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/lazada/msg/ui/component/conversationlist/model/StoreInfo;", "", "storeTag", "", "storeTagType", "storeTagIcon", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class StoreInfo {

    @JvmField
    @NotNull
    public final String storeTag;

    @JvmField
    @NotNull
    public final String storeTagIcon;

    @JvmField
    @NotNull
    public final String storeTagType;

    public StoreInfo(@NotNull String storeTag, @NotNull String storeTagType, @NotNull String storeTagIcon) {
        i.f(storeTag, "storeTag");
        i.f(storeTagType, "storeTagType");
        i.f(storeTagIcon, "storeTagIcon");
        this.storeTag = storeTag;
        this.storeTagType = storeTagType;
        this.storeTagIcon = storeTagIcon;
    }
}
