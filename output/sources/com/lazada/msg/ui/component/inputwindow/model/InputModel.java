package com.lazada.msg.ui.component.inputwindow.model;

import androidx.annotation.Keep;
import com.lazada.msg.ui.mtop.pojo.Action;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lazada/msg/ui/component/inputwindow/model/InputModel;", "", "()V", "actionList", "", "Lcom/lazada/msg/ui/mtop/pojo/Action;", "characterNumsMax", "", "content", "", "placeholder", "title", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InputModel {

    @JvmField
    @Nullable
    public List<? extends Action> actionList;

    @JvmField
    public int characterNumsMax;

    @JvmField
    @Nullable
    public String content;

    @JvmField
    @Nullable
    public String placeholder;

    @JvmField
    @Nullable
    public String title;
}
