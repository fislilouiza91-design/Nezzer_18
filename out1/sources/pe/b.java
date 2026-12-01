package pe;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Registry;
import com.bumptech.glide.annotation.GlideModule;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@GlideModule
public final class b extends pf1.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@NonNull Context context, @NonNull Glide glide, @NonNull Registry registry) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "296563420")) {
            iSurgeon.surgeon$dispatch("296563420", new Object[]{this, context, glide, registry});
            return;
        }
        a aVar = new a(glide.getBitmapPool());
        registry.g("Bitmap", ByteBuffer.class, Bitmap.class, aVar);
        registry.g("legacy_prepend_all", InputStream.class, se.a.class, new re.b(registry.e(), glide.getArrayPool()));
        registry.g("legacy_prepend_all", ByteBuffer.class, se.a.class, new re.a(registry.e(), glide.getArrayPool()));
        registry.g("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(context.getResources(), aVar));
        c cVar = new c(registry.e(), aVar, glide.getArrayPool());
        registry.g("Bitmap", InputStream.class, Bitmap.class, cVar);
        registry.g("BitmapDrawable", InputStream.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(context.getResources(), cVar));
    }
}
