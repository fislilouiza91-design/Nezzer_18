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
    public ImageButton f10297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageButton f10298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f10299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Button f10300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f10301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f10302f;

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
        oi.c cVar = oi.c.f15173c;
        setOutlineProvider(ViewOutlineProvider.BOUNDS);
        float fA = oi.c.a(getContext(), 4.0f);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        ViewCompat.i.s(this, fA);
        setVisibility(8);
        this.f10297a = (ImageButton) findViewById(2131364219);
        this.f10298b = (ImageButton) findViewById(2131364218);
        this.f10299c = (TextView) findViewById(2131363352);
        this.f10300d = (Button) findViewById(2131362416);
        this.f10297a.setOnClickListener(new com.alibaba.felin.core.toolbar.a(this));
        this.f10298b.setOnClickListener(new com.alibaba.felin.core.toolbar.b(this));
        this.f10300d.setOnClickListener(new com.alibaba.felin.core.toolbar.c(this));
    }

    public void setEndClickButtonClickable(boolean z10) {
        ImageButton imageButton = this.f10298b;
        if (imageButton == null) {
            return;
        }
        imageButton.setClickable(z10);
    }

    public void setEndClickListener(a aVar) {
        this.f10302f = aVar;
    }

    public void setEndTextButtonClickListener(b bVar) {
    }

    public void setEndTextButtonClickable(boolean z10) {
        Button button = this.f10300d;
        if (button == null) {
            return;
        }
        button.setClickable(z10);
    }

    public void setFakeActionbarEndTextButtonVisible(boolean z10) {
        Button button = this.f10300d;
        if (button == null) {
            return;
        }
        button.setVisibility(z10 ? 0 : 8);
    }

    public void setFakeActionbarEndVisible(boolean z10) {
        ImageButton imageButton = this.f10298b;
        if (imageButton == null) {
            return;
        }
        imageButton.setVisibility(z10 ? 0 : 8);
    }

    public void setIcon(int i10) {
        ImageButton imageButton = this.f10297a;
        if (imageButton != null) {
            imageButton.setImageResource(i10);
        }
    }

    public void setTitle(int i10) {
        TextView textView = this.f10299c;
        if (textView != null) {
            textView.setText(i10);
        }
    }

    public void setUpClickListener(c cVar) {
        this.f10301e = cVar;
    }

    public void setUpIconDrawableMode(int i10) {
        ImageButton imageButton = this.f10297a;
        if (imageButton != null) {
            if (i10 == 1) {
                imageButton.setImageResource(2131231965);
            } else if (i10 != 2) {
                imageButton.setImageResource(2131231966);
            } else {
                imageButton.setImageResource(2131231966);
            }
        }
    }

    public void setUpIconImageVisible(boolean z10) {
        ImageButton imageButton = this.f10297a;
        if (imageButton == null) {
            return;
        }
        imageButton.setVisibility(z10 ? 0 : 8);
    }

    public void setmEndTextButtonText(String str) {
        Button button = this.f10300d;
        if (button != null) {
            button.setText(str);
        }
    }

    public FakeActionBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setTitle(String str) {
        TextView textView = this.f10299c;
        if (textView != null) {
            textView.setText(str);
        }
    }
}
