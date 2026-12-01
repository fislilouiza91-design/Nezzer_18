package hi1;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.i;
import com.google.android.gms.common.internal.n;
import hi1.b;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public abstract class a<T extends b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f55023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public Bundle f55024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedList f55025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f55026d = new c(this);

    @KeepForSdk
    public a() {
    }

    @KeepForSdk
    public static void b(@NonNull FrameLayout frameLayout) {
        com.google.android.gms.common.h hVar = com.google.android.gms.common.h.f43394d;
        Context context = frameLayout.getContext();
        int iB = hVar.b(i.f43395a, context);
        String strC = n.c(iB, context);
        String strB = n.b(iB, context);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(strC);
        linearLayout.addView(textView);
        Intent intentA = hVar.a(context, iB, null);
        if (intentA != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(strB);
            linearLayout.addView(button);
            button.setOnClickListener(new e(context, intentA));
        }
    }

    @KeepForSdk
    public abstract void a(@NonNull c cVar);

    public final void c(int i12) {
        while (!this.f55025c.isEmpty() && ((h) this.f55025c.getLast()).zaa() >= i12) {
            this.f55025c.removeLast();
        }
    }

    public final void d(@Nullable Bundle bundle, h hVar) {
        if (this.f55023a != null) {
            hVar.zab();
            return;
        }
        if (this.f55025c == null) {
            this.f55025c = new LinkedList();
        }
        this.f55025c.add(hVar);
        if (bundle != null) {
            Bundle bundle2 = this.f55024b;
            if (bundle2 == null) {
                this.f55024b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        a(this.f55026d);
    }
}
