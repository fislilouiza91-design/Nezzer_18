package com.alibaba.felin.core.toolbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FakeActionBar extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageButton f12406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageButton f12407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f12408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Button f12409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f12410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f12411f;

    public interface a {
    }

    public interface b {
    }

    public interface c {
        void a();
    }

    public FakeActionBar(Context context) {
        super(context);
    }

    public static /* synthetic */ b access$200(FakeActionBar fakeActionBar) {
        fakeActionBar.getClass();
        return null;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        View.inflate(getContext(), 2131559217, this);
        oi.c cVar = oi.c.f64325c;
        setOutlineProvider(ViewOutlineProvider.BOUNDS);
        float fA = oi.c.a(getContext(), 4.0f);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        ViewCompat.i.s(this, fA);
        setVisibility(8);
        this.f12406a = (ImageButton) findViewById(2131364219);
        this.f12407b = (ImageButton) findViewById(2131364218);
        this.f12408c = (TextView) findViewById(2131363352);
        this.f12409d = (Button) findViewById(2131362416);
        this.f12406a.setOnClickListener(new com.alibaba.felin.core.toolbar.a(this));
        this.f12407b.setOnClickListener(new com.alibaba.felin.core.toolbar.b(this));
        this.f12409d.setOnClickListener(new com.alibaba.felin.core.toolbar.c(this));
    }

    public void setEndClickButtonClickable(boolean z12) {
        ImageButton imageButton = this.f12407b;
        if (imageButton == null) {
            return;
        }
        imageButton.setClickable(z12);
    }

    public void setEndClickListener(a aVar) {
        this.f12411f = aVar;
    }

    public void setEndTextButtonClickListener(b bVar) {
    }

    public void setEndTextButtonClickable(boolean z12) {
        Button button = this.f12409d;
        if (button == null) {
            return;
        }
        button.setClickable(z12);
    }

    public void setFakeActionbarEndTextButtonVisible(boolean z12) {
        Button button = this.f12409d;
        if (button == null) {
            return;
        }
        button.setVisibility(z12 ? 0 : 8);
    }

    public void setFakeActionbarEndVisible(boolean z12) {
        ImageButton imageButton = this.f12407b;
        if (imageButton == null) {
            return;
        }
        imageButton.setVisibility(z12 ? 0 : 8);
    }

    public void setIcon(int i12) {
        ImageButton imageButton = this.f12406a;
        if (imageButton != null) {
            imageButton.setImageResource(i12);
        }
    }

    public void setTitle(int i12) {
        TextView textView = this.f12408c;
        if (textView != null) {
            textView.setText(i12);
        }
    }

    public void setUpClickListener(c cVar) {
        this.f12410e = cVar;
    }

    public void setUpIconDrawableMode(int i12) {
        ImageButton imageButton = this.f12406a;
        if (imageButton != null) {
            if (i12 == 1) {
                imageButton.setImageResource(2131231965);
            } else if (i12 != 2) {
                imageButton.setImageResource(2131231966);
            } else {
                imageButton.setImageResource(2131231966);
            }
        }
    }

    public void setUpIconImageVisible(boolean z12) {
        ImageButton imageButton = this.f12406a;
        if (imageButton == null) {
            return;
        }
        imageButton.setVisibility(z12 ? 0 : 8);
    }

    public void setmEndTextButtonText(String str) {
        Button button = this.f12409d;
        if (button != null) {
            button.setText(str);
        }
    }

    public FakeActionBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setTitle(String str) {
        TextView textView = this.f12408c;
        if (textView != null) {
            textView.setText(str);
        }
    }
}
