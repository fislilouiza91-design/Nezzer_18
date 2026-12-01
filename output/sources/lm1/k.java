package lm1;

import androidx.annotation.StringRes;
import com.aliexpress.common.util.ToastUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface k {
    void showToast(@StringRes int i12, int i13, @NotNull ToastUtil.ToastType toastType);

    void showToast(@Nullable String str, int i12, @NotNull ToastUtil.ToastType toastType);
}
