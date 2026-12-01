package v1;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f16545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16546c;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public a(int i10, @NonNull w wVar, int i11) {
        this.f16544a = i10;
        this.f16545b = wVar;
        this.f16546c = i11;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NonNull View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f16544a);
        this.f16545b.f16548a.performAction(this.f16546c, bundle);
    }
}
