package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatRatingBar;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/headerimage/ReviewPageView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "La60/c$f;", "item", "Lkotlin/l;", "bindData", "(La60/c$f;)V", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ReviewPageView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RemoteImageView a;

    @NotNull
    public final AppCompatRatingBar b;

    @NotNull
    public final TextView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewPageView(@NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        LayoutInflater.from(context).inflate(2131560950, (ViewGroup) this, true);
        RemoteImageView remoteImageViewFindViewById = findViewById(2131363002);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "findViewById(R.id.cover_image)");
        this.a = remoteImageViewFindViewById;
        AppCompatRatingBar appCompatRatingBarFindViewById = findViewById(2131365674);
        kotlin.jvm.internal.i.e(appCompatRatingBarFindViewById, "findViewById(R.id.rating_bar)");
        this.b = appCompatRatingBarFindViewById;
        View viewFindViewById = findViewById(2131367842);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.tv_review_content)");
        this.c = (TextView) viewFindViewById;
    }

    public final void bindData(@NotNull a60.c.f item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-557154303")) {
            iSurgeon.surgeon$dispatch("-557154303", new Object[]{this, item});
            return;
        }
        kotlin.jvm.internal.i.f(item, "item");
        this.a.load(item.b());
        this.c.setText(item.a());
        this.b.setRating(item.c());
    }
}
