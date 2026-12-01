package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.model.AssetUriLoader;
import com.bumptech.glide.load.model.ByteArrayLoader;
import com.bumptech.glide.load.model.ByteBufferEncoder;
import com.bumptech.glide.load.model.ByteBufferFileLoader;
import com.bumptech.glide.load.model.DataUrlLoader;
import com.bumptech.glide.load.model.DirectResourceLoader;
import com.bumptech.glide.load.model.FileLoader;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.MediaStoreFileLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.ModelLoaderRegistry;
import com.bumptech.glide.load.model.ResourceLoader;
import com.bumptech.glide.load.model.ResourceUriLoader;
import com.bumptech.glide.load.model.StreamEncoder;
import com.bumptech.glide.load.model.StringLoader;
import com.bumptech.glide.load.model.UnitModelLoader;
import com.bumptech.glide.load.model.UriLoader;
import com.bumptech.glide.load.model.UrlUriLoader;
import com.bumptech.glide.load.model.stream.HttpGlideUrlLoader;
import com.bumptech.glide.load.model.stream.MediaStoreImageThumbLoader;
import com.bumptech.glide.load.model.stream.MediaStoreVideoThumbLoader;
import com.bumptech.glide.load.model.stream.QMediaStoreUriLoader;
import com.bumptech.glide.load.model.stream.UrlLoader;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.bitmap.b0;
import com.bumptech.glide.load.resource.bitmap.d0;
import com.bumptech.glide.load.resource.bitmap.e0;
import com.bumptech.glide.load.resource.bitmap.g0;
import com.bumptech.glide.load.resource.bitmap.i0;
import com.bumptech.glide.load.resource.bitmap.u;
import com.bumptech.glide.load.resource.bitmap.x;
import com.etao.feimagesearch.result.l;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {
    public static Registry a(Glide glide, List<pf1.b> list, @Nullable pf1.a aVar) {
        ef1.g kVar;
        ef1.g g0Var;
        com.bumptech.glide.load.engine.bitmap_recycle.d bitmapPool = glide.getBitmapPool();
        com.bumptech.glide.load.engine.bitmap_recycle.b arrayPool = glide.getArrayPool();
        Context applicationContext = glide.getGlideContext().getApplicationContext();
        f fVar = glide.getGlideContext().h;
        Registry registry = new Registry();
        DefaultImageHeaderParser defaultImageHeaderParser = new DefaultImageHeaderParser();
        l lVar = registry.g;
        synchronized (lVar) {
            ((ArrayList) lVar.a).add(defaultImageHeaderParser);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 27) {
            registry.h(new x());
        }
        Resources resources = applicationContext.getResources();
        ArrayList arrayListE = registry.e();
        nf1.a aVar2 = new nf1.a(applicationContext, arrayListE, bitmapPool, arrayPool);
        ef1.g videoDecoder = new VideoDecoder(bitmapPool, new VideoDecoder.g());
        u uVar = new u(registry.e(), resources.getDisplayMetrics(), bitmapPool, arrayPool);
        if (i < 28 || !fVar.a.containsKey(c.b.class)) {
            kVar = new com.bumptech.glide.load.resource.bitmap.k(uVar);
            g0Var = new g0(uVar, arrayPool);
        } else {
            g0Var = new b0();
            kVar = new com.bumptech.glide.load.resource.bitmap.l();
        }
        if (i >= 28) {
            registry.c("Animation", InputStream.class, Drawable.class, new lf1.f.c(new lf1.f(arrayListE, arrayPool)));
            registry.c("Animation", ByteBuffer.class, Drawable.class, new lf1.f.b(new lf1.f(arrayListE, arrayPool)));
        }
        lf1.k kVar2 = new lf1.k(applicationContext);
        com.bumptech.glide.load.resource.bitmap.c cVar = new com.bumptech.glide.load.resource.bitmap.c(arrayPool);
        of1.a aVar3 = new of1.a();
        of1.d dVar = new of1.d();
        ContentResolver contentResolver = applicationContext.getContentResolver();
        registry.a(ByteBuffer.class, new ByteBufferEncoder());
        registry.a(InputStream.class, new StreamEncoder(arrayPool));
        registry.c("Bitmap", ByteBuffer.class, Bitmap.class, kVar);
        registry.c("Bitmap", InputStream.class, Bitmap.class, g0Var);
        String str = Build.FINGERPRINT;
        if (!"robolectric".equals(str)) {
            registry.c("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new d0(uVar));
        }
        registry.c("Bitmap", AssetFileDescriptor.class, Bitmap.class, new VideoDecoder(bitmapPool, new VideoDecoder.c()));
        registry.c("Bitmap", ParcelFileDescriptor.class, Bitmap.class, videoDecoder);
        UnitModelLoader.Factory factory = UnitModelLoader.Factory.getInstance();
        ModelLoaderRegistry modelLoaderRegistry = registry.a;
        modelLoaderRegistry.append(Bitmap.class, Bitmap.class, factory);
        registry.c("Bitmap", Bitmap.class, Bitmap.class, new i0());
        registry.b(Bitmap.class, cVar);
        registry.c("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, kVar));
        registry.c("BitmapDrawable", InputStream.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, g0Var));
        registry.c("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, videoDecoder));
        registry.b(BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.b(bitmapPool, cVar));
        registry.c("Animation", InputStream.class, nf1.c.class, new nf1.j(arrayListE, aVar2, arrayPool));
        registry.c("Animation", ByteBuffer.class, nf1.c.class, aVar2);
        registry.b(nf1.c.class, new nf1.d());
        modelLoaderRegistry.append(GifDecoder.class, GifDecoder.class, UnitModelLoader.Factory.getInstance());
        registry.c("Bitmap", GifDecoder.class, Bitmap.class, new nf1.h(bitmapPool));
        registry.c("legacy_append", Uri.class, Drawable.class, kVar2);
        registry.c("legacy_append", Uri.class, Bitmap.class, new e0(kVar2, bitmapPool));
        registry.i(new kf1.a.C0094a());
        modelLoaderRegistry.append(File.class, ByteBuffer.class, new ByteBufferFileLoader.Factory());
        modelLoaderRegistry.append(File.class, InputStream.class, new FileLoader.StreamFactory());
        registry.c("legacy_append", File.class, File.class, new mf1.a());
        modelLoaderRegistry.append(File.class, ParcelFileDescriptor.class, new FileLoader.FileDescriptorFactory());
        modelLoaderRegistry.append(File.class, File.class, UnitModelLoader.Factory.getInstance());
        registry.i(new com.bumptech.glide.load.data.k.a(arrayPool));
        if (!"robolectric".equals(str)) {
            registry.i(new ParcelFileDescriptorRewinder.a());
        }
        ModelLoaderFactory<Integer, InputStream> modelLoaderFactoryInputStreamFactory = DirectResourceLoader.inputStreamFactory(applicationContext);
        ModelLoaderFactory<Integer, AssetFileDescriptor> modelLoaderFactoryAssetFileDescriptorFactory = DirectResourceLoader.assetFileDescriptorFactory(applicationContext);
        ModelLoaderFactory<Integer, Drawable> modelLoaderFactoryDrawableFactory = DirectResourceLoader.drawableFactory(applicationContext);
        Class cls = Integer.TYPE;
        modelLoaderRegistry.append(cls, InputStream.class, modelLoaderFactoryInputStreamFactory);
        modelLoaderRegistry.append(Integer.class, InputStream.class, modelLoaderFactoryInputStreamFactory);
        modelLoaderRegistry.append(cls, AssetFileDescriptor.class, modelLoaderFactoryAssetFileDescriptorFactory);
        modelLoaderRegistry.append(Integer.class, AssetFileDescriptor.class, modelLoaderFactoryAssetFileDescriptorFactory);
        modelLoaderRegistry.append(cls, Drawable.class, modelLoaderFactoryDrawableFactory);
        modelLoaderRegistry.append(Integer.class, Drawable.class, modelLoaderFactoryDrawableFactory);
        modelLoaderRegistry.append(Uri.class, InputStream.class, ResourceUriLoader.newStreamFactory(applicationContext));
        registry.a.append(Uri.class, AssetFileDescriptor.class, ResourceUriLoader.newAssetFileDescriptorFactory(applicationContext));
        ResourceLoader.UriFactory uriFactory = new ResourceLoader.UriFactory(resources);
        ResourceLoader.AssetFileDescriptorFactory assetFileDescriptorFactory = new ResourceLoader.AssetFileDescriptorFactory(resources);
        ResourceLoader.StreamFactory streamFactory = new ResourceLoader.StreamFactory(resources);
        modelLoaderRegistry.append(Integer.class, Uri.class, uriFactory);
        modelLoaderRegistry.append(cls, Uri.class, uriFactory);
        modelLoaderRegistry.append(Integer.class, AssetFileDescriptor.class, assetFileDescriptorFactory);
        modelLoaderRegistry.append(cls, AssetFileDescriptor.class, assetFileDescriptorFactory);
        modelLoaderRegistry.append(Integer.class, InputStream.class, streamFactory);
        registry.a.append(cls, InputStream.class, streamFactory);
        modelLoaderRegistry.append(String.class, InputStream.class, new DataUrlLoader.StreamFactory());
        modelLoaderRegistry.append(Uri.class, InputStream.class, new DataUrlLoader.StreamFactory());
        modelLoaderRegistry.append(String.class, InputStream.class, new StringLoader.StreamFactory());
        modelLoaderRegistry.append(String.class, ParcelFileDescriptor.class, new StringLoader.FileDescriptorFactory());
        modelLoaderRegistry.append(String.class, AssetFileDescriptor.class, new StringLoader.AssetFileDescriptorFactory());
        modelLoaderRegistry.append(Uri.class, InputStream.class, new AssetUriLoader.StreamFactory(applicationContext.getAssets()));
        modelLoaderRegistry.append(Uri.class, AssetFileDescriptor.class, new AssetUriLoader.FileDescriptorFactory(applicationContext.getAssets()));
        modelLoaderRegistry.append(Uri.class, InputStream.class, new MediaStoreImageThumbLoader.Factory(applicationContext));
        registry.a.append(Uri.class, InputStream.class, new MediaStoreVideoThumbLoader.Factory(applicationContext));
        if (i >= 29) {
            registry.a.append(Uri.class, InputStream.class, new QMediaStoreUriLoader.InputStreamFactory(applicationContext));
            registry.a.append(Uri.class, ParcelFileDescriptor.class, new QMediaStoreUriLoader.FileDescriptorFactory(applicationContext));
        }
        modelLoaderRegistry.append(Uri.class, InputStream.class, new UriLoader.StreamFactory(contentResolver));
        modelLoaderRegistry.append(Uri.class, ParcelFileDescriptor.class, new UriLoader.FileDescriptorFactory(contentResolver));
        modelLoaderRegistry.append(Uri.class, AssetFileDescriptor.class, new UriLoader.AssetFileDescriptorFactory(contentResolver));
        modelLoaderRegistry.append(Uri.class, InputStream.class, new UrlUriLoader.StreamFactory());
        modelLoaderRegistry.append(URL.class, InputStream.class, new UrlLoader.StreamFactory());
        modelLoaderRegistry.append(Uri.class, File.class, new MediaStoreFileLoader.Factory(applicationContext));
        modelLoaderRegistry.append(GlideUrl.class, InputStream.class, new HttpGlideUrlLoader.Factory());
        modelLoaderRegistry.append(byte[].class, ByteBuffer.class, new ByteArrayLoader.ByteBufferFactory());
        modelLoaderRegistry.append(byte[].class, InputStream.class, new ByteArrayLoader.StreamFactory());
        modelLoaderRegistry.append(Uri.class, Uri.class, UnitModelLoader.Factory.getInstance());
        modelLoaderRegistry.append(Drawable.class, Drawable.class, UnitModelLoader.Factory.getInstance());
        registry.c("legacy_append", Drawable.class, Drawable.class, new lf1.l());
        registry.j(Bitmap.class, BitmapDrawable.class, new of1.b(resources));
        registry.j(Bitmap.class, byte[].class, aVar3);
        registry.j(Drawable.class, byte[].class, new of1.c(bitmapPool, aVar3, dVar));
        registry.j(nf1.c.class, byte[].class, dVar);
        if (i >= 23) {
            ef1.g videoDecoder2 = new VideoDecoder(bitmapPool, new VideoDecoder.d());
            registry.c("legacy_append", ByteBuffer.class, Bitmap.class, videoDecoder2);
            registry.c("legacy_append", ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, videoDecoder2));
        }
        for (pf1.b bVar : list) {
            try {
                bVar.b(applicationContext, glide, registry);
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ".concat(bVar.getClass().getName()), e);
            }
        }
        if (aVar != null) {
            aVar.a(applicationContext, glide, registry);
        }
        return registry;
    }
}
