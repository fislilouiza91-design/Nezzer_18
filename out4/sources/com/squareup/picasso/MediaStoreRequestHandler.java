package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.provider.MediaStore;
import com.etao.feimagesearch.model.ModelConstant;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class MediaStoreRequestHandler extends e {
    public static final String[] b = {ModelConstant.KEY_ORIENTATION};

    public enum PicassoKind {
        MICRO(3, 96, 96),
        MINI(1, 512, 384),
        FULL(2, -1, -1);

        final int androidKind;
        final int height;
        final int width;

        PicassoKind(int i, int i2, int i3) {
            this.androidKind = i;
            this.width = i2;
            this.height = i3;
        }
    }

    @Override // com.squareup.picasso.e, com.squareup.picasso.q
    public final boolean b(o oVar) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b6  */
    @Override // com.squareup.picasso.e, com.squareup.picasso.q
    public final q.a e(o oVar, int i) throws Throwable {
        Cursor cursorQuery;
        int i2;
        String type;
        PicassoKind picassoKind;
        long id;
        BitmapFactory.Options optionsC;
        Bitmap thumbnail;
        Context context = this.a;
        ContentResolver contentResolver = context.getContentResolver();
        oVar.getClass();
        Cursor cursor = null;
        boolean z = false;
        try {
            cursorQuery = contentResolver.query(null, b, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        i2 = cursorQuery.getInt(0);
                        cursorQuery.close();
                    }
                } catch (RuntimeException unused) {
                    if (cursorQuery != null) {
                    }
                    i2 = 0;
                    type = contentResolver.getType(null);
                    if (type != null) {
                        z = true;
                    }
                    if (oVar.a()) {
                        picassoKind = PicassoKind.MICRO;
                        if (picassoKind.width >= 0) {
                            picassoKind = PicassoKind.MINI;
                            if (picassoKind.width >= 0) {
                                picassoKind = PicassoKind.FULL;
                            } else {
                                picassoKind = PicassoKind.FULL;
                            }
                        } else {
                            picassoKind = PicassoKind.MINI;
                            if (picassoKind.width >= 0) {
                                picassoKind = PicassoKind.FULL;
                            } else {
                                picassoKind = PicassoKind.FULL;
                            }
                        }
                        if (z) {
                        }
                        id = ContentUris.parseId(null);
                        optionsC = q.c(oVar);
                        optionsC.inJustDecodeBounds = true;
                        q.a(0, 0, picassoKind.width, picassoKind.height, optionsC, oVar);
                        if (z) {
                            thumbnail = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, id, picassoKind != PicassoKind.FULL ? picassoKind.androidKind : 1, optionsC);
                        } else {
                            thumbnail = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, id, picassoKind.androidKind, optionsC);
                        }
                        if (thumbnail != null) {
                            return new q.a(thumbnail, null, Picasso.LoadedFrom.DISK, i2);
                        }
                    }
                    return new q.a(null, gz1.s.f(context.getContentResolver().openInputStream(null)), Picasso.LoadedFrom.DISK, i2);
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
                type = contentResolver.getType(null);
                if (type != null && type.startsWith("video/")) {
                    z = true;
                }
                if (oVar.a()) {
                    picassoKind = PicassoKind.MICRO;
                    if (picassoKind.width >= 0 || picassoKind.height < 0) {
                        picassoKind = PicassoKind.MINI;
                        if (picassoKind.width >= 0 || picassoKind.height < 0) {
                            picassoKind = PicassoKind.FULL;
                        }
                    }
                    if (z && picassoKind == PicassoKind.FULL) {
                        return new q.a(null, gz1.s.f(context.getContentResolver().openInputStream(null)), Picasso.LoadedFrom.DISK, i2);
                    }
                    id = ContentUris.parseId(null);
                    optionsC = q.c(oVar);
                    optionsC.inJustDecodeBounds = true;
                    q.a(0, 0, picassoKind.width, picassoKind.height, optionsC, oVar);
                    if (z) {
                        thumbnail = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, id, picassoKind != PicassoKind.FULL ? picassoKind.androidKind : 1, optionsC);
                    } else {
                        thumbnail = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, id, picassoKind.androidKind, optionsC);
                    }
                    if (thumbnail != null) {
                        return new q.a(thumbnail, null, Picasso.LoadedFrom.DISK, i2);
                    }
                }
                return new q.a(null, gz1.s.f(context.getContentResolver().openInputStream(null)), Picasso.LoadedFrom.DISK, i2);
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (RuntimeException unused2) {
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
        }
        i2 = 0;
        type = contentResolver.getType(null);
        if (type != null) {
            z = true;
        }
        if (oVar.a()) {
            picassoKind = PicassoKind.MICRO;
            if (picassoKind.width >= 0) {
                picassoKind = PicassoKind.MINI;
                if (picassoKind.width >= 0) {
                    picassoKind = PicassoKind.FULL;
                } else {
                    picassoKind = PicassoKind.FULL;
                }
            } else {
                picassoKind = PicassoKind.MINI;
                if (picassoKind.width >= 0) {
                    picassoKind = PicassoKind.FULL;
                } else {
                    picassoKind = PicassoKind.FULL;
                }
            }
            if (z) {
            }
            id = ContentUris.parseId(null);
            optionsC = q.c(oVar);
            optionsC.inJustDecodeBounds = true;
            q.a(0, 0, picassoKind.width, picassoKind.height, optionsC, oVar);
            if (z) {
                thumbnail = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, id, picassoKind != PicassoKind.FULL ? picassoKind.androidKind : 1, optionsC);
            } else {
                thumbnail = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, id, picassoKind.androidKind, optionsC);
            }
            if (thumbnail != null) {
                return new q.a(thumbnail, null, Picasso.LoadedFrom.DISK, i2);
            }
        }
        return new q.a(null, gz1.s.f(context.getContentResolver().openInputStream(null)), Picasso.LoadedFrom.DISK, i2);
    }
}
