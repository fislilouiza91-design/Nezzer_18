package i31;

import android.animation.Animator;
import android.view.ViewGroup;
import com.aliexpress.module.task.common.widget.float_icon.enums.SidePattern;
import com.aliexpress.module.task.common.widget.float_icon.ui.AbstractDragFloatingView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface a {
    @Nullable
    Animator a(@NotNull AbstractDragFloatingView abstractDragFloatingView, @NotNull ViewGroup viewGroup, @NotNull SidePattern sidePattern);

    @Nullable
    Animator b(@NotNull AbstractDragFloatingView abstractDragFloatingView, @NotNull ViewGroup viewGroup, @NotNull SidePattern sidePattern);
}
