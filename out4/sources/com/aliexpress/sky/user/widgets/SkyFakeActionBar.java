package com.aliexpress.sky.user.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyFakeActionBar extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ImageButton a;
    public ImageButton b;
    public TextView c;
    public Button d;
    public c e;

    public interface a {
    }

    public interface b {
    }

    public interface c {
        void a();
    }

    public SkyFakeActionBar(Context context) {
        super(context);
    }

    public static /* synthetic */ a access$100(SkyFakeActionBar skyFakeActionBar) {
        skyFakeActionBar.getClass();
        return null;
    }

    public static /* synthetic */ b access$200(SkyFakeActionBar skyFakeActionBar) {
        skyFakeActionBar.getClass();
        return null;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2069613854")) {
            iSurgeon.surgeon$dispatch("2069613854", new Object[]{this});
            return;
        }
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-509022457")) {
            iSurgeon2.surgeon$dispatch("-509022457", new Object[]{this});
            return;
        }
        View.inflate(getContext(), 2131560770, this);
        setVisibility(8);
        this.a = (ImageButton) findViewById(2131364219);
        this.b = (ImageButton) findViewById(2131364218);
        this.c = (TextView) findViewById(2131363352);
        this.d = (Button) findViewById(2131362416);
        this.a.setOnClickListener(new o(this));
        this.b.setOnClickListener(new p(this));
        this.d.setOnClickListener(new q(this));
    }

    public void setEndClickButtonClickable(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "425249918")) {
            iSurgeon.surgeon$dispatch("425249918", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ImageButton imageButton = this.b;
        if (imageButton == null) {
            return;
        }
        imageButton.setClickable(z);
    }

    public void setEndClickListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "64077658")) {
            iSurgeon.surgeon$dispatch("64077658", new Object[]{this, aVar});
        }
    }

    public void setEndTextButtonClickListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1638027014")) {
            iSurgeon.surgeon$dispatch("-1638027014", new Object[]{this, bVar});
        }
    }

    public void setEndTextButtonClickable(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "250793771")) {
            iSurgeon.surgeon$dispatch("250793771", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        Button button = this.d;
        if (button == null) {
            return;
        }
        button.setClickable(z);
    }

    public void setFakeActionbarEndTextButtonVisible(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-212106277")) {
            iSurgeon.surgeon$dispatch("-212106277", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        Button button = this.d;
        if (button == null) {
            return;
        }
        button.setVisibility(z ? 0 : 8);
    }

    public void setFakeActionbarEndVisible(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1479822170")) {
            iSurgeon.surgeon$dispatch("1479822170", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ImageButton imageButton = this.b;
        if (imageButton == null) {
            return;
        }
        imageButton.setVisibility(z ? 0 : 8);
    }

    public void setIcon(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-967004597")) {
            iSurgeon.surgeon$dispatch("-967004597", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        ImageButton imageButton = this.a;
        if (imageButton != null) {
            imageButton.setImageResource(i);
        }
    }

    public void setTitle(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-606899998")) {
            iSurgeon.surgeon$dispatch("-606899998", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(i);
        }
    }

    public void setUpClickListener(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-656843428")) {
            iSurgeon.surgeon$dispatch("-656843428", new Object[]{this, cVar});
        } else {
            this.e = cVar;
        }
    }

    public void setUpIconDrawableMode(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "982561799")) {
            iSurgeon.surgeon$dispatch("982561799", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        ImageButton imageButton = this.a;
        if (imageButton != null) {
            if (i == 1) {
                imageButton.setImageResource(2131234236);
            } else if (i != 2) {
                imageButton.setImageResource(2131234241);
            } else {
                imageButton.setImageResource(2131234241);
            }
        }
    }

    public void setUpIconImageVisible(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "376925198")) {
            iSurgeon.surgeon$dispatch("376925198", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ImageButton imageButton = this.a;
        if (imageButton == null) {
            return;
        }
        imageButton.setVisibility(z ? 0 : 8);
    }

    public void setmEndTextButtonText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-394445727")) {
            iSurgeon.surgeon$dispatch("-394445727", new Object[]{this, str});
            return;
        }
        Button button = this.d;
        if (button != null) {
            button.setText(str);
        }
    }

    public SkyFakeActionBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setTitle(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-322976309")) {
            iSurgeon.surgeon$dispatch("-322976309", new Object[]{this, str});
            return;
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(str);
        }
    }
}
