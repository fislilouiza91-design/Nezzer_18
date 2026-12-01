package com.facebook.internal;

import com.aliexpress.module.share.ui.AEFacebookActivity;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.widget.ShareDialog;
import java.util.List;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class i<CONTENT, RESULT> {

    @JvmField
    @NotNull
    public static final Object e = new Object();

    @Nullable
    public final AEFacebookActivity a;

    @Nullable
    public List<? extends i<CONTENT, RESULT>.a> b;
    public final int c;

    @Nullable
    public CallbackManagerImpl d = null;

    public abstract class a {

        @NotNull
        public final Object a;

        public a(ShareDialog shareDialog) {
            kotlin.jvm.internal.i.f(shareDialog, "this$0");
            this.a = i.e;
        }

        public abstract boolean a(ShareLinkContent shareLinkContent);

        @Nullable
        public abstract com.facebook.internal.a b(ShareLinkContent shareLinkContent);
    }

    public i(@NotNull AEFacebookActivity aEFacebookActivity, int i) {
        this.a = aEFacebookActivity;
        this.c = i;
    }
}
