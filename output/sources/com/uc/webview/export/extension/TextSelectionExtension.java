package com.uc.webview.export.extension;

import android.graphics.Point;
import android.graphics.Rect;
import com.uc.webview.base.IExtender;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.internal.interfaces.ITextSelectionExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class TextSelectionExtension {
    private ITextSelectionExtension mTextSelectionExtension;

    @Api
    public static class TextSelectionClient implements IExtender {
        @Override // com.uc.webview.base.IExtender
        public Object invoke(int i12, Object[] objArr) {
            return null;
        }

        public boolean needCustomMenu() {
            return false;
        }

        public boolean onSearchClicked(String str) {
            return false;
        }

        public boolean onShareClicked(String str) {
            return false;
        }

        public void onUpdateMenuPosition(Point point, Point point2, Rect rect, Rect rect2) {
        }

        public boolean shouldShowSearchItem() {
            return true;
        }

        public boolean shouldShowShareItem() {
            return true;
        }

        public void showSelectionMenu(boolean z12) {
        }
    }

    public TextSelectionExtension(ITextSelectionExtension iTextSelectionExtension) {
        this.mTextSelectionExtension = iTextSelectionExtension;
    }

    public void expandSelection() {
        this.mTextSelectionExtension.expandSelection();
    }

    public String getSelection() {
        return this.mTextSelectionExtension.getSelection();
    }

    public void paste(String str) {
        this.mTextSelectionExtension.paste(str);
    }

    public void selectAll() {
        this.mTextSelectionExtension.selectAll();
    }

    public boolean selectText() {
        return this.mTextSelectionExtension.selectText();
    }

    public void selectionDone() {
        this.mTextSelectionExtension.selectionDone();
    }

    public void setTextSelectionClient(TextSelectionClient textSelectionClient) {
        this.mTextSelectionExtension.setTextSelectionClient(textSelectionClient);
    }
}
