package x41;

import com.aliexpress.module.message.service.RemindInfo;
import com.aliexpress.module.message.service.widgets.MsgRemindView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface a {
    @NotNull
    String updateRemindInfo(@Nullable RemindInfo remindInfo, @NotNull MsgRemindView.RemindMode remindMode);
}
