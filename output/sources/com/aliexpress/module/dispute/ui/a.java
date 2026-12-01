package com.aliexpress.module.dispute.ui;

import android.view.View;
import androidx.databinding.BindingAdapter;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    @BindingAdapter({"visibleOrGone"})
    public static final void a(@NotNull View visibleOrGone, @Nullable Boolean bool) {
        i.f(visibleOrGone, "$this$visibleOrGone");
        visibleOrGone.setVisibility(i.a(bool, Boolean.TRUE) ? 0 : 8);
    }
}
