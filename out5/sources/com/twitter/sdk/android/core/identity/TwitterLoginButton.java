package com.twitter.sdk.android.core.identity;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Button;
import com.braintreepayments.api.l0;
import com.twitter.sdk.android.core.n;
import com.twitter.sdk.android.core.p;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TwitterLoginButton extends Button {
    static final String ERROR_MSG_NO_ACTIVITY = "TwitterLoginButton requires an activity. Override getActivity to provide the activity for this button.";
    static final String TAG = "Twitter";
    final WeakReference<Activity> activityRef;
    volatile k authClient;
    com.twitter.sdk.android.core.c<p> callback;
    View.OnClickListener onClickListener;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TwitterLoginButton twitterLoginButton = TwitterLoginButton.this;
            if (twitterLoginButton.callback == null) {
                if (com.twitter.sdk.android.core.i.g != null) {
                    com.twitter.sdk.android.core.i.g.getClass();
                }
                com.twitter.sdk.android.core.i.b().getClass();
            }
            Activity activity = twitterLoginButton.activityRef.get();
            if (activity == null || activity.isFinishing()) {
                if (com.twitter.sdk.android.core.i.g != null) {
                    com.twitter.sdk.android.core.i.g.getClass();
                }
                com.twitter.sdk.android.core.i.b().getClass();
            }
            twitterLoginButton.getTwitterAuthClient().a(twitterLoginButton.activityRef.get(), twitterLoginButton.callback);
            View.OnClickListener onClickListener = twitterLoginButton.onClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public TwitterLoginButton(Context context) {
        this(context, null);
    }

    public Activity getActivity() {
        if ((getContext() instanceof ContextThemeWrapper) && (((ContextThemeWrapper) getContext()).getBaseContext() instanceof Activity)) {
            return (Activity) ((ContextThemeWrapper) getContext()).getBaseContext();
        }
        if (getContext() instanceof Activity) {
            return (Activity) getContext();
        }
        if (isInEditMode()) {
            return null;
        }
        throw new IllegalStateException(ERROR_MSG_NO_ACTIVITY);
    }

    public com.twitter.sdk.android.core.c<p> getCallback() {
        return this.callback;
    }

    public k getTwitterAuthClient() {
        if (this.authClient == null) {
            synchronized (TwitterLoginButton.class) {
                try {
                    if (this.authClient == null) {
                        this.authClient = new k();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.authClient;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == getTwitterAuthClient().d.getRequestCode()) {
            getTwitterAuthClient().b(i, i2, intent);
        }
    }

    public void setCallback(com.twitter.sdk.android.core.c<p> cVar) {
        if (cVar == null) {
            throw new IllegalArgumentException("Callback cannot be null");
        }
        this.callback = cVar;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public TwitterLoginButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    public TwitterLoginButton(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, null);
    }

    public TwitterLoginButton(Context context, AttributeSet attributeSet, int i, k kVar) {
        super(context, attributeSet, i);
        this.activityRef = new WeakReference<>(getActivity());
        this.authClient = kVar;
        Resources resources = getResources();
        super.setCompoundDrawablesWithIntrinsicBounds(resources.getDrawable(2131234364), (Drawable) null, (Drawable) null, (Drawable) null);
        super.setCompoundDrawablePadding(resources.getDimensionPixelSize(2131166687));
        super.setText(2131891484);
        super.setTextColor(resources.getColor(2131101105));
        super.setTextSize(0, resources.getDimensionPixelSize(2131166692));
        super.setTypeface(Typeface.DEFAULT_BOLD);
        super.setPadding(resources.getDimensionPixelSize(2131166689), 0, resources.getDimensionPixelSize(2131166691), 0);
        super.setBackgroundResource(2131234365);
        super.setOnClickListener(new a());
        super.setAllCaps(false);
        if (isInEditMode()) {
            return;
        }
        try {
            n.b();
        } catch (IllegalStateException e) {
            l0 l0VarB = com.twitter.sdk.android.core.i.b();
            e.getMessage();
            l0VarB.getClass();
            setEnabled(false);
        }
    }
}
