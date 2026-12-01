package com.aliexpress.component.photopickerv2.activity;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener2;
import kotlin.TypeCastException;
import kotlin.jvm.internal.i;
import od0.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PhotoPickerHomeFragment a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ImageItem b;

        /* JADX INFO: renamed from: com.aliexpress.component.photopickerv2.activity.d$a$a, reason: collision with other inner class name */
        public static final class RunnableC0092a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public RunnableC0092a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "939616185")) {
                    iSurgeon.surgeon$dispatch("939616185", new Object[]{this});
                    return;
                }
                OnImagePickCompleteListener2 onImagePickCompleteListener2 = d.this.a.i;
                if (onImagePickCompleteListener2 != null) {
                    onImagePickCompleteListener2.onImagePickComplete(k.b.a());
                } else {
                    i.o("mCallBack");
                    throw null;
                }
            }
        }

        public static final class b implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "440356375")) {
                    iSurgeon.surgeon$dispatch("440356375", new Object[]{this});
                    return;
                }
                OnImagePickCompleteListener2 onImagePickCompleteListener2 = d.this.a.i;
                if (onImagePickCompleteListener2 != null) {
                    onImagePickCompleteListener2.onImagePickComplete(k.b.a());
                } else {
                    i.o("mCallBack");
                    throw null;
                }
            }
        }

        public a(ImageItem imageItem) {
            this.b = imageItem;
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1423320061")) {
                iSurgeon.surgeon$dispatch("-1423320061", new Object[]{this});
            } else {
                d.this.a.runOnUiThread(new RunnableC0092a());
            }
        }

        public final void b(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "831140369")) {
                iSurgeon.surgeon$dispatch("831140369", new Object[]{this, str});
            } else {
                this.b.setVideoImageUri(str);
                d.this.a.runOnUiThread(new b());
            }
        }
    }

    public d(PhotoPickerHomeFragment photoPickerHomeFragment) {
        this.a = photoPickerHomeFragment;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1513918953")) {
            iSurgeon.surgeon$dispatch("1513918953", new Object[]{this, view});
            return;
        }
        PhotoPickerHomeFragment photoPickerHomeFragment = this.a;
        ke.i.D(photoPickerHomeFragment.getPage(), "next_click");
        k kVar = k.b;
        ImageItem imageItem = kVar.a().get(0);
        i.b(imageItem, "selectedList[0]");
        ImageItem imageItem2 = imageItem;
        if (!imageItem2.isVideo() || !imageItem2.isLocal) {
            OnImagePickCompleteListener2 onImagePickCompleteListener2 = photoPickerHomeFragment.i;
            if (onImagePickCompleteListener2 != null) {
                onImagePickCompleteListener2.onImagePickComplete(kVar.a());
                return;
            } else {
                i.o("mCallBack");
                throw null;
            }
        }
        td0.c.a aVar = td0.c.a;
        Context context = photoPickerHomeFragment.getContext();
        if (context == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
        String str = imageItem2.path;
        i.b(str, "imageItem.path");
        aVar.b((Activity) context, str, new a(imageItem2));
    }
}
