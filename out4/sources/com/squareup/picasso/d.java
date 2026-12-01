package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends q {
    public static final UriMatcher b;
    public final Context a;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        b = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "display_photo/#", 4);
    }

    public d(Context context) {
        this.a = context;
    }

    @Override // com.squareup.picasso.q
    public final boolean b(o oVar) {
        throw null;
    }

    @Override // com.squareup.picasso.q
    public final q.a e(o oVar, int i) throws IOException {
        Uri uriLookupContact;
        InputStream inputStreamOpenContactPhotoInputStream;
        ContentResolver contentResolver = this.a.getContentResolver();
        oVar.getClass();
        int iMatch = b.match(null);
        if (iMatch != 1) {
            if (iMatch != 2) {
                if (iMatch == 3) {
                    uriLookupContact = null;
                } else if (iMatch != 4) {
                    throw new IllegalStateException("Invalid uri: null");
                }
            }
            inputStreamOpenContactPhotoInputStream = contentResolver.openInputStream(null);
        } else {
            uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, null);
            inputStreamOpenContactPhotoInputStream = uriLookupContact == null ? null : ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uriLookupContact, true);
        }
        if (inputStreamOpenContactPhotoInputStream == null) {
            return null;
        }
        return new q.a(gz1.s.f(inputStreamOpenContactPhotoInputStream), Picasso.LoadedFrom.DISK);
    }
}
