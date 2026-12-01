package com.taobao.monitor.impl.data.calculator;

import android.taobao.windvane.webview.c;
import android.view.View;
import android.widget.TextView;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.data.ViewUtils;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ViewInfo {
    private static final int POOL_SIZE = 100;
    private static Queue<ViewInfo> queue = new LinkedList();
    public int bottom;
    public boolean isText;
    public int left;
    public int paddingBottom;
    public int paddingLeft;
    public int paddingRight;
    public int paddingTop;
    public int right;
    public int top;
    public View view;

    public static ViewInfo obtain(View view, View view2) {
        ViewInfo viewInfoPoll;
        synchronized (queue) {
            viewInfoPoll = queue.poll();
        }
        if (viewInfoPoll == null) {
            viewInfoPoll = new ViewInfo();
        }
        int[] absLocationInWindow = ViewUtils.getAbsLocationInWindow(view, view2);
        int iMax = Math.max(0, absLocationInWindow[0]);
        int iMin = Math.min(ViewUtils.screenWidth, view.getWidth() + absLocationInWindow[0]);
        int iMax2 = Math.max(0, absLocationInWindow[1]);
        int iMin2 = Math.min(ViewUtils.screenHeight, view.getHeight() + absLocationInWindow[1]);
        viewInfoPoll.isText = view instanceof TextView;
        viewInfoPoll.left = iMax;
        viewInfoPoll.right = iMin;
        viewInfoPoll.top = iMax2;
        viewInfoPoll.bottom = iMin2;
        viewInfoPoll.paddingLeft = 10;
        viewInfoPoll.paddingTop = 10;
        viewInfoPoll.paddingRight = 10;
        viewInfoPoll.paddingBottom = 10;
        if (DynamicConstants.needViewInInfo) {
            viewInfoPoll.view = view;
        }
        return viewInfoPoll;
    }

    public static ViewInfo obtainWithCheck(View view, View view2) {
        ViewInfo viewInfoPoll = queue.poll();
        if (viewInfoPoll == null) {
            viewInfoPoll = new ViewInfo();
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view3 = (View) parent;
            int[] absLocationInWindow = ViewUtils.getAbsLocationInWindow(view3, view2);
            int iMax = Math.max(0, absLocationInWindow[1]);
            int i12 = ViewUtils.screenHeight;
            int iMin = Math.min(i12, view3.getHeight() + absLocationInWindow[1]);
            int iMax2 = Math.max(0, absLocationInWindow[0]);
            int i13 = ViewUtils.screenWidth;
            int iMin2 = Math.min(i13, view3.getWidth() + absLocationInWindow[0]);
            int[] absLocationInWindow2 = ViewUtils.getAbsLocationInWindow(view, view2);
            int iMax3 = Math.max(0, absLocationInWindow2[0]);
            int iMin3 = Math.min(i13, view.getWidth() + absLocationInWindow2[0]);
            int iMax4 = Math.max(0, absLocationInWindow2[1]);
            int iMin4 = Math.min(i12, view.getHeight() + absLocationInWindow2[1]);
            viewInfoPoll.isText = view instanceof TextView;
            viewInfoPoll.left = Math.max(iMax3, iMax2);
            viewInfoPoll.right = Math.min(iMin3, iMin2);
            viewInfoPoll.top = Math.max(iMax4, iMax);
            viewInfoPoll.bottom = Math.min(iMin4, iMin);
            viewInfoPoll.paddingLeft = 10;
            viewInfoPoll.paddingTop = 10;
            viewInfoPoll.paddingRight = 10;
            viewInfoPoll.paddingBottom = 10;
            if (iMin3 - iMax3 <= 0 || iMin4 - iMax4 <= 0) {
                viewInfoPoll.left = 0;
                viewInfoPoll.right = 0;
                viewInfoPoll.top = 0;
                viewInfoPoll.bottom = 0;
                viewInfoPoll.paddingLeft = 0;
                viewInfoPoll.paddingTop = 0;
                viewInfoPoll.paddingRight = 0;
                viewInfoPoll.paddingBottom = 0;
            }
            if (DynamicConstants.needViewInInfo) {
                viewInfoPoll.view = view;
            }
        }
        return viewInfoPoll;
    }

    public void recycle() {
        this.view = null;
        synchronized (queue) {
            try {
                if (queue.size() < 100) {
                    queue.add(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ViewInfo{top=");
        sb2.append(this.top);
        sb2.append(", bottom=");
        sb2.append(this.bottom);
        sb2.append(", left=");
        sb2.append(this.left);
        sb2.append(", right=");
        return c.a(sb2, this.right, '}');
    }
}
